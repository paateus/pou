package com.fyber.inneractive.sdk.ignite;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class m {
    public static String a(Context context) throws Resources.NotFoundException, PackageManager.NameNotFoundException, l {
        String str;
        if (context == null) {
            throw new l("context was null");
        }
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        Iterator<ResolveInfo> it = packageManager.queryIntentServices(new Intent("com.digitalturbine.ignite.cl.IgniteRemoteService"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            ServiceInfo serviceInfo = it.next().serviceInfo;
            if (serviceInfo != null && (str = serviceInfo.packageName) != null) {
                break;
            }
        }
        if (str == null) {
            throw new l("No package on this device handles com.digitalturbine.ignite.cl.IgniteRemoteService (is Ignite installed, and is the <queries> block declared?)");
        }
        try {
            Resources resourcesForApplication = packageManager.getResourcesForApplication(str);
            int identifier = resourcesForApplication.getIdentifier("build_token", "string", str);
            if (identifier == 0) {
                throw new l("No string resource named 'build_token' in ".concat(str));
            }
            try {
                String string = resourcesForApplication.getString(identifier);
                if (string != null && !string.trim().isEmpty()) {
                    return string.trim();
                }
                throw new l("Resource 'build_token' in " + str + " was empty");
            } catch (Resources.NotFoundException e) {
                throw new l("Could not read 'build_token' from ".concat(str), e);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new l("Could not load resources for ".concat(str), e2);
        }
    }
}
