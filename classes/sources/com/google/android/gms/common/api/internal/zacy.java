package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zacy implements Runnable {
    public final /* synthetic */ Result a;
    public final /* synthetic */ zada b;

    public zacy(zada zadaVar, Result result) {
        this.b = zadaVar;
        this.a = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GoogleApiClient googleApiClient;
        try {
            try {
                ThreadLocal threadLocal = BasePendingResult.p;
                threadLocal.set(Boolean.TRUE);
                PendingResult pendingResultB = ((ResultTransform) Preconditions.i(this.b.a)).b(this.a);
                zada zadaVar = this.b;
                zadaVar.h.sendMessage(zadaVar.h.obtainMessage(0, pendingResultB));
                threadLocal.set(Boolean.FALSE);
                zada zadaVar2 = this.b;
                zada.o(this.a);
                googleApiClient = (GoogleApiClient) this.b.g.get();
                if (googleApiClient == null) {
                    return;
                }
            } catch (RuntimeException e) {
                zada zadaVar3 = this.b;
                zadaVar3.h.sendMessage(zadaVar3.h.obtainMessage(1, e));
                BasePendingResult.p.set(Boolean.FALSE);
                zada zadaVar4 = this.b;
                zada.o(this.a);
                googleApiClient = (GoogleApiClient) this.b.g.get();
                if (googleApiClient == null) {
                    return;
                }
            }
            googleApiClient.k(this.b);
        } catch (Throwable th) {
            BasePendingResult.p.set(Boolean.FALSE);
            zada zadaVar5 = this.b;
            zada.o(this.a);
            GoogleApiClient googleApiClient2 = (GoogleApiClient) this.b.g.get();
            if (googleApiClient2 != null) {
                googleApiClient2.k(this.b);
            }
            throw th;
        }
    }
}
