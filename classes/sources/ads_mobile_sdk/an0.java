package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import defpackage.z94;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class an0 extends nc1 {
    public final Context c;
    public final z94 d;
    public final PackageManager e;
    public final defpackage.g81 f;
    public final defpackage.g81 g;
    public final defpackage.g81 h;
    public final defpackage.g81 i;
    public final defpackage.g81 j;
    public final defpackage.g81 k;
    public final defpackage.g81 l;
    public final defpackage.g81 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an0(Context context, z94 z94Var) {
        super(s11.CUI_NAME_DEVICE_PROPERTIES_INIT_TASK, 2);
        context.getClass();
        z94Var.getClass();
        this.c = context;
        this.d = z94Var;
        this.e = context.getPackageManager();
        this.f = i81.a(new tm0(this));
        this.g = i81.a(new xm0(this));
        this.h = i81.a(vm0.a);
        this.i = i81.a(new zm0(this));
        this.j = i81.a(new ym0(this));
        this.k = i81.a(new um0(this));
        this.l = i81.a(new sm0(this));
        this.m = i81.a(new wm0(this));
    }

    public final boolean a(Intent intent) {
        PackageManager packageManager = this.c.getPackageManager();
        if (packageManager != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                List listQueryIntentActivities = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L));
                listQueryIntentActivities.getClass();
                if (!listQueryIntentActivities.isEmpty()) {
                    return true;
                }
            } else {
                List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent, 0);
                listQueryIntentActivities2.getClass();
                if (!listQueryIntentActivities2.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean g() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final boolean i() {
        if (vz0.a(Environment.getExternalStorageState(), "mounted")) {
            return Build.VERSION.SDK_INT >= 30 || this.c.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        }
        return false;
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        this.f.getValue();
        this.h.getValue();
        this.g.getValue();
        this.i.getValue();
        this.j.getValue();
        this.k.getValue();
        this.l.getValue();
        this.m.getValue();
        return new q01(j03.a);
    }

    public static final ResolveInfo a(an0 an0Var, PackageManager packageManager) {
        an0Var.getClass();
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.gms.ads")), 65536);
    }
}
