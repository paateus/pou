package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzbb implements Application.ActivityLifecycleCallbacks {
    public final Activity a;
    public final /* synthetic */ zzbe b;

    public zzbb(zzbe zzbeVar, Activity activity) {
        Objects.requireNonNull(zzbeVar);
        this.b = zzbeVar;
        this.a = activity;
    }

    public final void b() {
        this.b.a.unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        zzbe zzbeVar = this.b;
        if (zzbeVar.g == null || !zzbeVar.m) {
            return;
        }
        zzbeVar.g.setOwnerActivity(activity);
        if (zzbeVar.b != null) {
            zzbeVar.b.a(activity);
        }
        zzbb zzbbVar = (zzbb) zzbeVar.l.getAndSet(null);
        if (zzbbVar != null) {
            zzbbVar.b();
            zzbb zzbbVar2 = new zzbb(zzbeVar, activity);
            zzbeVar.a.registerActivityLifecycleCallbacks(zzbbVar2);
            zzbeVar.l.set(zzbbVar2);
        }
        if (zzbeVar.g != null) {
            zzbeVar.g.show();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity != this.a) {
            return;
        }
        if (activity.isChangingConfigurations()) {
            zzbe zzbeVar = this.b;
            if (zzbeVar.m && zzbeVar.g != null) {
                zzbeVar.g.dismiss();
                return;
            }
        }
        this.b.i(new zzg(3, "Activity is destroyed."));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
