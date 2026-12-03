package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class vg0 {
    public float a;
    public float e;
    public float f;
    public boolean j;
    public final a l = new a();
    public final a m = new a();
    public final q23 n = new q23();
    public Object k = null;
    public km c = null;
    public vg0 b = null;
    public xg0[] g = null;
    public int h = 0;
    public ck2 d = null;
    public final pg0 i = new pg0();

    public void a(km kmVar, wg0 wg0Var) {
        this.k = wg0Var.b;
        this.e = wg0Var.c;
        this.f = wg0Var.d;
        this.c = kmVar;
        this.b = null;
        this.i.a(wg0Var.g);
        this.j = wg0Var.f;
        ck2 ck2VarA = wg0Var.a.a();
        this.d = ck2VarA;
        int iD = ck2VarA.d();
        if (this.g == null) {
            this.g = new xg0[iD];
            for (int i = 0; i < iD; i++) {
                this.g[i] = new xg0();
                xg0 xg0Var = this.g[i];
                xg0Var.b = null;
                xg0Var.d = -1;
            }
        }
        xg0[] xg0VarArr = this.g;
        if (xg0VarArr.length < iD) {
            int iJ = fd1.j(xg0VarArr.length * 2, iD);
            xg0[] xg0VarArr2 = new xg0[iJ];
            this.g = xg0VarArr2;
            System.arraycopy(xg0VarArr, 0, xg0VarArr2, 0, xg0VarArr.length);
            for (int i2 = 0; i2 < iJ; i2++) {
                if (i2 >= xg0VarArr.length) {
                    this.g[i2] = new xg0();
                }
                xg0 xg0Var2 = this.g[i2];
                xg0Var2.b = null;
                xg0Var2.d = -1;
            }
        }
        this.h = 0;
        this.a = wg0Var.e;
    }

    public void b(hn hnVar, dx2 dx2Var) {
        this.h = this.d.d();
        for (int i = 0; i < this.h; i++) {
            xg0 xg0Var = this.g[i];
            this.d.b(xg0Var.a, dx2Var, i);
            xg0Var.d = hnVar.c(xg0Var.a, xg0Var);
            xg0Var.b = this;
            xg0Var.c = i;
        }
    }

    public void c() {
        this.d = null;
        this.g = null;
        this.b = null;
    }

    public void d(hn hnVar) {
        for (int i = 0; i < this.h; i++) {
            xg0 xg0Var = this.g[i];
            hnVar.d(xg0Var.d);
            xg0Var.d = -1;
        }
        this.h = 0;
    }

    public km e() {
        return this.c;
    }

    public pg0 f() {
        return this.i;
    }

    public void g(rc1 rc1Var) {
        this.d.c(rc1Var, this.a);
    }

    public ck2 h() {
        return this.d;
    }

    public dk2 i() {
        return this.d.f();
    }

    public boolean j() {
        return this.j;
    }

    public void k(boolean z) {
        if (z != this.j) {
            this.c.t(true);
            this.j = z;
        }
    }

    public void l(hn hnVar, dx2 dx2Var, dx2 dx2Var2) {
        if (this.h == 0) {
            return;
        }
        for (int i = 0; i < this.h; i++) {
            xg0 xg0Var = this.g[i];
            a aVar = this.l;
            a aVar2 = this.m;
            this.d.b(aVar, dx2Var, xg0Var.c);
            this.d.b(aVar2, dx2Var2, xg0Var.c);
            a aVar3 = xg0Var.a;
            q23 q23Var = aVar3.a;
            q23 q23Var2 = aVar.a;
            float f = q23Var2.a;
            q23 q23Var3 = aVar2.a;
            float f2 = q23Var3.a;
            if (f >= f2) {
                f = f2;
            }
            q23Var.a = f;
            float f3 = q23Var2.b;
            float f4 = q23Var3.b;
            if (f3 >= f4) {
                f3 = f4;
            }
            q23Var.b = f3;
            q23 q23Var4 = aVar3.b;
            q23 q23Var5 = aVar.b;
            float f5 = q23Var5.a;
            q23 q23Var6 = aVar2.b;
            float f6 = q23Var6.a;
            if (f5 <= f6) {
                f5 = f6;
            }
            q23Var4.a = f5;
            float f7 = q23Var5.b;
            float f8 = q23Var6.b;
            if (f7 <= f8) {
                f7 = f8;
            }
            q23Var4.b = f7;
            q23 q23Var7 = this.n;
            q23 q23Var8 = dx2Var2.a;
            float f9 = q23Var8.a;
            q23 q23Var9 = dx2Var.a;
            q23Var7.a = f9 - q23Var9.a;
            q23Var7.b = q23Var8.b - q23Var9.b;
            hnVar.f(xg0Var.d, aVar3, q23Var7);
        }
    }
}
