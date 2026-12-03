package com.google.android.gms.ads;

import ads_mobile_sdk.ex0;
import ads_mobile_sdk.yr;
import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class MediationUtils {
    public static final MediationUtils INSTANCE = new MediationUtils();
    public static ex0 a;

    private MediationUtils() {
    }

    public static void a(ex0 ex0Var) {
        ex0Var.getClass();
        a = ex0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AdSize findClosestSize(Context context, AdSize adSize, List<AdSize> list) {
        context.getClass();
        AdSize adSize2 = null;
        if (list != null && adSize != null) {
            if (!adSize.isInlineAdaptiveBanner()) {
                float f = context.getResources().getDisplayMetrics().density;
                adSize = new AdSize(dd1.d(adSize.getWidthInPixels(context) / f), dd1.d(adSize.getHeightInPixels(context) / f));
            }
            for (AdSize adSize3 : list) {
                INSTANCE.getClass();
                if (adSize3 != null) {
                    int width = adSize.getWidth();
                    int width2 = adSize3.getWidth();
                    int height = adSize.getHeight();
                    int height2 = adSize3.getHeight();
                    if (width * (a != null ? ((Number) r7.a("gads:mediation_min_width_ratio", Float.valueOf(0.2f), yr.e)).floatValue() : 0.5d) <= width2 && width >= width2) {
                        if (!adSize.isInlineAdaptiveBanner()) {
                            if (height * (a != null ? ((Number) r5.a("gads:mediation_min_height_ratio", Float.valueOf(0.3f), yr.e)).floatValue() : 0.7d) <= height2 && height >= height2) {
                                if (adSize2 == null) {
                                }
                                adSize2 = adSize3;
                            }
                        } else if (adSize.getInlineMaxHeight() >= height2) {
                            if (adSize2 == null) {
                                if (adSize2.getHeight() * adSize2.getWidth() > adSize3.getHeight() * adSize3.getWidth()) {
                                }
                            }
                            adSize2 = adSize3;
                        }
                    }
                }
            }
        }
        return adSize2;
    }
}
