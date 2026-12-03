package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.AdSourceResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.gson.JsonObject;
import defpackage.bg4;
import defpackage.ja4;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oi1 implements nh0 {
    public final /* synthetic */ nh0 a;
    public final /* synthetic */ si1 b;

    public oi1(nh0 nh0Var, si1 si1Var) {
        this.a = nh0Var;
        this.b = si1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0105, code lost:
    
        if (r2.emit(r12, r0) != r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, r10 r10Var) throws ok1 {
        ni1 ni1Var;
        nh0 nh0Var;
        ja4 ja4Var;
        ResponseInfo responseInfo;
        defpackage.lo1 lo1Var;
        if (r10Var instanceof ni1) {
            ni1Var = (ni1) r10Var;
            int i = ni1Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ni1Var.b = i - Integer.MIN_VALUE;
            } else {
                ni1Var = new ni1(this, r10Var);
            }
        }
        Object obj2 = ni1Var.a;
        Object objF = xz0.f();
        int i2 = ni1Var.b;
        if (i2 == 0) {
            n32.b(obj2);
            nh0Var = this.a;
            ja4Var = (ja4) obj;
            if (!(ja4Var instanceof q01)) {
                if (!(ja4Var instanceof i01)) {
                    defpackage.iq3.a();
                    return null;
                }
                ResponseInfo responseInfoA = this.b.e.a();
                ni1Var.c = nh0Var;
                ni1Var.e = ja4Var;
                ni1Var.f = responseInfoA;
                ni1Var.b = 1;
                if (this.b.j.a((i01) ja4Var, responseInfoA, ni1Var) != objF) {
                    responseInfo = responseInfoA;
                }
                return objF;
            }
            q01 q01Var = (q01) ja4Var;
            if (!((bg4) q01Var.b).b().A0) {
                ks3 ks3Var = this.b.h;
                ks3 ks3VarA = ((bg4) q01Var.b).a();
                ks3Var.getClass();
                ks3VarA.getClass();
                m33 m33Var = ks3VarA.c;
                m33 m33Var2 = ks3Var.c;
                m33Var2.b = m33Var.b;
                m33Var2.d = m33Var.d;
                m33Var2.e = m33Var.e;
                m33Var2.a = m33Var.a;
                m33Var2.c = m33Var.c;
                m33Var2.f = m33Var.f;
                m33Var2.h = m33Var.h;
                zb zbVar = ks3VarA.d;
                zb zbVar2 = ks3Var.d;
                zbVar2.b = zbVar.b;
                zbVar2.c = zbVar.c;
                zbVar2.a = zbVar.a;
            }
            pb pbVar = this.b.e;
            JsonObject jsonObjectG = ((bg4) q01Var.b).g();
            AdSourceResponseInfo adSourceResponseInfo = pbVar.e;
            String strB = adSourceResponseInfo != null ? adSourceResponseInfo.b() : null;
            String str = pbVar.b;
            Bundle bundleA = pbVar.a(jsonObjectG);
            AdSourceResponseInfo adSourceResponseInfo2 = pbVar.e;
            List list = pbVar.f;
            list.getClass();
            ResponseInfo responseInfo2 = new ResponseInfo(strB, str, bundleA, adSourceResponseInfo2, list);
            ((bg4) q01Var.b).a(responseInfo2);
            lo1Var = new defpackage.lo1(ja4Var, responseInfo2);
            ni1Var.c = null;
            ni1Var.e = null;
            ni1Var.f = null;
            ni1Var.b = 2;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(obj2);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            responseInfo = ni1Var.f;
            ja4Var = ni1Var.e;
            nh0Var = ni1Var.c;
            n32.b(obj2);
        }
        lo1Var = new defpackage.lo1(ja4Var, responseInfo);
        ni1Var.c = null;
        ni1Var.e = null;
        ni1Var.f = null;
        ni1Var.b = 2;
    }
}
