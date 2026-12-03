package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jv extends l60 {
    public iv j;
    public kv k;
    public ez2 l;
    public ez2 m;
    public cz2 n;
    public dz2 o;
    public dz2 p;
    public dz2 q;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements hl2 {
        public a() {
        }

        @Override // defpackage.hl2
        public void a() {
            kv kvVar = jv.this.k;
            jv jvVar = jv.this;
            if (kvVar != null) {
                jvVar.k.a(jv.this.j.q.d());
            } else {
                jvVar.d.j();
            }
        }
    }

    public jv(fn1 fn1Var, iv ivVar, kv kvVar) {
        String strReplace;
        super(fn1Var, 440.0f, 110.0f);
        this.j = ivVar;
        this.k = kvVar;
        float f = this.e * 15.0f;
        ez2 ez2Var = new ez2(ivVar.k());
        this.l = ez2Var;
        ez2Var.s((this.e * 50.0f) + f, this.i / 2.0f);
        dz2 dz2Var = new dz2(ivVar.b(), 28.0f, -256, 6.0f, -16777216, ((j60) fn1Var).a.z, this.e * 195.0f);
        this.o = dz2Var;
        dz2Var.l(this.e * 120.0f, this.i / 2.0f);
        if (ivVar.p > 0) {
            strReplace = App.X1(xz1.c4).replace("#", ivVar.p + "");
        } else {
            strReplace = this.b.J ? "" : "No Ads!";
        }
        dz2 dz2Var2 = new dz2(strReplace, 20.0f, -16777216, 4.0f, -1, ((j60) fn1Var).a.z);
        this.q = dz2Var2;
        dz2 dz2Var3 = this.o;
        dz2Var2.l(dz2Var3.b, dz2Var3.c + (this.e * 30.0f));
        cz2 cz2Var = new cz2(App.X1(xz1.H), 24, -16711936, ((j60) fn1Var).a.z, this.e * 105.0f);
        this.n = cz2Var;
        cz2Var.h((this.h - f) - cz2Var.l, (this.i - (this.e * 15.0f)) - cz2Var.m);
        this.n.p = 5;
        dz2 dz2Var4 = new dz2(ivVar.m, 20.0f, -16777216, 4.0f, -1, ((j60) fn1Var).a.z, this.e * 80.0f);
        this.p = dz2Var4;
        dz2Var4.h(Paint.Align.RIGHT);
        dz2 dz2Var5 = this.p;
        float f2 = this.h;
        float f3 = this.e;
        dz2Var5.l(f2 - (f3 * 20.0f), f3 * 35.0f);
        ez2 ez2Var2 = new ez2(dl2.c());
        this.m = ez2Var2;
        dz2 dz2Var6 = this.p;
        float fG = dz2Var6.b - dz2Var6.g();
        float f4 = this.e;
        ez2Var2.x((fG - (5.0f * f4)) - this.m.e, this.p.c - (f4 * 20.0f));
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.l.f(canvas);
        this.o.c(canvas);
        this.q.c(canvas);
        this.n.b(canvas);
        this.m.f(canvas);
        this.p.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (this.n.k(f, f2)) {
            this.b.m.d(ap2.B);
            this.n.n = 0;
            this.j.a(this.b, this.c, this.d, this.a, new a());
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
        this.n.l();
    }
}
