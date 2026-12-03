package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class pq0 extends cv2 {
    public static boolean q;
    public int o;
    public y13 p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        @Override // defpackage.m32
        public void q0() {
            fn1 fn1Var = ((j60) pq0.this.a).f;
            if (fn1Var instanceof rq0) {
                fn1 fn1Var2 = fn1Var;
                nq0 nq0Var = new nq0(fn1Var2, new mq0(0, pq0.this.o, pq0.this.b.h.g, pq0.this.p), null);
                fn1Var2.M(nq0Var, 1);
                ((y13) pq0.this.b.h.g).j = ut1.n(pq0.this.b.j).toString();
                nq0Var.f();
                pq0.this.d.I(fn1Var);
            }
        }
    }

    public pq0(fn1 fn1Var, int i, y13 y13Var) {
        super(fn1Var, 440, 100, mq0.a(i, y13Var, ((j60) fn1Var).a), true);
        this.o = i;
        this.p = y13Var;
        q = false;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (q) {
            return;
        }
        q = true;
        this.b.m.d(ap2.B);
        this.b.h.k0(this.p, this.o, new a());
    }
}
