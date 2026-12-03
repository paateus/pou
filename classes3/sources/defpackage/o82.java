package defpackage;

import defpackage.k70;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class o82 {
    public k70.b a;
    public k70.b b;
    public by2 c;
    public mt2 f;
    public mt2 g;
    public final q23 d = new q23();
    public final q23 e = new q23();
    public final q23 h = new q23();
    public final q23 i = new q23();
    public final q23 j = new q23();
    public final q23 k = new q23();
    public final q23 l = new q23();
    public final q23 m = new q23();
    public final q23 n = new q23();
    public final q23 o = new q23();
    public final q23 p = new q23();
    public final q23 q = new q23();
    public final dx2 r = new dx2();
    public final dx2 s = new dx2();
    public final q23 t = new q23();
    public final q23 u = new q23();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[by2.values().length];
            a = iArr;
            try {
                iArr[by2.POINTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[by2.FACE_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[by2.FACE_B.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public float a(int i, int i2, float f) {
        this.f.b(this.r, f);
        this.g.b(this.s, f);
        int i3 = a.a[this.c.ordinal()];
        if (i3 == 1) {
            p42.g(this.r.b, this.e, this.t);
            p42.g(this.s.b, this.e.k(), this.u);
            this.e.k();
            this.h.n(this.a.b(i));
            this.i.n(this.b.b(i2));
            dx2.b(this.r, this.h, this.j);
            dx2.b(this.s, this.i, this.k);
            return q23.g(this.k.p(this.j), this.e);
        }
        if (i3 == 2) {
            p42.d(this.r.b, this.e, this.n);
            dx2.b(this.r, this.d, this.j);
            p42.g(this.s.b, this.n.k(), this.u);
            this.n.k();
            this.i.n(this.b.b(i2));
            dx2.b(this.s, this.i, this.k);
            return q23.g(this.k.p(this.j), this.n);
        }
        if (i3 != 3) {
            return 0.0f;
        }
        p42.d(this.s.b, this.e, this.n);
        dx2.b(this.s, this.d, this.k);
        p42.g(this.r.b, this.n.k(), this.t);
        this.n.k();
        this.h.n(this.a.b(i));
        dx2.b(this.r, this.h, this.j);
        return q23.g(this.j.p(this.k), this.n);
    }

    public float b(int[] iArr, float f) {
        this.f.b(this.r, f);
        this.g.b(this.s, f);
        int i = a.a[this.c.ordinal()];
        if (i == 1) {
            p42.g(this.r.b, this.e, this.t);
            p42.g(this.s.b, this.e.k(), this.u);
            this.e.k();
            iArr[0] = this.a.a(this.t);
            iArr[1] = this.b.a(this.u);
            this.h.n(this.a.b(iArr[0]));
            this.i.n(this.b.b(iArr[1]));
            dx2.b(this.r, this.h, this.j);
            dx2.b(this.s, this.i, this.k);
            return q23.g(this.k.p(this.j), this.e);
        }
        if (i == 2) {
            p42.d(this.r.b, this.e, this.n);
            dx2.b(this.r, this.d, this.j);
            p42.g(this.s.b, this.n.k(), this.u);
            this.n.k();
            iArr[0] = -1;
            int iA = this.b.a(this.u);
            iArr[1] = iA;
            this.i.n(this.b.b(iA));
            dx2.b(this.s, this.i, this.k);
            return q23.g(this.k.p(this.j), this.n);
        }
        if (i != 3) {
            iArr[0] = -1;
            iArr[1] = -1;
            return 0.0f;
        }
        p42.d(this.s.b, this.e, this.n);
        dx2.b(this.s, this.d, this.k);
        p42.g(this.r.b, this.n.k(), this.t);
        this.n.k();
        iArr[1] = -1;
        int iA2 = this.a.a(this.t);
        iArr[0] = iA2;
        this.h.n(this.a.b(iA2));
        dx2.b(this.r, this.h, this.j);
        return q23.g(this.j.p(this.k), this.n);
    }

    public float c(k70.d dVar, k70.b bVar, mt2 mt2Var, k70.b bVar2, mt2 mt2Var2, float f) {
        this.a = bVar;
        this.b = bVar2;
        int i = dVar.b;
        this.f = mt2Var;
        this.g = mt2Var2;
        mt2Var.b(this.r, f);
        this.g.b(this.s, f);
        if (i == 1) {
            this.c = by2.POINTS;
            this.h.n(this.a.b(dVar.c[0]));
            this.i.n(this.b.b(dVar.d[0]));
            dx2.b(this.r, this.h, this.j);
            dx2.b(this.s, this.i, this.k);
            this.e.n(this.k).p(this.j);
            return this.e.l();
        }
        int[] iArr = dVar.c;
        int i2 = iArr[0];
        if (i2 == iArr[1]) {
            this.c = by2.FACE_B;
            this.o.n(this.b.b(dVar.d[0]));
            this.p.n(this.b.b(dVar.d[1]));
            this.q.n(this.p).p(this.o);
            q23.f(this.q, 1.0f, this.e);
            this.e.l();
            p42.d(this.s.b, this.e, this.n);
            this.d.n(this.o).b(this.p).j(0.5f);
            dx2.b(this.s, this.d, this.k);
            this.h.n(bVar.b(dVar.c[0]));
            dx2.b(this.r, this.h, this.j);
            this.q.n(this.j).p(this.k);
            float fG = q23.g(this.q, this.n);
            if (fG >= 0.0f) {
                return fG;
            }
            this.e.k();
            return -fG;
        }
        this.c = by2.FACE_A;
        this.l.n(this.a.b(i2));
        this.m.n(this.a.b(dVar.c[1]));
        this.q.n(this.m).p(this.l);
        q23.f(this.q, 1.0f, this.e);
        this.e.l();
        p42.d(this.r.b, this.e, this.n);
        this.d.n(this.l).b(this.m).j(0.5f);
        dx2.b(this.r, this.d, this.j);
        this.i.n(this.b.b(dVar.d[0]));
        dx2.b(this.s, this.i, this.k);
        this.q.n(this.k).p(this.j);
        float fG2 = q23.g(this.q, this.n);
        if (fG2 >= 0.0f) {
            return fG2;
        }
        this.e.k();
        return -fG2;
    }
}
