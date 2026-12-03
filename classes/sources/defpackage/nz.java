package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nz {
    public static final nz i = new a().a();
    public ek1 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public long g;
    public j10 h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public boolean a = false;
        public boolean b = false;
        public ek1 c = ek1.NOT_REQUIRED;
        public boolean d = false;
        public boolean e = false;
        public long f = -1;
        public long g = -1;
        public j10 h = new j10();

        public nz a() {
            return new nz(this);
        }

        public a b(ek1 ek1Var) {
            this.c = ek1Var;
            return this;
        }
    }

    public nz(a aVar) {
        this.a = ek1.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new j10();
        this.b = aVar.a;
        this.c = aVar.b;
        this.a = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.h = aVar.h;
        this.f = aVar.f;
        this.g = aVar.g;
    }

    public j10 a() {
        return this.h;
    }

    public ek1 b() {
        return this.a;
    }

    public long c() {
        return this.f;
    }

    public long d() {
        return this.g;
    }

    public boolean e() {
        return this.h.c() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nz.class != obj.getClass()) {
            return false;
        }
        nz nzVar = (nz) obj;
        if (this.b == nzVar.b && this.c == nzVar.c && this.d == nzVar.d && this.e == nzVar.e && this.f == nzVar.f && this.g == nzVar.g && this.a == nzVar.a) {
            return this.h.equals(nzVar.h);
        }
        return false;
    }

    public boolean f() {
        return this.d;
    }

    public boolean g() {
        return this.b;
    }

    public boolean h() {
        return this.c;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.h.hashCode();
    }

    public boolean i() {
        return this.e;
    }

    public void j(j10 j10Var) {
        this.h = j10Var;
    }

    public void k(ek1 ek1Var) {
        this.a = ek1Var;
    }

    public void l(boolean z) {
        this.d = z;
    }

    public void m(boolean z) {
        this.b = z;
    }

    public void n(boolean z) {
        this.c = z;
    }

    public void o(boolean z) {
        this.e = z;
    }

    public void p(long j) {
        this.f = j;
    }

    public void q(long j) {
        this.g = j;
    }

    public nz() {
        this.a = ek1.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new j10();
    }

    public nz(nz nzVar) {
        this.a = ek1.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new j10();
        this.b = nzVar.b;
        this.c = nzVar.c;
        this.a = nzVar.a;
        this.d = nzVar.d;
        this.e = nzVar.e;
        this.h = nzVar.h;
    }
}
