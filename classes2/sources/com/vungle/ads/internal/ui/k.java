package com.vungle.ads.internal.ui;

import android.content.Intent;
import com.vungle.ads.internal.presenter.y;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class k implements y {
    public final /* synthetic */ l a;

    public k(l lVar) {
        this.a = lVar;
    }

    public final lo1 a(Intent intent) {
        Object objB;
        intent.getClass();
        l lVar = this.a;
        try {
            l32.a aVar = l32.b;
            lVar.g.set(true);
            lVar.startActivityForResult(intent, Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        l lVar2 = this.a;
        Throwable thE = l32.e(objB);
        if (thE == null) {
            return new lo1(Boolean.TRUE, (Object) null);
        }
        lVar2.g.set(false);
        return new lo1(Boolean.FALSE, thE.getLocalizedMessage());
    }
}
