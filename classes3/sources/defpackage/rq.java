package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rq extends l60 {
    public h2 j;
    public fq k;
    public fq l;
    public dz2 m;

    public rq(fn1 fn1Var, h2 h2Var, fq fqVar) {
        super(fn1Var, 440.0f, 130.0f);
        this.j = h2Var;
        this.k = fqVar;
        dz2 dz2Var = new dz2(((pq) h2Var.a).B(), 30.0f, -1, 5.0f, -16777216, this.b.z);
        this.m = dz2Var;
        float f = this.e;
        dz2Var.l(f * 10.0f, (this.i / 2.0f) - (f * 10.0f));
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        fq fqVar = this.l;
        if (fqVar != null) {
            fqVar.a(canvas);
        }
        this.m.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        if (!this.j.m()) {
            g33 g33Var = this.d;
            g33Var.I(new jq(this.b, this.c, g33Var, this.a, this.j, this.k, true));
            return;
        }
        fq fqVar = this.k;
        if (fqVar != null) {
            fqVar.h(this.j);
            zn1 zn1Var = this.d;
            if (zn1Var instanceof zn1) {
                zn1Var.K0();
            }
        }
        zp2 zp2Var = this.c;
        zp2Var.l0.d = this.j;
        g33 g33Var2 = this.d;
        g33Var2.I(new vq(this.b, zp2Var, g33Var2, null, this.k));
    }

    public void f() {
        fq fqVar = new fq(this.b, this.c);
        fqVar.h(this.j);
        if (!this.j.m()) {
            h2 h2Var = this.j;
            pq pqVar = (pq) h2Var.a;
            fqVar.g(h2Var.w().i(pqVar.s()));
            fqVar.j(this.j.x().i(cr.n(pqVar.u(), pqVar.t())));
        }
        fqVar.i = this.i / fqVar.b();
        fqVar.i(this.h / 2.0f, this.i);
        this.l = fqVar;
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
