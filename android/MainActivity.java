package cn.xinxiang.act;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import java.io.*;

public final class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        WebView page = new WebView(this);
        page.getSettings().setJavaScriptEnabled(true);
        page.getSettings().setDomStorageEnabled(true);
        page.getSettings().setAllowFileAccess(false);
        page.getSettings().setAllowContentAccess(false);
        page.setWebChromeClient(new WebChromeClient());
        page.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) { return true; }
        });
        setContentView(page);
        try (InputStream stream = getAssets().open("act-app.html")) {
            ByteArrayOutputStream data = new ByteArrayOutputStream();
            byte[] block = new byte[8192];
            int count;
            while ((count = stream.read(block)) != -1) data.write(block, 0, count);
            page.loadDataWithBaseURL("https://xinxiang-act.onrender.com/", data.toString("UTF-8"), "text/html", "UTF-8", null);
        } catch (IOException e) { throw new IllegalStateException(e); }
    }
}
