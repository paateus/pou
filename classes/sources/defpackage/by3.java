package defpackage;

import ads_mobile_sdk.dl0;
import ads_mobile_sdk.fs;
import ads_mobile_sdk.wt3;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class by3 extends fs implements o14 {
    public by3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    public final void x0(dl0 dl0Var, wt3 wt3Var) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.b);
        int i = sx3.a;
        parcelObtain.writeInt(1);
        dl0Var.writeToParcel(parcelObtain, 0);
        if (wt3Var == null) {
            parcelObtain.writeStrongBinder(null);
        } else {
            parcelObtain.writeStrongBinder(wt3Var);
        }
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            this.a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }
}
