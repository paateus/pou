package ads_mobile_sdk;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.webkit.URLUtil;
import com.google.android.libraries.ads.mobile.sdk.R;
import com.google.common.base.Splitter;
import com.google.common.io.ByteStreams;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mz1 {
    public static final i12 i = new i12("[^/\\\\\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$");
    public final an0 a;
    public final ix1 b;
    public final o20 c;
    public final o20 d;
    public final defpackage.dm3 e;
    public final f0 f;
    public final g83 g;
    public final ks3 h;

    public mz1(an0 an0Var, ix1 ix1Var, o20 o20Var, o20 o20Var2, defpackage.dm3 dm3Var, f0 f0Var, g83 g83Var, ks3 ks3Var) {
        an0Var.getClass();
        ix1Var.getClass();
        o20Var.getClass();
        o20Var2.getClass();
        dm3Var.getClass();
        f0Var.getClass();
        g83Var.getClass();
        ks3Var.getClass();
        this.a = an0Var;
        this.b = ix1Var;
        this.c = o20Var;
        this.d = o20Var2;
        this.e = dm3Var;
        this.f = f0Var;
        this.g = g83Var;
        this.h = ks3Var;
    }

    public static /* synthetic */ j03 a(mz1 mz1Var, Map map, r31 r31Var) {
        String string;
        String string2;
        String string3;
        String string4;
        if (!mz1Var.a.i()) {
            mz1Var.a("This feature is not available on the device.", r31Var, true);
            return j03.a;
        }
        Activity activityG = mz1Var.f.g();
        if (activityG == null) {
            mz1Var.a("Activity context is required to show store picture event alert.", r31Var, true);
            return j03.a;
        }
        String str = (String) map.get("iurl");
        if (str == null || str.length() == 0) {
            mz1Var.a("Image url cannot be empty.", r31Var, true);
            return j03.a;
        }
        if (!URLUtil.isValidUrl(str)) {
            mz1Var.a("Invalid image url: " + str + ".", r31Var, true);
            return j03.a;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (lastPathSegment == null) {
            mz1Var.a("No image file name in ".concat(str), r31Var, true);
            return j03.a;
        }
        defpackage.wc1 wc1VarD = i.d(lastPathSegment);
        if (wc1VarD == null || wc1VarD.b().size() != 3) {
            mz1Var.a("Invalid image file name: ".concat(lastPathSegment), r31Var, true);
            return j03.a;
        }
        String str2 = (String) wc1VarD.b().get(2);
        Resources resources = activityG.getResources();
        if (resources == null || (string = resources.getString(R.string.e)) == null) {
            string = "Allow Ad to store image in Picture gallery?";
        }
        String str3 = string;
        if (resources == null || (string2 = resources.getString(R.string.g)) == null) {
            string2 = "Save image";
        }
        if (resources == null || (string3 = resources.getString(R.string.b)) == null) {
            string3 = "Accept";
        }
        if (resources == null || (string4 = resources.getString(R.string.c)) == null) {
            string4 = "Decline";
        }
        zn.d(mz1Var.c, (a20) null, (s20) null, new jz1(activityG, string2, str3, string3, string4, mz1Var, str, lastPathSegment, str2, r31Var, null), 3, (Object) null);
        return j03.a;
    }

    public final void a(String str, r31 r31Var, boolean z) {
        Splitter splitter = f01.a;
        f01.c("Store picture error: " + str, null);
        if (z) {
            xs3.a(str, null, 6);
        }
        zn.d(this.c, (a20) null, (s20) null, new iz1(this, r31Var, str, null), 3, (Object) null);
    }

    public final j03 a(r31 r31Var, Map map) {
        return a(this, map, r31Var);
    }

    public final void a(ByteArrayInputStream byteArrayInputStream, String str, String str2, Context context, r31 r31Var) throws IOException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/" + str2);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            contentValues.put("is_pending", (Integer) 1);
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            a("Unable to store picture", r31Var, true);
            return;
        }
        ByteStreams.b(byteArrayInputStream, w93.a(context, uriInsert, v93.d));
        if (i2 >= 30) {
            contentValues.clear();
            contentValues.put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValues, null, null);
        }
        Splitter splitter = f01.a;
        f01.a(new hz1(str, uriInsert));
    }
}
