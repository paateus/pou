package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class kl1 extends q71 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {
        public a() {
        }

        @Override // defpackage.ym
        public void a(boolean z) {
            if (z) {
                kl1.this.b.s = false;
                kl1.this.j();
            }
        }
    }

    public kl1(fn1 fn1Var) {
        super(fn1Var, 440, 100, App.X1(xz1.S3), null, true);
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        StringBuilder sb = new StringBuilder("icons/dialog/o");
        sb.append(this.b.s ? "ff" : "n");
        sb.append(".png");
        f(n23.t(sb.toString()));
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        App app = this.b;
        if (app.s) {
            app.w1(new a());
        } else {
            app.s = true;
            j();
        }
    }
}
