package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class bu extends ao0 {
    public cz2 b0;

    public bu(App app, zp2 zp2Var, g33 g33Var, do0 do0Var, go0 go0Var) {
        super(app, zp2Var, g33Var, do0Var, go0Var);
        this.b0 = new cz2(App.X1(xz1.P5), 27, mw.c(3), app.z, M());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(g33 g33Var) {
        g33Var.I(new ym2(this.a, this.b, g33Var, this.f));
    }

    @Override // defpackage.ao0
    public float M() {
        return (this.e.b - (this.d * 50.0f)) / 3.0f;
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        this.b0.b(canvas);
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public boolean q(float f, float f2) {
        if (super.q(f, f2) || !this.b0.k(f, f2)) {
            return false;
        }
        this.a.m.d(ap2.B);
        AppView.o(5, 4, this.b, new h33() { // from class: au
            @Override // defpackage.h33
            public final void a(g33 g33Var) {
                this.a.S(g33Var);
            }
        });
        return true;
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public void s() {
        super.s();
        this.b0.h(this.m, this.N.d() - (this.b0.m / 2.0f));
    }
}
