package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class fq {
    public h2 b;
    public pq c;
    public ez2 d;
    public ez2 e;
    public ez2 f;
    public float g;
    public float h;
    public float a = 2.25f;
    public float i = 1.0f;

    public fq(App app, zp2 zp2Var) {
        ez2 ez2Var = new ez2((Bitmap) null);
        this.d = ez2Var;
        ez2Var.o();
        ez2 ez2Var2 = new ez2((Bitmap) null);
        this.e = ez2Var2;
        ez2Var2.o();
        ez2 ez2Var3 = new ez2((Bitmap) null);
        this.f = ez2Var3;
        ez2Var3.o();
    }

    public void a(Canvas canvas) {
        canvas.save();
        canvas.translate(this.g, this.h);
        float f = this.i;
        if (f != 1.0f) {
            canvas.scale(f, f);
        }
        this.e.f(canvas);
        this.f.f(canvas);
        this.d.f(canvas);
        canvas.restore();
    }

    public float b() {
        return -this.d.l;
    }

    public float c() {
        pq pqVar = this.c;
        if (pqVar != null) {
            return this.g + (pqVar.C() * this.a);
        }
        return 0.0f;
    }

    public float d() {
        pq pqVar = this.c;
        if (pqVar != null) {
            return this.h + (pqVar.D() * this.a);
        }
        return 0.0f;
    }

    public float e() {
        pq pqVar = this.c;
        if (pqVar != null) {
            return this.g + (pqVar.E() * this.a);
        }
        return 0.0f;
    }

    public float f() {
        pq pqVar = this.c;
        if (pqVar != null) {
            return this.h + (pqVar.F() * this.a);
        }
        return 0.0f;
    }

    public void g(j2 j2Var) {
        pq pqVar;
        if (j2Var == null || (pqVar = this.c) == null) {
            return;
        }
        this.d.q(pqVar.p(((gq) j2Var.a).o()));
        ez2 ez2Var = this.d;
        ez2Var.x(-ez2Var.g, ((-this.c.r()) * this.a) - this.d.f);
    }

    public void h(h2 h2Var) {
        this.b = h2Var;
        this.c = h2Var.v();
        g(h2Var.w().d);
        j(h2Var.x().d);
    }

    public void i(float f, float f2) {
        this.g = f;
        this.h = f2;
    }

    public void j(j2 j2Var) {
        if (j2Var == null || this.c == null) {
            return;
        }
        Bitmap bitmapO = ((cr) j2Var.a).o();
        if (bitmapO != null) {
            this.e.q(bitmapO);
            this.f.q(bitmapO);
        }
        float fN = this.c.n() * 2.0f * this.a;
        ez2 ez2Var = this.e;
        float f = fN / ez2Var.e;
        ez2Var.z(f, f);
        float fW = this.c.w() * 2.0f * this.a;
        ez2 ez2Var2 = this.f;
        float f2 = fW / ez2Var2.e;
        ez2Var2.z(f2, f2);
        ez2 ez2Var3 = this.e;
        float fO = this.c.o() * this.a;
        ez2 ez2Var4 = this.e;
        float f3 = fO - ez2Var4.g;
        float f4 = ez2Var4.f;
        ez2Var3.x(f3, (-f4) + ((f4 * (1.0f - ez2Var4.t)) / 2.0f));
        ez2 ez2Var5 = this.f;
        float fX = this.c.x() * this.a;
        ez2 ez2Var6 = this.f;
        float f5 = fX - ez2Var6.g;
        float f6 = ez2Var6.f;
        ez2Var5.x(f5, (-f6) + ((f6 * (1.0f - ez2Var6.t)) / 2.0f));
    }
}
