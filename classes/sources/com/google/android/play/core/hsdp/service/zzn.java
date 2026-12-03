package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzn extends com.google.android.play.core.hsdp.protocol.zzd {
    public /* synthetic */ zzn(zzo zzoVar) {
    }

    public abstract void J1();

    public abstract void K1();

    public abstract void L1(int i);

    public abstract void M1();

    public abstract void N1();

    public abstract void O1();

    public abstract void P1();

    public abstract void Q1();

    @Override // com.google.android.play.core.hsdp.protocol.zze
    public final void c(Bundle bundle) {
        int i = bundle.getInt("statusCode", 9270);
        if (i == 9281) {
            Log.i("HpoaClientImpl", "onStateChange: HPOA_SERVICE_NO_OP");
            return;
        }
        if (i == 9282) {
            J1();
            return;
        }
        switch (i) {
            case 9271:
                O1();
                break;
            case 9272:
                N1();
                break;
            case 9273:
                P1();
                break;
            case 9274:
                m();
                break;
            case 9275:
                Q1();
                break;
            case 9276:
                K1();
                break;
            case 9277:
                M1();
                break;
            default:
                L1(i);
                break;
        }
    }

    public abstract void m();
}
