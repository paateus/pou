package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.RemoteException;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class eh1 {
    public final Context a;
    public dh1 b;

    public eh1(Context context) {
        context.getClass();
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(rh1 rh1Var) {
        ServiceInfo serviceInfo;
        rh1Var.getClass();
        Context context = this.a;
        if (context == null) {
            kn.a("Please provide a valid Context.");
            return;
        }
        dh1 dh1Var = new dh1(context);
        int i = dh1Var.a;
        if (i == 2 && dh1Var.d != null && dh1Var.e != null) {
            defpackage.gp3.a("Service connection is valid. No need to re-initialize.");
            rh1Var.a(0);
        } else if (i == 1) {
            defpackage.gp3.b("Client is already in the process of connecting to the service.");
            rh1Var.a(3);
        } else if (i == 3) {
            defpackage.gp3.b("Client was already closed and can't be reused. Please create another instance.");
            rh1Var.a(3);
        } else {
            defpackage.gp3.a("Starting install referrer service setup.");
            Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
            intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
            List<ResolveInfo> listQueryIntentServices = dh1Var.b.getPackageManager().queryIntentServices(intent, 0);
            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
                dh1Var.a = 0;
                defpackage.gp3.a("Install Referrer service unavailable on device.");
                rh1Var.a(2);
            } else {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!"com.android.vending".equals(str) || str2 == null) {
                    defpackage.gp3.b("Play Store missing or incompatible. Version 8.3.73 or later required.");
                    dh1Var.a = 0;
                    rh1Var.a(2);
                } else {
                    try {
                        if (dh1Var.b.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                            Intent intent2 = new Intent(intent);
                            ch1 ch1Var = new ch1(dh1Var, rh1Var);
                            dh1Var.e = ch1Var;
                            try {
                                if (dh1Var.b.bindService(intent2, ch1Var, 1)) {
                                    defpackage.gp3.a("Service was bonded successfully.");
                                } else {
                                    defpackage.gp3.b("Connection to service is blocked.");
                                    dh1Var.a = 0;
                                    rh1Var.a(1);
                                }
                            } catch (SecurityException unused) {
                                defpackage.gp3.b("No permission to connect to service.");
                                dh1Var.a = 0;
                                rh1Var.a(4);
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                    }
                }
            }
        }
        this.b = dh1Var;
    }

    public final f23 a() {
        try {
            dh1 dh1Var = this.b;
            if (dh1Var == null || dh1Var.a != 2 || dh1Var.d == null || dh1Var.e == null) {
                return null;
            }
            return dh1Var.a();
        } catch (RemoteException unused) {
            return null;
        }
    }
}
