package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzgz {
    public final zzhr a;
    public final zzgc b;
    public volatile zzfp c;
    public volatile zzhr d;
    public volatile boolean e;

    public zzgz(zzhr zzhrVar) {
        if (zzhrVar == null) {
            kn.a("message cannot be null");
            throw null;
        }
        this.d = zzhrVar;
        this.a = zzhrVar.r();
        zzgc zzgcVar = zzgc.b;
        int i = zzfc.a;
        this.b = zzgc.b;
        this.c = null;
        this.e = false;
    }

    public final int a() {
        return this.c != null ? this.c.f() : this.d.p();
    }

    public final zzfp b() {
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c != null) {
                    return this.c;
                }
                this.c = this.d.w();
                return this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzhr c() {
        try {
            return this.d;
        } catch (zzhb unused) {
            zzgc.b();
            return this.a;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgz)) {
            return c().equals(obj);
        }
        zzgz zzgzVar = (zzgz) obj;
        if (this.c == null || zzgzVar.c == null || this.b != zzgzVar.b || !this.c.equals(zzgzVar.c)) {
            return c().equals(zzgzVar.c());
        }
        return true;
    }

    public final int hashCode() {
        return c().hashCode();
    }

    public final String toString() {
        return c().toString();
    }
}
