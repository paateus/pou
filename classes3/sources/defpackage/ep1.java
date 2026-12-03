package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ep1 {
    public float A;
    public boolean B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float k;
    public float n;
    public float o;
    public eq1 p;
    public ez2 q;
    public ez2 r;
    public ez2 s;
    public ez2 t;
    public float u;
    public np1 v;
    public float w;
    public float x;
    public float y;
    public float z;
    public float a = 2.25f;
    public Matrix b = new Matrix();
    public int j = 5;
    public float m = 1.0f;
    public float l = 1.0f;

    public ep1() {
        ez2 ez2Var = new ez2((Bitmap) null);
        this.q = ez2Var;
        ez2Var.o();
        ez2 ez2Var2 = new ez2((Bitmap) null);
        this.r = ez2Var2;
        ez2Var2.o();
        ez2 ez2Var3 = new ez2((Bitmap) null);
        this.s = ez2Var3;
        ez2Var3.o();
        ez2 ez2Var4 = new ez2((Bitmap) null);
        this.t = ez2Var4;
        ez2Var4.o();
        this.v = new np1();
        this.A = c() * 0.5f * this.a;
        this.C = 10.0f;
        this.D = 0.5f;
        this.G = 3.0f;
        this.d = 0.0f;
    }

    public static final int c() {
        return 12;
    }

    public static final JSONObject d(fq1 fq1Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("knd", fq1Var.e());
            jSONObject.put("bCo", fq1Var.w().d.e());
            jSONObject.put("hCo", fq1Var.D().d.e());
            jSONObject.put("nCo", fq1Var.F().d.e());
            jSONObject.put("fCo", fq1Var.C().d.e());
            jSONObject.put("eCo", fq1Var.x().d.e());
            oe0 oe0Var = fq1Var.z().d;
            if (oe0Var != null) {
                jSONObject.put("ela", oe0Var.e());
            }
            af0 af0Var = fq1Var.A().d;
            if (af0Var != null) {
                jSONObject.put("eli", af0Var.e());
            }
            mf0 mf0Var = fq1Var.B().d;
            if (mf0Var != null) {
                jSONObject.put("esh", mf0Var.e());
            }
            zd0 zd0Var = fq1Var.y().d;
            if (zd0Var != null) {
                jSONObject.put("egl", zd0Var.e());
            }
            ic1 ic1Var = fq1Var.E().d;
            if (ic1Var != null) {
                jSONObject.put("msk", ic1Var.e());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void a(float f, float f2) {
        this.g = f;
        this.e = f;
        float f3 = f2 + (this.o / 2.0f);
        this.h = f3;
        this.f = f3;
        g();
    }

    public void b(Canvas canvas) {
        canvas.save();
        canvas.concat(this.b);
        if (this.B) {
            canvas.rotate(this.E);
        }
        this.q.f(canvas);
        this.t.f(canvas);
        canvas.translate(this.w * 0.4f, this.x * 0.4f);
        this.r.f(canvas);
        canvas.translate(this.w * 0.6f, this.x * 0.6f);
        this.v.c(canvas);
        this.s.f(canvas);
        np1 np1Var = this.v;
        if (((jf0) np1Var).v) {
            np1Var.e(canvas);
        }
        np1 np1Var2 = this.v;
        if (((jf0) np1Var2).s) {
            np1Var2.d(canvas);
        }
        canvas.restore();
    }

    public void e(float f, float f2) {
        float f3 = f == 0.0f ? 0.0f : f - this.e;
        float f4 = f2 != 0.0f ? this.u + (f2 - this.f) : 0.0f;
        this.v.h(f3, f4);
        this.y = (float) Math.max(-r9, Math.min(f3 * 0.1d, this.A));
        this.z = (float) Math.max(-r8, Math.min(f4 * 0.1d, this.A));
    }

    public void f() {
        this.w = this.y;
        this.x = this.z;
        this.v.j();
    }

    public final void g() {
        Matrix matrix = this.b;
        float f = this.l;
        matrix.setScale(f, f, 0.0f, this.c);
        float f2 = this.k;
        if (f2 != 0.0f) {
            this.b.postRotate(f2, 0.0f, this.c);
        }
        this.b.postTranslate(this.e, this.f);
    }

    public void h(gp1 gp1Var) {
        eq1 eq1Var;
        if (gp1Var == null || (eq1Var = this.p) == null) {
            return;
        }
        this.q.q(eq1Var.n("body", gp1Var.v().o()));
        ez2 ez2Var = this.q;
        ez2Var.x(-ez2Var.g, ((-this.p.o()) * this.a) - this.q.f);
    }

    public void i(pp1 pp1Var) {
        eq1 eq1Var;
        if (pp1Var == null || (eq1Var = this.p) == null) {
            return;
        }
        this.t.q(eq1Var.n("feet", pp1Var.v().o()));
        ez2 ez2Var = this.t;
        ez2Var.x(-ez2Var.g, -ez2Var.f);
    }

    public void j(float f) {
        this.d = f;
        this.c = (this.o / 2.0f) * (f - 1.0f);
        g();
    }

    public void k(xp1 xp1Var) {
        eq1 eq1Var;
        if (xp1Var == null || (eq1Var = this.p) == null) {
            return;
        }
        this.r.q(eq1Var.n("head", xp1Var.v().o()));
        ez2 ez2Var = this.r;
        ez2Var.x(-ez2Var.g, ((-this.p.t()) * this.a) - this.r.f);
        this.v.r(xp1Var.v().n());
    }

    public void l(fq1 fq1Var) {
        if (fq1Var != null) {
            this.p = fq1Var.v();
            h(fq1Var.w().d);
            k(fq1Var.D().d);
            m(fq1Var.F().d);
            i(fq1Var.C().d);
            this.v.a(0.0f, (-this.p.r()) * this.a);
            this.u = (-this.v.g()) * this.l;
            this.v.m(fq1Var.x().d);
            this.v.o(fq1Var.z().d);
            this.v.p(fq1Var.A().d);
            this.v.q(fq1Var.B().d);
            this.v.n(fq1Var.y().d);
            this.v.s(fq1Var.E().d);
            this.n = Math.max(this.q.e, this.r.e);
            float fQ = (-this.r.l) - (this.p.q() * this.a);
            this.o = fQ;
            this.c = (fQ / 2.0f) * (this.d - 1.0f);
            g();
        }
    }

    public void m(nq1 nq1Var) {
        eq1 eq1Var;
        if (nq1Var == null || (eq1Var = this.p) == null) {
            return;
        }
        this.s.q(eq1Var.n("nose", nq1Var.v().o()));
        ez2 ez2Var = this.s;
        ez2Var.x(-ez2Var.g, ((-this.p.w()) * this.a) - this.s.f);
    }

    public void n(float f, float f2) {
        this.g = f;
        this.e = f;
        this.h = f2;
        this.f = f2;
        g();
    }

    public void o(float f, float f2) {
        this.e = f;
        this.f = f2;
        g();
    }

    public void p(float f) {
        this.l = f;
        this.u = (-this.v.g()) * f;
        g();
    }

    public void q(boolean z) {
        this.F = this.C * (z ? 1 : -1);
        this.B = true;
    }

    public void r() {
        this.B = false;
    }

    public void s(double d) {
        this.v.y(d);
        float f = this.w;
        float f2 = this.y;
        if (f != f2) {
            float f3 = f + ((f2 - f) / 5.0f);
            this.w = f3;
            if (Math.abs(f3 - f2) < this.a) {
                this.w = this.y;
            }
        }
        float f4 = this.x;
        float f5 = this.z;
        if (f4 != f5) {
            float f6 = f4 + ((f5 - f4) / 5.0f);
            this.x = f6;
            if (Math.abs(f6 - f5) < this.a) {
                this.x = this.z;
            }
        }
        if (this.B) {
            float f7 = this.E;
            float f8 = this.F;
            float f9 = f7 + ((f8 - f7) / this.G);
            this.E = f9;
            if (Math.abs(f8 - f9) < this.D) {
                this.F *= -1.0f;
            }
        }
    }

    public void t() {
        float f = this.i;
        if (f != 0.0f) {
            this.e += f;
            g();
        }
    }

    public void u(JSONObject jSONObject) {
        h(new gp1(new kp1().b(jSONObject.optInt("bCo")), null));
        k(new xp1(new bq1().b(jSONObject.optInt("hCo")), null));
        m(new nq1(new rq1().b(jSONObject.optInt("nCo")), null));
        i(new pp1(new tp1().b(jSONObject.optInt("fCo")), null));
        this.v.m(new ld0(new rd0().b(jSONObject.optInt("eCo")), null));
        me0 me0Var = (me0) new ne0().b(jSONObject.optInt("ela"));
        if (me0Var != null) {
            this.v.o(new oe0(me0Var, null));
        }
        ze0 ze0Var = (ze0) new gf0().b(jSONObject.optInt("eli"));
        if (ze0Var != null) {
            this.v.p(new af0(ze0Var, null));
        }
        lf0 lf0Var = (lf0) new sf0().b(jSONObject.optInt("esh"));
        if (lf0Var != null) {
            this.v.q(new mf0(lf0Var, null));
        }
        xd0 xd0Var = (xd0) new yd0().b(jSONObject.optInt("egl"));
        if (xd0Var != null) {
            this.v.n(new zd0(xd0Var, null));
        }
        hc1 hc1Var = (hc1) new oc1().b(jSONObject.optInt("msk"));
        if (hc1Var != null) {
            this.v.s(new ic1(hc1Var, null));
        }
    }
}
