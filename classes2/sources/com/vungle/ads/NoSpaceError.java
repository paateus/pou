package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.d50;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class NoSpaceError extends VungleError {
    public /* synthetic */ NoSpaceError(String str, int i, d50 d50Var) {
        this((i & 1) != 0 ? "No space left on device" : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoSpaceError() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoSpaceError(String str) {
        super(Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE, str, null);
        str.getClass();
    }
}
