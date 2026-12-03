package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.xm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kj1 extends bs implements defpackage.nq3 {
    public final int e;
    public final bb2 f;
    public final ex0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj1(String str, int i, ks3 ks3Var, xm3 xm3Var, bb2 bb2Var, ex0 ex0Var) {
        super(str, i, ks3Var, xm3Var);
        str.getClass();
        ks3Var.getClass();
        xm3Var.getClass();
        bb2Var.getClass();
        ex0Var.getClass();
        this.e = i;
        this.f = bb2Var;
        this.g = ex0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x009f, code lost:
    
        if (r9 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(kj1 kj1Var, r10 r10Var) {
        ij1 ij1Var;
        if (r10Var instanceof ij1) {
            ij1Var = (ij1) r10Var;
            int i = ij1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ij1Var.d = i - Integer.MIN_VALUE;
            } else {
                ij1Var = new ij1(kj1Var, r10Var);
            }
        }
        Object objD = ij1Var.b;
        Object objF = xz0.f();
        int i2 = ij1Var.d;
        try {
            if (i2 == 0) {
                n32.b(objD);
                ij1Var.a = kj1Var;
                ij1Var.d = 1;
                kj1Var.getClass();
                rr3 rr3VarA = hs3.a();
                ks3 ks3Var = kj1Var.c;
                ks3Var.getClass();
                rr3VarA.a = ks3Var;
                tn1 tn1Var = kj1Var.c.b;
                tn1Var.a = kj1Var.a;
                tn1Var.c = kj1Var.b;
                Object objC = kj1Var.d.c(ij1Var);
                if ((objC == xz0.f() ? (j03) objC : j03.a) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(objD);
                    return (ja4) objD;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kj1Var = ij1Var.a;
            n32.b(objD);
            ex0 ex0Var = kj1Var.g;
            ex0Var.getClass();
            a aVar = s80.b;
            long jW = ((s80) ex0Var.a("gads:load_timeout:milliseconds", s80.k(u80.s(5, defpackage.w80.f)), yr.j)).W();
            jj1 jj1Var = new jj1(kj1Var, null);
            ij1Var.a = null;
            ij1Var.d = 2;
            objD = fw2.d(jW, jj1Var, ij1Var);
        } catch (dw2 e) {
            return new r01(e, 1);
        }
    }

    public final Object a(vk2 vk2Var) {
        return a(this, vk2Var);
    }

    public final int a() {
        return this.e;
    }
}
