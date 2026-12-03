package com.google.android.libraries.ads.mobile.sdk.banner;

import ads_mobile_sdk.f01;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Splitter;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdSize {
    public static final AdSize h;
    public static final AdSize m;
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public static final Companion g = new Companion(0);
    public static final AdSize i = new AdSize(com.google.android.gms.ads.AdSize.FULL_BANNER_WIDTH, 60);
    public static final AdSize j = new AdSize(320, 100);
    public static final AdSize k = new AdSize(com.google.android.gms.ads.AdSize.LEADERBOARD_WIDTH, 90);
    public static final AdSize l = new AdSize(com.google.android.gms.ads.AdSize.MEDIUM_RECTANGLE_WIDTH, com.google.android.gms.ads.AdSize.MEDIUM_RECTANGLE_HEIGHT);

    static {
        boolean z = false;
        boolean z2 = false;
        h = new AdSize(320, 50, "320x50_mb", false, z2, z, 56);
        m = new AdSize(-3, -4, "320x50_mb", z2, z, false, 56);
    }

    public AdSize(int i2, int i3, String str, boolean z, boolean z2, boolean z3) {
        this.a = i2;
        this.b = i3;
        this.c = z;
        this.d = z2;
        this.e = z3;
        if (str == null) {
            str = i2 + "x" + i3 + "_as";
        }
        this.f = str;
        if (i2 < 0 && i2 != -3) {
            d23.a("Invalid width for AdSize: ", i2);
            throw null;
        }
        if (i3 < 0 && i3 != -4) {
            d23.a("Invalid height for AdSize: ", i3);
            throw null;
        }
        if (z2 && z) {
            kn.a("AdSize cannot be both inline and anchored adaptive");
            throw null;
        }
        if (z2 && z3) {
            kn.a("AdSize cannot be both inline and large anchored adaptive");
            throw null;
        }
        if (z && z3) {
            kn.a("AdSize cannot be both anchored and large anchored adaptive");
            throw null;
        }
        if (!z2 || i3 >= 1) {
            return;
        }
        kn.a("An inline AdSize must have a positive height");
        throw null;
    }

    public static int a(Context context, int i2) {
        if (i2 == -4 || i2 == -3) {
            return -1;
        }
        context.getClass();
        context.getClass();
        context.getResources().getDisplayMetrics().getClass();
        return (int) Math.ceil(TypedValue.applyDimension(1, i2, r1));
    }

    public static final AdSize b(Context context, int i2) {
        return g.d(context, i2);
    }

    public static final AdSize f(Context context, int i2) {
        return g.i(context, i2);
    }

    public final String c() {
        return this.f;
    }

    public final int d() {
        return this.b;
    }

    public final int e(Context context) {
        context.getClass();
        return a(context, this.b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AdSize)) {
            return false;
        }
        AdSize adSize = (AdSize) obj;
        return this.a == adSize.a && this.b == adSize.b && vz0.a(this.f, adSize.f);
    }

    public final int g() {
        return this.a;
    }

    public final int h(Context context) {
        context.getClass();
        return a(context, this.a);
    }

    public int hashCode() {
        return Objects.hash(this.f, Boolean.valueOf(j()));
    }

    public final boolean i() {
        return this.c;
    }

    public final boolean j() {
        return this.a == -3 && this.b == -4;
    }

    public final boolean k() {
        return this.d;
    }

    public final boolean l() {
        return this.e;
    }

    public String toString() {
        return this.f + " " + (j() ? "fluid" : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public static int a(Context context, int i) {
            Resources resources = context.getApplicationContext().getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            return (i == resources.getConfiguration().orientation || i == 0) ? dd1.d(displayMetrics.heightPixels / displayMetrics.density) : dd1.d(displayMetrics.widthPixels / displayMetrics.density);
        }

        public static AdSize b(Context context, int i, int i2) {
            return new AdSize(i, Math.max(Math.min(i > 655 ? dd1.d((i / 728.0f) * 90.0f) : i > 632 ? 81 : i > 526 ? dd1.d((i / 468.0f) * 60.0f) : i > 432 ? 68 : dd1.d((i / 320.0f) * 50.0f), Math.min(90, dd1.c(a(context, i2) * 0.15d))), 50), null, true, false, false, 52);
        }

        public static AdSize c(Context context, int i, int i2) {
            return new AdSize(i, Math.max(Math.min(Math.max(100, dd1.d((i / 320.0f) * 100.0f)), Math.min(150, dd1.c(a(context, i2) * 0.2d))), 50), null, false, false, true, 28);
        }

        public final AdSize d(Context context, int i) {
            context.getClass();
            return b(context, i, 0);
        }

        public final AdSize e(Context context, int i) {
            context.getClass();
            return f(i, a(context, 0));
        }

        public final AdSize f(int i, int i2) {
            if (i2 < 50) {
                Splitter splitter = f01.a;
                f01.c("The maximum height set for the inline adaptive ad size was " + i2 + " dp, which is below the minimum recommended value of 50 dp.", null);
            }
            if (i2 < 1) {
                d23.a("Invalid maxHeight for inline adaptive banner: ", i2);
                return null;
            }
            return new AdSize(i, i2, null, false, true, false, 44);
        }

        public final AdSize g(Context context, int i) {
            context.getClass();
            return b(context, i, 2);
        }

        public final AdSize h(Context context, int i) {
            context.getClass();
            return f(i, a(context, 2));
        }

        public final AdSize i(Context context, int i) {
            context.getClass();
            return c(context, i, 0);
        }

        public final AdSize j(Context context, int i) {
            context.getClass();
            return c(context, i, 2);
        }

        public final AdSize k(Context context, int i) {
            context.getClass();
            return c(context, i, 1);
        }

        public final AdSize l(Context context, int i) {
            context.getClass();
            return b(context, i, 1);
        }

        public final AdSize m(Context context, int i) {
            context.getClass();
            return f(i, a(context, 1));
        }

        private Companion() {
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ AdSize(int r8, int r9, java.lang.String r10, boolean r11, boolean r12, boolean r13, int r14) {
        /*
            r7 = this;
            r0 = r14 & 4
            if (r0 == 0) goto L5
            r10 = 0
        L5:
            r3 = r10
            r10 = r14 & 8
            r0 = 0
            if (r10 == 0) goto Ld
            r4 = r0
            goto Le
        Ld:
            r4 = r11
        Le:
            r10 = r14 & 16
            if (r10 == 0) goto L14
            r5 = r0
            goto L15
        L14:
            r5 = r12
        L15:
            r10 = r14 & 32
            if (r10 == 0) goto L1e
            r6 = r0
            r1 = r8
            r2 = r9
            r0 = r7
            goto L22
        L1e:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
        L22:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.ads.mobile.sdk.banner.AdSize.<init>(int, int, java.lang.String, boolean, boolean, boolean, int):void");
    }

    public AdSize(int i2, int i3) {
        this(i2, i3, null, false, false, false, 56);
    }
}
