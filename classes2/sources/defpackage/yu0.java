package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class yu0 extends ao0 {
    public cz2 b0;
    public cz2 c0;

    public yu0(App app, zp2 zp2Var, g33 g33Var, do0 do0Var, go0 go0Var) {
        super(app, zp2Var, g33Var, do0Var, go0Var);
        this.b0 = new cz2(App.X1(xz1.N), 27, mw.c(3), app.z, M());
        this.c0 = new cz2(App.X1(xz1.Z5), 27, mw.c(5), app.z, M());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(g33 g33Var) {
        g33Var.I(new vq(this.a, this.b, g33Var, this.f, ((zn1) g33Var).f0()));
    }

    @Override // defpackage.ao0
    public float M() {
        return (this.e.b - (this.d * 50.0f)) / 3.0f;
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        this.b0.b(canvas);
        this.c0.b(canvas);
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return false;
        }
        if (this.b0.k(f, f2)) {
            this.a.m.d(ap2.B);
            AppView.o(5, 3, this.b, new h33() { // from class: xu0
                @Override // defpackage.h33
                public final void a(g33 g33Var) {
                    this.a.S(g33Var);
                }
            });
            return true;
        }
        if (!this.c0.k(f, f2)) {
            return false;
        }
        this.a.m.d(ap2.B);
        g33 g33Var = this.e;
        g33Var.I(new ro0(this.a, this.b, g33Var, this, this.E));
        return true;
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public void s() {
        super.s();
        this.b0.h(this.m, this.N.d() - (this.b0.m / 2.0f));
        cz2 cz2Var = this.c0;
        cz2Var.h((this.p - this.m) - cz2Var.l, this.N.d() - (this.c0.m / 2.0f));
    }
}
