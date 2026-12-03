package com.fyber.inneractive.sdk.flow;

import android.os.CountDownTimer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o0 extends CountDownTimer {
    public final /* synthetic */ r0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r0 r0Var, long j) {
        super(j, 1000L);
        this.a = r0Var;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        o0 o0Var = this.a.w;
        if (o0Var != null) {
            o0Var.cancel();
        }
        this.a.e(false);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        int i = ((int) j) / 1000;
        com.fyber.inneractive.sdk.interfaces.e eVar = this.a.k;
        if (eVar != null) {
            eVar.updateCloseCountdown(i);
        }
    }
}
