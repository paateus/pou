package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zaab extends zag {
    public final ListenerHolder a;

    @Override // com.google.android.gms.common.moduleinstall.internal.zah
    public final void h1(ModuleInstallStatusUpdate moduleInstallStatusUpdate) {
        this.a.c(new zaaa(this, moduleInstallStatusUpdate));
    }
}
