package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class fr2 extends k implements o31 {
    public final rx a;
    public final v21 b;
    public final ab3 c;
    public final o31[] d;
    public final u92 e;
    public final a31 f;
    public boolean g;
    public String h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ab3.values().length];
            try {
                iArr[ab3.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ab3.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ab3.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public fr2(rx rxVar, v21 v21Var, ab3 ab3Var, o31[] o31VarArr) {
        rxVar.getClass();
        v21Var.getClass();
        ab3Var.getClass();
        this.a = rxVar;
        this.b = v21Var;
        this.c = ab3Var;
        this.d = o31VarArr;
        this.e = d().a();
        this.f = d().e();
        int iOrdinal = ab3Var.ordinal();
        if (o31VarArr != null) {
            o31 o31Var = o31VarArr[iOrdinal];
            if (o31Var == null && o31Var == this) {
                return;
            }
            o31VarArr[iOrdinal] = this;
        }
    }

    @Override // defpackage.k, defpackage.yb0
    public void A(long j) {
        if (this.g) {
            E(String.valueOf(j));
        } else {
            this.a.i(j);
        }
    }

    @Override // defpackage.o31
    public void D(i31 i31Var) {
        i31Var.getClass();
        p(m31.a, i31Var);
    }

    @Override // defpackage.k, defpackage.yb0
    public void E(String str) {
        str.getClass();
        this.a.m(str);
    }

    @Override // defpackage.k
    public boolean H(y82 y82Var, int i) {
        y82Var.getClass();
        int i2 = a.a[this.c.ordinal()];
        if (i2 != 1) {
            boolean z = false;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (!this.a.a()) {
                        this.a.e(',');
                    }
                    this.a.c();
                    E(y82Var.f(i));
                    this.a.e(':');
                    this.a.o();
                } else {
                    if (i == 0) {
                        this.g = true;
                    }
                    if (i == 1) {
                        this.a.e(',');
                        this.a.o();
                        this.g = false;
                    }
                }
            } else if (this.a.a()) {
                this.g = true;
                this.a.c();
            } else {
                int i3 = i % 2;
                rx rxVar = this.a;
                if (i3 == 0) {
                    rxVar.e(',');
                    this.a.c();
                    z = true;
                } else {
                    rxVar.e(':');
                    this.a.o();
                }
                this.g = z;
            }
        } else {
            if (!this.a.a()) {
                this.a.e(',');
            }
            this.a.c();
        }
        return true;
    }

    public final rx K() {
        rx rxVar = this.a;
        return rxVar instanceof ux ? rxVar : new ux(rxVar.a, this.g);
    }

    public final void L(y82 y82Var) {
        this.a.c();
        String str = this.h;
        str.getClass();
        E(str);
        this.a.e(':');
        this.a.o();
        E(y82Var.a());
    }

    @Override // defpackage.yb0
    public u92 a() {
        return this.e;
    }

    @Override // defpackage.k, defpackage.yx
    public void b(y82 y82Var) {
        y82Var.getClass();
        if (this.c.b != 0) {
            this.a.p();
            this.a.c();
            this.a.e(this.c.b);
        }
    }

    @Override // defpackage.k, defpackage.yb0
    public yx c(y82 y82Var) {
        o31 o31Var;
        y82Var.getClass();
        ab3 ab3VarB = bb3.b(d(), y82Var);
        char c = ab3VarB.a;
        if (c != 0) {
            this.a.e(c);
            this.a.b();
        }
        if (this.h != null) {
            L(y82Var);
            this.h = null;
        }
        if (this.c == ab3VarB) {
            return this;
        }
        o31[] o31VarArr = this.d;
        return (o31VarArr == null || (o31Var = o31VarArr[ab3VarB.ordinal()]) == null) ? new fr2(this.a, d(), ab3VarB, this.d) : o31Var;
    }

    @Override // defpackage.o31
    public v21 d() {
        return this.b;
    }

    @Override // defpackage.k, defpackage.yx
    public boolean e(y82 y82Var, int i) {
        y82Var.getClass();
        return this.f.e();
    }

    @Override // defpackage.k, defpackage.yb0
    public void f() {
        this.a.j("null");
    }

    @Override // defpackage.k, defpackage.yb0
    public void g(double d) {
        if (this.g) {
            E(String.valueOf(d));
        } else {
            this.a.f(d);
        }
        if (this.f.a()) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw r31.b(Double.valueOf(d), this.a.a.toString());
        }
    }

    @Override // defpackage.k, defpackage.yb0
    public void h(short s) {
        if (this.g) {
            E(String.valueOf((int) s));
        } else {
            this.a.k(s);
        }
    }

    @Override // defpackage.k, defpackage.yb0
    public void k(byte b) {
        if (this.g) {
            E(String.valueOf((int) b));
        } else {
            this.a.d(b);
        }
    }

    @Override // defpackage.k, defpackage.yb0
    public void l(boolean z) {
        if (this.g) {
            E(String.valueOf(z));
        } else {
            this.a.l(z);
        }
    }

    @Override // defpackage.k, defpackage.yb0
    public yb0 m(y82 y82Var) {
        y82Var.getClass();
        return gr2.a(y82Var) ? new fr2(K(), d(), this.c, (o31[]) null) : super.m(y82Var);
    }

    @Override // defpackage.k, defpackage.yb0
    public void o(float f) {
        if (this.g) {
            E(String.valueOf(f));
        } else {
            this.a.g(f);
        }
        if (this.f.a()) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw r31.b(Float.valueOf(f), this.a.a.toString());
        }
    }

    @Override // defpackage.k, defpackage.yb0
    public void p(l92 l92Var, Object obj) {
        l92Var.getClass();
        if (!(l92Var instanceof f0) || d().e().k()) {
            l92Var.serialize(this, obj);
            return;
        }
        f0 f0Var = (f0) l92Var;
        String strC = xs1.c(l92Var.getDescriptor(), d());
        obj.getClass();
        l92 l92VarB = zs1.b(f0Var, this, obj);
        xs1.f(f0Var, l92VarB, strC);
        xs1.b(l92VarB.getDescriptor().getKind());
        this.h = strC;
        l92VarB.serialize(this, obj);
    }

    @Override // defpackage.k, defpackage.yb0
    public void r(char c) {
        E(String.valueOf(c));
    }

    @Override // defpackage.k, defpackage.yb0
    public void t(y82 y82Var, int i) {
        y82Var.getClass();
        E(y82Var.f(i));
    }

    @Override // defpackage.k, defpackage.yb0
    public void w(int i) {
        if (this.g) {
            E(String.valueOf(i));
        } else {
            this.a.h(i);
        }
    }

    @Override // defpackage.k, defpackage.yx
    public void x(y82 y82Var, int i, l92 l92Var, Object obj) {
        y82Var.getClass();
        l92Var.getClass();
        if (obj != null || this.f.f()) {
            super.x(y82Var, i, l92Var, obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fr2(v41 v41Var, v21 v21Var, ab3 ab3Var, o31[] o31VarArr) {
        this(wx.a(v41Var, v21Var), v21Var, ab3Var, o31VarArr);
        v41Var.getClass();
        v21Var.getClass();
        ab3Var.getClass();
        o31VarArr.getClass();
    }
}
