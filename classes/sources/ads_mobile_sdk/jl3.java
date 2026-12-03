package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.DeviceSignals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import defpackage.ud4;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jl3 implements defpackage.v14 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final List h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final long m;
    public final boolean n;
    public final String o;
    public final boolean p;
    public final int q;
    public final String r;
    public final boolean s;
    public final boolean t;

    public jl3(boolean z, boolean z2, String str, String str2, boolean z3, boolean z4, String str3, List list, String str4, String str5, String str6, String str7, long j, boolean z5, String str8, boolean z6, int i, String str9, boolean z7, boolean z8) {
        str.getClass();
        str3.getClass();
        list.getClass();
        str6.getClass();
        str7.getClass();
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
        this.e = z3;
        this.f = z4;
        this.g = str3;
        this.h = list;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = j;
        this.n = z5;
        this.o = str8;
        this.p = z6;
        this.q = i;
        this.r = str9;
        this.s = z7;
        this.t = z8;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        signals.S0 = Boolean.valueOf(this.a);
        signals.T0 = Boolean.valueOf(this.b);
        signals.U0 = this.c;
        signals.V0 = this.d;
        signals.W0 = Boolean.valueOf(this.e);
        signals.X0 = this.f;
        String str = this.g;
        signals.Y0 = str;
        defpackage.wx3 wx3Var = o21.f;
        signals.Z0 = defpackage.wx3.f(str, this.c);
        signals.a1.addAll(this.h);
        signals.b1 = this.i;
        signals.c1 = this.j;
        signals.d1 = this.k;
        DeviceSignals deviceSignals = signals.g0;
        deviceSignals.g = this.l;
        deviceSignals.h = Long.valueOf(this.m);
        signals.g0.b.a = Boolean.valueOf(this.n);
        signals.g0.f.a = this.o;
        if (this.p) {
            signals.e1 = Boolean.TRUE;
        }
        signals.f1 = Integer.valueOf(this.q);
        signals.g1 = this.r;
        signals.m1 = Boolean.valueOf(this.s);
        signals.P1 = Integer.valueOf(this.t ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl3)) {
            return false;
        }
        jl3 jl3Var = (jl3) obj;
        return this.a == jl3Var.a && this.b == jl3Var.b && vz0.a(this.c, jl3Var.c) && vz0.a(this.d, jl3Var.d) && this.e == jl3Var.e && this.f == jl3Var.f && vz0.a(this.g, jl3Var.g) && vz0.a(this.h, jl3Var.h) && vz0.a(this.i, jl3Var.i) && vz0.a(this.j, jl3Var.j) && vz0.a(this.k, jl3Var.k) && vz0.a(this.l, jl3Var.l) && this.m == jl3Var.m && this.n == jl3Var.n && vz0.a(this.o, jl3Var.o) && this.p == jl3Var.p && this.q == jl3Var.q && vz0.a(this.r, jl3Var.r) && this.s == jl3Var.s && this.t == jl3Var.t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v30, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean] */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r3 = this.b;
        int i2 = r3;
        if (r3 != 0) {
            i2 = 1;
        }
        int iA = defpackage.r14.a(this.c, (i + i2) * 31, 31);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        ?? r32 = this.e;
        int i3 = r32;
        if (r32 != 0) {
            i3 = 1;
        }
        int i4 = (iHashCode + i3) * 31;
        ?? r33 = this.f;
        int i5 = r33;
        if (r33 != 0) {
            i5 = 1;
        }
        int iA2 = defpackage.eq3.a(this.h, defpackage.r14.a(this.g, (i4 + i5) * 31, 31), 31);
        String str2 = this.i;
        int iHashCode2 = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode3 = (Long.hashCode(this.m) + defpackage.r14.a(this.l, defpackage.r14.a(this.k, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31)) * 31;
        ?? r02 = this.n;
        int i6 = r02;
        if (r02 != 0) {
            i6 = 1;
        }
        int i7 = (iHashCode3 + i6) * 31;
        String str4 = this.o;
        int iHashCode4 = (i7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ?? r03 = this.p;
        int i8 = r03;
        if (r03 != 0) {
            i8 = 1;
        }
        int iA3 = ud4.a(this.q, (iHashCode4 + i8) * 31, 31);
        String str5 = this.r;
        int iHashCode5 = (iA3 + (str5 != null ? str5.hashCode() : 0)) * 31;
        ?? r34 = this.s;
        int i9 = r34;
        if (r34 != 0) {
            i9 = 1;
        }
        int i10 = (iHashCode5 + i9) * 31;
        boolean z2 = this.t;
        return i10 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public final String toString() {
        return "StaticDeviceSignal(canOpenGeo=" + this.a + ", canOpenHttp=" + this.b + ", countryCode=" + this.c + ", deviceCountryCode=" + this.d + ", isEmulator=" + this.e + ", isLatchskyDevice=" + this.f + ", languageCode=" + this.g + ", languageCodeList=" + this.h + ", deviceLanguageCode=" + this.i + ", marketVersion=" + this.j + ", submodel=" + this.k + ", buildName=" + this.l + ", remainingDataPartitionSpaceKilobytes=" + this.m + ", isDefaultBrowserCustomTabsCapable=" + this.n + ", playStoreVersion=" + this.o + ", isBattlestarDevice=" + this.p + ", buildApiLevel=" + this.q + ", osVersion=" + this.r + ", isTransparentBackgroundSupported=" + this.s + ", isHsdpSupported=" + this.t + ")";
    }
}
