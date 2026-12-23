package com.daydiary.app;
import android.app.Activity;
import android.content.*;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.webkit.*;

public class MainActivity extends Activity {
    private ValueCallback<Uri[]> callback;
    private Uri photo;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        WebView w = new WebView(this);
        w.getSettings().setJavaScriptEnabled(true);
        w.getSettings().setDomStorageEnabled(true);
        w.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
                if (callback != null) callback.onReceiveValue(null);
                callback = cb;
                Intent pick = new Intent(Intent.ACTION_GET_CONTENT).setType("image/*")
                        .addCategory(Intent.CATEGORY_OPENABLE).putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
                photo = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new ContentValues());
                Intent camera = new Intent(MediaStore.ACTION_IMAGE_CAPTURE).putExtra(MediaStore.EXTRA_OUTPUT, photo);
                startActivityForResult(Intent.createChooser(pick, "Add photo")
                        .putExtra(Intent.EXTRA_INITIAL_INTENTS, new Intent[]{camera}), 1);
                return true;
            }
        });
        setContentView(w);
        w.loadUrl("file:///android_asset/index.html");
    }
    @Override protected void onActivityResult(int req, int res, Intent data) {
        if (req != 1 || callback == null) return;
        Uri[] out = null;
        boolean picked = false;
        if (res == RESULT_OK) {
            if (data != null && data.getClipData() != null) {
                out = new Uri[data.getClipData().getItemCount()];
                for (int i = 0; i < out.length; i++) out[i] = data.getClipData().getItemAt(i).getUri();
                picked = true;
            } else if (data != null && data.getData() != null) {
                out = new Uri[]{data.getData()};
                picked = true;
            } else if (photo != null) out = new Uri[]{photo};
        }
        if ((picked || res != RESULT_OK) && photo != null) getContentResolver().delete(photo, null, null);
        callback.onReceiveValue(out);
        callback = null;
    }
}
