package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rf3 implements Runnable {
    public final /* synthetic */ rm3 a;

    public rf3(rm3 rm3Var) {
        this.a = rm3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:6|(7:8|(1:13)|44|(1:46)|47|48|60)|16|54|17|(2:24|(2:57|31))|44|(0)|47|48|60) */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, all -> 0x006e, blocks: (B:4:0x0005, B:6:0x0019, B:8:0x0024, B:10:0x002a, B:13:0x0030, B:44:0x009e, B:46:0x00af, B:47:0x00b4, B:16:0x0040, B:17:0x0044, B:24:0x0052, B:27:0x005b, B:34:0x006f, B:36:0x007b, B:37:0x007e, B:39:0x0084, B:41:0x0090, B:43:0x0092, B:49:0x00b6, B:31:0x0064), top: B:56:0x0005 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int componentEnabledSetting;
        id3 id3Var;
        synchronized (this.a.l) {
            try {
                Intent intent = new Intent();
                intent.setClassName(this.a.h, "com.digitalturbine.ignite.cl.IgniteRemoteService");
                Context context = this.a.e;
                if (context != null) {
                    PackageManager packageManager = context.getPackageManager();
                    ComponentName component = intent.getComponent();
                    if (component == null) {
                        ResolveInfo resolveInfoResolveService = packageManager.resolveService(intent, 0);
                        if (resolveInfoResolveService != null && resolveInfoResolveService.serviceInfo != null) {
                            ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
                            component = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        }
                        sd3.b("%s : Ignite service not available (disabled)", "IgniteAuthenticationComponent");
                        id3Var = this.a.n;
                        if (id3Var != null) {
                            id3Var.a("Service not available");
                        }
                    }
                    String packageName = component.getPackageName();
                    int applicationEnabledSetting = packageManager.getApplicationEnabledSetting(packageName);
                    if (applicationEnabledSetting != 2 && applicationEnabledSetting != 3 && applicationEnabledSetting != 4) {
                        if (packageManager.getApplicationInfo(packageName, 0).enabled && (componentEnabledSetting = packageManager.getComponentEnabledSetting(component)) != 2 && componentEnabledSetting != 3) {
                            rm3 rm3Var = this.a;
                            rm3Var.e.bindService(intent, rm3Var, 33);
                        }
                    }
                    sd3.b("%s : Ignite service not available (disabled)", "IgniteAuthenticationComponent");
                    id3Var = this.a.n;
                    if (id3Var != null) {
                    }
                }
            } catch (Throwable th) {
                Object[] objArr = {th};
                px0 px0Var = sd3.b.a;
                if (px0Var != null) {
                    px0Var.e("Failed to bind IgniteRemoteService", objArr);
                }
                if (th.getMessage() != null && th.getMessage().contains("Too many bind requests")) {
                } else {
                    tf3.b(zj3.ONE_DT_GENERAL_ERROR, ic3.a(th, ni3.IGNITE_SERVICE_UNAVAILABLE));
                }
            } finally {
            }
        }
    }
}
