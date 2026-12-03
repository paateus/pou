package ads_mobile_sdk;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ic3 extends x93 {
    public final /* synthetic */ IBinder b;
    public final /* synthetic */ kc3 c;

    public ic3(kc3 kc3Var, IBinder iBinder) {
        this.c = kc3Var;
        this.b = iBinder;
    }

    @Override // ads_mobile_sdk.x93
    public final void a() throws RemoteException {
        lc3 lc3Var = this.c.a;
        lc3Var.n = (IInterface) lc3Var.i.a(this.b);
        lc3 lc3Var2 = this.c.a;
        int i = 0;
        lc3Var2.b.a("linkToDeath", new Object[0]);
        try {
            lc3Var2.n.asBinder().linkToDeath(lc3Var2.k, 0);
        } catch (RemoteException e) {
            pt1 pt1Var = lc3Var2.b;
            Object[] objArr = new Object[0];
            pt1Var.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", pt1.a(pt1Var.a, "linkToDeath failed", objArr), e);
            }
        }
        lc3 lc3Var3 = this.c.a;
        lc3Var3.g = false;
        ArrayList arrayList = lc3Var3.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        this.c.a.d.clear();
    }
}
