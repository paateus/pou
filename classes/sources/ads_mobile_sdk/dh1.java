package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import defpackage.i74;
import defpackage.n94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dh1 extends defpackage.jg3 {
    public int a = 0;
    public final Context b;
    public final String c;
    public n94 d;
    public ch1 e;

    public dh1(Context context) {
        this.b = context.getApplicationContext();
        this.c = a(context);
    }

    public final f23 a() throws RemoteException {
        Parcelable parcelable = null;
        if (this.a != 2 || this.d == null || this.e == null) {
            t72.a("Service not connected. Please start a connection before using the service.");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.c);
        try {
            i74 i74Var = (i74) this.d;
            i74Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(i74Var.b);
            int i = defpackage.sx3.a;
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            Parcel parcelA = i74Var.a(parcelObtain, 1);
            Parcelable.Creator creator = Bundle.CREATOR;
            if (parcelA.readInt() != 0) {
                parcelable = (Parcelable) creator.createFromParcel(parcelA);
            }
            parcelA.recycle();
            return new f23((Bundle) parcelable);
        } catch (RemoteException e) {
            defpackage.gp3.b("RemoteException getting install referrer information");
            this.a = 0;
            throw e;
        }
    }

    public static String a(Context context) {
        if (defpackage.yn.c() && SdkExtensions.getExtensionVersion(34) >= 8) {
            if (Process.isSdkSandbox()) {
                return defpackage.vk3.a(context.getSystemService(defpackage.uk3.a())).getClientPackageName();
            }
            return context.getPackageName();
        }
        return context.getPackageName();
    }
}
