package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.gson.JsonObject;
import defpackage.ja4;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ek {
    public final Context a;
    public final ja1 b;
    public final ApplicationInfo c;
    public final AtomicReference d;

    public ek(Context context, ja1 ja1Var) {
        context.getClass();
        ja1Var.getClass();
        this.a = context;
        this.b = ja1Var;
        this.c = context.getApplicationInfo();
        this.d = new AtomicReference();
    }

    public final ja4 a() {
        String strC;
        JsonObject jsonObject = new JsonObject();
        Drawable applicationIcon = null;
        try {
            jsonObject.B("name", this.a.getPackageManager().getApplicationLabel(this.a.getPackageManager().getApplicationInfo(this.c.packageName, 0)).toString());
            jsonObject.B("packageName", this.c.packageName);
            InitializationConfig initializationConfigA = this.b.a();
            String strEncodeToString = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            if (initializationConfigA == null || (strC = initializationConfigA.c()) == null) {
                strC = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            jsonObject.B("adMobAppId", strC);
            CharSequence charSequence = (CharSequence) this.d.get();
            if (charSequence == null || es2.f0(charSequence)) {
                AtomicReference atomicReference = this.d;
                try {
                    ApplicationInfo applicationInfo = this.a.getPackageManager().getApplicationInfo(this.a.getApplicationInfo().packageName, 0);
                    applicationInfo.getClass();
                    applicationIcon = this.a.getPackageManager().getApplicationIcon(applicationInfo);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (applicationIcon != null) {
                    applicationIcon.setBounds(0, 0, 256, 256);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(256, 256, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    applicationIcon.draw(new Canvas(bitmapCreateBitmap));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                }
                atomicReference.set(strEncodeToString);
            }
            CharSequence charSequence2 = (CharSequence) this.d.get();
            if (charSequence2 != null && !es2.f0(charSequence2)) {
                jsonObject.B("icon", (String) this.d.get());
                jsonObject.z("iconWidthPx", 256);
                jsonObject.z("iconHeightPx", 256);
            }
            return new q01(jsonObject);
        } catch (PackageManager.NameNotFoundException e) {
            return new j01(e, null, null, 6);
        }
    }
}
