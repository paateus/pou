package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import defpackage.dd4;
import defpackage.r54;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kz0 implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    public final lz0 a;
    public final String b;
    public final String c;
    public final yn d;
    public final int e = 1;
    public final LinkedBlockingQueue f;
    public final HandlerThread g;
    public final dd4 h;
    public final long i;

    public kz0(Context context, yn ynVar, String str, String str2, dd4 dd4Var) {
        this.b = str;
        this.d = ynVar;
        this.c = str2;
        this.h = dd4Var;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.g = handlerThread;
        handlerThread.start();
        this.i = System.currentTimeMillis();
        this.a = new lz0(context, handlerThread.getLooper(), this, this, 19621000);
        this.f = new LinkedBlockingQueue();
        a();
    }

    public final void a(int i, long j, Exception exc) {
        dd4 dd4Var = this.h;
        if (dd4Var != null) {
            dd4Var.a(i, System.currentTimeMillis() - j, exc);
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        r54 r54Var;
        lz0 lz0Var;
        try {
            r54Var = (r54) this.a.getService();
        } catch (DeadObjectException | IllegalStateException unused) {
            r54Var = null;
        }
        if (r54Var != null) {
            try {
                kv2 kv2Var = new kv2(1, this.e, this.d.a, this.b, this.c);
                defpackage.h34 h34Var = (defpackage.h34) r54Var;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(h34Var.b);
                int i = defpackage.sx3.a;
                parcelObtain.writeInt(1);
                kv2Var.writeToParcel(parcelObtain, 0);
                Parcel parcelA = h34Var.a(parcelObtain, 3);
                mv2 mv2VarCreateFromParcel = parcelA.readInt() == 0 ? null : mv2.CREATOR.createFromParcel(parcelA);
                parcelA.recycle();
                a(5011, this.i, null);
                this.f.put(mv2VarCreateFromParcel);
                lz0Var = this.a;
            } catch (Throwable th) {
                try {
                    a(2010, this.i, new Exception(th));
                } finally {
                    lz0 lz0Var2 = this.a;
                    if (lz0Var2 != null && (lz0Var2.isConnected() || this.a.isConnecting())) {
                        this.a.disconnect();
                    }
                    this.g.quit();
                }
            }
            if (lz0Var != null && (lz0Var.isConnected() || this.a.isConnecting())) {
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) throws InterruptedException {
        try {
            a(4012, this.i, null);
            this.f.put(new mv2(null, 1, 1));
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) throws InterruptedException {
        try {
            a(4011, this.i, null);
            this.f.put(new mv2(null, 1, 1));
        } catch (InterruptedException unused) {
        }
    }

    public final void a() {
        this.a.checkAvailabilityAndConnect();
    }
}
