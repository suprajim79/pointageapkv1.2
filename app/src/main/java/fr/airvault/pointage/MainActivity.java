package fr.airvault.pointage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceError;
import android.webkit.WebResourceResponse;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import java.net.URI;

/** Interface dédiée Pointage ; la logique et l'heure sont hébergées par le PC.
 * Pas de pont JavaScript natif ni d'accès aux fichiers/stock du téléphone. */
public class MainActivity extends Activity {
    private WebView web;
    private SharedPreferences prefs;
    private String base="";
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs=getSharedPreferences("pointage",MODE_PRIVATE);
        getWindow().setStatusBarColor(Color.rgb(20,37,58));
        LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);
        LinearLayout bar=new LinearLayout(this);bar.setBackgroundColor(Color.rgb(20,37,58));
        Button addr=new Button(this);addr.setText("Adresse du PC");addr.setOnClickListener(v->settings());
        Button reload=new Button(this);reload.setText("Actualiser");reload.setOnClickListener(v->load());
        bar.addView(addr,new LinearLayout.LayoutParams(0,-2,1));bar.addView(reload,new LinearLayout.LayoutParams(0,-2,1));root.addView(bar);
        web=new WebView(this);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setAllowFileAccess(false);web.getSettings().setAllowContentAccess(false);web.getSettings().setMixedContentMode(android.webkit.WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        root.addView(web,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);
        web.setWebViewClient(new WebViewClient(){
            @Override public boolean shouldOverrideUrlLoading(WebView w,WebResourceRequest r){
                Uri u=r.getUrl(),a=Uri.parse(base);
                return !(a.getScheme()!=null&&a.getScheme().equals(u.getScheme())&&a.getAuthority()!=null&&a.getAuthority().equals(u.getAuthority()));
            }
            @Override public void onReceivedError(WebView w,WebResourceRequest r,WebResourceError e){if(r.isForMainFrame())error("PC injoignable. Vérifiez le réseau Tailscale ou Wi-Fi, l’adresse et le serveur PC.");}
            @Override public void onReceivedHttpError(WebView w,WebResourceRequest r,WebResourceResponse e){if(r.isForMainFrame())error("Page indisponible. Vérifiez la version du logiciel PC.");}
        });
        base=prefs.getString("base","");if(base.isEmpty())settings();else load();
    }
    private String normalize(String s) throws Exception {
        s=s.trim();if(!s.contains("://"))s="http://"+s;
        URI u=new URI(s);if(!("http".equals(u.getScheme())||"https".equals(u.getScheme()))||u.getHost()==null||u.getUserInfo()!=null||u.getQuery()!=null||u.getFragment()!=null||!(u.getPath().isEmpty()||u.getPath().equals("/")||u.getPath().equals("/pointage/")))throw new Exception("Adresse invalide");
        int port=u.getPort();if(port==0||port>65535)throw new Exception("Port invalide");
        if(port<0&&"http".equals(u.getScheme()))port=8765;
        return new URI(u.getScheme(),null,u.getHost(),port,null,null,null).toString();
    }
    private void settings(){
        EditText input=new EditText(this);input.setSingleLine(true);input.setInputType(android.text.InputType.TYPE_CLASS_TEXT|android.text.InputType.TYPE_TEXT_VARIATION_URI);input.setHint("http://100.x.x.x:8765");input.setText(base);
        AlertDialog d=new AlertDialog.Builder(this).setTitle("Adresse du PC atelier").setMessage("Saisissez l'adresse indiquée dans Pointage → Connexion téléphone. Préférez Tailscale.").setView(input).setNegativeButton("Annuler",null).setPositiveButton("Enregistrer",null).create();
        d.setOnShowListener(v->d.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(w->{try{base=normalize(input.getText().toString());prefs.edit().putString("base",base).apply();d.dismiss();load();}catch(Exception e){input.setError("Adresse invalide");}}));d.show();
    }
    private void load(){if(base.isEmpty()){settings();return;}web.loadUrl(base+"/pointage/");}
    private void error(String msg){Toast.makeText(this,msg,Toast.LENGTH_LONG).show();}
    @Override protected void onDestroy(){web.destroy();super.onDestroy();}
}
