package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.android.libraries.ads.mobile.sdk.rewarded.ServerSideVerificationOptions;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import defpackage.ja4;
import defpackage.kh3;
import defpackage.o54;
import defpackage.ob4;
import defpackage.y24;
import defpackage.yl3;
import defpackage.z94;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vh2 implements o54 {
    public final sh2 a;
    public final z94 b;
    public final ex0 c;
    public final Gson d;
    public final k32 e;
    public final Context f;

    public vh2(sh2 sh2Var, z94 z94Var, ex0 ex0Var, Gson gson, k32 k32Var, Context context) {
        sh2Var.getClass();
        z94Var.getClass();
        ex0Var.getClass();
        gson.getClass();
        k32Var.getClass();
        context.getClass();
        this.a = sh2Var;
        this.b = z94Var;
        this.c = ex0Var;
        this.d = gson;
        this.e = k32Var;
        this.f = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
    
        if (r1.equals("INLINE_ADAPTIVE_PORTRAIT") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        r6 = r17;
        r5 = "INLINE_ADAPTIVE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r1.equals("LARGE_ANCHORED_ADAPTIVE_LANDSCAPE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (r1.equals("ANCHORED_ADAPTIVE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
    
        if (r1.equals("LARGE_ANCHORED_ADAPTIVE_PORTRAIT") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
        if (r1.equals("LARGE_ANCHORED_ADAPTIVE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
    
        if (r1.equals("FIXED") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a2, code lost:
    
        if (r1.equals("ANCHORED_ADAPTIVE_LANDSCAPE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ac, code lost:
    
        if (r1.equals("INLINE_ADAPTIVE_MAX_HEIGHT") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b0, code lost:
    
        if (r17 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b2, code lost:
    
        if (r16 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b9, code lost:
    
        if (vz0.a(r1, "FIXED") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c8, code lost:
    
        return new com.google.android.libraries.ads.mobile.sdk.banner.AdSize(r17.intValue(), r16.intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d7, code lost:
    
        return com.google.android.libraries.ads.mobile.sdk.banner.AdSize.g.f(r17.intValue(), r16.intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d8, code lost:
    
        r0 = r19.b;
        r3 = new java.lang.NumberFormatException("Width (" + r2 + ") or height (" + r5 + ") is not a number.");
        r2 = new java.lang.StringBuilder("Failed to create ");
        r2.append(r1);
        r2.append(" ad size.");
        ((ads_mobile_sdk.as3) r0).a(r2.toString(), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010c, code lost:
    
        return com.google.android.libraries.ads.mobile.sdk.banner.AdSize.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0111, code lost:
    
        if (r1.equals("INLINE_ADAPTIVE_LANDSCAPE") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0118, code lost:
    
        if (r1.equals("ANCHORED_ADAPTIVE_PORTRAIT") == false) goto L64;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AdSize a(Map map) {
        String str = (String) map.get("width");
        Integer numQ = str != null ? zr2.q(str) : null;
        String str2 = (String) map.get("height");
        Integer numQ2 = str2 != null ? zr2.q(str2) : null;
        String str3 = (String) map.get("bannerType");
        if (str3 == null) {
            str3 = "FIXED";
        }
        Integer num = numQ2;
        Integer num2 = numQ;
        switch (str3.hashCode()) {
            case -1923105444:
                Object obj = "INLINE_ADAPTIVE";
                if (str3.equals(obj)) {
                    Integer num3 = num2;
                    if (num3 == null) {
                        ((as3) this.b).a("Failed to create " + str3 + " ad size.", (Throwable) new NumberFormatException("Width (" + str + ") is not a number."));
                        return AdSize.h;
                    }
                    switch (str3.hashCode()) {
                        case -1923105444:
                            if (str3.equals(obj)) {
                                return AdSize.g.e(this.f, num3.intValue());
                            }
                            break;
                        case -1674187303:
                            if (str3.equals("ANCHORED_ADAPTIVE_PORTRAIT")) {
                                return AdSize.g.l(this.f, num3.intValue());
                            }
                            break;
                        case -1620658312:
                            if (str3.equals("INLINE_ADAPTIVE_LANDSCAPE")) {
                                return AdSize.g.h(this.f, num3.intValue());
                            }
                            break;
                        case -61994979:
                            if (str3.equals("ANCHORED_ADAPTIVE_LANDSCAPE")) {
                                return AdSize.g.g(this.f, num3.intValue());
                            }
                            break;
                        case 330163229:
                            if (str3.equals("LARGE_ANCHORED_ADAPTIVE")) {
                                return AdSize.g.i(this.f, num3.intValue());
                            }
                            break;
                        case 864504189:
                            if (str3.equals("LARGE_ANCHORED_ADAPTIVE_PORTRAIT")) {
                                return AdSize.g.k(this.f, num3.intValue());
                            }
                            break;
                        case 1024436289:
                            if (str3.equals("ANCHORED_ADAPTIVE")) {
                                return AdSize.g.d(this.f, num3.intValue());
                            }
                            break;
                        case 1877763870:
                            if (str3.equals("INLINE_ADAPTIVE_PORTRAIT")) {
                                return AdSize.g.m(this.f, num3.intValue());
                            }
                            break;
                    }
                    return AdSize.g.j(this.f, num3.intValue());
                }
                ((as3) this.b).a("Failed to parse OOCT ad size.", (Throwable) new IllegalArgumentException("Unsupported banner type: " + str3 + " width: " + num2 + ", height: " + num));
                return AdSize.h;
            case -1674187303:
                break;
            case -1620658312:
                break;
            case -769127611:
                break;
            case -61994979:
                break;
            case 66907988:
                break;
            case 66994602:
                if (str3.equals("FLUID")) {
                    return AdSize.m;
                }
                ((as3) this.b).a("Failed to parse OOCT ad size.", (Throwable) new IllegalArgumentException("Unsupported banner type: " + str3 + " width: " + num2 + ", height: " + num));
                return AdSize.h;
            case 330163229:
                break;
            case 864504189:
                break;
            case 1024436289:
                break;
            case 1328029945:
                break;
            case 1877763870:
                break;
            default:
                ((as3) this.b).a("Failed to parse OOCT ad size.", (Throwable) new IllegalArgumentException("Unsupported banner type: " + str3 + " width: " + num2 + ", height: " + num));
                return AdSize.h;
        }
    }

    public final ja4 b(Map map) {
        AdSize adSize;
        NativeAd.NativeMediaAspectRatio nativeMediaAspectRatio;
        AdRequest adRequest;
        boolean z;
        boolean zA;
        VideoOptions videoOptions;
        boolean z2;
        Integer numQ;
        VideoOptions videoOptionsA;
        String str;
        String str2 = (String) map.get("adUnitId");
        if (str2 == null || es2.f0(str2)) {
            return new m01("No OOCT ad unit ID specified.");
        }
        String str3 = (String) map.get("format");
        if (str3 != null) {
            j53.b.getClass();
            j53 j53VarA = defpackage.aq3.a(str3);
            if (j53VarA != null) {
                if (j53VarA == j53.d) {
                    return new m01("No OOCT format specified.");
                }
                AdSize adSize2 = AdSize.h;
                NativeAd.NativeMediaAspectRatio nativeMediaAspectRatio2 = NativeAd.NativeMediaAspectRatio.a;
                AdChoicesPlacement adChoicesPlacementA = AdChoicesPlacement.c;
                ImageView.ScaleType scaleTypeValueOf = ImageView.ScaleType.CENTER_INSIDE;
                String str4 = (String) map.get("serverSideVerificationUserId");
                ServerSideVerificationOptions serverSideVerificationOptions = (str4 == null || (str = (String) map.get("serverSideVerificationRewardString")) == null) ? null : new ServerSideVerificationOptions(str4, str);
                if (this.c.k0()) {
                    Object obj = map.get("adUnitId");
                    obj.getClass();
                    AdRequest.Builder builder = new AdRequest.Builder((String) obj);
                    String str5 = (String) map.get("keywords");
                    if (str5 != null) {
                        Iterator it = a(str5, "keywords").iterator();
                        while (it.hasNext()) {
                            builder.c((String) it.next());
                        }
                    }
                    Bundle bundle = new Bundle();
                    String str6 = (String) map.get("networkExtras");
                    if (str6 != null) {
                        try {
                            bundle.putAll(ds1.a(str6));
                        } catch (JsonSyntaxException e) {
                            ((as3) this.b).a("Failed to parse OOCT network extras.", e);
                        }
                    }
                    bundle.putString("request_origin", "inspector_ooct");
                    builder.s(bundle);
                    String str7 = (String) map.get("customTargeting");
                    if (str7 != null) {
                        try {
                            for (Map.Entry entry : ((JsonObject) this.d.fromJson(str7, JsonObject.class)).entrySet()) {
                                entry.getClass();
                                String str8 = (String) entry.getKey();
                                JsonElement jsonElement = (JsonElement) entry.getValue();
                                if (jsonElement.w() && jsonElement.k().E()) {
                                    str8.getClass();
                                    String strR = jsonElement.k().r();
                                    strR.getClass();
                                    builder.p(str8, strR);
                                }
                            }
                        } catch (JsonSyntaxException e2) {
                            ((as3) this.b).a("Failed to parse OOCT custom targeting.", e2);
                        }
                    }
                    String str9 = (String) map.get("contentUrl");
                    if (str9 != null) {
                    }
                    String str10 = (String) map.get("neighboringContentUrlStrings");
                    if (str10 != null) {
                    }
                    String str11 = (String) map.get("publisherProvidedId");
                    if (str11 != null) {
                    }
                    String str12 = (String) map.get("categoryExclusions");
                    if (str12 != null) {
                        Iterator it2 = a(str12, "categoryExclusions").iterator();
                        while (it2.hasNext()) {
                            builder.b((String) it2.next());
                        }
                    }
                    AdRequest adRequestV = builder.v();
                    AdSize adSizeA = a(map);
                    NativeAd.NativeMediaAspectRatio nativeMediaAspectRatioB = this.e.b((String) map.get("mediaAspectRatio"));
                    adChoicesPlacementA = this.e.a((String) map.get("preferredAdChoicesPosition"));
                    if (map.containsKey("clickToExpandRequested") || map.containsKey("customControlsRequested") || map.containsKey("startMuted")) {
                        VideoOptions.Builder builder2 = new VideoOptions.Builder();
                        String str13 = (String) map.get("startMuted");
                        if (str13 != null) {
                            builder2.d(vz0.a(str13, "1"));
                        }
                        String str14 = (String) map.get("customControlsRequested");
                        if (str14 != null) {
                            builder2.c(vz0.a(str14, "1"));
                        }
                        String str15 = (String) map.get("clickToExpandRequested");
                        if (str15 != null) {
                            builder2.b(vz0.a(str15, "1"));
                        }
                        videoOptionsA = builder2.a();
                    } else {
                        videoOptionsA = null;
                    }
                    String str16 = (String) map.get("disableImageLoading");
                    zA = str16 != null ? vz0.a(str16, "1") : false;
                    String str17 = (String) map.get("customMuteThisAdRequested");
                    if (str17 != null) {
                        boolean zA2 = vz0.a(str17, "1");
                        nativeMediaAspectRatio = nativeMediaAspectRatioB;
                        z = zA2;
                        videoOptions = videoOptionsA;
                    } else {
                        nativeMediaAspectRatio = nativeMediaAspectRatioB;
                        videoOptions = videoOptionsA;
                        z = false;
                    }
                    adSize = adSizeA;
                    adRequest = adRequestV;
                } else {
                    adSize = adSize2;
                    nativeMediaAspectRatio = nativeMediaAspectRatio2;
                    adRequest = null;
                    z = false;
                    zA = false;
                    videoOptions = null;
                }
                String str18 = (String) map.get("bannerPosition");
                String str19 = "CENTER";
                AdRequest adRequest2 = adRequest;
                if (str18 != null) {
                    int iHashCode = str18.hashCode();
                    z2 = z;
                    if (iHashCode == 83253 ? str18.equals("TOP") : iHashCode == 1965067819 ? str18.equals("BOTTOM") : !(iHashCode != 1984282709 || !str18.equals("CENTER"))) {
                        str19 = str18;
                    }
                } else {
                    z2 = z;
                }
                String str20 = (String) map.get("immersiveMode");
                boolean zA3 = str20 != null ? vz0.a(str20, "1") : false;
                String str21 = (String) map.get("customNativeTemplates");
                List listA = str21 != null ? a(str21, "customNativeTemplates") : null;
                String str22 = (String) map.get("imageScaleType");
                if (str22 != null) {
                    try {
                        scaleTypeValueOf = ImageView.ScaleType.valueOf(str22);
                    } catch (IllegalArgumentException e3) {
                        ((as3) this.b).a("Failed to parse OOCT image scale type: ".concat(str22), (Throwable) e3);
                    }
                }
                String str23 = (String) map.get("bannerWidthConstraint");
                return new q01(new uh2(str2, j53VarA, adChoicesPlacementA, adRequest2, adSize, z2, listA, zA, nativeMediaAspectRatio, serverSideVerificationOptions, videoOptions, str19, zA3, scaleTypeValueOf, (str23 == null || (numQ = zr2.q(str23)) == null) ? 0 : numQ.intValue()));
            }
        }
        return new m01("No OOCT format specified.");
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_OUT_OF_CONTEXT_TESTING;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        Object objA;
        List listE;
        String str = (String) map.get("action");
        if (str == null) {
            return j03.a;
        }
        if (es2.f0(str)) {
            xs3.a("No OOCT action specified.", null, 6);
            return j03.a;
        }
        ja4 ja4VarB = b(map);
        if (ja4VarB instanceof i01) {
            xs3.a((i01) ja4VarB, false);
            return j03.a;
        }
        ja4VarB.getClass();
        uh2 uh2Var = (uh2) ((q01) ja4VarB).b;
        if (vz0.a(str, "load")) {
            sh2 sh2Var = this.a;
            sh2Var.getClass();
            int iOrdinal = uh2Var.b.ordinal();
            if (iOrdinal == 1) {
                AdRequest adRequestV = uh2Var.d;
                if (adRequestV == null) {
                    adRequestV = new AdRequest.Builder(uh2Var.a).v();
                }
                yl3 yl3Var = (yl3) sh2Var.e.get();
                j53 j53Var = j53.e;
                uh0 uh0Var = (uh0) yl3Var;
                uh0Var.getClass();
                uh0Var.d = j53Var;
                uh0 uh0Var2 = (uh0) ((yl3) uh0Var.a(adRequestV));
                uh0Var2.c = adRequestV;
                uh0 uh0Var3 = (uh0) ((yl3) ((uh0) ((yl3) uh0Var2.b(true))).a(false));
                defpackage.xv3.b(uh0Var3.b, AdRequest.class);
                defpackage.xv3.b(uh0Var3.c, BaseRequest.class);
                defpackage.xv3.b(uh0Var3.d, j53.class);
                defpackage.xv3.b(uh0Var3.e, Boolean.class);
                defpackage.xv3.b(uh0Var3.f, Boolean.class);
                objA = sh2Var.a(new vh0(uh0Var3.a, uh0Var3.b, uh0Var3.c, uh0Var3.d, uh0Var3.e, uh0Var3.f), uh2Var, r10Var);
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
            } else if (iOrdinal == 2) {
                BannerAdRequest.Builder builder = new BannerAdRequest.Builder(uh2Var.a, uh2Var.e);
                VideoOptions videoOptions = uh2Var.k;
                if (videoOptions != null) {
                    builder.x(videoOptions);
                }
                AdRequest adRequest = uh2Var.d;
                if (adRequest != null) {
                    sh2.a(adRequest, builder);
                }
                BannerAdRequest bannerAdRequestV = builder.v();
                objA = sh2Var.a(((kh3) ((kh3) ((kh3) ((kh3) ((kh3) ((kh3) sh2Var.f.get()).a(j53.f)).a((AdRequest) bannerAdRequestV)).a((BaseRequest) bannerAdRequestV)).a((BannerRequest) bannerAdRequestV).a(bannerAdRequestV).b(true)).a(false)).a(), uh2Var, r10Var);
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
            } else if (iOrdinal == 4) {
                AdRequest adRequestV2 = uh2Var.d;
                if (adRequestV2 == null) {
                    adRequestV2 = new AdRequest.Builder(uh2Var.a).v();
                }
                y24 y24Var = (y24) sh2Var.g.get();
                j53 j53Var2 = j53.h;
                di0 di0Var = (di0) y24Var;
                di0Var.getClass();
                di0Var.d = j53Var2;
                di0 di0Var2 = (di0) ((y24) di0Var.a(adRequestV2));
                di0Var2.c = adRequestV2;
                objA = sh2Var.a(((di0) ((y24) ((di0) ((y24) di0Var2.b(true))).a(false))).b(), uh2Var, r10Var);
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
            } else if (iOrdinal == 5) {
                List list = uh2Var.g;
                if (list != null && !list.isEmpty()) {
                    listE = sv.e(NativeAd.NativeAdType.b);
                } else {
                    listE = sv.e(NativeAd.NativeAdType.a);
                }
                NativeAdRequest.Builder builder2 = new NativeAdRequest.Builder(uh2Var.a, listE);
                builder2.C(uh2Var.i);
                builder2.z(uh2Var.c);
                builder2.v(uh2Var.f);
                VideoOptions videoOptions2 = uh2Var.k;
                if (videoOptions2 != null) {
                    builder2.D(videoOptions2);
                }
                AdRequest adRequest2 = uh2Var.d;
                if (adRequest2 != null) {
                    sh2.a(adRequest2, builder2);
                }
                List list2 = uh2Var.g;
                if (list2 != null) {
                    builder2.B(list2);
                }
                if (uh2Var.h) {
                    builder2.x();
                }
                NativeAdRequest nativeAdRequestW = builder2.w();
                objA = sh2Var.a(((ob4) ((ob4) ((ob4) ((ob4) ((ob4) ((ob4) sh2Var.h.get()).a(j53.i)).a((AdRequest) nativeAdRequestW)).a((BaseRequest) nativeAdRequestW)).a((NativeRequest) nativeAdRequestW).a(nativeAdRequestW).b(true)).a(false)).a(1).a(), uh2Var, r10Var);
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
            } else if (iOrdinal == 6) {
                objA = sh2Var.a(uh2Var, r10Var);
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
            } else if (iOrdinal != 7 || (objA = sh2Var.a(uh2Var, r10Var)) != xz0.f()) {
                objA = j03.a;
            }
            return objA == xz0.f() ? objA : j03.a;
        }
        if (vz0.a(str, "show")) {
            sh2 sh2Var2 = this.a;
            sh2Var2.getClass();
            Object objA2 = sh2.a(sh2Var2, uh2Var, r10Var);
            return objA2 == xz0.f() ? objA2 : j03.a;
        }
        return j03.a;
    }

    public final List a(String str, String str2) {
        try {
            ds1 ds1Var = ds1.a;
            JsonArray jsonArray = (JsonArray) this.d.fromJson(str, JsonArray.class);
            ArrayList arrayList = new ArrayList();
            if (jsonArray != null) {
                Iterator<JsonElement> it = jsonArray.iterator();
                int i = 0;
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        tv.v();
                    }
                    JsonElement jsonElement = next;
                    jsonElement.getClass();
                    String strR = jsonElement.r();
                    if (strR != null) {
                        arrayList.add(strR);
                    }
                    i = i2;
                }
            }
            return arrayList;
        } catch (JsonSyntaxException e) {
            ((as3) this.b).a("Failed to parse OOCT string array: " + str2 + ".", e);
            return tv.l();
        }
    }
}
