package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a12 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ g12 b;
    public final /* synthetic */ JsonObject c;
    public final /* synthetic */ s02 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a12(s02 s02Var, g12 g12Var, JsonObject jsonObject, r10 r10Var) {
        super(2, r10Var);
        this.b = g12Var;
        this.c = jsonObject;
        this.d = s02Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new a12(this.d, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objB;
        JsonObject jsonObjectA;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            v42 v42Var = this.b.c;
            JsonObject jsonObject = this.c;
            this.a = 1;
            v42Var.getClass();
            if (ds1.a(jsonObject, "enable_omid", false) && (jsonObjectA = ds1.a(jsonObject, "omid_settings", (JsonObject) null)) != null) {
                int iA = ds1.a(jsonObjectA, "media_type", -1);
                xh2 xh2Var = defpackage.hg3.a[(iA != 0 ? iA != 1 ? cg2.c : cg2.a : cg2.b).ordinal()] == 1 ? xh2.d : xh2.c;
                ds1.a(jsonObjectA, "javascript_session_service_enabled", true);
                String strA = ds1.a(jsonObjectA, "omid_partner_name", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                String strA2 = ds1.a(jsonObjectA, "omid_html", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                xh2Var.getClass();
                strA.getClass();
                strA2.getClass();
                if (strA2.length() == 0) {
                    objB = null;
                } else {
                    o20 o20Var = v42Var.f;
                    u42 u42Var = new u42(v42Var, strA2, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    objB = zn.b(o20Var, sb0Var, (s20) null, new vs3(u42Var, null), 2, (Object) null);
                }
                if (objB == objF) {
                    return objF;
                }
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            objB = obj;
        }
        o50 o50Var = (o50) objB;
        if (o50Var != null) {
            this.d.o = o50Var;
        }
        ds1 ds1Var = ds1.a;
        JsonObject jsonObjectA2 = ds1.a(this.c, "omid_settings", (JsonObject) null);
        if (jsonObjectA2 != null) {
            s02 s02Var = this.d;
            int iA2 = ds1.a(jsonObjectA2, "media_type", -1);
            cg2 cg2Var = iA2 != 0 ? iA2 != 1 ? cg2.c : cg2.a : cg2.b;
            s02Var.n = new dg2(cg2Var, defpackage.hg3.a[cg2Var.ordinal()] == 1 ? xh2.d : xh2.c, ds1.a(jsonObjectA2, "javascript_session_service_enabled", true), ds1.a(jsonObjectA2, "omid_partner_name", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), ds1.a(jsonObjectA2, "omid_html", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED));
        }
        return j03.a;
    }
}
