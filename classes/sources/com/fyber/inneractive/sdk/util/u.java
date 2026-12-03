package com.fyber.inneractive.sdk.util;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class u {
    public static Float a(Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream;
        int i;
        try {
            inputStreamOpenInputStream = IAConfigManager.Q.v.a.getApplicationContext().getContentResolver().openInputStream(uri);
        } catch (Exception e) {
            IAlog.b("%sFailed to retrieve image aspect ratio. Reason: %s", IAlog.a(u.class), e.getMessage());
        }
        if (inputStreamOpenInputStream == null) {
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            inputStreamOpenInputStream.close();
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            int i2 = options.outHeight;
            if (i2 <= 0 || (i = options.outWidth) <= 0) {
                inputStreamOpenInputStream.close();
                return null;
            }
            Float fValueOf = Float.valueOf(i / i2);
            inputStreamOpenInputStream.close();
            return fValueOf;
        } finally {
        }
    }

    public static String a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl == null || fileExtensionFromUrl.isEmpty()) {
            return null;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl.toLowerCase(Locale.US));
    }
}
