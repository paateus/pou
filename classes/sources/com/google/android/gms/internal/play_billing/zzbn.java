package com.google.android.gms.internal.play_billing;

import defpackage.cl3;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbn {
    public final zzbq a;
    public boolean b;
    public long c;
    public long d;

    public zzbn(zzbq zzbqVar) {
        zzbl.c(zzbqVar, "ticker");
        this.a = zzbqVar;
    }

    public static zzbn b(zzbq zzbqVar) {
        zzbn zzbnVar = new zzbn(zzbqVar);
        zzbnVar.e();
        return zzbnVar;
    }

    public static zzbn c(zzbq zzbqVar) {
        return new zzbn(zzbqVar);
    }

    public final long a(TimeUnit timeUnit) {
        return timeUnit.convert(h(), TimeUnit.NANOSECONDS);
    }

    public final zzbn d() {
        this.c = 0L;
        this.b = false;
        return this;
    }

    public final zzbn e() {
        zzbl.e(!this.b, "This stopwatch is already running.");
        this.b = true;
        this.d = this.a.a();
        return this;
    }

    public final zzbn f() {
        long jA = this.a.a();
        zzbl.e(this.b, "This stopwatch is already stopped.");
        this.b = false;
        this.c += jA - this.d;
        return this;
    }

    public final boolean g() {
        return this.b;
    }

    public final long h() {
        return this.b ? (this.a.a() - this.d) + this.c : this.c;
    }

    public final String toString() {
        String str;
        long jH = h();
        TimeUnit timeUnit = jH / 86400000000000L > 0 ? TimeUnit.DAYS : jH / 3600000000000L > 0 ? TimeUnit.HOURS : jH / 60000000000L > 0 ? TimeUnit.MINUTES : jH / 1000000000 > 0 ? TimeUnit.SECONDS : jH / 1000000 > 0 ? TimeUnit.MILLISECONDS : jH / 1000 > 0 ? TimeUnit.MICROSECONDS : TimeUnit.NANOSECONDS;
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jH / r2.convert(1L, timeUnit)));
        switch (zzbm.a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "\u03bcs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                cl3.a();
                return null;
        }
        return str2 + " " + str;
    }

    public zzbn() {
        this.a = zzbq.b();
    }
}
