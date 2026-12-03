package com.amazon.device.iap.internal.b.d;

import com.amazon.device.iap.internal.b.e;
import com.amazon.device.iap.internal.b.i;
import com.google.ads.mediation.vungle.VungleConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class b extends i {
    protected final boolean a;

    public b(e eVar, String str, boolean z) {
        super(eVar, "purchase_updates", str);
        this.a = z;
    }

    public void preExecution() {
        super.preExecution();
        a("cursor", this.a ? null : com.amazon.device.iap.internal.util.b.a((String) b().d().a(VungleConstants.KEY_USER_ID)));
    }
}
