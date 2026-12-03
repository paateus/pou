package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ym0 extends t71 implements lm0 {
    public final /* synthetic */ an0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym0(an0 an0Var) {
        super(0);
        this.a = an0Var;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() throws PackageManager.NameNotFoundException {
        ActivityInfo activityInfo;
        Context applicationContext = this.a.c.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = this.a.c;
        }
        an0 an0Var = this.a;
        PackageManager packageManager = an0Var.c.getPackageManager();
        packageManager.getClass();
        ResolveInfo resolveInfoA = an0.a(an0Var, packageManager);
        if (resolveInfoA == null || (activityInfo = resolveInfoA.activityInfo) == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(activityInfo.packageName, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode + "." + activityInfo.packageName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }
}
