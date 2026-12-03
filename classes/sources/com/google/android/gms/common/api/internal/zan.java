package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zan extends zabw {
    public final /* synthetic */ Dialog a;
    public final /* synthetic */ zao b;

    public zan(zao zaoVar, Dialog dialog) {
        this.b = zaoVar;
        this.a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.zabw
    public final void a() {
        this.b.b.o();
        if (this.a.isShowing()) {
            this.a.dismiss();
        }
    }
}
