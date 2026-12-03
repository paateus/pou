package com.vungle.ads;

import defpackage.d50;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class AdConfig {
    public static final int AUTO_ROTATE = 2;
    public static final Companion Companion = new Companion(null);
    public static final int IMMEDIATE_BACK = 2;
    public static final int LANDSCAPE = 1;
    public static final int PORTRAIT = 0;
    public int b;
    public LinkedHashMap a = new LinkedHashMap();
    public int c = 2;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Orientation {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Settings {
    }

    public final int getAdOrientation() {
        return this.c;
    }

    public final int getSettings() {
        return this.b;
    }

    public final String getWatermark$vungle_ads_release() {
        return (String) this.a.get("WATERMARK");
    }

    public final void setAdOrientation(int i) {
        this.c = i;
    }

    public final void setBackButtonImmediatelyEnabled(boolean z) {
        int i = this.b;
        this.b = z ? i | 2 : i & (-3);
    }

    public final void setWatermark(String str) {
        str.getClass();
        this.a.put("WATERMARK", str);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public Companion() {
        }
    }

    @Orientation
    public static /* synthetic */ void getAdOrientation$annotations() {
    }
}
