package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.gson.JsonObject;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yv implements z54 {
    public final j53 a;
    public final pn b;
    public final BaseRequest c;
    public final o00 d;

    public yv(j53 j53Var, pn pnVar, BaseRequest baseRequest, o00 o00Var) {
        j53Var.getClass();
        pnVar.getClass();
        baseRequest.getClass();
        o00Var.getClass();
        this.a = j53Var;
        this.b = pnVar;
        this.c = baseRequest;
        this.d = o00Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.CLD;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        xv xvVar;
        yv yvVar;
        String str;
        Object objB;
        String str2;
        ds1 ds1Var;
        String str3;
        JsonObject jsonObjectA;
        String str4;
        String str5;
        if (r10Var instanceof xv) {
            xvVar = (xv) r10Var;
            int i = xvVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                xvVar.g = i - Integer.MIN_VALUE;
            } else {
                xvVar = new xv(this, r10Var);
            }
        }
        Object objB2 = xvVar.e;
        Object objF = xz0.f();
        int i2 = xvVar.g;
        if (i2 == 0) {
            n32.b(objB2);
            pn pnVar = this.b;
            String strS = this.c.s();
            String str6 = this.a.a;
            xvVar.a = this;
            xvVar.g = 1;
            objB2 = pnVar.b(strS, str6, xvVar);
            if (objB2 != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                str = xvVar.b;
                yv yvVar2 = (yv) xvVar.a;
                n32.b(objB2);
                yvVar = yvVar2;
                String str7 = (String) objB2;
                ds1 ds1Var2 = ds1.a;
                pn pnVar2 = yvVar.b;
                xvVar.a = yvVar;
                xvVar.b = str;
                xvVar.c = str7;
                xvVar.d = ds1Var2;
                xvVar.g = 3;
                pnVar2.getClass();
                objB = pn.b(pnVar2, xvVar);
                if (objB != objF) {
                    str2 = str;
                    ds1Var = ds1Var2;
                    str3 = str7;
                    objB2 = objB;
                    ds1 ds1Var3 = ds1.a;
                    ds1Var.getClass();
                    jsonObjectA = ds1.a((JsonObject) objB2, "common_settings", (JsonObject) null);
                    o00 o00Var = yvVar.d;
                    xvVar.a = str2;
                    xvVar.b = str3;
                    xvVar.c = jsonObjectA;
                    xvVar.d = null;
                    xvVar.g = 4;
                    o00Var.getClass();
                    objB2 = o00.b(o00Var, (r10) xvVar);
                    if (objB2 != objF) {
                    }
                }
                return objF;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jsonObjectA = (JsonObject) xvVar.c;
                String str8 = xvVar.b;
                String str9 = (String) xvVar.a;
                n32.b(objB2);
                str5 = str9;
                str4 = str8;
                return new q01(new wv(str5, str4, jsonObjectA, ((Number) objB2).longValue()));
            }
            ds1Var = xvVar.d;
            str3 = (String) xvVar.c;
            str2 = xvVar.b;
            yvVar = (yv) xvVar.a;
            n32.b(objB2);
            ds1 ds1Var32 = ds1.a;
            ds1Var.getClass();
            jsonObjectA = ds1.a((JsonObject) objB2, "common_settings", (JsonObject) null);
            o00 o00Var2 = yvVar.d;
            xvVar.a = str2;
            xvVar.b = str3;
            xvVar.c = jsonObjectA;
            xvVar.d = null;
            xvVar.g = 4;
            o00Var2.getClass();
            objB2 = o00.b(o00Var2, (r10) xvVar);
            if (objB2 != objF) {
                str4 = str3;
                str5 = str2;
                return new q01(new wv(str5, str4, jsonObjectA, ((Number) objB2).longValue()));
            }
            return objF;
        }
        this = (yv) xvVar.a;
        n32.b(objB2);
        String str10 = (String) objB2;
        pn pnVar3 = this.b;
        xvVar.a = this;
        xvVar.b = str10;
        xvVar.g = 2;
        Object objA = pnVar3.a((r10) xvVar);
        if (objA != objF) {
            yvVar = this;
            str = str10;
            objB2 = objA;
            String str72 = (String) objB2;
            ds1 ds1Var22 = ds1.a;
            pn pnVar22 = yvVar.b;
            xvVar.a = yvVar;
            xvVar.b = str;
            xvVar.c = str72;
            xvVar.d = ds1Var22;
            xvVar.g = 3;
            pnVar22.getClass();
            objB = pn.b(pnVar22, xvVar);
            if (objB != objF) {
            }
        }
        return objF;
    }
}
