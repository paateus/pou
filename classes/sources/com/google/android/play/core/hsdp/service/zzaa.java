package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzaa extends zzag {
    public final /* synthetic */ HsdpDeepLinkService.HsdpPrewarmListener b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaa(zzai zzaiVar, HsdpDeepLinkService.HsdpPrewarmListener hsdpPrewarmListener) {
        super(zzaiVar, null);
        this.b = hsdpPrewarmListener;
        Objects.requireNonNull(zzaiVar);
    }

    @Override // com.google.android.play.core.hsdp.service.zzag
    public final void J1() {
        this.b.onCompleted(new Bundle());
    }

    @Override // com.google.android.play.core.hsdp.service.zzag
    public final void K1(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("errorCode", i);
        bundle.putString("errorMessage", str);
        this.b.onError(bundle);
    }
}
