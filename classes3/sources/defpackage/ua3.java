package defpackage;

import defpackage.xv2;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ua3 {
    public static Integer Y = new Integer(1234598372);
    public final wa3 A;
    public final xa3 B;
    public final l02 C;
    public final b01 D;
    public km[] E;
    public final ux1 F;
    public final gw2 G;
    public final b01 H;
    public final xv2.a I;
    public final xv2.b J;
    public final aw2 K;
    public final km[] L;
    public final mt2 M;
    public final mt2 N;
    public float O;
    public float P;
    public final q23 Q;
    public final q23 R;
    public final dw S;
    public final q23 T;
    public final q23 U;
    public final q23 V;
    public final q23 W;
    public final r23 X;
    public int a;
    public int b;
    public int c;
    public r00 d;
    public km e;
    public r21 f;
    public int g;
    public int h;
    public final q23 i;
    public boolean j;
    public final vx0 k;
    public float l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public ux1 q;
    public t00[][] r;
    public final aw2 s;
    public final gw2 t;
    public final gw2 u;
    public final dw v;
    public final dx2 w;
    public final q23 x;
    public final q23 y;
    public final r23 z;

    public ua3(q23 q23Var, vx0 vx0Var, in inVar) {
        this.a = 0;
        this.b = 0;
        q23 q23Var2 = new q23();
        this.i = q23Var2;
        this.r = (t00[][]) Array.newInstance((Class<?>) t00.class, dk2.values().length, dk2.values().length);
        this.s = new aw2();
        this.t = new gw2();
        this.u = new gw2();
        this.v = new dw();
        this.w = new dx2();
        this.x = new q23();
        this.y = new q23();
        this.z = new r23();
        this.A = new wa3();
        this.B = new xa3();
        this.C = new l02();
        this.D = new b01();
        this.E = new km[10];
        this.F = new ux1();
        this.G = new gw2();
        this.H = new b01();
        this.I = new xv2.a();
        this.J = new xv2.b();
        this.K = new aw2();
        this.L = new km[2];
        this.M = new mt2();
        this.N = new mt2();
        this.O = 0.12f;
        this.P = -1.0f;
        this.Q = new q23();
        this.R = new q23();
        this.S = new dw(0.4f, 0.4f, 1.0f);
        this.T = new q23();
        this.U = new q23();
        this.V = new q23();
        this.W = new q23();
        this.X = new r23();
        this.k = vx0Var;
        this.e = null;
        this.f = null;
        this.g = 0;
        this.h = 0;
        this.m = true;
        this.n = true;
        this.o = false;
        this.p = true;
        this.j = true;
        q23Var2.n(q23Var);
        this.c = 4;
        this.l = 0.0f;
        this.d = new r00(this, inVar);
        this.q = new ux1();
        h();
    }

    public final void a(nx0 nx0Var, dk2 dk2Var, dk2 dk2Var2) {
        t00 t00Var = new t00();
        t00Var.a = nx0Var;
        t00Var.b = true;
        this.r[dk2Var.ordinal()][dk2Var2.ordinal()] = t00Var;
        if (dk2Var != dk2Var2) {
            t00 t00Var2 = new t00();
            t00Var2.a = nx0Var;
            t00Var2.b = false;
            this.r[dk2Var2.ordinal()][dk2Var.ordinal()] = t00Var2;
        }
    }

    public void b() {
        for (km kmVarJ = this.e; kmVarJ != null; kmVarJ = kmVarJ.j()) {
            kmVarJ.h.o();
            kmVarJ.i = 0.0f;
        }
    }

    public km c(um umVar) {
        if (i()) {
            return null;
        }
        km kmVar = new km(umVar, this);
        kmVar.k = null;
        km kmVar2 = this.e;
        kmVar.l = kmVar2;
        if (kmVar2 != null) {
            kmVar2.k = kmVar;
        }
        this.e = kmVar;
        this.g++;
        return kmVar;
    }

    public r21 d(s21 s21Var) {
        if (i()) {
            return null;
        }
        r21 r21VarA = r21.a(this, s21Var);
        r21VarA.b = null;
        r21 r21Var = this.f;
        r21VarA.c = r21Var;
        if (r21Var != null) {
            r21Var.b = r21VarA;
        }
        this.f = r21VarA;
        this.h++;
        t21 t21Var = r21VarA.d;
        t21Var.b = r21VarA;
        t21Var.a = r21VarA.e();
        t21 t21Var2 = r21VarA.d;
        t21Var2.c = null;
        t21Var2.d = r21VarA.d().o;
        if (r21VarA.d().o != null) {
            r21VarA.d().o.c = r21VarA.d;
        }
        r21VarA.d().o = r21VarA.d;
        t21 t21Var3 = r21VarA.e;
        t21Var3.b = r21VarA;
        t21Var3.a = r21VarA.d();
        t21 t21Var4 = r21VarA.e;
        t21Var4.c = null;
        t21Var4.d = r21VarA.e().o;
        if (r21VarA.e().o != null) {
            r21VarA.e().o.c = r21VarA.e;
        }
        r21VarA.e().o = r21VarA.e;
        km kmVar = s21Var.c;
        km kmVar2 = s21Var.d;
        if (!s21Var.e) {
            for (m00 m00VarE = kmVar2.e(); m00VarE != null; m00VarE = m00VarE.d) {
                if (m00VarE.a == kmVar) {
                    m00VarE.b.b();
                }
            }
        }
        return r21VarA;
    }

    public void e(km kmVar) {
        if (i()) {
            return;
        }
        t21 t21Var = kmVar.o;
        while (t21Var != null) {
            t21 t21Var2 = t21Var.d;
            f(t21Var.b);
            kmVar.o = t21Var2;
            t21Var = t21Var2;
        }
        kmVar.o = null;
        m00 m00Var = kmVar.p;
        while (m00Var != null) {
            m00 m00Var2 = m00Var.d;
            this.d.c(m00Var.b);
            m00Var = m00Var2;
        }
        kmVar.p = null;
        vg0 vg0Var = kmVar.m;
        while (vg0Var != null) {
            vg0 vg0Var2 = vg0Var.b;
            vg0Var.d(this.d.a);
            vg0Var.c();
            kmVar.m = vg0Var2;
            kmVar.n--;
            vg0Var = vg0Var2;
        }
        kmVar.m = null;
        kmVar.n = 0;
        km kmVar2 = kmVar.k;
        if (kmVar2 != null) {
            kmVar2.l = kmVar.l;
        }
        km kmVar3 = kmVar.l;
        if (kmVar3 != null) {
            kmVar3.k = kmVar2;
        }
        if (kmVar == this.e) {
            this.e = kmVar3;
        }
        this.g--;
    }

    public void f(r21 r21Var) {
        if (i()) {
            return;
        }
        boolean zF = r21Var.f();
        r21 r21Var2 = r21Var.b;
        if (r21Var2 != null) {
            r21Var2.c = r21Var.c;
        }
        r21 r21Var3 = r21Var.c;
        if (r21Var3 != null) {
            r21Var3.b = r21Var2;
        }
        if (r21Var == this.f) {
            this.f = r21Var3;
        }
        km kmVarD = r21Var.d();
        km kmVarE = r21Var.e();
        kmVarD.t(true);
        kmVarE.t(true);
        t21 t21Var = r21Var.d;
        t21 t21Var2 = t21Var.c;
        if (t21Var2 != null) {
            t21Var2.d = t21Var.d;
        }
        t21 t21Var3 = t21Var.d;
        if (t21Var3 != null) {
            t21Var3.c = t21Var2;
        }
        if (t21Var == kmVarD.o) {
            kmVarD.o = t21Var3;
        }
        t21Var.c = null;
        t21Var.d = null;
        t21 t21Var4 = r21Var.e;
        t21 t21Var5 = t21Var4.c;
        if (t21Var5 != null) {
            t21Var5.d = t21Var4.d;
        }
        t21 t21Var6 = t21Var4.d;
        if (t21Var6 != null) {
            t21Var6.c = t21Var5;
        }
        if (t21Var4 == kmVarE.o) {
            kmVarE.o = t21Var6;
        }
        t21Var4.c = null;
        t21Var4.d = null;
        r21.b(r21Var);
        this.h--;
        if (zF) {
            return;
        }
        for (m00 m00VarE = kmVarE.e(); m00VarE != null; m00VarE = m00VarE.d) {
            if (m00VarE.a == kmVarD) {
                m00VarE.b.b();
            }
        }
    }

    public vx0 g() {
        return this.k;
    }

    public final void h() {
        nx0 nx0VarC = this.k.c();
        dk2 dk2Var = dk2.CIRCLE;
        a(nx0VarC, dk2Var, dk2Var);
        nx0 nx0VarD = this.k.d();
        dk2 dk2Var2 = dk2.POLYGON;
        a(nx0VarD, dk2Var2, dk2Var);
        a(this.k.f(), dk2Var2, dk2Var2);
        nx0 nx0VarO = this.k.o();
        dk2 dk2Var3 = dk2.EDGE;
        a(nx0VarO, dk2Var3, dk2Var);
        a(this.k.l(), dk2Var3, dk2Var2);
        nx0 nx0VarK = this.k.k();
        dk2 dk2Var4 = dk2.CHAIN;
        a(nx0VarK, dk2Var4, dk2Var);
        a(this.k.q(), dk2Var4, dk2Var2);
    }

    public boolean i() {
        return (this.c & 2) == 2;
    }

    public l00 j(vg0 vg0Var, int i, vg0 vg0Var2, int i2) {
        t00 t00Var = this.r[vg0Var.i().ordinal()][vg0Var2.i().ordinal()];
        nx0 nx0Var = t00Var.a;
        if (nx0Var == null) {
            return null;
        }
        if (t00Var.b) {
            l00 l00Var = (l00) nx0Var.pop();
            l00Var.i(vg0Var, i, vg0Var2, i2);
            return l00Var;
        }
        l00 l00Var2 = (l00) nx0Var.pop();
        l00Var2.i(vg0Var2, i2, vg0Var, i);
        return l00Var2;
    }

    public void k(l00 l00Var) {
        vg0 vg0VarE = l00Var.e();
        vg0 vg0VarF = l00Var.f();
        if (l00Var.j.e > 0 && !vg0VarE.j() && !vg0VarF.j()) {
            vg0VarE.e().t(true);
            vg0VarF.e().t(true);
        }
        this.r[vg0VarE.i().ordinal()][vg0VarF.i().ordinal()].a.push(l00Var);
    }

    public void l(boolean z) {
        if (z == this.j) {
            return;
        }
        this.j = z;
        if (z) {
            return;
        }
        for (km kmVar = this.e; kmVar != null; kmVar = kmVar.l) {
            kmVar.t(true);
        }
    }

    public void m(q00 q00Var) {
        this.d.e = q00Var;
    }

    public void n(boolean z) {
        this.n = z;
    }

    public void o(q23 q23Var) {
        this.i.n(q23Var);
    }

    public void p(boolean z) {
        this.o = z;
    }

    public void q(boolean z) {
        this.m = z;
    }

    public final void r(aw2 aw2Var) {
        ux1 ux1Var = this.q;
        ux1Var.d = 0.0f;
        ux1Var.e = 0.0f;
        ux1Var.f = 0.0f;
        b01 b01Var = this.D;
        int i = this.g;
        r00 r00Var = this.d;
        b01Var.e(i, r00Var.c, this.h, r00Var.e);
        for (km kmVar = this.e; kmVar != null; kmVar = kmVar.l) {
            kmVar.b &= -2;
        }
        for (l00 l00Var = this.d.b; l00Var != null; l00Var = l00Var.c) {
            l00Var.a &= -2;
        }
        for (r21 r21Var = this.f; r21Var != null; r21Var = r21Var.c) {
            r21Var.h = false;
        }
        int i2 = this.g;
        if (this.E.length < i2) {
            this.E = new km[i2];
        }
        for (km kmVar2 = this.e; kmVar2 != null; kmVar2 = kmVar2.l) {
            if ((kmVar2.b & 1) != 1 && kmVar2.p() && kmVar2.o() && kmVar2.m() != vm.a) {
                this.D.d();
                this.E[0] = kmVar2;
                kmVar2.b |= 1;
                int i3 = 1;
                while (i3 > 0) {
                    i3--;
                    km kmVar3 = this.E[i3];
                    this.D.a(kmVar3);
                    kmVar3.t(true);
                    if (kmVar3.m() != vm.a) {
                        for (m00 m00Var = kmVar3.p; m00Var != null; m00Var = m00Var.d) {
                            l00 l00Var2 = m00Var.b;
                            if ((l00Var2.a & 1) != 1 && l00Var2.j() && l00Var2.k()) {
                                boolean z = l00Var2.f.j;
                                boolean z2 = l00Var2.g.j;
                                if (!z && !z2) {
                                    this.D.b(l00Var2);
                                    l00Var2.a |= 1;
                                    km kmVar4 = m00Var.a;
                                    int i4 = kmVar4.b;
                                    if ((i4 & 1) != 1) {
                                        this.E[i3] = kmVar4;
                                        kmVar4.b = i4 | 1;
                                        i3++;
                                    }
                                }
                            }
                        }
                        for (t21 t21Var = kmVar3.o; t21Var != null; t21Var = t21Var.d) {
                            if (!t21Var.b.h) {
                                km kmVar5 = t21Var.a;
                                if (kmVar5.o()) {
                                    this.D.c(t21Var.b);
                                    t21Var.b.h = true;
                                    int i5 = kmVar5.b;
                                    if ((i5 & 1) != 1) {
                                        this.E[i3] = kmVar5;
                                        kmVar5.b = i5 | 1;
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                }
                this.D.g(this.F, aw2Var, this.i, this.j);
                ux1 ux1Var2 = this.q;
                float f = ux1Var2.d;
                ux1 ux1Var3 = this.F;
                ux1Var2.d = f + ux1Var3.d;
                ux1Var2.e += ux1Var3.e;
                ux1Var2.f += ux1Var3.f;
                int i6 = 0;
                while (true) {
                    b01 b01Var2 = this.D;
                    if (i6 < b01Var2.g) {
                        km kmVar6 = b01Var2.b[i6];
                        if (kmVar6.m() == vm.a) {
                            kmVar6.b &= -2;
                        }
                        i6++;
                    }
                }
            }
        }
        this.G.b();
        for (km kmVarJ = this.e; kmVarJ != null; kmVarJ = kmVarJ.j()) {
            if ((kmVarJ.b & 1) != 0 && kmVarJ.m() != vm.a) {
                kmVarJ.y();
            }
        }
        this.d.d();
        this.q.g = this.G.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x02f1, code lost:
    
        r18.p = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02f3, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(aw2 aw2Var) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float f;
        float f2;
        float fK;
        b01 b01Var = this.H;
        int i2 = 32;
        boolean z5 = false;
        b01Var.e(64, 32, 0, this.d.e);
        if (this.p) {
            for (km kmVar = this.e; kmVar != null; kmVar = kmVar.l) {
                kmVar.b &= -2;
                kmVar.e.f = 0.0f;
            }
            for (l00 l00Var = this.d.b; l00Var != null; l00Var = l00Var.c) {
                l00Var.a &= -34;
                l00Var.k = 0.0f;
                l00Var.l = 1.0f;
            }
        }
        while (true) {
            l00 l00Var2 = this.d.b;
            l00 l00Var3 = null;
            float f3 = 1.0f;
            while (true) {
                boolean z6 = true;
                if (l00Var2 == null) {
                    break;
                }
                if (l00Var2.j() && l00Var2.k <= 8.0f) {
                    if ((l00Var2.a & i2) != 0) {
                        fK = l00Var2.l;
                        i = i2;
                        z2 = z5;
                    } else {
                        vg0 vg0VarE = l00Var2.e();
                        vg0 vg0VarF = l00Var2.f();
                        if (vg0VarE.j() || vg0VarF.j()) {
                            i = i2;
                            z2 = z5;
                        } else {
                            km kmVarE = vg0VarE.e();
                            km kmVarE2 = vg0VarF.e();
                            vm vmVar = kmVarE.a;
                            vm vmVar2 = kmVarE2.a;
                            if (kmVarE.p()) {
                                i = i2;
                                if (vmVar != vm.a) {
                                    z = true;
                                }
                                if (kmVarE2.p()) {
                                    z2 = z5;
                                } else {
                                    z2 = z5;
                                    if (vmVar2 != vm.a) {
                                        z3 = true;
                                    }
                                    if (z || z3) {
                                        z4 = (kmVarE.q() && vmVar == vm.c) ? z2 : true;
                                        if (!kmVarE2.q() && vmVar2 == vm.c) {
                                            z6 = z2;
                                        }
                                        if (!z4 || z6) {
                                            mt2 mt2Var = kmVarE.e;
                                            f = mt2Var.f;
                                            mt2 mt2Var2 = kmVarE2.e;
                                            f2 = mt2Var2.f;
                                            if (f >= f2) {
                                                mt2Var.a(f2);
                                                f = f2;
                                            } else if (f2 < f) {
                                                mt2Var2.a(f);
                                            }
                                            int iC = l00Var2.c();
                                            int iD = l00Var2.d();
                                            xv2.a aVar = this.I;
                                            aVar.a.c(vg0VarE.h(), iC);
                                            aVar.b.c(vg0VarF.h(), iD);
                                            aVar.c.d(kmVarE.e);
                                            aVar.d.d(kmVarE2.e);
                                            aVar.e = 1.0f;
                                            this.k.p().a(this.J, aVar);
                                            xv2.b bVar = this.J;
                                            fK = bVar.a != xv2.c.TOUCHING ? fd1.k(f + ((1.0f - f) * bVar.b), 1.0f) : 1.0f;
                                            l00Var2.l = fK;
                                            l00Var2.a |= 32;
                                        }
                                    }
                                }
                                z3 = z2;
                                if (z) {
                                    if (kmVarE.q()) {
                                        if (!kmVarE2.q()) {
                                            z6 = z2;
                                        }
                                        if (!z4) {
                                        }
                                        mt2 mt2Var3 = kmVarE.e;
                                        f = mt2Var3.f;
                                        mt2 mt2Var22 = kmVarE2.e;
                                        f2 = mt2Var22.f;
                                        if (f >= f2) {
                                        }
                                        int iC2 = l00Var2.c();
                                        int iD2 = l00Var2.d();
                                        xv2.a aVar2 = this.I;
                                        aVar2.a.c(vg0VarE.h(), iC2);
                                        aVar2.b.c(vg0VarF.h(), iD2);
                                        aVar2.c.d(kmVarE.e);
                                        aVar2.d.d(kmVarE2.e);
                                        aVar2.e = 1.0f;
                                        this.k.p().a(this.J, aVar2);
                                        xv2.b bVar2 = this.J;
                                        if (bVar2.a != xv2.c.TOUCHING) {
                                        }
                                        l00Var2.l = fK;
                                        l00Var2.a |= 32;
                                    }
                                }
                            } else {
                                i = i2;
                            }
                            z = z5;
                            if (kmVarE2.p()) {
                            }
                            z3 = z2;
                            if (z) {
                            }
                        }
                    }
                    if (fK < f3) {
                        l00Var3 = l00Var2;
                        f3 = fK;
                    }
                }
                l00Var2 = l00Var2.c;
                i2 = i;
                z5 = z2;
            }
            int i3 = i2;
            boolean z7 = z5;
            if (l00Var3 == null || 0.9999988f < f3) {
                break;
            }
            vg0 vg0VarE2 = l00Var3.e();
            vg0 vg0VarF2 = l00Var3.f();
            km kmVarE3 = vg0VarE2.e();
            km kmVarE4 = vg0VarF2.e();
            this.M.d(kmVarE3.e);
            this.N.d(kmVarE4.e);
            kmVarE3.a(f3);
            kmVarE4.a(f3);
            l00Var3.o(this.d.e);
            l00Var3.a &= -33;
            l00Var3.k += 1.0f;
            if (l00Var3.j() && l00Var3.k()) {
                kmVarE3.t(true);
                kmVarE4.t(true);
                b01Var.d();
                b01Var.a(kmVarE3);
                b01Var.a(kmVarE4);
                b01Var.b(l00Var3);
                kmVarE3.b |= 1;
                kmVarE4.b |= 1;
                l00Var3.a |= 1;
                km[] kmVarArr = this.L;
                kmVarArr[z7 ? 1 : 0] = kmVarE3;
                kmVarArr[1] = kmVarE4;
                for (int i4 = z7 ? 1 : 0; i4 < 2; i4++) {
                    km kmVar2 = this.L[i4];
                    if (kmVar2.a == vm.c) {
                        for (m00 m00Var = kmVar2.p; m00Var != null && b01Var.g != b01Var.j && b01Var.i != b01Var.k; m00Var = m00Var.d) {
                            l00 l00Var4 = m00Var.b;
                            if ((l00Var4.a & 1) == 0) {
                                km kmVar3 = m00Var.a;
                                if (kmVar3.a != vm.c || kmVar2.q() || kmVar3.q()) {
                                    boolean z8 = l00Var4.f.j;
                                    boolean z9 = l00Var4.g.j;
                                    if (!z8 && !z9) {
                                        this.M.d(kmVar3.e);
                                        if ((kmVar3.b & 1) == 0) {
                                            kmVar3.a(f3);
                                        }
                                        l00Var4.o(this.d.e);
                                        if (!l00Var4.j()) {
                                            kmVar3.e.d(this.M);
                                            kmVar3.z();
                                        } else if (l00Var4.k()) {
                                            l00Var4.a |= 1;
                                            b01Var.b(l00Var4);
                                            int i5 = kmVar3.b;
                                            if ((i5 & 1) == 0) {
                                                kmVar3.b = i5 | 1;
                                                if (kmVar3.a != vm.a) {
                                                    kmVar3.t(true);
                                                }
                                                b01Var.a(kmVar3);
                                            }
                                        } else {
                                            kmVar3.e.d(this.M);
                                            kmVar3.z();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                aw2 aw2Var2 = this.K;
                float f4 = (1.0f - f3) * aw2Var.a;
                aw2Var2.a = f4;
                aw2Var2.b = 1.0f / f4;
                aw2Var2.c = 1.0f;
                aw2Var2.e = 20;
                aw2Var2.d = aw2Var.d;
                aw2Var2.f = z7;
                b01Var.h(aw2Var2, kmVarE3.c, kmVarE4.c);
                for (int i6 = 0; i6 < b01Var.g; i6++) {
                    km kmVar4 = b01Var.b[i6];
                    kmVar4.b &= -2;
                    if (kmVar4.a == vm.c) {
                        kmVar4.y();
                        for (m00 m00Var2 = kmVar4.p; m00Var2 != null; m00Var2 = m00Var2.d) {
                            m00Var2.b.a &= -34;
                        }
                    }
                }
                this.d.d();
                if (this.o) {
                    this.p = false;
                    return;
                } else {
                    i2 = i3;
                    z5 = false;
                }
            } else {
                z5 = z7 ? 1 : 0;
                l00Var3.n(z5);
                kmVarE3.e.d(this.M);
                kmVarE4.e.d(this.N);
                kmVarE3.z();
                kmVarE4.z();
                i2 = i3;
            }
        }
    }

    public void t(float f, int i, int i2) {
        this.t.b();
        if ((this.c & 1) == 1) {
            this.d.d();
            this.c &= -2;
        }
        this.c |= 2;
        aw2 aw2Var = this.s;
        aw2Var.a = f;
        aw2Var.d = i;
        aw2Var.e = i2;
        if (f > 0.0f) {
            aw2Var.b = 1.0f / f;
        } else {
            aw2Var.b = 0.0f;
        }
        aw2Var.c = this.l * f;
        aw2Var.f = this.m;
        this.u.b();
        this.d.b();
        this.q.b = this.u.a();
        if (this.p && this.s.a > 0.0f) {
            this.u.b();
            r(this.s);
            this.q.c = this.u.a();
        }
        if (this.n && this.s.a > 0.0f) {
            this.u.b();
            s(this.s);
            this.q.h = this.u.a();
        }
        aw2 aw2Var2 = this.s;
        if (aw2Var2.a > 0.0f) {
            this.l = aw2Var2.b;
        }
        if ((this.c & 4) == 4) {
            b();
        }
        this.c &= -3;
        this.q.a = this.t.a();
    }

    public ua3(q23 q23Var, vx0 vx0Var) {
        this(q23Var, vx0Var, new z80());
    }

    public ua3(q23 q23Var) {
        this(q23Var, new n50(100, 10));
    }
}
