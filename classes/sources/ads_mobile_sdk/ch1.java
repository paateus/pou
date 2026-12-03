package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import defpackage.i74;
import defpackage.j84;
import defpackage.n94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ch1 implements ServiceConnection {
    public final defpackage.az3 a;
    public final /* synthetic */ dh1 b;

    public ch1(dh1 dh1Var, rh1 rh1Var) {
        this.b = dh1Var;
        this.a = rh1Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        n94 i74Var;
        defpackage.gp3.a("Install Referrer service connected.");
        dh1 dh1Var = this.b;
        int i = j84.i;
        if (iBinder == null) {
            i74Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            i74Var = iInterfaceQueryLocalInterface instanceof n94 ? (n94) iInterfaceQueryLocalInterface : new i74(iBinder);
        }
        dh1Var.d = i74Var;
        this.b.a = 2;
        ((rh1) this.a).a(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        defpackage.gp3.b("Install Referrer service disconnected.");
        dh1 dh1Var = this.b;
        dh1Var.d = null;
        dh1Var.a = 0;
        this.a.getClass();
    }
}
