package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AgeRestrictedTreatment;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import defpackage.ud4;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x8 implements defpackage.v14 {
    public final BaseRequest a;
    public final long b;
    public final RequestConfiguration.TagForChildDirectedTreatment c;
    public final RequestConfiguration.TagForUnderAgeOfConsent d;
    public final AgeRestrictedTreatment e;
    public final RequestConfiguration.MaxAdContentRating f;
    public final boolean g;
    public final j53 h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final ex0 l;
    public final long m;
    public final boolean n;
    public final boolean o;

    public x8(BaseRequest baseRequest, long j, RequestConfiguration.TagForChildDirectedTreatment tagForChildDirectedTreatment, RequestConfiguration.TagForUnderAgeOfConsent tagForUnderAgeOfConsent, AgeRestrictedTreatment ageRestrictedTreatment, RequestConfiguration.MaxAdContentRating maxAdContentRating, boolean z, j53 j53Var, int i, boolean z2, boolean z3, ex0 ex0Var, long j2, boolean z4, boolean z5) {
        baseRequest.getClass();
        tagForChildDirectedTreatment.getClass();
        tagForUnderAgeOfConsent.getClass();
        maxAdContentRating.getClass();
        j53Var.getClass();
        ex0Var.getClass();
        this.a = baseRequest;
        this.b = j;
        this.c = tagForChildDirectedTreatment;
        this.d = tagForUnderAgeOfConsent;
        this.e = ageRestrictedTreatment;
        this.f = maxAdContentRating;
        this.g = z;
        this.h = j53Var;
        this.i = i;
        this.j = z2;
        this.k = z3;
        this.l = ex0Var;
        this.m = j2;
        this.n = z4;
        this.o = z5;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        signals.r = this.b;
        signals.o = this.a.s();
        signals.H = this.a.u();
        if (!this.a.v().isEmpty() || !this.a.t().isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.a.v());
            if (!this.a.t().isEmpty()) {
                linkedHashMap.put("excl_cat", bw.c0(this.a.t(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null));
            }
            signals.J = linkedHashMap;
        }
        signals.p1 = this.a.w();
        if (!this.a.x().isEmpty()) {
            signals.s = new ArrayList<>(this.a.x());
        }
        if (!this.a.y().isEmpty()) {
            signals.I = bw.z0(this.a.y());
        }
        signals.G = this.a.A();
        signals.K = this.a.B();
        signals.B = this.c.d() == 1 ? 1 : 0;
        signals.L = this.d.d() == 1 ? 1 : 0;
        AgeRestrictedTreatment ageRestrictedTreatment = this.e;
        if (ageRestrictedTreatment != null) {
            signals.C = Integer.valueOf(ageRestrictedTreatment.d());
        }
        if (this.f.e().length() > 0) {
            signals.M = this.f.e();
        }
        signals.E = this.g;
        signals.O1 = Integer.valueOf(this.i);
        j53 j53Var = this.h;
        if (j53Var == j53.j) {
            signals.p = Boolean.TRUE;
        }
        if (j53Var == j53.k) {
            signals.q = Boolean.TRUE;
        }
        signals.F = this.j;
        if (this.k) {
            signals.R1 = Boolean.TRUE;
        }
        ex0 ex0Var = this.l;
        ex0Var.getClass();
        Boolean bool = Boolean.FALSE;
        ir irVar = yr.b;
        if (((Boolean) ex0Var.a("gads:enable_time_since_sdk_init:enabled", bool, irVar)).booleanValue()) {
            signals.b(Long.valueOf(this.m));
        }
        if (this.n) {
            signals.e();
        }
        if (this.o) {
            defpackage.cj3 cj3Var = this.l.v;
            cj3Var.getClass();
            Boolean bool2 = Boolean.TRUE;
            if (((Boolean) cj3Var.a("gads:pc:enabled", bool2, irVar)).booleanValue()) {
                signals.j2 = bool2;
            }
        }
        ex0 ex0Var2 = this.l;
        ex0Var2.getClass();
        Boolean bool3 = Boolean.TRUE;
        if (((Boolean) ex0Var2.a("gads:cpaf:enabled", bool3, irVar)).booleanValue()) {
            BaseRequest baseRequest = this.a;
            if ((baseRequest instanceof AppOpenAdRequest) && ((AppOpenAdRequest) baseRequest).D()) {
                signals.k2 = bool3;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x8)) {
            return false;
        }
        x8 x8Var = (x8) obj;
        return vz0.a(this.a, x8Var.a) && this.b == x8Var.b && this.c == x8Var.c && this.d == x8Var.d && this.e == x8Var.e && this.f == x8Var.f && this.g == x8Var.g && this.h == x8Var.h && this.i == x8Var.i && this.j == x8Var.j && this.k == x8Var.k && vz0.a(this.l, x8Var.l) && this.m == x8Var.m && this.n == x8Var.n && this.o == x8Var.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((Long.hashCode(this.b) + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        AgeRestrictedTreatment ageRestrictedTreatment = this.e;
        int iHashCode2 = (this.f.hashCode() + ((iHashCode + (ageRestrictedTreatment == null ? 0 : ageRestrictedTreatment.hashCode())) * 31)) * 31;
        boolean z = this.g;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iA = ud4.a(this.i, (this.h.hashCode() + ((iHashCode2 + i) * 31)) * 31, 31);
        boolean z2 = this.j;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int i3 = (iA + i2) * 31;
        boolean z3 = this.k;
        int i4 = z3;
        if (z3 != 0) {
            i4 = 1;
        }
        int iHashCode3 = (Long.hashCode(this.m) + ((this.l.hashCode() + ((i3 + i4) * 31)) * 31)) * 31;
        boolean z4 = this.n;
        int i5 = z4;
        if (z4 != 0) {
            i5 = 1;
        }
        int i6 = (iHashCode3 + i5) * 31;
        boolean z5 = this.o;
        return i6 + (z5 ? 1 : z5 ? 1 : 0);
    }

    public final String toString() {
        return "AdRequestSignal(adRequest=" + this.a + ", timestamp=" + this.b + ", tfcd=" + this.c + ", tfuac=" + this.d + ", ageRestrictedTreatment=" + this.e + ", maxAdContentRating=" + this.f + ", isTestRequest=" + this.g + ", requestType=" + this.h + ", publisherPrivacyPersonalizationState=" + this.i + ", manualImpressionsRequested=" + this.j + ", isPrefetchRequest=" + this.k + ", flags=" + this.l + ", timeSinceSdkInitMs=" + this.m + ", isS2SRecursiveRequest=" + this.n + ", isPersistentCacheFillRequest=" + this.o + ")";
    }
}
