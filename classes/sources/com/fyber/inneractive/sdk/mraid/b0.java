package com.fyber.inneractive.sdk.mraid;

import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b0 extends y {
    public final com.fyber.inneractive.sdk.web.b0 a;

    public b0(com.fyber.inneractive.sdk.web.b0 b0Var) {
        this.a = b0Var;
    }

    @Override // com.fyber.inneractive.sdk.mraid.y
    public final String a() {
        return "placementType: '" + this.a.toString().toLowerCase(Locale.US) + "'";
    }
}
