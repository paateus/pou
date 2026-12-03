package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class cl extends ao0 {
    public dl b0;
    public cz2 c0;
    public dz2 d0;
    public int e0;
    public int f0;

    public cl(App app, zp2 zp2Var, g33 g33Var, do0 do0Var, go0 go0Var) {
        super(app, zp2Var, g33Var, do0Var, go0Var);
        dl dlVar = (dl) do0Var;
        this.b0 = dlVar;
        this.e0 = dlVar.p.d();
        this.c0 = new cz2(this.b0.A(), 27, -11602433, app.z, M());
        float f = this.d * 230.0f;
        if (this.H) {
            this.f0 = this.e0;
            dz2 dz2Var = new dz2(go0Var.c + " - " + ((gl) go0Var.e).a, 45.0f, -1, 6.0f, -16777216, app.z, f);
            this.d0 = dz2Var;
            dz2Var.h(Paint.Align.CENTER);
        }
    }

    @Override // defpackage.ao0
    public float M() {
        return this.d * 210.0f;
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        this.c0.b(canvas);
        if (this.H && this.e0 == this.f0) {
            this.d0.c(canvas);
        }
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public boolean q(float f, float f2) {
        if (super.q(f, f2) || !this.c0.k(f, f2)) {
            return false;
        }
        this.a.m.d(ap2.B);
        this.e0 = this.b0.x();
        this.c0.i(this.b0.A());
        return false;
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public void s() {
        super.s();
        float f = this.q - this.o;
        boolean zS1 = this.a.s1();
        if (this.H) {
            this.d0.l(this.r, this.o + ((zS1 ? 0.46f : 0.49f) * f));
        }
        if (this.J > 0) {
            P(this.o + ((zS1 ? 0.54f : 0.59f) * f));
        }
        this.c0.h(this.m, this.N.d() - (this.c0.m / 2.0f));
    }
}
