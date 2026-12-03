package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class nv extends q71 {
    public dz2 p;

    public nv(fn1 fn1Var) {
        super(fn1Var, 440, 110, App.X1(xz1.y6), n23.t("icons/video.png"), true);
        this.j.c = this.i / 2.0f;
        dz2 dz2Var = new dz2(App.X1(xz1.b).replace("#", hv.D() + ""), 20.0f, -16777216, 4.0f, -1, this.b.z, this.j.e());
        this.p = dz2Var;
        dz2 dz2Var2 = this.j;
        dz2Var.l(dz2Var2.b, dz2Var2.c + (this.e * 30.0f));
    }

    @Override // defpackage.q71, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.p.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        boolean zT1 = this.b.t1();
        App app = this.b;
        if (zT1) {
            app.Y3(hv.D());
        } else {
            app.P3((String) null, App.X1(xz1.A3));
        }
    }
}
