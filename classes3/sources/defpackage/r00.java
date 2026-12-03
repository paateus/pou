package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class r00 implements mo1 {
    public hn a;
    public l00 b = null;
    public int c = 0;
    public n00 d = new n00();
    public q00 e = null;
    public final ua3 f;

    public r00(ua3 ua3Var, in inVar) {
        this.a = new hn(inVar);
        this.f = ua3Var;
    }

    @Override // defpackage.mo1
    public void a(Object obj, Object obj2) {
        l00 l00VarJ;
        xg0 xg0Var = (xg0) obj;
        xg0 xg0Var2 = (xg0) obj2;
        vg0 vg0Var = xg0Var.b;
        vg0 vg0Var2 = xg0Var2.b;
        int i = xg0Var.c;
        int i2 = xg0Var2.c;
        km kmVarE = vg0Var.e();
        km kmVarE2 = vg0Var2.e();
        if (kmVarE == kmVarE2) {
            return;
        }
        for (m00 m00VarE = kmVarE2.e(); m00VarE != null; m00VarE = m00VarE.d) {
            if (m00VarE.a == kmVarE) {
                vg0 vg0VarE = m00VarE.b.e();
                vg0 vg0VarF = m00VarE.b.f();
                int iC = m00VarE.b.c();
                int iD = m00VarE.b.d();
                if (vg0VarE == vg0Var && iC == i && vg0VarF == vg0Var2 && iD == i2) {
                    return;
                }
                if (vg0VarE == vg0Var2 && iC == i2 && vg0VarF == vg0Var && iD == i) {
                    return;
                }
            }
        }
        if (kmVarE2.x(kmVarE)) {
            n00 n00Var = this.d;
            if ((n00Var == null || n00Var.a(vg0Var, vg0Var2)) && (l00VarJ = this.f.j(vg0Var, i, vg0Var2, i2)) != null) {
                vg0 vg0VarE2 = l00VarJ.e();
                vg0 vg0VarF2 = l00VarJ.f();
                l00VarJ.c();
                l00VarJ.d();
                km kmVarE3 = vg0VarE2.e();
                km kmVarE4 = vg0VarF2.e();
                l00VarJ.b = null;
                l00 l00Var = this.b;
                l00VarJ.c = l00Var;
                if (l00Var != null) {
                    l00Var.b = l00VarJ;
                }
                this.b = l00VarJ;
                m00 m00Var = l00VarJ.d;
                m00Var.b = l00VarJ;
                m00Var.a = kmVarE4;
                m00Var.c = null;
                m00 m00Var2 = kmVarE3.p;
                m00Var.d = m00Var2;
                if (m00Var2 != null) {
                    m00Var2.c = m00Var;
                }
                kmVarE3.p = m00Var;
                m00 m00Var3 = l00VarJ.e;
                m00Var3.b = l00VarJ;
                m00Var3.a = kmVarE3;
                m00Var3.c = null;
                m00 m00Var4 = kmVarE4.p;
                m00Var3.d = m00Var4;
                if (m00Var4 != null) {
                    m00Var4.c = m00Var3;
                }
                kmVarE4.p = m00Var3;
                if (!vg0VarE2.j() && !vg0VarF2.j()) {
                    kmVarE3.t(true);
                    kmVarE4.t(true);
                }
                this.c++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0085 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b() {
        boolean z;
        boolean z2;
        l00 l00VarH;
        l00 l00VarH2 = this.b;
        while (l00VarH2 != null) {
            vg0 vg0VarE = l00VarH2.e();
            vg0 vg0VarF = l00VarH2.f();
            int iC = l00VarH2.c();
            int iD = l00VarH2.d();
            km kmVarE = vg0VarE.e();
            km kmVarE2 = vg0VarF.e();
            if ((l00VarH2.a & 8) != 8) {
                z = false;
                z2 = (kmVarE.p() || kmVarE.a == vm.a) ? false : true;
                if (kmVarE2.p() && kmVarE2.a != vm.a) {
                    z = true;
                }
                if (!z2 || z) {
                    if (this.a.g(vg0VarE.g[iC].d, vg0VarF.g[iD].d)) {
                        l00VarH = l00VarH2.h();
                        c(l00VarH2);
                        l00VarH2 = l00VarH;
                    } else {
                        l00VarH2.o(this.e);
                        l00VarH2 = l00VarH2.h();
                    }
                } else {
                    l00VarH2 = l00VarH2.h();
                }
            } else {
                if (kmVarE2.x(kmVarE)) {
                    n00 n00Var = this.d;
                    if (n00Var == null || n00Var.a(vg0VarE, vg0VarF)) {
                        l00VarH2.a &= -9;
                        z = false;
                        if (kmVarE.p()) {
                            if (kmVarE2.p()) {
                                z = true;
                            }
                            if (z2) {
                            }
                            if (this.a.g(vg0VarE.g[iC].d, vg0VarF.g[iD].d)) {
                            }
                        }
                    } else {
                        l00VarH = l00VarH2.h();
                        c(l00VarH2);
                    }
                } else {
                    l00VarH = l00VarH2.h();
                    c(l00VarH2);
                }
                l00VarH2 = l00VarH;
            }
        }
    }

    public void c(l00 l00Var) {
        vg0 vg0VarE = l00Var.e();
        vg0 vg0VarF = l00Var.f();
        km kmVarE = vg0VarE.e();
        km kmVarE2 = vg0VarF.e();
        if (this.e != null && l00Var.k()) {
            this.e.b(l00Var);
        }
        l00 l00Var2 = l00Var.b;
        if (l00Var2 != null) {
            l00Var2.c = l00Var.c;
        }
        l00 l00Var3 = l00Var.c;
        if (l00Var3 != null) {
            l00Var3.b = l00Var2;
        }
        if (l00Var == this.b) {
            this.b = l00Var3;
        }
        m00 m00Var = l00Var.d;
        m00 m00Var2 = m00Var.c;
        if (m00Var2 != null) {
            m00Var2.d = m00Var.d;
        }
        m00 m00Var3 = m00Var.d;
        if (m00Var3 != null) {
            m00Var3.c = m00Var2;
        }
        if (m00Var == kmVarE.p) {
            kmVarE.p = m00Var3;
        }
        m00 m00Var4 = l00Var.e;
        m00 m00Var5 = m00Var4.c;
        if (m00Var5 != null) {
            m00Var5.d = m00Var4.d;
        }
        m00 m00Var6 = m00Var4.d;
        if (m00Var6 != null) {
            m00Var6.c = m00Var5;
        }
        if (m00Var4 == kmVarE2.p) {
            kmVarE2.p = m00Var6;
        }
        this.f.k(l00Var);
        this.c--;
    }

    public void d() {
        this.a.i(this);
    }
}
