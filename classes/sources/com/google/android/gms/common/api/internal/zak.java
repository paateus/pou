package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zak extends zap {
    public final SparseArray f;

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.f.size(); i++) {
            zaj zajVarU = u(i);
            if (zajVarU != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(zajVarU.a);
                printWriter.println(":");
                zajVarU.b.f(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        SparseArray sparseArray = this.f;
        Log.d("AutoManageHelper", "onStart " + this.b + " " + String.valueOf(sparseArray));
        if (this.c.get() == null) {
            for (int i = 0; i < this.f.size(); i++) {
                zaj zajVarU = u(i);
                if (zajVarU != null) {
                    zajVarU.b.d();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        for (int i = 0; i < this.f.size(); i++) {
            zaj zajVarU = u(i);
            if (zajVarU != null) {
                zajVarU.b.e();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap
    public final void m(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        zaj zajVar = (zaj) this.f.get(i);
        if (zajVar != null) {
            t(i);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = zajVar.c;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap
    public final void n() {
        for (int i = 0; i < this.f.size(); i++) {
            zaj zajVarU = u(i);
            if (zajVarU != null) {
                zajVarU.b.d();
            }
        }
    }

    public final void t(int i) {
        zaj zajVar = (zaj) this.f.get(i);
        this.f.remove(i);
        if (zajVar != null) {
            zajVar.b.i(zajVar);
            zajVar.b.e();
        }
    }

    public final zaj u(int i) {
        if (this.f.size() <= i) {
            return null;
        }
        SparseArray sparseArray = this.f;
        return (zaj) sparseArray.get(sparseArray.keyAt(i));
    }
}
