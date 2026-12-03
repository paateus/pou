package ads_mobile_sdk;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zh2 extends pl3 {
    public final Context d;
    public final int e;
    public final ja1 f;

    public zh2(Context context, int i, ja1 ja1Var) {
        context.getClass();
        ja1Var.getClass();
        this.d = context;
        this.e = i;
        this.f = ja1Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.PACKAGE_INFO;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:9:0x006a
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // defpackage.z54
    public final java.lang.Object s(r10 r12) {
        /*
            r11 = this;
            ads_mobile_sdk.q01 r12 = new ads_mobile_sdk.q01
            ads_mobile_sdk.yh2 r0 = new ads_mobile_sdk.yh2
            android.content.Context r1 = r11.d
            java.lang.String r1 = r1.getPackageName()
            r1.getClass()
            android.content.Context r2 = r11.d
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            android.content.Context r3 = r11.d
            java.lang.String r3 = r3.getPackageName()
            r4 = 128(0x80, float:1.8E-43)
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r4)
            java.lang.String r2 = r2.versionName
            int r3 = r11.e
            java.lang.Integer r3 = fn.c(r3)
            android.content.Context r4 = r11.d
            android.content.pm.PackageManager r4 = r4.getPackageManager()
            android.content.Context r5 = r11.d
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo()
            java.lang.CharSequence r4 = r4.getApplicationLabel(r5)
            java.lang.String r4 = r4.toString()
            r5 = 0
            r6 = 30
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L6a
            android.content.Context r8 = r11.d
            if (r7 < r6) goto L59
            android.content.pm.PackageManager r7 = r8.getPackageManager()     // Catch: java.lang.Throwable -> L6a
            android.content.Context r8 = r11.d     // Catch: java.lang.Throwable -> L6a
            android.content.pm.ApplicationInfo r8 = r8.getApplicationInfo()     // Catch: java.lang.Throwable -> L6a
            java.lang.String r8 = r8.packageName     // Catch: java.lang.Throwable -> L6a
            android.content.pm.InstallSourceInfo r7 = defpackage.cg4.a(r7, r8)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r7 = defpackage.dg4.a(r7)     // Catch: java.lang.Throwable -> L6a
            goto L6b
        L59:
            android.content.pm.PackageManager r7 = r8.getPackageManager()     // Catch: java.lang.Throwable -> L6a
            android.content.Context r8 = r11.d     // Catch: java.lang.Throwable -> L6a
            android.content.pm.ApplicationInfo r8 = r8.getApplicationInfo()     // Catch: java.lang.Throwable -> L6a
            java.lang.String r8 = r8.packageName     // Catch: java.lang.Throwable -> L6a
            java.lang.String r7 = r7.getInstallerPackageName(r8)     // Catch: java.lang.Throwable -> L6a
            goto L6b
        L6a:
            r7 = r5
        L6b:
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L85
            if (r8 < r6) goto L85
            android.content.Context r6 = r11.d     // Catch: java.lang.Throwable -> L85
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L85
            android.content.Context r8 = r11.d     // Catch: java.lang.Throwable -> L85
            android.content.pm.ApplicationInfo r8 = r8.getApplicationInfo()     // Catch: java.lang.Throwable -> L85
            java.lang.String r8 = r8.packageName     // Catch: java.lang.Throwable -> L85
            android.content.pm.InstallSourceInfo r6 = defpackage.cg4.a(r6, r8)     // Catch: java.lang.Throwable -> L85
            java.lang.String r5 = defpackage.eg4.a(r6)     // Catch: java.lang.Throwable -> L85
        L85:
            r6 = r5
            int r5 = r11.e
            android.content.Context r8 = r11.d
            java.lang.String r8 = r8.getPackageName()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r5)
            java.lang.String r5 = ".android."
            r9.append(r5)
            r9.append(r8)
            java.lang.String r5 = r9.toString()
            wx3 r8 = ads_mobile_sdk.o21.f
            ads_mobile_sdk.ja1 r8 = r11.f
            com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig r8 = r8.a()
            java.lang.String r9 = ""
            if (r8 == 0) goto Lb4
            java.lang.String r8 = r8.c()
            if (r8 != 0) goto Lb5
        Lb4:
            r8 = r9
        Lb5:
            java.lang.String r8 = defpackage.wx3.e(r8)
            ads_mobile_sdk.ja1 r11 = r11.f
            com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig r11 = r11.a()
            if (r11 == 0) goto Lc9
            java.lang.String r11 = r11.c()
            if (r11 != 0) goto Lc8
            goto Lc9
        Lc8:
            r9 = r11
        Lc9:
            java.lang.String r9 = defpackage.wx3.i(r9)
            r10 = r7
            r7 = r5
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r12.<init>(r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zh2.s(r10):java.lang.Object");
    }
}
