package defpackage;

import defpackage.h32;
import defpackage.pu0;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class cp {
    public static final a c = new a(null);
    public final t22 a;
    public final h32 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public final long a;
        public final t22 b;
        public final h32 c;
        public Date d;
        public String e;
        public Date f;
        public String g;
        public Date h;
        public long i;
        public long j;
        public String k;
        public int l;

        public b(long j, t22 t22Var, h32 h32Var) {
            t22Var.getClass();
            this.a = j;
            this.b = t22Var;
            this.c = h32Var;
            this.l = -1;
            if (h32Var != null) {
                this.i = h32Var.L();
                this.j = h32Var.A();
                pu0 pu0VarL = h32Var.l();
                int size = pu0VarL.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    String strD = pu0VarL.d(i);
                    String strG = pu0VarL.g(i);
                    if (as2.z(strD, "Date", true)) {
                        this.d = q40.a(strG);
                        this.e = strG;
                    } else if (as2.z(strD, "Expires", true)) {
                        this.h = q40.a(strG);
                    } else if (as2.z(strD, "Last-Modified", true)) {
                        this.f = q40.a(strG);
                        this.g = strG;
                    } else if (as2.z(strD, "ETag", true)) {
                        this.k = strG;
                    } else if (as2.z(strD, "Age", true)) {
                        this.l = l23.W(strG, -1);
                    }
                    i = i2;
                }
            }
        }

        public final long a() {
            Date date = this.d;
            long jMax = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            int i = this.l;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.j;
            return jMax + (j - this.i) + (this.a - j);
        }

        public final cp b() {
            cp cpVarC = c();
            return (cpVarC.b() == null || !this.b.b().k()) ? cpVarC : new cp(null, null);
        }

        public final cp c() {
            String str;
            if (this.c == null) {
                return new cp(this.b, null);
            }
            if (this.b.g() && this.c.g() == null) {
                return new cp(this.b, null);
            }
            if (!cp.c.a(this.c, this.b)) {
                return new cp(this.b, null);
            }
            yo yoVarB = this.b.b();
            if (yoVarB.h() || e(this.b)) {
                return new cp(this.b, null);
            }
            yo yoVarB2 = this.c.b();
            long jA = a();
            long jD = d();
            int iD = yoVarB.d();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (iD != -1) {
                jD = Math.min(jD, timeUnit.toMillis(yoVarB.d()));
            }
            long millis = 0;
            long millis2 = yoVarB.f() != -1 ? timeUnit.toMillis(yoVarB.f()) : 0L;
            if (!yoVarB2.g() && yoVarB.e() != -1) {
                millis = timeUnit.toMillis(yoVarB.e());
            }
            if (!yoVarB2.h()) {
                long j = millis2 + jA;
                if (j < millis + jD) {
                    h32.a aVarP = this.c.p();
                    if (j >= jD) {
                        aVarP.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarP.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new cp(null, aVarP.c());
                }
            }
            String str2 = this.k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f != null) {
                    str2 = this.g;
                } else {
                    if (this.d == null) {
                        return new cp(this.b, null);
                    }
                    str2 = this.e;
                }
                str = "If-Modified-Since";
            }
            pu0.a aVarE = this.b.e().e();
            str2.getClass();
            aVarE.c(str, str2);
            return new cp(this.b.i().g(aVarE.d()).b(), this.c);
        }

        public final long d() {
            Long lValueOf;
            h32 h32Var = this.c;
            h32Var.getClass();
            if (h32Var.b().d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.d());
            }
            Date date = this.h;
            if (date != null) {
                Date date2 = this.d;
                lValueOf = date2 != null ? Long.valueOf(date2.getTime()) : null;
                long time = date.getTime() - (lValueOf == null ? this.j : lValueOf.longValue());
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f != null && this.c.G().j().m() == null) {
                Date date3 = this.d;
                lValueOf = date3 != null ? Long.valueOf(date3.getTime()) : null;
                long jLongValue = lValueOf == null ? this.i : lValueOf.longValue();
                Date date4 = this.f;
                date4.getClass();
                long time2 = jLongValue - date4.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        public final boolean e(t22 t22Var) {
            return (t22Var.d("If-Modified-Since") == null && t22Var.d("If-None-Match") == null) ? false : true;
        }

        public final boolean f() {
            h32 h32Var = this.c;
            h32Var.getClass();
            return h32Var.b().d() == -1 && this.h == null;
        }
    }

    public cp(t22 t22Var, h32 h32Var) {
        this.a = t22Var;
        this.b = h32Var;
    }

    public final h32 a() {
        return this.b;
    }

    public final t22 b() {
        return this.a;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean a(h32 h32Var, t22 t22Var) {
            h32Var.getClass();
            t22Var.getClass();
            int iE = h32Var.e();
            if (iE != 200 && iE != 410 && iE != 414 && iE != 501 && iE != 203 && iE != 204) {
                if (iE == 307) {
                    if (h32.k(h32Var, "Expires", null, 2, null) == null && h32Var.b().d() == -1 && !h32Var.b().c() && !h32Var.b().b()) {
                        return false;
                    }
                } else if (iE != 308 && iE != 404 && iE != 405) {
                    switch (iE) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (h32Var.b().i() || t22Var.b().i()) ? false : true;
        }

        public a() {
        }
    }
}
