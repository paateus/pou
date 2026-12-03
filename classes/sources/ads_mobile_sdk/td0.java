package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class td0 {
    public yc1 A;
    public defpackage.vl3 B;
    public final id0 a;
    public final nd0 b;
    public vh1 c;
    public vh1 d;
    public vh1 e;
    public po0 f;
    public rm0 g;
    public vh1 h;
    public na2 i;
    public tp0 j;
    public kr3 k;
    public wp1 l;
    public vh1 m;
    public pa3 n;
    public gk o;
    public ou2 p;
    public k13 q;
    public g1 r;
    public sc3 s;
    public vh1 t;
    public q u;
    public defpackage.vl3 v;
    public dy3 w;
    public m92 x;
    public sc3 y;
    public pr3 z;

    public td0(id0 id0Var, nd0 nd0Var, Context context, View view, Activity activity, String str, Map map, zs zsVar, fl3 fl3Var) {
        this.a = id0Var;
        this.b = nd0Var;
        a(context, view, activity, str, map, zsVar, fl3Var);
        a();
    }

    public final void a(Context context, View view, Activity activity, String str, Map map, zs zsVar, fl3 fl3Var) {
        this.c = vh1.a(fl3Var);
        this.d = str == null ? vh1.b : new vh1(str);
        vh1 vh1VarA = vh1.a(zsVar);
        this.e = vh1VarA;
        defpackage.vl3 vl3Var = this.b.c;
        id0 id0Var = this.a;
        vh1 vh1Var = id0Var.b;
        defpackage.vl3 vl3Var2 = id0Var.s;
        this.f = new po0(vh1VarA, vl3Var, vh1Var, vl3Var2);
        this.g = new rm0(vh1VarA, vl3Var, vl3Var2);
        vh1 vh1VarA2 = vh1.a(map);
        this.h = vh1VarA2;
        vh1 vh1Var2 = this.e;
        defpackage.vl3 vl3Var3 = this.b.c;
        id0 id0Var2 = this.a;
        defpackage.vl3 vl3Var4 = id0Var2.s;
        this.i = new na2(vh1Var2, vl3Var3, vh1VarA2, vl3Var4);
        this.j = new tp0(vh1Var2, vl3Var3, id0Var2.j, vl3Var4);
        this.k = new kr3(vh1Var2, vl3Var3, this.c, vh1VarA2, vl3Var4);
        this.l = new wp1(vh1Var2, vl3Var3, vl3Var4);
        vh1 vh1VarA3 = vh1.a(context);
        this.m = vh1VarA3;
        vh1 vh1Var3 = this.e;
        defpackage.vl3 vl3Var5 = this.b.c;
        vh1 vh1Var4 = this.c;
        vh1 vh1Var5 = this.h;
        id0 id0Var3 = this.a;
        defpackage.vl3 vl3Var6 = id0Var3.s;
        this.n = new pa3(vh1Var3, vl3Var5, vh1Var4, vh1VarA3, vh1Var5, vl3Var6);
        vh1 vh1Var6 = id0Var3.b;
        vh1 vh1Var7 = id0Var3.j;
        this.o = new gk(vh1Var3, vl3Var5, vh1Var5, vh1Var6, vh1Var4, vh1Var7, vl3Var6);
        this.p = new ou2(vh1Var3, vl3Var5, vh1Var6, vl3Var6);
        this.q = new k13(vh1Var3, vl3Var5, vh1Var5, vh1Var6, vl3Var6);
        this.r = new g1(vh1Var3, vh1Var5, vh1Var7, vl3Var6);
        int i = sc3.c;
        rc3 rc3Var = new rc3(11, 0);
        rc3Var.a(this.f);
        rc3Var.a(this.g);
        rc3Var.a(this.i);
        rc3Var.a(this.j);
        rc3Var.a(this.k);
        rc3Var.a(this.l);
        rc3Var.a(this.n);
        rc3Var.a(this.o);
        rc3Var.a(this.p);
        rc3Var.a(this.q);
        rc3Var.a(this.r);
        this.s = rc3Var.a();
        vh1 vh1Var8 = view == null ? vh1.b : new vh1(view);
        this.t = vh1Var8;
        this.u = new q(this.e, this.b.c, vh1Var8, activity == null ? vh1.b : new vh1(activity), this.a.s);
        oh3 oh3Var = new oh3(this.m);
        Object obj = do0.c;
        do0 do0Var = new do0(oh3Var);
        this.v = do0Var;
        vh1 vh1Var9 = this.e;
        defpackage.vl3 vl3Var7 = this.b.c;
        vh1 vh1Var10 = this.t;
        defpackage.vl3 vl3Var8 = this.a.s;
        this.w = new dy3(vh1Var9, vl3Var7, do0Var, vh1Var10, vl3Var8);
        this.x = new m92(vh1Var9, vl3Var7, this.h, vl3Var8);
        rc3 rc3Var2 = new rc3(12, 0);
        rc3Var2.a(this.f);
        rc3Var2.a(this.g);
        rc3Var2.a(this.j);
        rc3Var2.a(this.u);
        rc3Var2.a(this.w);
        rc3Var2.a(this.k);
        rc3Var2.a(this.l);
        rc3Var2.a(this.n);
        rc3Var2.a(this.o);
        rc3Var2.a(this.p);
        rc3Var2.a(this.q);
        rc3Var2.a(this.x);
        this.y = rc3Var2.a();
        this.z = new pr3(this.e, this.b.c, this.h, this.v, this.a.s);
    }

    public final void a() {
        this.A = new yc1(this.e, this.b.c, this.h, this.m, this.a.s);
        int i = sc3.c;
        rc3 rc3Var = new rc3(13, 0);
        rc3Var.a(this.f);
        rc3Var.a(this.g);
        rc3Var.a(this.j);
        rc3Var.a(this.u);
        rc3Var.a(this.w);
        rc3Var.a(this.k);
        rc3Var.a(this.l);
        rc3Var.a(this.n);
        rc3Var.a(this.o);
        rc3Var.a(this.p);
        rc3Var.a(this.q);
        rc3Var.a(this.z);
        rc3Var.a(this.A);
        sc3 sc3VarA = rc3Var.a();
        id0 id0Var = this.a;
        mh3 mh3Var = new mh3(id0Var.u, id0Var.B, this.b.c, this.c, this.d, this.e, this.s, this.y, sc3VarA, id0Var.s);
        Object obj = do0.c;
        this.B = new do0(mh3Var);
    }
}
