package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.VideoOptionsSignal;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y22 implements defpackage.v14 {
    public final Integer a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final String e;
    public final Boolean f;
    public final Integer g;
    public final Boolean h;
    public final VideoOptions i;
    public final Boolean j;
    public final Integer k;
    public final Boolean l;
    public final Integer m;

    public y22(Integer num, List list, List list2, Boolean bool, String str, Boolean bool2, Integer num2, Boolean bool3, VideoOptions videoOptions, Boolean bool4, Integer num3, Boolean bool5, Integer num4) {
        this.a = num;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = str;
        this.f = bool2;
        this.g = num2;
        this.h = bool3;
        this.i = videoOptions;
        this.j = bool4;
        this.k = num3;
        this.l = bool5;
        this.m = num4;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        VideoOptionsSignal videoOptionsSignal;
        signals.getClass();
        signals.q1 = this.a;
        List<String> list = this.b;
        if (list != null) {
            signals.r1 = list;
        }
        signals.s1 = this.c;
        signals.t1 = this.d;
        signals.u1 = this.e;
        signals.v1 = this.f;
        signals.x1 = this.g;
        signals.y1 = this.h;
        VideoOptions videoOptions = this.i;
        if (videoOptions != null) {
            videoOptionsSignal = new VideoOptionsSignal(videoOptions.c(), videoOptions.a(), videoOptions.b());
        } else {
            videoOptionsSignal = null;
        }
        signals.z1 = videoOptionsSignal;
        signals.A1 = this.j;
        signals.B1 = this.k;
        signals.J1 = this.l;
        signals.Z1 = this.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y22)) {
            return false;
        }
        y22 y22Var = (y22) obj;
        return vz0.a(this.a, y22Var.a) && vz0.a(this.b, y22Var.b) && vz0.a(this.c, y22Var.c) && vz0.a(this.d, y22Var.d) && vz0.a(this.e, y22Var.e) && vz0.a(this.f, y22Var.f) && vz0.a(this.g, y22Var.g) && vz0.a(this.h, y22Var.h) && vz0.a(this.i, y22Var.i) && vz0.a(this.j, y22Var.j) && vz0.a(this.k, y22Var.k) && vz0.a(this.l, y22Var.l) && vz0.a(this.m, y22Var.m);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.f;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool3 = this.h;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        VideoOptions videoOptions = this.i;
        int iHashCode9 = (iHashCode8 + (videoOptions == null ? 0 : videoOptions.hashCode())) * 31;
        Boolean bool4 = this.j;
        int iHashCode10 = (iHashCode9 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num3 = this.k;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool5 = this.l;
        int iHashCode12 = (iHashCode11 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num4 = this.m;
        return iHashCode12 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        return "NativeAdSignal(nativeVersion=" + this.a + ", nativeTemplateIds=" + this.b + ", nativeCustomTemplates=" + this.c + ", enableNativeMediaOrientation=" + this.d + ", nativeMediaOrientation=" + this.e + ", customMuteThisAdRequested=" + this.f + ", customClickGestureDirection=" + this.g + ", customClickGestureAllowTaps=" + this.h + ", videoOptions=" + this.i + ", isImageLoadingDisabled=" + this.j + ", adChoicesPlacement=" + this.k + ", usesMediaView=" + this.l + ", numberOfAdsRequested=" + this.m + ")";
    }
}
