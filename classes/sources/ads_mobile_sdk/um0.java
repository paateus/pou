package ads_mobile_sdk;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import defpackage.c40;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class um0 extends t71 implements lm0 {
    public final /* synthetic */ an0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um0(an0 an0Var) {
        super(0);
        this.a = an0Var;
    }

    public final Object invoke() {
        PackageManager packageManager = this.a.c.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        listQueryIntentActivities.getClass();
        if (resolveInfoResolveActivity != null) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (resolveInfoResolveActivity.activityInfo.name.equals(it.next().activityInfo.name)) {
                    return Boolean.valueOf(resolveInfoResolveActivity.activityInfo.packageName.equals(c40.c(this.a.c, null)));
                }
            }
        }
        return Boolean.FALSE;
    }
}
