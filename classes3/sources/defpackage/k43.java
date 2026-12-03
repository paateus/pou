package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class k43 extends q71 {
    public y13 p;
    public a23 q;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements b23 {
        public a() {
        }

        @Override // defpackage.b23
        public void a(ArrayList arrayList, int i) {
            k43.this.d.I(new xl0(k43.this.b, k43.this.c, k43.this.d, k43.this.a, 2, k43.this.p, arrayList, i, k43.this.q));
        }
    }

    public k43(fn1 fn1Var, y13 y13Var, a23 a23Var) {
        super(fn1Var, 440, 100, ((j60) fn1Var).a.getString(xz1.s6), n23.t("icons/home.png"), true);
        this.p = y13Var;
        this.q = a23Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        this.b.h.Q(this.p, 0, new a());
    }
}
