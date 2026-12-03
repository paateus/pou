package defpackage;

import ads_mobile_sdk.dl0;
import ads_mobile_sdk.oq0;
import ads_mobile_sdk.q01;
import ads_mobile_sdk.wt3;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class yf4 extends er3 {
    public yf4() {
        super("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
    }

    @Override // defpackage.er3
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            String string = parcel.readString();
            Parcelable.Creator<dl0> creator = dl0.CREATOR;
            int i2 = sx3.a;
            dl0 dl0Var = (dl0) (parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null);
            int iDataAvail = parcel.dataAvail();
            if (iDataAvail > 0) {
                throw new BadParcelableException(y94.a("Parcel data not fully consumed, unread size: ", iDataAvail));
            }
            wt3 wt3Var = (wt3) this;
            string.getClass();
            dl0Var.getClass();
            q01 q01Var = new q01(string);
            if (!wt3Var.f.getAndSet(true)) {
                wt3Var.h.L(q01Var);
            }
        } else {
            if (i != 2) {
                return false;
            }
            Parcelable.Creator<oq0> creator2 = oq0.CREATOR;
            int i3 = sx3.a;
            oq0 oq0Var = (oq0) (parcel.readInt() != 0 ? creator2.createFromParcel(parcel) : null);
            int iDataAvail2 = parcel.dataAvail();
            if (iDataAvail2 > 0) {
                throw new BadParcelableException(y94.a("Parcel data not fully consumed, unread size: ", iDataAvail2));
            }
            ((wt3) this).a(oq0Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
