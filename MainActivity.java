package com.caption.studio;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.*;
public class MainActivity extends Activity {
 WebView web; ValueCallback<Uri[]> pending;
 public void onCreate(Bundle b){super.onCreate(b); web=new WebView(this); setContentView(web);
 web.getSettings().setJavaScriptEnabled(true);
 web.getSettings().setAllowFileAccess(false);
 web.getSettings().setAllowContentAccess(true);
 web.setWebChromeClient(new WebChromeClient(){
 public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams params){
 if(pending!=null)pending.onReceiveValue(null); pending=cb;
 Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT); i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("video/*");
 try{startActivityForResult(i,10);}catch(Exception e){pending.onReceiveValue(null);pending=null;} return true;
 }});
 web.setWebViewClient(new WebViewClient(){public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}});
 web.loadUrl("file:///android_asset/index.html");
 }
 protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d); if(r==10&&pending!=null){pending.onReceiveValue(c==RESULT_OK&&d!=null&&d.getData()!=null?new Uri[]{d.getData()}:null);pending=null;}}
}
