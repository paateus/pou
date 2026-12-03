package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ww2 extends q71 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements b23 {
        public a() {
        }

        @Override // defpackage.b23
        public void a(ArrayList arrayList, int i) {
            ww2.this.d.I(new xl0(ww2.this.b, ww2.this.c, ww2.this.d, ww2.this.a, 4, null, arrayList, i, null));
        }
    }

    public ww2(fn1 fn1Var) {
        super(fn1Var, 440, 100, ((j60) fn1Var).a.getString(xz1.i6), n23.t("icons/star.png"), true);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        this.b.h.L(new a());
    }
}
