package defpackage;

import ads_mobile_sdk.gc3;
import ads_mobile_sdk.hu2;
import ads_mobile_sdk.iu2;
import ads_mobile_sdk.lc3;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class be4 extends er3 {
    public be4() {
        super("com.google.android.play.core.prewarm.protocol.IPrewarmServiceCallback");
    }

    @Override // defpackage.er3
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        int i2 = sx3.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(y94.a("Parcel data not fully consumed, unread size: ", iDataAvail));
        }
        iu2 iu2Var = ((hu2) this).a;
        if (iu2Var.a != null) {
            iu2.c.a("detach", new Object[0]);
            lc3 lc3Var = iu2Var.a;
            lc3Var.getClass();
            lc3Var.b(new gc3(lc3Var));
        }
        return true;
    }
}
