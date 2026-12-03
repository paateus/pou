package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzae extends zzaf {
    public final /* synthetic */ zzai b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzae(zzai zzaiVar) {
        super(zzaiVar, null);
        Objects.requireNonNull(zzaiVar);
        this.b = zzaiVar;
    }

    @Override // com.google.android.play.core.hsdp.service.zzaf
    public final void J1(final String str) {
        Runnable runnable = new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzad
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.c.remove(str);
            }
        };
        zzai zzaiVar = this.b;
        zzaiVar.o().post(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzw
            @Override // java.lang.Runnable
            public final void run() {
                zzai.k(this.a, str, i, runnable);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzaf
    public final void K1(String str) {
        zzai zzaiVar = this.b;
        zzaiVar.o().post(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzw
            @Override // java.lang.Runnable
            public final void run() {
                zzai.k(this.a, str, i, runnable);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzaf
    public final void L1(final String str, final int i, final String str2) {
        Runnable runnable = new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzab
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentMap concurrentMap = this.a.b.c;
                String str3 = str;
                zzay zzayVar = (zzay) concurrentMap.remove(str3);
                if (zzayVar == null) {
                    Log.w("HsdpClientImpl", "No active overlay for target package: " + str3 + ". Cannot report error.");
                    return;
                }
                String str4 = str2;
                int i2 = i;
                Bundle bundle = new Bundle();
                bundle.putString("targetPackage", str3);
                bundle.putInt("errorCode", i2);
                bundle.putString("errorMessage", str4);
                zzayVar.a().onError(bundle);
            }
        };
        zzai zzaiVar = this.b;
        zzaiVar.o().post(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzw
            @Override // java.lang.Runnable
            public final void run() {
                zzai.k(this.a, str, i, runnable);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzaf
    public final void M1(final String str) {
        Runnable runnable = new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzac
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.c.remove(str);
            }
        };
        zzai zzaiVar = this.b;
        zzaiVar.o().post(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzw
            @Override // java.lang.Runnable
            public final void run() {
                zzai.k(this.a, str, i, runnable);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzaf
    public final void N1(String str) {
        zzai zzaiVar = this.b;
        zzaiVar.o().post(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzw
            @Override // java.lang.Runnable
            public final void run() {
                zzai.k(this.a, str, i, runnable);
            }
        });
    }
}
