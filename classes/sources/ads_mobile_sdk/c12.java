package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c12 extends lt2 implements bn0 {
    public final /* synthetic */ JsonObject a;
    public final /* synthetic */ s02 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c12(JsonObject jsonObject, s02 s02Var, r10 r10Var) {
        super(2, r10Var);
        this.a = jsonObject;
        this.b = s02Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new c12(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new c12(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ds1 ds1Var = ds1.a;
        this.b.v = ds1.a(this.a, "watermark_overlay_png_base64", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        return j03.a;
    }
}
