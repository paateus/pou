package ads_mobile_sdk;

import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.rewarded.ServerSideVerificationOptions;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uh2 {
    public final String a;
    public final j53 b;
    public final AdChoicesPlacement c;
    public final AdRequest d;
    public final AdSize e;
    public final boolean f;
    public final List g;
    public final boolean h;
    public final NativeAd.NativeMediaAspectRatio i;
    public final ServerSideVerificationOptions j;
    public final VideoOptions k;
    public final String l;
    public final boolean m;
    public final ImageView.ScaleType n;
    public final int o;

    public uh2(String str, j53 j53Var, AdChoicesPlacement adChoicesPlacement, AdRequest adRequest, AdSize adSize, boolean z, List list, boolean z2, NativeAd.NativeMediaAspectRatio nativeMediaAspectRatio, ServerSideVerificationOptions serverSideVerificationOptions, VideoOptions videoOptions, String str2, boolean z3, ImageView.ScaleType scaleType, int i) {
        str.getClass();
        j53Var.getClass();
        adChoicesPlacement.getClass();
        adSize.getClass();
        nativeMediaAspectRatio.getClass();
        str2.getClass();
        scaleType.getClass();
        this.a = str;
        this.b = j53Var;
        this.c = adChoicesPlacement;
        this.d = adRequest;
        this.e = adSize;
        this.f = z;
        this.g = list;
        this.h = z2;
        this.i = nativeMediaAspectRatio;
        this.j = serverSideVerificationOptions;
        this.k = videoOptions;
        this.l = str2;
        this.m = z3;
        this.n = scaleType;
        this.o = i;
    }

    public final String a() {
        return this.a;
    }

    public final ServerSideVerificationOptions b() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh2)) {
            return false;
        }
        uh2 uh2Var = (uh2) obj;
        return vz0.a(this.a, uh2Var.a) && this.b == uh2Var.b && this.c == uh2Var.c && vz0.a(this.d, uh2Var.d) && vz0.a(this.e, uh2Var.e) && this.f == uh2Var.f && vz0.a(this.g, uh2Var.g) && this.h == uh2Var.h && this.i == uh2Var.i && vz0.a(this.j, uh2Var.j) && vz0.a(this.k, uh2Var.k) && vz0.a(this.l, uh2Var.l) && this.m == uh2Var.m && this.n == uh2Var.n && this.o == uh2Var.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        AdRequest adRequest = this.d;
        int iHashCode2 = (this.e.hashCode() + ((iHashCode + (adRequest == null ? 0 : adRequest.hashCode())) * 31)) * 31;
        boolean z = this.f;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode2 + i) * 31;
        List list = this.g;
        int iHashCode3 = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        boolean z2 = this.h;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int iHashCode4 = (this.i.hashCode() + ((iHashCode3 + i3) * 31)) * 31;
        ServerSideVerificationOptions serverSideVerificationOptions = this.j;
        int iHashCode5 = (iHashCode4 + (serverSideVerificationOptions == null ? 0 : serverSideVerificationOptions.hashCode())) * 31;
        VideoOptions videoOptions = this.k;
        int iA = defpackage.r14.a(this.l, (iHashCode5 + (videoOptions != null ? videoOptions.hashCode() : 0)) * 31, 31);
        boolean z3 = this.m;
        return Integer.hashCode(this.o) + ((this.n.hashCode() + ((iA + (z3 ? 1 : z3 ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "OutOfContextTestingConfiguration(adUnitId=" + this.a + ", format=" + this.b + ", adChoicesPosition=" + this.c + ", adRequest=" + this.d + ", adSize=" + this.e + ", customMuteThisAd=" + this.f + ", customNativeTemplates=" + this.g + ", isImageLoadingDisabled=" + this.h + ", mediaAspectRatio=" + this.i + ", serverSideVerificationOptions=" + this.j + ", videoOptions=" + this.k + ", bannerPosition=" + this.l + ", isImmersiveMode=" + this.m + ", imageScaleType=" + this.n + ", widthConstraint=" + this.o + ")";
    }
}
