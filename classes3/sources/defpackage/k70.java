package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class k70 {
    public static int h = 0;
    public static int i = 0;
    public static int j = 20;
    public c a = new c(this, null);
    public int[] b = new int[3];
    public int[] c = new int[3];
    public q23 d = new q23();
    public q23 e = new q23();
    public q23 f = new q23();
    public q23 g = new q23();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dk2.values().length];
            a = iArr;
            try {
                iArr[dk2.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[dk2.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[dk2.CHAIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[dk2.EDGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public final q23[] a = new q23[8];
        public int b;
        public float c;
        public final q23[] d;

        public b() {
            int i = 0;
            while (true) {
                q23[] q23VarArr = this.a;
                if (i >= q23VarArr.length) {
                    this.d = new q23[2];
                    this.b = 0;
                    this.c = 0.0f;
                    return;
                }
                q23VarArr[i] = new q23();
                i++;
            }
        }

        public final int a(q23 q23Var) {
            int i = 0;
            float fG = q23.g(this.a[0], q23Var);
            for (int i2 = 1; i2 < this.b; i2++) {
                float fG2 = q23.g(this.a[i2], q23Var);
                if (fG2 > fG) {
                    i = i2;
                    fG = fG2;
                }
            }
            return i;
        }

        public final q23 b(int i) {
            return this.a[i];
        }

        public final void c(ck2 ck2Var, int i) {
            int i2 = a.a[ck2Var.f().ordinal()];
            if (i2 == 1) {
                lt ltVar = (lt) ck2Var;
                this.a[0].n(ltVar.c);
                this.b = 1;
                this.c = ltVar.b;
                return;
            }
            if (i2 == 2) {
                us1 us1Var = (us1) ck2Var;
                this.b = us1Var.f;
                this.c = us1Var.b;
                for (int i3 = 0; i3 < this.b; i3++) {
                    this.a[i3].n(us1Var.d[i3]);
                }
                return;
            }
            if (i2 == 3) {
                ae3.a(ck2Var);
                throw null;
            }
            if (i2 != 4) {
                return;
            }
            wa0 wa0Var = (wa0) ck2Var;
            this.a[0].n(wa0Var.c);
            this.a[1].n(wa0Var.d);
            this.b = 2;
            this.c = wa0Var.b;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public final int[] c = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};
        public final int[] d = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};
        public float a = 0.0f;
        public int b = 0;
    }

    public final void a(o70 o70Var, d dVar, l70 l70Var) {
        h++;
        b bVar = l70Var.a;
        b bVar2 = l70Var.b;
        dx2 dx2Var = l70Var.c;
        dx2 dx2Var2 = l70Var.d;
        this.a.e(dVar, bVar, dx2Var, bVar2, dx2Var2);
        c cVar = this.a;
        e[] eVarArr = cVar.d;
        cVar.a(this.d);
        this.d.i();
        int i2 = 0;
        loop0: while (i2 < j) {
            int i3 = this.a.e;
            for (int i4 = 0; i4 < i3; i4++) {
                int[] iArr = this.b;
                e eVar = eVarArr[i4];
                iArr[i4] = eVar.e;
                this.c[i4] = eVar.f;
            }
            c cVar2 = this.a;
            int i5 = cVar2.e;
            if (i5 != 1) {
                if (i5 == 2) {
                    cVar2.f();
                } else if (i5 == 3) {
                    cVar2.g();
                }
            }
            c cVar3 = this.a;
            if (cVar3.e == 3) {
                break;
            }
            cVar3.a(this.d);
            this.d.i();
            this.a.c(this.e);
            if (this.e.i() < 1.4210855E-14f) {
                break;
            }
            e eVar2 = eVarArr[this.a.e];
            p42.g(dx2Var.b, this.e.k(), this.f);
            int iA = bVar.a(this.f);
            eVar2.e = iA;
            dx2.b(dx2Var, bVar.b(iA), eVar2.a);
            p42.g(dx2Var2.b, this.e.k(), this.f);
            int iA2 = bVar2.a(this.f);
            eVar2.f = iA2;
            dx2.b(dx2Var2, bVar2.b(iA2), eVar2.b);
            eVar2.c.n(eVar2.b).p(eVar2.a);
            i2++;
            i++;
            for (int i6 = 0; i6 < i3; i6++) {
                if (eVar2.e == this.b[i6] && eVar2.f == this.c[i6]) {
                    break loop0;
                }
            }
            this.a.e++;
        }
        j = fd1.j(j, i2);
        this.a.d(o70Var.a, o70Var.b);
        o70Var.c = fd1.e(o70Var.a, o70Var.b);
        o70Var.d = i2;
        this.a.h(dVar);
        if (l70Var.e) {
            float f = bVar.c;
            float f2 = bVar2.c;
            float f3 = o70Var.c;
            float f4 = f + f2;
            if (f3 <= f4 || f3 <= 1.1920929E-7f) {
                o70Var.a.b(o70Var.b).j(0.5f);
                o70Var.b.n(o70Var.a);
                o70Var.c = 0.0f;
                return;
            }
            o70Var.c = f3 - f4;
            this.g.n(o70Var.b).p(o70Var.a);
            this.g.l();
            this.f.n(this.g).j(f);
            o70Var.a.b(this.f);
            this.f.n(this.g).j(f2);
            o70Var.b.p(this.f);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e {
        public final q23 a;
        public final q23 b;
        public final q23 c;
        public float d;
        public int e;
        public int f;

        public e() {
            this.a = new q23();
            this.b = new q23();
            this.c = new q23();
        }

        public void a(e eVar) {
            this.a.n(eVar.a);
            this.b.n(eVar.b);
            this.c.n(eVar.c);
            this.d = eVar.d;
            this.e = eVar.e;
            this.f = eVar.f;
        }

        public /* synthetic */ e(k70 k70Var, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c {
        public final e a;
        public final e b;
        public final e c;
        public final e[] d;
        public int e;
        public final q23 f;
        public final q23 g;
        public final q23 h;
        public final q23 i;
        public final q23 j;
        public final q23 k;
        public final q23 l;
        public final q23 m;
        public final q23 n;
        public final q23 o;

        public c() {
            a aVar = null;
            e eVar = new e(k70.this, aVar);
            this.a = eVar;
            e eVar2 = new e(k70.this, aVar);
            this.b = eVar2;
            e eVar3 = new e(k70.this, aVar);
            this.c = eVar3;
            this.d = new e[]{eVar, eVar2, eVar3};
            this.f = new q23();
            this.g = new q23();
            this.h = new q23();
            this.i = new q23();
            this.j = new q23();
            this.k = new q23();
            this.l = new q23();
            this.m = new q23();
            this.n = new q23();
            this.o = new q23();
        }

        public void a(q23 q23Var) {
            int i = this.e;
            if (i == 0) {
                q23Var.o();
                return;
            }
            if (i == 1) {
                q23Var.n(this.a.c);
                return;
            }
            if (i == 2) {
                this.h.n(this.b.c).j(this.b.d);
                this.g.n(this.a.c).j(this.a.d).b(this.h);
                q23Var.n(this.g);
            } else if (i != 3) {
                q23Var.o();
            } else {
                q23Var.o();
            }
        }

        public float b() {
            int i = this.e;
            if (i == 0 || i == 1) {
                return 0.0f;
            }
            if (i == 2) {
                return fd1.e(this.a.c, this.b.c);
            }
            if (i != 3) {
                return 0.0f;
            }
            this.i.n(this.b.c).p(this.a.c);
            this.j.n(this.c.c).p(this.a.c);
            return q23.d(this.i, this.j);
        }

        public final void c(q23 q23Var) {
            int i = this.e;
            if (i == 1) {
                q23Var.n(this.a.c).k();
                return;
            }
            if (i != 2) {
                q23Var.o();
                return;
            }
            this.f.n(this.b.c).p(this.a.c);
            q23Var.n(this.a.c).k();
            float fD = q23.d(this.f, q23Var);
            q23 q23Var2 = this.f;
            if (fD > 0.0f) {
                q23.e(1.0f, q23Var2, q23Var);
            } else {
                q23.f(q23Var2, 1.0f, q23Var);
            }
        }

        public void d(q23 q23Var, q23 q23Var2) {
            int i = this.e;
            if (i != 0) {
                if (i == 1) {
                    q23Var.n(this.a.a);
                    q23Var2.n(this.a.b);
                    return;
                }
                if (i == 2) {
                    this.g.n(this.a.a).j(this.a.d);
                    q23Var.n(this.b.a).j(this.b.d).b(this.g);
                    this.g.n(this.a.b).j(this.a.d);
                    q23Var2.n(this.b.b).j(this.b.d).b(this.g);
                    return;
                }
                if (i != 3) {
                    return;
                }
                q23Var.n(this.a.a).j(this.a.d);
                this.i.n(this.b.a).j(this.b.d);
                this.j.n(this.c.a).j(this.c.d);
                q23Var.b(this.i).b(this.j);
                q23Var2.n(q23Var);
            }
        }

        public void e(d dVar, b bVar, dx2 dx2Var, b bVar2, dx2 dx2Var2) {
            int i;
            this.e = dVar.b;
            int i2 = 0;
            while (true) {
                i = this.e;
                if (i2 >= i) {
                    break;
                }
                e eVar = this.d[i2];
                int i3 = dVar.c[i2];
                eVar.e = i3;
                eVar.f = dVar.d[i2];
                q23 q23VarB = bVar.b(i3);
                q23 q23VarB2 = bVar2.b(eVar.f);
                dx2.b(dx2Var, q23VarB, eVar.a);
                dx2.b(dx2Var2, q23VarB2, eVar.b);
                eVar.c.n(eVar.b).p(eVar.a);
                eVar.d = 0.0f;
                i2++;
            }
            if (i > 1) {
                float f = dVar.a;
                float fB = b();
                if (fB < 0.5f * f || f * 2.0f < fB || fB < 1.1920929E-7f) {
                    this.e = 0;
                }
            }
            if (this.e == 0) {
                e eVar2 = this.d[0];
                eVar2.e = 0;
                eVar2.f = 0;
                q23 q23VarB3 = bVar.b(0);
                q23 q23VarB4 = bVar2.b(0);
                dx2.b(dx2Var, q23VarB3, eVar2.a);
                dx2.b(dx2Var2, q23VarB4, eVar2.b);
                eVar2.c.n(eVar2.b).p(eVar2.a);
                this.e = 1;
            }
        }

        public void f() {
            q23 q23Var = this.a.c;
            q23 q23Var2 = this.b.c;
            this.f.n(q23Var2).p(q23Var);
            float f = -q23.g(q23Var, this.f);
            if (f <= 0.0f) {
                this.a.d = 1.0f;
                this.e = 1;
                return;
            }
            float fG = q23.g(q23Var2, this.f);
            if (fG <= 0.0f) {
                e eVar = this.b;
                eVar.d = 1.0f;
                this.e = 1;
                this.a.a(eVar);
                return;
            }
            float f2 = 1.0f / (fG + f);
            this.a.d = fG * f2;
            this.b.d = f * f2;
            this.e = 2;
        }

        public void g() {
            this.m.n(this.a.c);
            this.n.n(this.b.c);
            this.o.n(this.c.c);
            this.f.n(this.n).p(this.m);
            float fG = q23.g(this.m, this.f);
            float fG2 = q23.g(this.n, this.f);
            float f = -fG;
            this.k.n(this.o).p(this.m);
            float fG3 = q23.g(this.m, this.k);
            float fG4 = q23.g(this.o, this.k);
            float f2 = -fG3;
            this.l.n(this.o).p(this.n);
            float fG5 = q23.g(this.n, this.l);
            float fG6 = q23.g(this.o, this.l);
            float f3 = -fG5;
            float fD = q23.d(this.f, this.k);
            float fD2 = q23.d(this.n, this.o) * fD;
            float fD3 = q23.d(this.o, this.m) * fD;
            float fD4 = fD * q23.d(this.m, this.n);
            if (f <= 0.0f && f2 <= 0.0f) {
                this.a.d = 1.0f;
                this.e = 1;
                return;
            }
            if (fG2 > 0.0f && f > 0.0f && fD4 <= 0.0f) {
                float f4 = 1.0f / (fG2 + f);
                this.a.d = fG2 * f4;
                this.b.d = f * f4;
                this.e = 2;
                return;
            }
            if (fG4 > 0.0f && f2 > 0.0f && fD3 <= 0.0f) {
                float f5 = 1.0f / (fG4 + f2);
                this.a.d = fG4 * f5;
                e eVar = this.c;
                eVar.d = f2 * f5;
                this.e = 2;
                this.b.a(eVar);
                return;
            }
            if (fG2 <= 0.0f && f3 <= 0.0f) {
                e eVar2 = this.b;
                eVar2.d = 1.0f;
                this.e = 1;
                this.a.a(eVar2);
                return;
            }
            if (fG4 <= 0.0f && fG6 <= 0.0f) {
                e eVar3 = this.c;
                eVar3.d = 1.0f;
                this.e = 1;
                this.a.a(eVar3);
                return;
            }
            if (fG6 > 0.0f && f3 > 0.0f && fD2 <= 0.0f) {
                float f6 = 1.0f / (fG6 + f3);
                this.b.d = fG6 * f6;
                e eVar4 = this.c;
                eVar4.d = f3 * f6;
                this.e = 2;
                this.a.a(eVar4);
                return;
            }
            float f7 = 1.0f / ((fD2 + fD3) + fD4);
            this.a.d = fD2 * f7;
            this.b.d = fD3 * f7;
            this.c.d = fD4 * f7;
            this.e = 3;
        }

        public void h(d dVar) {
            dVar.a = b();
            dVar.b = this.e;
            for (int i = 0; i < this.e; i++) {
                int[] iArr = dVar.c;
                e eVar = this.d[i];
                iArr[i] = eVar.e;
                dVar.d[i] = eVar.f;
            }
        }

        public /* synthetic */ c(k70 k70Var, a aVar) {
            this();
        }
    }
}
