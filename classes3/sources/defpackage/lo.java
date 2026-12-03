package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lo extends q71 {
    public a23 p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements App.y {
        public a() {
        }

        public void a(String str) {
            a23 a23Var = lo.this.p;
            lo loVar = lo.this;
            if (a23Var != null) {
                loVar.b.h.G(str, lo.this.p);
            } else {
                loVar.b.h.o0(str);
            }
        }
    }

    public lo(fn1 fn1Var, a23 a23Var) {
        super(fn1Var, 440, 100, ((j60) fn1Var).a.getString(xz1.I), n23.t("dialog/search.png"), true);
        this.p = a23Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        this.b.b4(new a());
    }

    @Override // defpackage.q71, defpackage.l60
    public void e(double d) {
    }
}
