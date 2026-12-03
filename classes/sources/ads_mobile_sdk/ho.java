package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ho implements defpackage.v14 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final defpackage.lo1 e;
    public final int f;
    public final int g;
    public final float h;
    public final boolean i;
    public final Double j;

    public ho(int i, boolean z, boolean z2, int i2, defpackage.lo1 lo1Var, int i3, int i4, float f, boolean z3, Double d) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = lo1Var;
        this.f = i3;
        this.g = i4;
        this.h = f;
        this.i = z3;
        this.j = d;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        signals.V = this.a;
        signals.W = this.b;
        signals.X = this.c;
        signals.Y = this.d;
        defpackage.lo1 lo1Var = this.e;
        if (lo1Var != null) {
            signals.Z = (Integer) lo1Var.c();
            signals.a0 = (Integer) lo1Var.d();
        }
        signals.c0 = this.f;
        signals.d0 = this.g;
        signals.e0 = this.h;
        signals.f0 = this.i;
        signals.b0 = this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ho)) {
            return false;
        }
        ho hoVar = (ho) obj;
        return this.a == hoVar.a && this.b == hoVar.b && this.c == hoVar.c && this.d == hoVar.d && vz0.a(this.e, hoVar.e) && this.f == hoVar.f && this.g == hoVar.g && Float.compare(this.h, hoVar.h) == 0 && this.i == hoVar.i && vz0.a(this.j, hoVar.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        boolean z = this.b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.c;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int iA = ud4.a(this.d, (i2 + i3) * 31, 31);
        defpackage.lo1 lo1Var = this.e;
        int iHashCode2 = (Float.hashCode(this.h) + ud4.a(this.g, ud4.a(this.f, (iA + (lo1Var == null ? 0 : lo1Var.hashCode())) * 31, 31), 31)) * 31;
        boolean z3 = this.i;
        int i4 = (iHashCode2 + (z3 ? 1 : z3 ? 1 : 0)) * 31;
        Double d = this.j;
        return i4 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "AudioSignal(audioMode=" + this.a + ", isMusicActive=" + this.b + ", isSpeakerPhoneOn=" + this.c + ", musicVolume=" + this.d + ", minMaxMusicVolume=" + this.e + ", ringerMode=" + this.f + ", ringerVolume=" + this.g + ", appVolume=" + this.h + ", isAppMuted=" + this.i + ", musicVolumePercent=" + this.j + ")";
    }
}
