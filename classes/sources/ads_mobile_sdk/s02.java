package ads_mobile_sdk;

import android.os.Bundle;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.VideoController;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s02 {
    public int a;
    public q02 b;
    public String c;
    public final Map d;
    public Double e;
    public km1 f;
    public km1 g;
    public ak1 h;
    public final Map i;
    public r31 j;
    public View k;
    public q41 l;
    public VideoController m;
    public dg2 n;
    public o50 o;
    public final List p;
    public hm1 q;
    public Bundle r;
    public float s;
    public View t;
    public AdChoicesPlacement u;
    public String v;
    public JsonObject w;

    public s02(int i, q02 q02Var, String str, Map map, Double d, km1 km1Var, km1 km1Var2, ak1 ak1Var, Map map2, r31 r31Var, View view, q41 q41Var, VideoController videoController, dg2 dg2Var, o50 o50Var, List list, hm1 hm1Var, Bundle bundle, float f, View view2, AdChoicesPlacement adChoicesPlacement, String str2, JsonObject jsonObject) {
        map.getClass();
        map2.getClass();
        list.getClass();
        bundle.getClass();
        this.a = i;
        this.b = q02Var;
        this.c = str;
        this.d = map;
        this.e = d;
        this.f = km1Var;
        this.g = km1Var2;
        this.h = ak1Var;
        this.i = map2;
        this.j = r31Var;
        this.k = view;
        this.l = q41Var;
        this.m = videoController;
        this.n = dg2Var;
        this.o = o50Var;
        this.p = list;
        this.q = hm1Var;
        this.r = bundle;
        this.s = f;
        this.t = view2;
        this.u = adChoicesPlacement;
        this.v = str2;
        this.w = jsonObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s02)) {
            return false;
        }
        s02 s02Var = (s02) obj;
        return this.a == s02Var.a && this.b == s02Var.b && vz0.a(this.c, s02Var.c) && vz0.a(this.d, s02Var.d) && vz0.a(this.e, s02Var.e) && vz0.a(this.f, s02Var.f) && vz0.a(this.g, s02Var.g) && vz0.a(this.h, s02Var.h) && vz0.a(this.i, s02Var.i) && vz0.a(this.j, s02Var.j) && vz0.a(this.k, s02Var.k) && vz0.a(this.l, s02Var.l) && vz0.a(this.m, s02Var.m) && vz0.a(this.n, s02Var.n) && vz0.a(this.o, s02Var.o) && vz0.a(this.p, s02Var.p) && vz0.a(this.q, s02Var.q) && vz0.a(this.r, s02Var.r) && Float.compare(this.s, s02Var.s) == 0 && vz0.a(this.t, s02Var.t) && this.u == s02Var.u && vz0.a(this.v, s02Var.v) && vz0.a(this.w, s02Var.w);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        q02 q02Var = this.b;
        int iHashCode2 = (iHashCode + (q02Var == null ? 0 : q02Var.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Double d = this.e;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        km1 km1Var = this.f;
        int iHashCode5 = (iHashCode4 + (km1Var == null ? 0 : km1Var.hashCode())) * 31;
        km1 km1Var2 = this.g;
        int iHashCode6 = (iHashCode5 + (km1Var2 == null ? 0 : km1Var2.hashCode())) * 31;
        ak1 ak1Var = this.h;
        int iHashCode7 = (this.i.hashCode() + ((iHashCode6 + (ak1Var == null ? 0 : ak1Var.hashCode())) * 31)) * 31;
        r31 r31Var = this.j;
        int iHashCode8 = (iHashCode7 + (r31Var == null ? 0 : r31Var.hashCode())) * 31;
        View view = this.k;
        int iHashCode9 = (iHashCode8 + (view == null ? 0 : view.hashCode())) * 31;
        q41 q41Var = this.l;
        int iHashCode10 = (iHashCode9 + (q41Var == null ? 0 : q41Var.hashCode())) * 31;
        VideoController videoController = this.m;
        int iHashCode11 = (iHashCode10 + (videoController == null ? 0 : videoController.hashCode())) * 31;
        dg2 dg2Var = this.n;
        int iHashCode12 = (iHashCode11 + (dg2Var == null ? 0 : dg2Var.hashCode())) * 31;
        o50 o50Var = this.o;
        int iA = defpackage.eq3.a(this.p, (iHashCode12 + (o50Var == null ? 0 : o50Var.hashCode())) * 31, 31);
        hm1 hm1Var = this.q;
        int iHashCode13 = (Float.hashCode(this.s) + ((this.r.hashCode() + ((iA + (hm1Var == null ? 0 : hm1Var.hashCode())) * 31)) * 31)) * 31;
        View view2 = this.t;
        int iHashCode14 = (iHashCode13 + (view2 == null ? 0 : view2.hashCode())) * 31;
        AdChoicesPlacement adChoicesPlacement = this.u;
        int iHashCode15 = (iHashCode14 + (adChoicesPlacement == null ? 0 : adChoicesPlacement.hashCode())) * 31;
        String str2 = this.v;
        int iHashCode16 = (iHashCode15 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.w;
        return iHashCode16 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        return "NativeAdAssets(templateId=" + this.a + ", nativeAdType=" + this.b + ", customTemplateId=" + this.c + ", stringAssets=" + this.d + ", starRating=" + this.e + ", image=" + this.f + ", icon=" + this.g + ", attributionInfo=" + this.h + ", customImageAssets=" + this.i + ", mediaWebView=" + this.j + ", mediaView=" + this.k + ", gmaWebViewVideoController=" + this.l + ", videoController=" + this.m + ", omidSettings=" + this.n + ", omidDisplayWebView=" + this.o + ", muteThisAdReasons=" + this.p + ", defaultMuteThisAdReason=" + this.q + ", extras=" + this.r + ", mediaContentAspectRatio=" + this.s + ", adChoicesContent=" + this.t + ", pubProvidedAttributionInfoPlacement=" + this.u + ", watermark=" + this.v + ", adSpecificResponseInfoExtras=" + this.w + ")";
    }

    public /* synthetic */ s02() {
        this(-1, null, null, new LinkedHashMap(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, new ArrayList(), null, new Bundle(), 0.0f, null, null, null, null);
    }
}
