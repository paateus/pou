package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzd extends zzz {
    public BaseGmsClient a;
    public final int b;

    public zzd(BaseGmsClient baseGmsClient, int i) {
        this.a = baseGmsClient;
        this.b = i;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void C0(int i, IBinder iBinder, Bundle bundle) {
        Preconditions.j(this.a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.a.onPostInitHandler(i, iBinder, bundle, this.b);
        this.a = null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void K0(int i, IBinder iBinder, zzj zzjVar) {
        BaseGmsClient baseGmsClient = this.a;
        Preconditions.j(baseGmsClient, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        Preconditions.i(zzjVar);
        baseGmsClient.zzc(zzjVar);
        C0(i, iBinder, zzjVar.f);
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void Y(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
