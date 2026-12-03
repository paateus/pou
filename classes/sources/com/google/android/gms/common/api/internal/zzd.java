package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzd extends Fragment implements LifecycleFragment {
    public static final WeakHashMap d0 = new WeakHashMap();
    public final zzc c0 = new zzc();

    public static zzd O1(FragmentActivity fragmentActivity) {
        zzd zzdVar;
        FragmentManager fragmentManagerP = fragmentActivity.p();
        WeakHashMap weakHashMap = d0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(fragmentActivity);
        if (weakReference != null && (zzdVar = (zzd) weakReference.get()) != null) {
            return zzdVar;
        }
        try {
            zzd zzdVar2 = (zzd) fragmentManagerP.j0("SLifecycleFragmentImpl");
            if (zzdVar2 == null || zzdVar2.g0()) {
                zzdVar2 = new zzd();
                fragmentManagerP.p().d(zzdVar2, "SLifecycleFragmentImpl").g();
            }
            weakHashMap.put(fragmentActivity, new WeakReference(zzdVar2));
            return zzdVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void M0() {
        super.M0();
        this.c0.e();
    }

    @Override // androidx.fragment.app.Fragment
    public final void N0(Bundle bundle) {
        super.N0(bundle);
        this.c0.g(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void O0() {
        super.O0();
        this.c0.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void P0() {
        super.P0();
        this.c0.h();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        this.c0.b(str, lifecycleCallback);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final LifecycleCallback b(String str, Class cls) {
        return this.c0.a(str, cls);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final Activity c() {
        return i();
    }

    @Override // androidx.fragment.app.Fragment
    public final void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.f(str, fileDescriptor, printWriter, strArr);
        this.c0.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.fragment.app.Fragment
    public final void m0(int i, int i2, Intent intent) {
        super.m0(i, i2, intent);
        this.c0.f(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void r0(Bundle bundle) {
        super.r0(bundle);
        this.c0.c(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void w0() {
        super.w0();
        this.c0.i();
    }
}
