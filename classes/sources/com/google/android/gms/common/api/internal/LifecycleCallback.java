package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class LifecycleCallback {
    public final LifecycleFragment a;

    public LifecycleCallback(LifecycleFragment lifecycleFragment) {
        this.a = lifecycleFragment;
    }

    public static LifecycleFragment c(Activity activity) {
        return d(new LifecycleActivity(activity));
    }

    public static LifecycleFragment d(LifecycleActivity lifecycleActivity) {
        if (lifecycleActivity.a()) {
            return zzd.O1(lifecycleActivity.d());
        }
        if (lifecycleActivity.b()) {
            return zza.d(lifecycleActivity.c());
        }
        kn.a("Can't get fragment for unexpected activity.");
        return null;
    }

    public Activity b() {
        Activity activityC = this.a.c();
        Preconditions.i(activityC);
        return activityC;
    }

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public void e(int i, int i2, Intent intent) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
