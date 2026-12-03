package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.unity3d.services.core.device.MimeTypes;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z02 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ g12 b;
    public final /* synthetic */ JsonObject c;
    public final /* synthetic */ eo2 d;
    public final /* synthetic */ s02 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z02(eo2 eo2Var, s02 s02Var, g12 g12Var, JsonObject jsonObject, r10 r10Var) {
        super(2, r10Var);
        this.b = g12Var;
        this.c = jsonObject;
        this.d = eo2Var;
        this.e = s02Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new z02(this.d, this.e, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a5, code lost:
    
        if (ads_mobile_sdk.g12.a(r4, r1, r12, (r10) r11) == r0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws ok1 {
        JsonObject jsonObjectA;
        JsonArray jsonArrayE;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            v42 v42Var = this.b.c;
            JsonObject jsonObject = this.c;
            eo2 eo2Var = this.d;
            this.a = 1;
            obj = v42Var.a(jsonObject, eo2Var, (r10) this);
            if (obj != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        r31 r31Var = (r31) obj;
        if (r31Var != null) {
            s02 s02Var = this.e;
            g12 g12Var = this.b;
            JsonObject jsonObject2 = this.c;
            s02Var.j = r31Var;
            s02Var.k = r31Var;
            s02Var.l = r31Var.d();
            s02Var.m = r31Var.d();
            ex0 ex0Var = g12Var.f;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:immersive_video_ads:enabled", Boolean.TRUE, yr.b)).booleanValue() && (jsonObjectA = ds1.a(jsonObject2, MimeTypes.BASE_TYPE_VIDEO, (JsonObject) null)) != null && (jsonArrayE = ds1.e(jsonObjectA, "flags")) != null) {
                int size = jsonArrayE.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    JsonObject jsonObjectA2 = ds1.a(jsonArrayE, i2);
                    if (jsonObjectA2 != null && vz0.a(ds1.a(jsonObjectA2, "key", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), "afma_video_player_type")) {
                        try {
                            if (Integer.parseInt(ds1.a(jsonObjectA2, "value", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED)) == 3) {
                                this.a = 2;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        i2++;
                    }
                }
                return objF;
            }
        }
        return j03.a;
    }
}
