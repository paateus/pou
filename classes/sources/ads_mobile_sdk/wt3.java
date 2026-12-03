package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import defpackage.ca4;
import defpackage.ja4;
import defpackage.yf4;
import defpackage.z94;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wt3 extends yf4 implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    public static final /* synthetic */ int i = 0;
    public final o20 a;
    public final Context b;
    public final z94 c;
    public final ca4 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final ax h;

    public wt3(o20 o20Var, Context context, z94 z94Var) {
        o20Var.getClass();
        context.getClass();
        z94Var.getClass();
        this.a = o20Var;
        this.b = context;
        this.c = z94Var;
        this.d = new ca4(this, context, Looper.getMainLooper());
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = cx.c((b21) null, 1, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (r11 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        st3 st3Var;
        if (r10Var instanceof st3) {
            st3Var = (st3) r10Var;
            int i2 = st3Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                st3Var.d = i2 - Integer.MIN_VALUE;
            } else {
                st3Var = new st3(this, r10Var);
            }
        }
        Object objG = st3Var.b;
        Object objF = xz0.f();
        int i3 = st3Var.d;
        if (i3 == 0) {
            n32.b(objG);
            if (this.e.getAndSet(true)) {
                ax axVar = this.h;
                st3Var.d = 1;
                Object objG2 = axVar.G(st3Var);
                if (objG2 != objF) {
                    return objG2;
                }
            } else {
                this.d.checkAvailabilityAndConnect();
                ax axVar2 = this.h;
                st3Var.a = this;
                st3Var.d = 2;
                objG = axVar2.G(st3Var);
            }
            return objF;
        }
        if (i3 == 1) {
            n32.b(objG);
            return objG;
        }
        if (i3 != 2) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = st3Var.a;
        n32.b(objG);
        ja4 ja4Var = (ja4) objG;
        zn.d(this.a, (a20) null, (s20) null, new tt3(this, null), 3, (Object) null);
        return ja4Var;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        if (this.g.getAndSet(true)) {
            return;
        }
        zn.d(this.a, (a20) null, (s20) null, new vt3(this, null), 3, (Object) null);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        connectionResult.getClass();
        m01 m01Var = new m01("Failed to connect to GMSCore. Code: " + connectionResult.g() + ", message: " + connectionResult.h());
        if (this.f.getAndSet(true)) {
            return;
        }
        this.h.L(m01Var);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i2) {
        m01 m01Var = new m01("GMSCore connection suspended. Code: " + i2);
        if (this.f.getAndSet(true)) {
            return;
        }
        this.h.L(m01Var);
    }

    public final void a(oq0 oq0Var) {
        oq0Var.getClass();
        m01 m01Var = new m01(oq0Var.b() + ". Error code: " + oq0Var.a());
        if (this.f.getAndSet(true)) {
            return;
        }
        this.h.L(m01Var);
    }
}
