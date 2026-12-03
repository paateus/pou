package org.chromium.net.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import defpackage.b72;
import org.chromium.net.impl.b;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class d {
    public static final Object a = new Object();
    public static Context b;
    public static Bundle c;

    public static Bundle a(Context context) {
        Bundle bundle;
        ServiceInfo serviceInfo;
        Bundle bundle2;
        Context applicationContext = context.getApplicationContext();
        synchronized (a) {
            if (applicationContext != b) {
                b72 b72VarA = b72.a("CronetManifest#getMetaData fetching info");
                try {
                    try {
                        serviceInfo = applicationContext.getPackageManager().getServiceInfo(new ComponentName(applicationContext, "android.net.http.MetaDataHolder"), 787072);
                    } finally {
                    }
                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                    serviceInfo = null;
                }
                if (serviceInfo == null || (bundle2 = serviceInfo.metaData) == null) {
                    bundle2 = new Bundle();
                }
                c = bundle2;
                b = applicationContext;
                if (b72VarA != null) {
                    b72VarA.close();
                }
            }
            bundle = c;
        }
        return bundle;
    }

    public static boolean b(Context context) throws ClassNotFoundException {
        boolean z = false;
        try {
            Class.forName("org.chromium.net.impl.NativeCronetEngineBuilderImpl", false, d.class.getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        return a(context).getBoolean("android.net.http.EnableTelemetry", !z);
    }

    public static boolean c(Context context, b.c cVar) {
        return a(context).getBoolean("android.net.http.EnableTelemetry", cVar == b.c.e || cVar == b.c.c);
    }

    public static boolean d(Context context) {
        return a(context).getBoolean("android.net.http.ReadHttpFlags", true);
    }
}
