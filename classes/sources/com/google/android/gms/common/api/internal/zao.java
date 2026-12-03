package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zao implements Runnable {
    public final zam a;
    public final /* synthetic */ zap b;

    public zao(zap zapVar, zam zamVar) {
        this.b = zapVar;
        this.a = zamVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.b) {
            ConnectionResult connectionResultB = this.a.b();
            boolean zK = connectionResultB.k();
            zap zapVar = this.b;
            if (zK) {
                zapVar.a.startActivityForResult(GoogleApiActivity.a(zapVar.b(), (PendingIntent) Preconditions.i(connectionResultB.j()), this.a.a(), false), 1);
                return;
            }
            if (zapVar.e.c(zapVar.b(), connectionResultB.g(), null) != null) {
                zap zapVar2 = this.b;
                zapVar2.e.y(zapVar2.b(), zapVar2.a, connectionResultB.g(), 2, this.b);
                return;
            }
            int iG = connectionResultB.g();
            zap zapVar3 = this.b;
            if (iG != 18) {
                zapVar3.l(connectionResultB, this.a.a());
                return;
            }
            Dialog dialogT = zapVar3.e.t(zapVar3.b(), zapVar3);
            zap zapVar4 = this.b;
            zapVar4.e.u(zapVar4.b().getApplicationContext(), new zan(this, dialogT));
        }
    }
}
