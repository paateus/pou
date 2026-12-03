package ads_mobile_sdk;

import android.content.Context;
import defpackage.nk3;
import defpackage.wa4;
import defpackage.yg4;
import defpackage.zf4;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class id0 {
    public defpackage.vl3 A;
    public defpackage.vl3 B;
    public defpackage.vl3 C;
    public defpackage.vl3 D;
    public defpackage.vl3 E;
    public final id0 a = this;
    public vh1 b;
    public defpackage.vl3 c;
    public vh1 d;
    public defpackage.vl3 e;
    public defpackage.vl3 f;
    public defpackage.vl3 g;
    public defpackage.vl3 h;
    public defpackage.vl3 i;
    public vh1 j;
    public defpackage.vl3 k;
    public defpackage.vl3 l;
    public defpackage.vl3 m;
    public sc3 n;
    public defpackage.vl3 o;
    public defpackage.vl3 p;
    public defpackage.vl3 q;
    public defpackage.vl3 r;
    public defpackage.vl3 s;
    public defpackage.vl3 t;
    public defpackage.vl3 u;
    public defpackage.vl3 v;
    public defpackage.vl3 w;
    public defpackage.vl3 x;
    public defpackage.vl3 y;
    public defpackage.vl3 z;

    public id0(wa4 wa4Var, zf4 zf4Var, defpackage.dg3 dg3Var, nk3 nk3Var, ExecutorService executorService, Context context, na naVar) {
        a(wa4Var, zf4Var, dg3Var, nk3Var, executorService, context, naVar);
        b();
    }

    public final void a(wa4 wa4Var, zf4 zf4Var, defpackage.dg3 dg3Var, nk3 nk3Var, ExecutorService executorService, Context context, na naVar) {
        this.b = vh1.a(context);
        defpackage.ne3 ne3Var = yg4.a;
        Object obj = do0.c;
        this.c = new do0(ne3Var);
        vh1 vh1VarA = vh1.a(executorService);
        this.d = vh1VarA;
        this.e = new do0(new ry3(this.b, this.c, vh1VarA));
        this.f = new do0(new sa2(this.b, this.d));
        this.g = new do0(new gx3(this.b, this.d));
        vh1 vh1Var = this.d;
        vh1Var.getClass();
        this.h = new do0(new ms1(new do0(vh1Var), this.c));
        this.i = new do0(defpackage.xq3.a);
        vh1 vh1VarA2 = vh1.a(naVar);
        this.j = vh1VarA2;
        this.k = new do0(new ka3(this.h, this.i, vh1VarA2));
        do0 do0Var = new do0(new y71(this.d, this.j));
        this.l = do0Var;
        this.m = new do0(new tt1(this.b, this.k, this.d, do0Var, this.j));
        int i = sc3.c;
        rc3 rc3Var = new rc3(4, 0);
        rc3Var.a(this.e);
        rc3Var.a(this.f);
        rc3Var.a(this.g);
        rc3Var.a(this.m);
        this.n = rc3Var.a();
        this.o = new do0(new w9(wa4Var, new ed0(this)));
        this.p = new do0(new aa(zf4Var, new fd0(this)));
        this.q = new do0(new ca(dg3Var, new gd0(this)));
        this.r = new do0(new ea(nk3Var, new hd0(this)));
        do0 do0Var2 = new do0(new us3(this.c, this.m));
        this.s = do0Var2;
        this.t = new do0(new xj3(this.j, new do0(new uj3(this.o, this.p, this.q, this.r, this.j, this.d, do0Var2)), this.m, this.d, this.s));
    }

    public final void b() {
        ha haVar = new ha(this.d);
        Object obj = do0.c;
        do0 do0Var = new do0(haVar);
        this.u = do0Var;
        this.v = new do0(new ik(this.b, this.s, this.j, do0Var));
        this.w = new do0(new jz0(this.b, this.s, this.u, this.j, this.k));
        int i = sc3.c;
        rc3 rc3Var = new rc3(3, 0);
        rc3Var.a(this.t);
        rc3Var.a(this.v);
        rc3Var.a(this.w);
        this.x = new do0(new rc1(this.n, rc3Var.a(), this.d, this.s));
        this.y = new do0(defpackage.xk3.a);
        this.z = new do0(new mr3(this.c));
        rc3 rc3Var2 = new rc3(7, 0);
        rc3Var2.a(this.y);
        rc3Var2.a(this.e);
        rc3Var2.a(this.f);
        rc3Var2.a(this.z);
        rc3Var2.a(this.g);
        rc3Var2.a(this.v);
        rc3Var2.a(this.w);
        this.A = new do0(new il3(this.y, rc3Var2.a()));
        do0 do0Var2 = new do0(new b(this.s));
        this.B = do0Var2;
        this.C = new do0(new ja(this.x, this.t, this.A, this.s, this.k, new do0(new dx1(this.b, this.s, do0Var2, this.j)), this.j));
        this.D = new do0(new ga(this.b));
        this.E = new do0(new zl3(this.d));
    }

    public final ia a() {
        return (ia) this.C.get();
    }
}
