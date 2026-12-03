package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import defpackage.b84;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rz0 extends AbstractSafeParcelable {
    public static final Parcelable.Creator<rz0> CREATOR = new b84();
    public final int a;
    public fh b = null;
    public byte[] c;

    public rz0(byte[] bArr, int i) {
        this.a = i;
        this.c = bArr;
        a();
    }

    public final void a() {
        fh fhVar = this.b;
        if (fhVar != null || this.c == null) {
            if (fhVar == null || this.c != null) {
                if (fhVar != null && this.c != null) {
                    t72.a("Invalid internal representation - full");
                } else if (fhVar == null && this.c == null) {
                    t72.a("Invalid internal representation - empty");
                } else {
                    t72.a("Impossible");
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.a);
        byte[] bArrC = this.c;
        if (bArrC == null) {
            bArrC = this.b.c();
        }
        SafeParcelWriter.e(parcel, 2, bArrC, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
