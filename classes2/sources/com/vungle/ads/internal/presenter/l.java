package com.vungle.ads.internal.presenter;

import defpackage.lm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l extends t71 implements lm0 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, String str2) {
        super(0);
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Blocked sub-frame MRAID command: ");
        sbA.append(this.a);
        sbA.append(' ');
        sbA.append(this.b);
        return sbA.toString();
    }
}
