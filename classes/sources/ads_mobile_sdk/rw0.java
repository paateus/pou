package ads_mobile_sdk;

import android.content.Context;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.gson.JsonObject;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rw0 {
    public final Context a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final ja1 f;
    public final String g;
    public final String h;
    public final an0 i;
    public final kd2 j;
    public final cn0 k;

    public rw0(Context context, int i, String str, String str2, int i2, ja1 ja1Var, String str3, String str4, an0 an0Var, kd2 kd2Var, cn0 cn0Var) {
        context.getClass();
        str.getClass();
        str2.getClass();
        ja1Var.getClass();
        str3.getClass();
        str4.getClass();
        an0Var.getClass();
        kd2Var.getClass();
        cn0Var.getClass();
        this.a = context;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = i2;
        this.f = ja1Var;
        this.g = str3;
        this.h = str4;
        this.i = an0Var;
        this.j = kd2Var;
        this.k = cn0Var;
    }

    public final JsonObject a(JsonObject jsonObject) {
        String strC;
        jsonObject.getClass();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.B("pn", this.a.getPackageName());
        jsonObject2.z("vc", Integer.valueOf(this.e));
        jsonObject2.B(dt.LANGUAGE_CODE.e(), Locale.getDefault().getLanguage());
        jsonObject2.B(dt.GEO_COUNTRY.e(), Locale.getDefault().getCountry());
        InitializationConfig initializationConfigA = this.f.a();
        if (initializationConfigA == null || (strC = initializationConfigA.c()) == null) {
            strC = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        jsonObject2.B("app_id", strC);
        jsonObject2.B("js", this.c);
        jsonObject2.y("mf", Boolean.FALSE);
        jsonObject2.B("os_build_fp", this.g);
        jsonObject2.B("os_host", this.h);
        jsonObject2.B("mv", (String) this.i.i.getValue());
        jsonObject2.y("is_decagon", Boolean.TRUE);
        jsonObject2.B("sdk_version", this.d);
        jsonObject2.z("dynamite_version", Integer.valueOf(this.b));
        jsonObject2.B("package_name", this.a.getPackageName());
        jsonObject2.B("omid_v", this.j.g());
        jsonObject2.x("shared_pref", jsonObject);
        jsonObject2.z(dt.AD_MEM_TIER.e(), Integer.valueOf(((mm0) this.k.b.get()).getNumber()));
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        jsonObject2.z(dt.SCREEN_WIDTH.e(), Integer.valueOf(dd1.d(i / f)));
        jsonObject2.z(dt.SCREEN_HEIGHT.e(), Integer.valueOf(dd1.d(i2 / f)));
        return jsonObject2;
    }
}
