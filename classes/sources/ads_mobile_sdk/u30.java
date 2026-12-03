package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u30 implements pu3 {
    public final defpackage.vl3 a;

    public u30(vh1 vh1Var) {
        this.a = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        PackageInfo packageInfo;
        Context context = (Context) this.a.get();
        context.getClass();
        PackageManager packageManager = context.getPackageManager();
        return Integer.valueOf((packageManager == null || (packageInfo = packageManager.getPackageInfo(context.getPackageName(), 128)) == null) ? 0 : packageInfo.versionCode);
    }
}
