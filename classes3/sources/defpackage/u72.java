package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class u72 {
    public static final a h = new a(null);
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public u72 f;
    public u72 g;

    public u72(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final void a() {
        int i;
        u72 u72Var = this.g;
        if (u72Var == this) {
            t72.a("cannot compact");
            return;
        }
        u72Var.getClass();
        if (u72Var.e) {
            int i2 = this.c - this.b;
            u72 u72Var2 = this.g;
            u72Var2.getClass();
            int i3 = 8192 - u72Var2.c;
            u72 u72Var3 = this.g;
            u72Var3.getClass();
            if (u72Var3.d) {
                i = 0;
            } else {
                u72 u72Var4 = this.g;
                u72Var4.getClass();
                i = u72Var4.b;
            }
            if (i2 > i3 + i) {
                return;
            }
            u72 u72Var5 = this.g;
            u72Var5.getClass();
            f(u72Var5, i2);
            b();
            x72.b(this);
        }
    }

    public final u72 b() {
        u72 u72Var = this.f;
        if (u72Var == this) {
            u72Var = null;
        }
        u72 u72Var2 = this.g;
        u72Var2.getClass();
        u72Var2.f = this.f;
        u72 u72Var3 = this.f;
        u72Var3.getClass();
        u72Var3.g = this.g;
        this.f = null;
        this.g = null;
        return u72Var;
    }

    public final u72 c(u72 u72Var) {
        u72Var.getClass();
        u72Var.g = this;
        u72Var.f = this.f;
        u72 u72Var2 = this.f;
        u72Var2.getClass();
        u72Var2.g = u72Var;
        this.f = u72Var;
        return u72Var;
    }

    public final u72 d() {
        this.d = true;
        return new u72(this.a, this.b, this.c, true, false);
    }

    public final u72 e(int i) {
        u72 u72VarC;
        if (i <= 0 || i > this.c - this.b) {
            kn.a("byteCount out of range");
            return null;
        }
        if (i >= 1024) {
            u72VarC = d();
        } else {
            u72VarC = x72.c();
            byte[] bArr = this.a;
            byte[] bArr2 = u72VarC.a;
            int i2 = this.b;
            mj.i(bArr, bArr2, 0, i2, i2 + i, 2, (Object) null);
        }
        u72VarC.c = u72VarC.b + i;
        this.b += i;
        u72 u72Var = this.g;
        u72Var.getClass();
        u72Var.c(u72VarC);
        return u72VarC;
    }

    public final void f(u72 u72Var, int i) {
        u72Var.getClass();
        if (!u72Var.e) {
            t72.a("only owner can write");
            return;
        }
        int i2 = u72Var.c;
        if (i2 + i > 8192) {
            if (u72Var.d) {
                s72.a();
                return;
            }
            int i3 = u72Var.b;
            if ((i2 + i) - i3 > 8192) {
                s72.a();
                return;
            }
            byte[] bArr = u72Var.a;
            mj.i(bArr, bArr, 0, i3, i2, 2, (Object) null);
            u72Var.c -= u72Var.b;
            u72Var.b = 0;
        }
        byte[] bArr2 = this.a;
        byte[] bArr3 = u72Var.a;
        int i4 = u72Var.c;
        int i5 = this.b;
        mj.d(bArr2, bArr3, i4, i5, i5 + i);
        u72Var.c += i;
        this.b += i;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    public u72() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
