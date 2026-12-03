package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class wu0 {
    public boolean A;
    public App a;
    public zp2 b;
    public float d;
    public float e;
    public pq g;
    public ua3 h;
    public float i;
    public float j;
    public float k;
    public float l;
    public km m;
    public km n;
    public km o;
    public km p;
    public km q;
    public e73 r;
    public e73 s;
    public u32 t;
    public u32 u;
    public ez2 v;
    public ez2 w;
    public ez2 x;
    public ut1 y;
    public ep1 z;
    public float c = 2.25f;
    public float f = 57.295647f;

    public wu0(App app, zp2 zp2Var, ua3 ua3Var, float f, float f2, float f3, float f4, ut1 ut1Var, ep1 ep1Var) {
        this.a = app;
        this.b = zp2Var;
        this.h = ua3Var;
        this.d = f;
        this.e = f2;
        this.y = ut1Var;
        ut1Var.g0(0.3f * f2);
        this.z = ep1Var;
        ep1Var.p(0.5f * f2);
        ez2 ez2Var = new ez2((Bitmap) null);
        this.v = ez2Var;
        ez2Var.z(f2, f2);
        ez2 ez2Var2 = new ez2((Bitmap) null);
        this.w = ez2Var2;
        ez2Var2.z(f2, f2);
        ez2 ez2Var3 = new ez2((Bitmap) null);
        this.x = ez2Var3;
        ez2Var3.z(f2, f2);
        h2 h2Var = zp2Var.l0.d;
        i(h2Var);
        pq pqVarV = h2Var.v();
        this.k = pqVarV.H(h2Var) * f2;
        this.i = 10.0f * f2;
        this.j = pqVarV.G(h2Var) * f2;
        this.l = pqVarV.J(h2Var) * f2;
        a(f3, f4);
    }

    public void a(float f, float f2) {
        km kmVar = this.m;
        if (kmVar != null) {
            this.h.e(kmVar);
            this.h.e(this.n);
            this.h.e(this.o);
        }
        float f3 = (this.e * this.c) / this.d;
        us1 us1Var = new us1();
        ArrayList arrayListQ = this.g.q(this.e);
        int size = arrayListQ.size();
        us1Var.i((q23[]) arrayListQ.toArray(new q23[size]), size);
        um umVar = new um();
        vm vmVar = vm.c;
        umVar.a = vmVar;
        umVar.c.m((this.e * 0.0f) + f, f2 + (this.g.r() * f3) + 0.1f);
        this.m = this.h.c(umVar);
        wg0 wg0Var = new wg0();
        wg0Var.a = us1Var;
        wg0Var.e = this.e * 4.0f;
        wg0Var.g.c = -1;
        this.m.c(wg0Var);
        lt ltVar = new lt();
        ltVar.b = this.g.n() * f3;
        umVar.c.m((this.g.o() * f3) + f, f2 + ltVar.b);
        km kmVarC = this.h.c(umVar);
        this.n = kmVarC;
        wg0Var.a = ltVar;
        wg0Var.e = this.e * 1.0f;
        wg0Var.c = this.l;
        wg0Var.g.c = -1;
        kmVarC.c(wg0Var);
        ltVar.b = this.g.w() * f3;
        umVar.c.m((this.g.x() * f3) + f, f2 + ltVar.b);
        km kmVarC2 = this.h.c(umVar);
        this.o = kmVarC2;
        wg0Var.a = ltVar;
        wg0Var.e = this.e * 1.0f;
        wg0Var.c = this.l;
        wg0Var.g.c = -1;
        kmVarC2.c(wg0Var);
        f73 f73Var = new f73();
        q23 q23Var = new q23(0.0f, 1.0f);
        km kmVar2 = this.m;
        km kmVar3 = this.n;
        f73Var.a(kmVar2, kmVar3, kmVar3.k(), q23Var);
        f73Var.k = 0.0f;
        f73Var.j = 10.0f;
        f73Var.i = true;
        f73Var.l = this.i;
        f73Var.m = this.j;
        this.r = (e73) this.h.d(f73Var);
        km kmVar4 = this.m;
        km kmVar5 = this.o;
        f73Var.a(kmVar4, kmVar5, kmVar5.k(), q23Var);
        f73Var.k = 0.0f;
        f73Var.j = 10.0f;
        f73Var.i = false;
        f73Var.l = this.i;
        f73Var.m = this.j;
        this.s = (e73) this.h.d(f73Var);
        umVar.a = vmVar;
        umVar.c.m((this.g.C() * f3) + f, (f2 - (this.g.D() * f3)) + 0.1f);
        this.q = this.h.c(umVar);
        us1 us1Var2 = new us1();
        us1Var2.k(0.3f, 0.3f);
        wg0Var.a = us1Var2;
        wg0Var.e = this.e * 1.0f;
        this.q.c(wg0Var);
        v32 v32Var = new v32();
        v32Var.j = -0.1f;
        v32Var.k = 0.1f;
        v32Var.i = true;
        km kmVar6 = this.m;
        km kmVar7 = this.q;
        v32Var.a(kmVar6, kmVar7, kmVar7.n());
        this.t = (u32) this.h.d(v32Var);
        this.q.y = this.y;
        umVar.a = vmVar;
        umVar.c.m(f + (this.g.E() * f3), (f2 - (this.g.F() * f3)) + 0.1f);
        this.p = this.h.c(umVar);
        us1 us1Var3 = new us1();
        us1Var3.k(0.25f, 0.25f);
        wg0Var.a = us1Var3;
        wg0Var.e = this.e * 1.0f;
        wg0Var.f = true;
        this.p.c(wg0Var);
        v32 v32Var2 = new v32();
        v32Var2.j = -0.1f;
        v32Var2.k = 0.1f;
        v32Var2.i = true;
        km kmVar8 = this.m;
        km kmVar9 = this.p;
        v32Var2.a(kmVar8, kmVar9, kmVar9.n());
        this.u = (u32) this.h.d(v32Var2);
    }

    public void b() {
        this.A = true;
    }

    public void c(Canvas canvas) {
        this.z.b(canvas);
        this.y.d(canvas);
        this.w.f(canvas);
        this.x.f(canvas);
        this.v.f(canvas);
    }

    public float d() {
        ez2 ez2Var = this.v;
        return ez2Var.l + ez2Var.f;
    }

    public float e() {
        ez2 ez2Var = this.v;
        return ez2Var.k + ez2Var.g;
    }

    public float f() {
        return Math.abs(this.r.k());
    }

    public float g() {
        return this.k;
    }

    public float h() {
        return this.m.f.a;
    }

    public void i(h2 h2Var) {
        pq pqVarV = h2Var.v();
        this.g = pqVarV;
        this.v.q(pqVarV.p(((gq) h2Var.w().d.a).o()));
        ez2 ez2Var = this.v;
        ez2Var.w(ez2Var.g, ez2Var.f);
        Bitmap bitmapO = ((cr) h2Var.x().d.a).o();
        if (bitmapO != null) {
            this.w.q(bitmapO);
            float fN = this.g.n() * 2.0f * this.e * this.c;
            ez2 ez2Var2 = this.w;
            float f = fN / ez2Var2.e;
            ez2Var2.z(f, f);
            this.x.q(bitmapO);
            float fW = this.g.w() * 2.0f * this.e * this.c;
            ez2 ez2Var3 = this.x;
            float f2 = fW / ez2Var3.e;
            ez2Var3.z(f2, f2);
        }
    }

    public void j() {
        this.r.l(this.k);
        this.r.j(true);
    }

    public void k() {
        this.r.l(-this.k);
        this.r.j(true);
    }

    public void l() {
        this.r.j(false);
    }

    public void m(ua3 ua3Var) {
        ez2 ez2Var = this.v;
        float f = this.m.k().a * this.d;
        ez2 ez2Var2 = this.v;
        ez2Var.k = f - ez2Var2.g;
        float f2 = (-this.m.k().b) * this.d;
        ez2 ez2Var3 = this.v;
        ez2Var2.l = f2 - ez2Var3.f;
        ez2Var3.y = (-this.m.d()) * this.f;
        ez2 ez2Var4 = this.w;
        float f3 = this.n.k().a * this.d;
        ez2 ez2Var5 = this.w;
        ez2Var4.k = f3 - ez2Var5.g;
        float f4 = (-this.n.k().b) * this.d;
        ez2 ez2Var6 = this.w;
        ez2Var5.l = f4 - ez2Var6.h;
        ez2Var6.y = (-this.n.d()) * this.f;
        ez2 ez2Var7 = this.x;
        float f5 = this.o.k().a * this.d;
        ez2 ez2Var8 = this.x;
        ez2Var7.k = f5 - ez2Var8.g;
        float f6 = (-this.o.k().b) * this.d;
        ez2 ez2Var9 = this.x;
        ez2Var8.l = f6 - ez2Var9.h;
        ez2Var9.y = (-this.o.d()) * this.f;
        this.y.d = this.q.k().a * this.d;
        this.y.e = (-this.q.k().b) * this.d;
        this.y.k = (-this.q.d()) * this.f;
        this.z.a(this.p.k().a * this.d, (-this.p.k().b) * this.d);
        this.z.k = (-this.p.d()) * this.f;
        if (this.A) {
            this.A = false;
            this.h.f(this.t);
            this.h.f(this.u);
            this.p.f().k(false);
        }
    }
}
