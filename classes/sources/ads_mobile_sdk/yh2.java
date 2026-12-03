package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yh2 implements defpackage.v14 {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    public yh2(String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, String str8) {
        str.getClass();
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        signals.x0 = this.a;
        signals.A0 = this.b;
        signals.y0 = this.c;
        signals.B0 = this.d;
        signals.K1 = this.e;
        signals.L1 = this.f;
        signals.z0 = this.g;
        signals.J0 = this.h;
        signals.K0 = this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh2)) {
            return false;
        }
        yh2 yh2Var = (yh2) obj;
        return vz0.a(this.a, yh2Var.a) && vz0.a(this.b, yh2Var.b) && vz0.a(this.c, yh2Var.c) && vz0.a(this.d, yh2Var.d) && vz0.a(this.e, yh2Var.e) && vz0.a(this.f, yh2Var.f) && vz0.a(this.g, yh2Var.g) && vz0.a(this.h, yh2Var.h) && vz0.a(this.i, yh2Var.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iA = defpackage.r14.a(this.g, (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.h;
        int iHashCode6 = (iA + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "PackageInfoSignal(packageName=" + this.a + ", versionName=" + this.b + ", versionCode=" + this.c + ", displayLabel=" + this.d + ", installerPackage=" + this.e + ", initiatorPackage=" + this.f + ", appName=" + this.g + ", appWebPropertyCode=" + this.h + ", applicationCode=" + this.i + ")";
    }
}
