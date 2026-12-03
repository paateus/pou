package com.vungle.ads.internal.ui;

import android.view.MotionEvent;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i implements com.vungle.ads.internal.ui.view.h {
    public final /* synthetic */ l a;

    public i(l lVar) {
        this.a = lVar;
    }

    @Override // com.vungle.ads.internal.ui.view.h
    public final boolean onTouch(MotionEvent motionEvent) {
        com.vungle.ads.internal.presenter.r rVar = this.a.a;
        if (rVar == null) {
            return false;
        }
        rVar.a(motionEvent);
        return false;
    }
}
