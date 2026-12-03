package ads_mobile_sdk;

import com.fyber.inneractive.sdk.external.NativeAdContent;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.LinkedHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j53 {
    public static final defpackage.aq3 b;
    public static final LinkedHashMap c;
    public static final j53 d;
    public static final j53 e;
    public static final j53 f;
    public static final j53 g;
    public static final j53 h;
    public static final j53 i;
    public static final j53 j;
    public static final j53 k;
    public static final j53 l;
    public static final /* synthetic */ j53[] m;
    public static final /* synthetic */ ic0 n;
    public final String a;

    static {
        j53 j53Var = new j53(0, "UNKNOWN", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        d = j53Var;
        j53 j53Var2 = new j53(1, "APP_OPEN", "app_open_ad");
        e = j53Var2;
        j53 j53Var3 = new j53(2, "BANNER", "banner");
        f = j53Var3;
        j53 j53Var4 = new j53(3, NativeAdContent.ViewTag.AD_ICON, "icon");
        g = j53Var4;
        j53 j53Var5 = new j53(4, "INTERSTITIAL", "interstitial");
        h = j53Var5;
        j53 j53Var6 = new j53(5, "NATIVE", "native");
        i = j53Var6;
        j53 j53Var7 = new j53(6, "REWARDED", "rewarded");
        j = j53Var7;
        j53 j53Var8 = new j53(7, "REWARDED_INTERSTITIAL", "rewarded_interstitial");
        k = j53Var8;
        j53 j53Var9 = new j53(8, "SWIPEABLE_INTERSTITIAL", "swipeable_interstitial");
        l = j53Var9;
        j53[] j53VarArr = {j53Var, j53Var2, j53Var3, j53Var4, j53Var5, j53Var6, j53Var7, j53Var8, j53Var9};
        m = j53VarArr;
        ic0 ic0VarA = jc0.a(j53VarArr);
        n = ic0VarA;
        b = new defpackage.aq3();
        LinkedHashMap linkedHashMap = new LinkedHashMap(h02.c(cc1.e(uv.w(ic0VarA, 10)), 16));
        for (Object obj : ic0VarA) {
            linkedHashMap.put(((j53) obj).a, obj);
        }
        c = linkedHashMap;
    }

    public j53(int i2, String str, String str2) {
        this.a = str2;
    }

    public static j53[] values() {
        return (j53[]) m.clone();
    }

    public final String d() {
        return this.a;
    }
}
