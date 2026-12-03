package com.google.android.play.core.hsdp.service;

import android.view.View;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzaw implements View.OnClickListener {
    public final /* synthetic */ zzax a;

    public zzaw(zzax zzaxVar) {
        Objects.requireNonNull(zzaxVar);
        this.a = zzaxVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.b();
    }
}
