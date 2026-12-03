package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAdRequest;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AgeRestrictedTreatment;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconAdPlacement;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconAdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdRequest;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialAdRequest;
import defpackage.j74;
import defpackage.k84;
import defpackage.la4;
import defpackage.m44;
import defpackage.o94;
import defpackage.s54;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v8 {
    public final defpackage.cj3 a;
    public final l43 b;

    public v8(defpackage.cj3 cj3Var, l43 l43Var) {
        cj3Var.getClass();
        l43Var.getClass();
        this.a = cj3Var;
        this.b = l43Var;
    }

    public static Object a(Object obj) {
        if (obj instanceof byte[]) {
            return bw.v0(oj.c0((byte[]) obj));
        }
        if (obj instanceof short[]) {
            return bw.v0(oj.i0((short[]) obj));
        }
        if (obj instanceof int[]) {
            return bw.v0(oj.g0((int[]) obj));
        }
        if (obj instanceof long[]) {
            return bw.v0(oj.h0((long[]) obj));
        }
        if (obj instanceof float[]) {
            return bw.v0(oj.f0((float[]) obj));
        }
        if (obj instanceof double[]) {
            return bw.v0(oj.e0((double[]) obj));
        }
        if (obj instanceof boolean[]) {
            return bw.p0(oj.l0((boolean[]) obj), new defpackage.i34());
        }
        if (obj instanceof char[]) {
            return bw.v0(oj.d0((char[]) obj));
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                arrayList.add(a(obj2));
            }
            return bw.p0(arrayList, new m44());
        }
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList2 = new ArrayList(uv.w(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(a(it.next()));
            }
            return bw.p0(arrayList2, new s54());
        }
        if (obj instanceof Set) {
            Iterable iterable2 = (Iterable) obj;
            ArrayList arrayList3 = new ArrayList(uv.w(iterable2, 10));
            Iterator it2 = iterable2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(a(it2.next()));
            }
            return bw.p0(arrayList3, new j74());
        }
        if (!(obj instanceof Map)) {
            return obj instanceof Enum ? ((Enum) obj).name() : obj;
        }
        List<Map.Entry> listP0 = bw.p0(((Map) obj).entrySet(), new k84());
        LinkedHashMap linkedHashMap = new LinkedHashMap(h02.c(cc1.e(uv.w(listP0, 10)), 16));
        for (Map.Entry entry : listP0) {
            defpackage.lo1 lo1VarA = xx2.a(entry.getKey(), a(entry.getValue()));
            linkedHashMap.put(lo1VarA.c(), lo1VarA.d());
        }
        return linkedHashMap;
    }

    public final Set b(AdRequest adRequest) {
        Set setB = uj2.b();
        defpackage.cj3 cj3Var = this.a;
        cj3Var.getClass();
        List listO = tv.o(new String[]{"categoryExclusions", "contentUrl", "customTargeting", "googleExtrasBundle", "adSourceExtrasBundles"});
        listO.getClass();
        qr qrVar = yr.g;
        setB.addAll((List) cj3Var.a("gads:pc:ad_request:cache_key_param_denylist", listO, qrVar));
        if (adRequest instanceof NativeAdRequest) {
            defpackage.cj3 cj3Var2 = this.a;
            cj3Var2.getClass();
            List listL = tv.l();
            listL.getClass();
            setB.addAll((List) cj3Var2.a("gads:pc:native_ad_request:cache_key_param_denylist", listL, qrVar));
        } else if (adRequest instanceof IconAdRequest) {
            defpackage.cj3 cj3Var3 = this.a;
            cj3Var3.getClass();
            List listE = sv.e("correlator");
            listE.getClass();
            setB.addAll((List) cj3Var3.a("gads:pc:icon_ad_request:cache_key_param_denylist", listE, qrVar));
        } else if (adRequest instanceof BannerAdRequest) {
            defpackage.cj3 cj3Var4 = this.a;
            cj3Var4.getClass();
            List listL2 = tv.l();
            listL2.getClass();
            setB.addAll((List) cj3Var4.a("gads:pc:banner_ad_request:cache_key_param_denylist", listL2, qrVar));
        } else if (adRequest instanceof SwipeableInterstitialAdRequest) {
            defpackage.cj3 cj3Var5 = this.a;
            cj3Var5.getClass();
            List listL3 = tv.l();
            listL3.getClass();
            setB.addAll((List) cj3Var5.a("gads:pc:swipeable_interstitial_ad_request:cache_key_param_denylist", listL3, qrVar));
        } else if (adRequest instanceof AppOpenAdRequest) {
            defpackage.cj3 cj3Var6 = this.a;
            cj3Var6.getClass();
            List listL4 = tv.l();
            listL4.getClass();
            setB.addAll((List) cj3Var6.a("gads:pc:app_open_ad_request:cache_key_param_denylist", listL4, qrVar));
        }
        return uj2.a(setB);
    }

    public static boolean b(Object obj) {
        if (obj == null) {
            return true;
        }
        return obj instanceof String ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof Bundle ? ((Bundle) obj).isEmpty() : obj instanceof Object[] ? ((Object[]) obj).length == 0 : obj instanceof int[] ? ((int[]) obj).length == 0 : obj instanceof long[] ? ((long[]) obj).length == 0 : obj instanceof byte[] ? ((byte[]) obj).length == 0 : obj instanceof short[] ? ((short[]) obj).length == 0 : obj instanceof float[] ? ((float[]) obj).length == 0 : obj instanceof double[] ? ((double[]) obj).length == 0 : obj instanceof boolean[] ? ((boolean[]) obj).length == 0 : (obj instanceof char[]) && ((char[]) obj).length == 0;
    }

    public static void a(AdRequest adRequest, LinkedHashMap linkedHashMap, Set set) {
        String strS = adRequest.s();
        if (!set.contains("adUnitId") && !b(strS)) {
            linkedHashMap.put("adUnitId", strS);
        }
        Set setT = adRequest.t();
        if (!set.contains("categoryExclusions") && !b(setT)) {
            linkedHashMap.put("categoryExclusions", setT);
        }
        String strU = adRequest.u();
        if (!set.contains("contentUrl") && !b(strU)) {
            linkedHashMap.put("contentUrl", strU);
        }
        Map mapV = adRequest.v();
        if (!set.contains("customTargeting") && !b(mapV)) {
            linkedHashMap.put("customTargeting", mapV);
        }
        a("googleExtrasBundle", adRequest.w(), linkedHashMap, set);
        Set setX = adRequest.x();
        if (!set.contains("keywords") && !b(setX)) {
            linkedHashMap.put("keywords", setX);
        }
        Set setY = adRequest.y();
        if (!set.contains("neighboringContentUrls") && !b(setY)) {
            linkedHashMap.put("neighboringContentUrls", setY);
        }
        if (!set.contains("adSourceExtrasBundles")) {
            for (Map.Entry entry : adRequest.r().entrySet()) {
                String str = (String) entry.getKey();
                a("adSourceExtrasBundles." + str, (Bundle) entry.getValue(), linkedHashMap, set);
            }
        }
        String strA = adRequest.A();
        if (!set.contains("publisherProvidedId") && !b(strA)) {
            linkedHashMap.put("publisherProvidedId", strA);
        }
        String strB = adRequest.B();
        if (!set.contains("requestAgent") && !b(strB)) {
            linkedHashMap.put("requestAgent", strB);
        }
        Long lValueOf = Long.valueOf(adRequest.z());
        if (!set.contains("placementId") && !b(lValueOf)) {
            linkedHashMap.put("placementId", lValueOf);
        }
        Boolean boolValueOf = Boolean.valueOf(adRequest.C());
        if (set.contains("skipUninitializedAdapters") || b(boolValueOf)) {
            return;
        }
        linkedHashMap.put("skipUninitializedAdapters", boolValueOf);
    }

    public static void a(IconAdRequest iconAdRequest, LinkedHashMap linkedHashMap, Set set) {
        IconAdPlacement iconAdPlacementD = iconAdRequest.d();
        if (!set.contains("iconAdPlacement") && !b(iconAdPlacementD)) {
            linkedHashMap.put("iconAdPlacement", iconAdPlacementD);
        }
        AdChoicesPlacement adChoicesPlacementI = iconAdRequest.i();
        if (!set.contains("adChoicesPlacement") && !b(adChoicesPlacementI)) {
            linkedHashMap.put("adChoicesPlacement", adChoicesPlacementI);
        }
        String strO = iconAdRequest.o();
        if (!set.contains("correlator") && !b(strO)) {
            linkedHashMap.put("correlator", strO);
        }
        Boolean boolValueOf = Boolean.valueOf(iconAdRequest.c());
        if (!set.contains("isImageLoadingDisabled") && !b(boolValueOf)) {
            linkedHashMap.put("isImageLoadingDisabled", boolValueOf);
        }
        Boolean boolValueOf2 = Boolean.valueOf(iconAdRequest.D());
        if (!set.contains("adPersistenceEnabled") && !b(boolValueOf2)) {
            linkedHashMap.put("adPersistenceEnabled", boolValueOf2);
        }
        Set setE = iconAdRequest.E();
        if (set.contains("excludedAppIds") || b(setE)) {
            return;
        }
        linkedHashMap.put("excludedAppIds", setE);
    }

    public static void a(NativeAdRequest nativeAdRequest, LinkedHashMap linkedHashMap, Set set) {
        List listH = nativeAdRequest.h();
        if (!set.contains("nativeAdTypes") && !b(listH)) {
            linkedHashMap.put("nativeAdTypes", listH);
        }
        List listB = nativeAdRequest.b();
        if (!set.contains("customFormatIds") && !b(listB)) {
            linkedHashMap.put("customFormatIds", listB);
        }
        Boolean boolValueOf = Boolean.valueOf(nativeAdRequest.c());
        if (!set.contains("isImageLoadingDisabled") && !b(boolValueOf)) {
            linkedHashMap.put("isImageLoadingDisabled", boolValueOf);
        }
        NativeAd.NativeMediaAspectRatio mediaAspectRatio = nativeAdRequest.getMediaAspectRatio();
        if (!set.contains("mediaAspectRatio") && !b(mediaAspectRatio)) {
            linkedHashMap.put("mediaAspectRatio", mediaAspectRatio);
        }
        AdChoicesPlacement adChoicesPlacementI = nativeAdRequest.i();
        if (!set.contains("adChoicesPlacement") && !b(adChoicesPlacementI)) {
            linkedHashMap.put("adChoicesPlacement", adChoicesPlacementI);
        }
        VideoOptions videoOptionsG = nativeAdRequest.g();
        if (!set.contains("videoOptions") && !b(videoOptionsG)) {
            linkedHashMap.put("videoOptions", videoOptionsG);
        }
        NativeAd.SwipeGestureDirection swipeGestureDirectionE = nativeAdRequest.e();
        if (!set.contains("customClickGestureDirection") && !b(swipeGestureDirectionE)) {
            linkedHashMap.put("customClickGestureDirection", swipeGestureDirectionE);
        }
        Boolean boolValueOf2 = Boolean.valueOf(nativeAdRequest.n());
        if (!set.contains("customClickGestureAllowTaps") && !b(boolValueOf2)) {
            linkedHashMap.put("customClickGestureAllowTaps", boolValueOf2);
        }
        Boolean boolValueOf3 = Boolean.valueOf(nativeAdRequest.k());
        if (!set.contains("customMuteThisAdRequested") && !b(boolValueOf3)) {
            linkedHashMap.put("customMuteThisAdRequested", boolValueOf3);
        }
        AdSize adSize = nativeAdRequest.getAdSize();
        if (!set.contains("adSize") && !b(adSize)) {
            linkedHashMap.put("adSize", adSize);
        }
        List listA = nativeAdRequest.a();
        if (!set.contains("adSizes") && !b(listA)) {
            linkedHashMap.put("adSizes", listA);
        }
        Boolean boolValueOf4 = Boolean.valueOf(nativeAdRequest.p());
        if (!set.contains("manualImpressionRequested") && !b(boolValueOf4)) {
            linkedHashMap.put("manualImpressionRequested", boolValueOf4);
        }
        Boolean boolValueOf5 = Boolean.valueOf(nativeAdRequest.D());
        if (set.contains("adPersistenceEnabled") || b(boolValueOf5)) {
            return;
        }
        linkedHashMap.put("adPersistenceEnabled", boolValueOf5);
    }

    public final void a(LinkedHashMap linkedHashMap, Set set) {
        RequestConfiguration requestConfigurationA = this.b.a();
        a("tagForChildDirectedTreatment", requestConfigurationA.g(), linkedHashMap, set);
        RequestConfiguration.TagForUnderAgeOfConsent tagForUnderAgeOfConsentH = requestConfigurationA.h();
        if (!set.contains("tagForUnderAgeOfConsent") && !b(tagForUnderAgeOfConsentH)) {
            linkedHashMap.put("tagForUnderAgeOfConsent", tagForUnderAgeOfConsentH);
        }
        RequestConfiguration.MaxAdContentRating maxAdContentRatingE = requestConfigurationA.e();
        if (!set.contains("maxAdContentRating") && !b(maxAdContentRatingE)) {
            linkedHashMap.put("maxAdContentRating", maxAdContentRatingE);
        }
        List listI = requestConfigurationA.i();
        if (!set.contains("testDeviceIds") && !b(listI)) {
            linkedHashMap.put("testDeviceIds", listI);
        }
        RequestConfiguration.PublisherPrivacyPersonalizationState publisherPrivacyPersonalizationStateF = requestConfigurationA.f();
        if (!set.contains("publisherPrivacyPersonalizationState") && !b(publisherPrivacyPersonalizationStateF)) {
            linkedHashMap.put("publisherPrivacyPersonalizationState", publisherPrivacyPersonalizationStateF);
        }
        AgeRestrictedTreatment ageRestrictedTreatmentD = requestConfigurationA.d();
        if (!set.contains("ageRestrictedTreatmentInternal") && !b(ageRestrictedTreatmentD)) {
            linkedHashMap.put("ageRestrictedTreatmentInternal", ageRestrictedTreatmentD);
        }
        Boolean boolValueOf = Boolean.valueOf(requestConfigurationA.a());
        if (set.contains("isCoarseLocationCollectionEnabled") || b(boolValueOf)) {
            return;
        }
        linkedHashMap.put("isCoarseLocationCollectionEnabled", boolValueOf);
    }

    public static void a(BannerAdRequest bannerAdRequest, LinkedHashMap linkedHashMap, Set set) {
        AdSize adSize = bannerAdRequest.getAdSize();
        if (!set.contains("adSize") && !b(adSize)) {
            linkedHashMap.put("adSize", adSize);
        }
        List listA = bannerAdRequest.a();
        if (!set.contains("adSizes") && !b(listA)) {
            linkedHashMap.put("adSizes", listA);
        }
        VideoOptions videoOptionsG = bannerAdRequest.g();
        if (!set.contains("videoOptions") && !b(videoOptionsG)) {
            linkedHashMap.put("videoOptions", videoOptionsG);
        }
        Boolean boolValueOf = Boolean.valueOf(bannerAdRequest.p());
        if (set.contains("manualImpressionRequested") || b(boolValueOf)) {
            return;
        }
        linkedHashMap.put("manualImpressionRequested", boolValueOf);
    }

    /* JADX WARN: Finally extract failed */
    public final String a(AdRequest adRequest) {
        adRequest.getClass();
        s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_KEY_GENERATE;
        WeakHashMap weakHashMap = hs3.a;
        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set setB = b(adRequest);
            a(linkedHashMap, setB);
            a(adRequest, linkedHashMap, setB);
            if (adRequest instanceof NativeAdRequest) {
                a((NativeAdRequest) adRequest, linkedHashMap, setB);
            } else if (adRequest instanceof IconAdRequest) {
                a((IconAdRequest) adRequest, linkedHashMap, setB);
            } else if (adRequest instanceof BannerAdRequest) {
                a((BannerAdRequest) adRequest, linkedHashMap, setB);
            } else if (adRequest instanceof SwipeableInterstitialAdRequest) {
                SwipeableInterstitialAdRequest swipeableInterstitialAdRequest = (SwipeableInterstitialAdRequest) adRequest;
                AdSize adSize = swipeableInterstitialAdRequest.getAdSize();
                if (!setB.contains("adSize") && !b(adSize)) {
                    linkedHashMap.put("adSize", adSize);
                }
                Integer numValueOf = Integer.valueOf(swipeableInterstitialAdRequest.f());
                if (!setB.contains("maxScreenHoldDurationSeconds") && !b(numValueOf)) {
                    linkedHashMap.put("maxScreenHoldDurationSeconds", numValueOf);
                }
            } else if (adRequest instanceof AppOpenAdRequest) {
                AppOpenAdRequest appOpenAdRequest = (AppOpenAdRequest) adRequest;
                Boolean boolValueOf = Boolean.valueOf(appOpenAdRequest.D());
                if (!setB.contains("crossProcessRequested") && !b(boolValueOf)) {
                    linkedHashMap.put("crossProcessRequested", boolValueOf);
                }
                Boolean boolValueOf2 = Boolean.valueOf(appOpenAdRequest.E());
                if (!setB.contains("adPersistenceEnabled") && !b(boolValueOf2)) {
                    linkedHashMap.put("adPersistenceEnabled", boolValueOf2);
                }
            }
            List<Map.Entry> listP0 = bw.p0(linkedHashMap.entrySet(), new o94());
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : listP0) {
                yv.B(arrayList, tv.o(new Object[]{entry.getKey(), a(entry.getValue())}));
            }
            Object[] array = arrayList.toArray(new Object[0]);
            String strValueOf = String.valueOf(Objects.hash(Arrays.copyOf(array, array.length)));
            fu.a(rr3VarA, (Throwable) null);
            return strValueOf;
        } catch (Throwable th) {
            try {
                rr3VarA.b(th);
                if (!(th instanceof la4)) {
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3VarA.a(th);
                    }
                    if (!(th instanceof dw2)) {
                        if (!(th instanceof CancellationException)) {
                            if (th instanceof w01) {
                                throw th;
                            }
                            throw new b01(th);
                        }
                        throw new wz0(th);
                    }
                    throw new i21((dw2) th);
                }
                throw th;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    fu.a(rr3VarA, th2);
                    throw th3;
                }
            }
        }
    }

    public static void a(String str, Bundle bundle, LinkedHashMap linkedHashMap, Set set) {
        for (String str2 : bundle.keySet()) {
            if (!set.contains(str2)) {
                Object obj = bundle.get(str2);
                if (obj instanceof Bundle) {
                    a(str + "." + str2, (Bundle) obj, linkedHashMap, set);
                } else if (!b(obj)) {
                    linkedHashMap.put(str + "." + str2, obj);
                }
            }
        }
    }

    public static void a(String str, Object obj, LinkedHashMap linkedHashMap, Set set) {
        if (set.contains(str) || b(obj)) {
            return;
        }
        linkedHashMap.put(str, obj);
    }
}
