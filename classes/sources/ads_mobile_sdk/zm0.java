package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zm0 extends t71 implements lm0 {
    public final /* synthetic */ an0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(an0 an0Var) {
        super(0);
        this.a = an0Var;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() throws PackageManager.NameNotFoundException {
        try {
            Context applicationContext = this.a.c.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = this.a.c;
            }
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo("com.android.vending", 128);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionCode + "." + packageInfo.packageName;
        } catch (Exception unused) {
            return null;
        }
    }
}
