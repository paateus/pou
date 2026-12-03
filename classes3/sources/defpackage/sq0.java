package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sq0 extends q71 {
    public y13 p;
    public a23 q;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements qq0 {
        public a() {
        }

        @Override // defpackage.qq0
        public void a(ArrayList arrayList, int i) {
            sq0.this.d.I(new rq0(sq0.this.b, sq0.this.c, sq0.this.d, sq0.this.a, sq0.this.p, arrayList, i, sq0.this.q));
        }
    }

    public sq0(fn1 fn1Var, y13 y13Var, a23 a23Var) {
        super(fn1Var, 440, 100, App.X1(xz1.s2), n23.t("icons/guestbook.png"), true);
        this.p = y13Var;
        this.q = a23Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        this.b.h.P(this.p, 0, new a());
    }
}
