package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import defpackage.ng1;
import defpackage.o54;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t53 implements o54 {
    public final ng1 a = tg1.a(false);
    public final HashMap b = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        q53 q53Var;
        String str;
        String str2;
        ng1 ng1Var;
        String str3;
        if (r10Var instanceof q53) {
            q53Var = (q53) r10Var;
            int i = q53Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                q53Var.i = i - Integer.MIN_VALUE;
            } else {
                q53Var = new q53(this, r10Var);
            }
        }
        Object obj = q53Var.g;
        Object objF = xz0.f();
        int i2 = q53Var.i;
        if (i2 == 0) {
            n32.b(obj);
            str = (String) map.get("id");
            if (str == null) {
                return j03.a;
            }
            String str4 = (String) map.get("fail");
            str2 = (String) map.get("result");
            ng1Var = this.a;
            q53Var.a = this;
            q53Var.b = map;
            q53Var.c = str;
            q53Var.d = str4;
            q53Var.e = str2;
            q53Var.f = ng1Var;
            q53Var.i = 1;
            if (ng1Var.c(null, q53Var) == objF) {
                return objF;
            }
            str3 = str4;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = q53Var.f;
            String str5 = q53Var.e;
            str3 = q53Var.d;
            str = q53Var.c;
            Map map2 = q53Var.b;
            t53 t53Var = q53Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = t53Var;
            str2 = str5;
            map = map2;
        }
        try {
            ax axVar = (ax) this.b.remove(str);
            if (axVar == null) {
                return j03.a;
            }
            String str6 = (String) map.get("fail_stack");
            String str7 = (String) map.get("fail_reason");
            if (str6 == null || str6.length() == 0) {
                str7 = "Unknown Fail Reason.";
            }
            String strJ = (str6 == null || str6.length() == 0) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : tr2.j(str6);
            if (str3 == null || str3.length() == 0) {
                if (str2 == null) {
                    axVar.L((Object) null);
                    return j03.a;
                }
                try {
                    axVar.L((JsonObject) new Gson().fromJson(str2, JsonObject.class));
                } catch (JsonSyntaxException e) {
                    CancellationException cancellationException = new CancellationException(e.toString());
                    cancellationException.initCause(e);
                    axVar.c(cancellationException);
                }
                return j03.a;
            }
            axVar.c(new CancellationException(str7 + strJ));
            xs3.a(str7 + strJ, null, 6);
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_NAME_RESULT;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JsonObject jsonObject, r10 r10Var) {
        r53 r53Var;
        String strA;
        JsonObject jsonObjectA;
        ng1 ng1Var;
        String str;
        if (r10Var instanceof r53) {
            r53Var = (r53) r10Var;
            int i = r53Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                r53Var.i = i - Integer.MIN_VALUE;
            } else {
                r53Var = new r53(this, r10Var);
            }
        }
        Object obj = r53Var.g;
        Object objF = xz0.f();
        int i2 = r53Var.i;
        if (i2 == 0) {
            n32.b(obj);
            strA = ds1.a(jsonObject, "id", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            String strA2 = ds1.a(jsonObject, "fail", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            jsonObjectA = ds1.a(jsonObject, "result", (JsonObject) null);
            ng1Var = this.a;
            r53Var.a = this;
            r53Var.b = jsonObject;
            r53Var.c = strA;
            r53Var.d = strA2;
            r53Var.e = jsonObjectA;
            r53Var.f = ng1Var;
            r53Var.i = 1;
            if (ng1Var.c(null, r53Var) == objF) {
                return objF;
            }
            str = strA2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = r53Var.f;
            JsonObject jsonObject2 = r53Var.e;
            str = r53Var.d;
            strA = r53Var.c;
            JsonObject jsonObject3 = r53Var.b;
            t53 t53Var = r53Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            jsonObjectA = jsonObject2;
            this = t53Var;
            jsonObject = jsonObject3;
        }
        try {
            ax axVar = (ax) this.b.remove(strA);
            if (axVar != null) {
                String strA3 = ds1.a(jsonObject, "fail_stack", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                String strA4 = ds1.a(jsonObject, "fail_reason", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                if (strA3.length() == 0) {
                    strA4 = "Unknown Fail Reason.";
                }
                String strJ = strA3.length() == 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : tr2.j(strA3);
                if (str.length() <= 0) {
                    if (jsonObjectA == null) {
                        axVar.L((Object) null);
                        return j03.a;
                    }
                    axVar.L(jsonObjectA);
                    return j03.a;
                }
                axVar.c(new CancellationException(strA4 + strJ));
                xs3.a(strA4 + strJ, null, 6);
                return j03.a;
            }
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, ax axVar, r10 r10Var) {
        s53 s53Var;
        ng1 ng1Var;
        if (r10Var instanceof s53) {
            s53Var = (s53) r10Var;
            int i = s53Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                s53Var.g = i - Integer.MIN_VALUE;
            } else {
                s53Var = new s53(this, r10Var);
            }
        }
        Object obj = s53Var.e;
        Object objF = xz0.f();
        int i2 = s53Var.g;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.a;
            s53Var.a = this;
            s53Var.b = str;
            s53Var.c = axVar;
            s53Var.d = ng1Var;
            s53Var.g = 1;
            if (ng1Var.c(null, s53Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = s53Var.d;
            axVar = s53Var.c;
            str = s53Var.b;
            t53 t53Var = s53Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = t53Var;
        }
        try {
            this.b.put(str, axVar);
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }
}
