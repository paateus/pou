package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzat implements HsdpDeepLinkService {
    public final Context a;
    public final com.google.android.gms.internal.playcore_hsdp.zzg b;
    public final com.google.android.gms.internal.playcore_hsdp.zzg c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final zzax g;
    public Application.ActivityLifecycleCallbacks h;

    public zzat(Context context, com.google.android.gms.internal.playcore_hsdp.zzg zzgVar, com.google.android.gms.internal.playcore_hsdp.zzg zzgVar2, boolean z, boolean z2, boolean z3) {
        boolean z4 = false;
        if (z3 && (context instanceof Activity)) {
            z4 = true;
        }
        zzax zzaxVar = context instanceof Activity ? new zzax((Activity) context) : null;
        this.h = null;
        this.a = context;
        this.b = zzgVar;
        this.c = zzgVar2;
        this.d = z;
        this.e = z2;
        this.f = z4;
        this.g = zzaxVar;
    }

    public static void f(String str, HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener, Map map, zze zzeVar, Activity activity) {
        zzeVar.a(str, zza.c(activity), zza.b(activity), hsdpDeepLinkServiceListener, map);
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService
    public final void a(String str, String str2, HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener, Map map, boolean z) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Context context = this.a;
        Intent intentB = zzq.b(str, str2, context.getPackageName(), map);
        if (!this.e) {
            Activity activity = (Activity) context;
            if (this.g == null) {
                t72.a("hsdpLoadingPanel cannot be null when using activity-based HSDP.");
                return;
            }
            intentB.addFlags(536870912);
            intentB.addFlags(262144);
            if (activity.getPackageManager().resolveActivity(intentB, 65536) != null) {
                e();
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity found.");
                activity.startActivityForResult(intentB, 0);
                hsdpDeepLinkServiceListener.onDeepLinkStarted();
                f(str, hsdpDeepLinkServiceListener, map, (zze) this.b.zza(), activity);
                return;
            }
            if (!this.d) {
                activity.startActivityForResult(zzq.a(str, str2, map), 0);
                return;
            } else {
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity not found. Ignoring error and still showing HPOA affordance.");
                f(str, hsdpDeepLinkServiceListener, map, (zze) this.b.zza(), activity);
                return;
            }
        }
        Uri data = intentB.getData();
        if (data == null) {
            Bundle bundle = new Bundle();
            bundle.putString("errorMessage", "Deeplink URL is null.");
            hsdpDeepLinkServiceListener.onError(bundle);
            return;
        }
        String string = data.toString();
        if (context instanceof Activity) {
            com.google.android.gms.internal.playcore_hsdp.zzg zzgVar = this.c;
            Activity activity2 = (Activity) context;
            if (!((zzr) zzgVar.zza()).u()) {
                e();
            }
            ((zzr) zzgVar.zza()).b(str, string, activity2.getWindow().getDecorView().getWindowToken(), zza.c(activity2), zza.b(activity2), z, !this.f ? new zzan(this, hsdpDeepLinkServiceListener, activity2, str, str2, map) : new zzar(this, hsdpDeepLinkServiceListener, activity2, str, str2, map));
            return;
        }
        Intent intent = new Intent(context, (Class<?>) HsdpShimActivity.class);
        intent.putExtra("target_package_name", str);
        intent.putExtra("referrer", str2);
        intent.putExtra("auto_trigger", z);
        intent.putExtra("deeplink_url", string);
        if (map != null) {
            Bundle bundle2 = new Bundle();
            for (Map.Entry entry : map.entrySet()) {
                bundle2.putString((String) entry.getKey(), (String) entry.getValue());
            }
            intent.putExtra("extra_query_params_bundle", bundle2);
        }
        intent.addFlags(262144);
        intent.addFlags(268435456);
        Log.i("HsdpDeepLinkServiceImpl", "Starting HSDP Shim Activity.");
        context.startActivity(intent);
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService
    public final void b(List list, HsdpDeepLinkService.HsdpPrewarmListener hsdpPrewarmListener) {
        ((zzr) this.c.zza()).d(list, hsdpPrewarmListener);
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService
    public final void c(String str) {
        ((zzr) this.c.zza()).a(str);
        d();
    }

    public final void d() {
        if (this.f) {
            Context context = this.a;
            zzax zzaxVar = this.g;
            Activity activity = (Activity) context;
            if (zzaxVar == null) {
                t72.a("hsdpLoadingPanel cannot be null when loading panel is enabled.");
                return;
            }
            zzaxVar.b();
            if (this.h != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(this.h);
                this.h = null;
            }
        }
    }

    public final void e() throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        if (this.f) {
            Context context = this.a;
            zzax zzaxVar = this.g;
            Activity activity = (Activity) context;
            if (zzaxVar == null) {
                t72.a("hsdpLoadingPanel cannot be null when enabling loading panel.");
                return;
            }
            if (zzaxVar.c == null) {
                if (this.h != null) {
                    activity.getApplication().unregisterActivityLifecycleCallbacks(this.h);
                }
                this.h = new zzal(this, activity);
                activity.getApplication().registerActivityLifecycleCallbacks(this.h);
                zzaxVar.c();
            }
        }
    }
}
