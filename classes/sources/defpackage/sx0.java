package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface sx0 extends IInterface {
    public static final String o = "android$support$customtabs$trusted$ITrustedWebActivityService".replace('$', '.');

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public static Object c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void d(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }
    }

    Bundle E();

    int J0();

    Bundle M0();

    Bundle O0(Bundle bundle);

    void X0(Bundle bundle);

    Bundle Y0(Bundle bundle);

    Bundle g0(String str, Bundle bundle, IBinder iBinder);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class a extends Binder implements sx0 {
        public a() {
            attachInterface(this, sx0.o);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = sx0.o;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 2:
                    Bundle bundleY0 = Y0((Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.d(parcel2, bundleY0, 1);
                    return true;
                case 3:
                    X0((Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int iJ0 = J0();
                    parcel2.writeNoException();
                    parcel2.writeInt(iJ0);
                    return true;
                case 5:
                    Bundle bundleE = E();
                    parcel2.writeNoException();
                    b.d(parcel2, bundleE, 1);
                    return true;
                case 6:
                    Bundle bundleO0 = O0((Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.d(parcel2, bundleO0, 1);
                    return true;
                case 7:
                    Bundle bundleM0 = M0();
                    parcel2.writeNoException();
                    b.d(parcel2, bundleM0, 1);
                    return true;
                case 8:
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
                case 9:
                    Bundle bundleG0 = g0(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    b.d(parcel2, bundleG0, 1);
                    return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
