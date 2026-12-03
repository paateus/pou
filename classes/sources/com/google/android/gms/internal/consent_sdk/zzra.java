package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class zzra {
    public volatile zzrq a;
    public volatile zzpm b;
    public volatile boolean c;

    public final int a() {
        if (this.b != null) {
            return ((zzpk) this.b).c.length;
        }
        if (this.a != null) {
            return this.a.p();
        }
        return 0;
    }

    public final zzpm b() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b != null) {
                    return this.b;
                }
                if (this.a == null) {
                    this.b = zzpm.b;
                } else {
                    this.b = this.a.o();
                }
                return this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzrq c(zzrq zzrqVar) {
        zzrq zzrqVar2 = this.a;
        this.b = null;
        this.a = zzrqVar;
        return zzrqVar2;
    }

    public final void d(zzrq zzrqVar) {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            if (this.a != null) {
                return;
            }
            try {
                this.a = zzrqVar;
                this.b = zzpm.b;
            } catch (zzqu unused) {
                this.c = true;
                this.a = zzrqVar;
                this.b = zzpm.b;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzra)) {
            return false;
        }
        zzra zzraVar = (zzra) obj;
        zzrq zzrqVar = this.a;
        zzrq zzrqVar2 = zzraVar.a;
        if (zzrqVar == null && zzrqVar2 == null) {
            return b().equals(zzraVar.b());
        }
        if (zzrqVar != null && zzrqVar2 != null) {
            return zzrqVar.equals(zzrqVar2);
        }
        if (zzrqVar != null) {
            zzraVar.d(zzrqVar.r());
            return zzrqVar.equals(zzraVar.a);
        }
        d(zzrqVar2.r());
        return this.a.equals(zzrqVar2);
    }

    public int hashCode() {
        return 1;
    }
}
