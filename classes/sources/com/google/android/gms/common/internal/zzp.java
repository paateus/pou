package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzp implements Handler.Callback {
    public final /* synthetic */ zzq a;

    public /* synthetic */ zzp(zzq zzqVar, byte[] bArr) {
        java.util.Objects.requireNonNull(zzqVar);
        this.a = zzqVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            zzq zzqVar = this.a;
            synchronized (zzqVar.g()) {
                try {
                    zzn zznVar = (zzn) message.obj;
                    zzo zzoVar = (zzo) zzqVar.g().get(zznVar);
                    if (zzoVar != null && zzoVar.p()) {
                        if (zzoVar.m()) {
                            zzoVar.d("GmsClientSupervisor");
                        }
                        zzqVar.g().remove(zznVar);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        zzq zzqVar2 = this.a;
        synchronized (zzqVar2.g()) {
            try {
                zzn zznVar2 = (zzn) message.obj;
                zzo zzoVar2 = (zzo) zzqVar2.g().get(zznVar2);
                if (zzoVar2 != null && zzoVar2.n() == 3) {
                    String strValueOf = String.valueOf(zznVar2);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentNameR = zzoVar2.r();
                    if (componentNameR == null) {
                        componentNameR = zznVar2.c();
                    }
                    if (componentNameR == null) {
                        String strB = zznVar2.b();
                        Preconditions.i(strB);
                        componentNameR = new ComponentName(strB, "unknown");
                    }
                    zzoVar2.onServiceDisconnected(componentNameR);
                }
            } finally {
            }
        }
        return true;
    }
}
