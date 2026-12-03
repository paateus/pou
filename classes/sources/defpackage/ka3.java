package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ka3 {
    public static final String s = wa1.f("WorkSpec");
    public static final jn0 t = new a();
    public String a;
    public v93 b;
    public String c;
    public String d;
    public androidx.work.b e;
    public androidx.work.b f;
    public long g;
    public long h;
    public long i;
    public nz j;
    public int k;
    public bk l;
    public long m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public hn1 r;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements jn0 {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public String a;
        public v93 b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.b != bVar.b) {
                return false;
            }
            return this.a.equals(bVar.a);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }
    }

    public ka3(ka3 ka3Var) {
        this.b = v93.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.c;
        this.e = bVar;
        this.f = bVar;
        this.j = nz.i;
        this.l = bk.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = hn1.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = ka3Var.a;
        this.c = ka3Var.c;
        this.b = ka3Var.b;
        this.d = ka3Var.d;
        this.e = new androidx.work.b(ka3Var.e);
        this.f = new androidx.work.b(ka3Var.f);
        this.g = ka3Var.g;
        this.h = ka3Var.h;
        this.i = ka3Var.i;
        this.j = new nz(ka3Var.j);
        this.k = ka3Var.k;
        this.l = ka3Var.l;
        this.m = ka3Var.m;
        this.n = ka3Var.n;
        this.o = ka3Var.o;
        this.p = ka3Var.p;
        this.q = ka3Var.q;
        this.r = ka3Var.r;
    }

    public long a() {
        if (c()) {
            bk bkVar = this.l;
            bk bkVar2 = bk.LINEAR;
            long j = this.m;
            return this.n + Math.min(18000000L, bkVar == bkVar2 ? j * this.k : (long) Math.scalb(j, this.k - 1));
        }
        if (!d()) {
            long jCurrentTimeMillis = this.n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j2 = this.n;
        long j3 = j2 == 0 ? jCurrentTimeMillis2 + this.g : j2;
        long j4 = this.i;
        long j5 = this.h;
        if (j4 != j5) {
            return j3 + j5 + (j2 == 0 ? j4 * (-1) : 0L);
        }
        return j3 + (j2 != 0 ? j5 : 0L);
    }

    public boolean b() {
        return !nz.i.equals(this.j);
    }

    public boolean c() {
        return this.b == v93.ENQUEUED && this.k > 0;
    }

    public boolean d() {
        return this.h != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ka3.class == obj.getClass()) {
            ka3 ka3Var = (ka3) obj;
            if (this.g != ka3Var.g || this.h != ka3Var.h || this.i != ka3Var.i || this.k != ka3Var.k || this.m != ka3Var.m || this.n != ka3Var.n || this.o != ka3Var.o || this.p != ka3Var.p || this.q != ka3Var.q || !this.a.equals(ka3Var.a) || this.b != ka3Var.b || !this.c.equals(ka3Var.c)) {
                return false;
            }
            String str = this.d;
            String str2 = ka3Var.d;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            if (this.e.equals(ka3Var.e) && this.f.equals(ka3Var.f) && this.j.equals(ka3Var.j) && this.l == ka3Var.l && this.r == ka3Var.r) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        String str = this.d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        long j = this.g;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.h;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.i;
        int iHashCode3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l.hashCode()) * 31;
        long j4 = this.m;
        int i3 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.n;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.o;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.p;
        return ((((i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.q ? 1 : 0)) * 31) + this.r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.a + "}";
    }

    public ka3(String str, String str2) {
        this.b = v93.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.c;
        this.e = bVar;
        this.f = bVar;
        this.j = nz.i;
        this.l = bk.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = hn1.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = str;
        this.c = str2;
    }
}
