package com.fyber.inneractive.sdk.mraid;

import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d0 extends y {
    public final f0 a;

    public d0(f0 f0Var) {
        this.a = f0Var;
    }

    @Override // com.fyber.inneractive.sdk.mraid.y
    public final String a() {
        return "state: '" + this.a.toString().toLowerCase(Locale.US) + "'";
    }
}
