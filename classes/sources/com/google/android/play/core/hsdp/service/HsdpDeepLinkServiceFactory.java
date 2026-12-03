package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class HsdpDeepLinkServiceFactory {
    private static final String HPOA_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hpoa.service.HpoaService";
    private static final String HPOA_SERVICE_CLASS_NAME_FOR_TESTING = "com.google.android.play.core.hsdp.testapp.FakeHpoaService";
    private static final String HSDP_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hsdp.service.HsdpService";

    private HsdpDeepLinkServiceFactory() {
    }

    public static HsdpDeepLinkService create(Context context) {
        return createInternal(context, false, true);
    }

    private static Intent createHpoaServiceIntent(Context context, boolean z) {
        return z ? new Intent().setClassName(context.getPackageName(), HPOA_SERVICE_CLASS_NAME_FOR_TESTING) : new Intent().setClassName("com.android.vending", HPOA_SERVICE_CLASS_NAME);
    }

    public static Intent createHsdpServiceIntent() {
        return new Intent().setClassName("com.android.vending", HSDP_SERVICE_CLASS_NAME);
    }

    private static HsdpDeepLinkService createInternal(final Context context, boolean z, boolean z2) {
        if (!z2 && !(context instanceof Activity)) {
            kn.a("Context must be an Activity when using activity-based HSDP.");
            return null;
        }
        if (!z || (context instanceof Activity)) {
            final boolean z3 = ActivityManager.isRunningInTestHarness() || (Build.VERSION.SDK_INT >= 29 && ActivityManager.isRunningInUserTestHarness());
            return new zzat(context, com.google.android.gms.internal.playcore_hsdp.zzj.a(new com.google.android.gms.internal.playcore_hsdp.zzg() { // from class: com.google.android.play.core.hsdp.service.zzaj
                @Override // com.google.android.gms.internal.playcore_hsdp.zzg
                public final Object zza() {
                    return HsdpDeepLinkServiceFactory.lambda$createInternal$0(context, z3);
                }
            }), com.google.android.gms.internal.playcore_hsdp.zzj.a(new com.google.android.gms.internal.playcore_hsdp.zzg() { // from class: com.google.android.play.core.hsdp.service.zzak
                @Override // com.google.android.gms.internal.playcore_hsdp.zzg
                public final Object zza() {
                    return zzs.a(HsdpDeepLinkServiceFactory.createHsdpServiceIntent(), context);
                }
            }), z3, z2, z);
        }
        kn.a("Context must be an Activity when enabling loading panel.");
        return null;
    }

    public static /* synthetic */ zze lambda$createInternal$0(Context context, boolean z) {
        return new zzp(createHpoaServiceIntent(context, z), (Activity) context);
    }

    public static HsdpDeepLinkService create(Activity activity, boolean z) {
        return create(activity, z, false);
    }

    public static HsdpDeepLinkService create(Activity activity, boolean z, boolean z2) {
        return createInternal(activity, z, z2);
    }

    public static HsdpDeepLinkService create(Activity activity) {
        return create(activity, false);
    }
}
