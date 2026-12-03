package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.bz3;
import defpackage.ja4;
import defpackage.xm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class si1 extends bs implements bz3 {
    public final pb e;
    public final defpackage.y04 f;
    public final vi2 g;
    public final ks3 h;
    public final ex0 i;
    public final defpackage.hu3 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(String str, int i, pb pbVar, defpackage.y04 y04Var, vi2 vi2Var, ks3 ks3Var, xm3 xm3Var, ex0 ex0Var, defpackage.hu3 hu3Var) {
        super(str, i, ks3Var, xm3Var);
        str.getClass();
        pbVar.getClass();
        y04Var.getClass();
        vi2Var.getClass();
        ks3Var.getClass();
        xm3Var.getClass();
        ex0Var.getClass();
        hu3Var.getClass();
        this.e = pbVar;
        this.f = y04Var;
        this.g = vi2Var;
        this.h = ks3Var;
        this.i = ex0Var;
        this.j = hu3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) throws ok1 {
        qi1 qi1Var;
        ResponseInfo responseInfo;
        r01 r01Var;
        ja4 ja4Var;
        ja4 ja4Var2;
        ResponseInfo responseInfo2;
        if (r10Var instanceof qi1) {
            qi1Var = (qi1) r10Var;
            int i = qi1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                qi1Var.e = i - Integer.MIN_VALUE;
            } else {
                qi1Var = new qi1(this, r10Var);
            }
        }
        Object objD = qi1Var.c;
        Object objF = xz0.f();
        int i2 = qi1Var.e;
        try {
        } catch (dw2 e) {
            ResponseInfo responseInfoA = this.e.a();
            r01 r01Var2 = new r01(e, 1);
            defpackage.hu3 hu3Var = this.j;
            qi1Var.a = responseInfoA;
            qi1Var.b = r01Var2;
            qi1Var.e = 3;
            if (hu3Var.a(r01Var2, responseInfoA, qi1Var) != objF) {
                responseInfo = responseInfoA;
                r01Var = r01Var2;
            }
        }
        if (i2 == 0) {
            n32.b(objD);
            qi1Var.a = this;
            qi1Var.e = 1;
            rr3 rr3VarA = hs3.a();
            ks3 ks3Var = this.c;
            ks3Var.getClass();
            rr3VarA.a = ks3Var;
            tn1 tn1Var = this.c.b;
            tn1Var.a = this.a;
            tn1Var.c = this.b;
            Object objC = this.d.c(qi1Var);
            if ((objC == xz0.f() ? (j03) objC : j03.a) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    r01Var = (r01) qi1Var.b;
                    responseInfo = (ResponseInfo) qi1Var.a;
                    n32.b(objD);
                    return rh0.w(new defpackage.lo1(r01Var, responseInfo));
                }
                if (i2 != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                responseInfo2 = (ResponseInfo) qi1Var.b;
                ja4Var2 = (ja4) qi1Var.a;
                n32.b(objD);
                return rh0.w(new defpackage.lo1(ja4Var2, responseInfo2));
            }
            this = (si1) qi1Var.a;
            n32.b(objD);
            ja4Var = (ja4) objD;
            if (!(ja4Var instanceof q01)) {
                return new pi1((mh0) ((q01) ja4Var).b, this);
            }
            if (!(ja4Var instanceof i01)) {
                defpackage.iq3.a();
                return null;
            }
            ResponseInfo responseInfoA2 = this.e.a();
            qi1Var.a = ja4Var;
            qi1Var.b = responseInfoA2;
            qi1Var.e = 4;
            if (this.j.a((i01) ja4Var, responseInfoA2, qi1Var) != objF) {
                ja4Var2 = ja4Var;
                responseInfo2 = responseInfoA2;
                return rh0.w(new defpackage.lo1(ja4Var2, responseInfo2));
            }
            return objF;
        }
        this = (si1) qi1Var.a;
        n32.b(objD);
        ex0 ex0Var = this.i;
        ex0Var.getClass();
        a aVar = s80.b;
        long jW = ((s80) ex0Var.a("gads:load_timeout:milliseconds", s80.k(u80.s(5, defpackage.w80.f)), yr.j)).W();
        ri1 ri1Var = new ri1(this, null);
        qi1Var.a = this;
        qi1Var.e = 2;
        objD = fw2.d(jW, ri1Var, qi1Var);
        if (objD != objF) {
            ja4Var = (ja4) objD;
            if (!(ja4Var instanceof q01)) {
            }
        }
        return objF;
    }
}
