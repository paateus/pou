package defpackage;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.lx0;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface mx0 extends IInterface {
    public static final String k = "android$support$customtabs$ICustomTabsService".replace('$', '.');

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

    int A(lx0 lx0Var, String str, Bundle bundle);

    boolean F1(lx0 lx0Var, Bundle bundle);

    boolean G0(lx0 lx0Var, Uri uri, int i, Bundle bundle);

    boolean Q0(lx0 lx0Var, Uri uri);

    boolean U0(lx0 lx0Var, Uri uri, Bundle bundle, List list);

    boolean a0(lx0 lx0Var);

    boolean b1(lx0 lx0Var, Bundle bundle);

    Bundle c0(String str, Bundle bundle);

    boolean e(lx0 lx0Var, Uri uri, Bundle bundle);

    boolean o1(lx0 lx0Var, int i, Uri uri, Bundle bundle);

    boolean p0(long j);

    boolean q0(lx0 lx0Var, Bundle bundle);

    boolean y0(lx0 lx0Var, IBinder iBinder, Bundle bundle);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class a extends Binder implements mx0 {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: mx0$a$a, reason: collision with other inner class name */
        public static class C0060a implements mx0 {
            public IBinder a;

            public C0060a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // defpackage.mx0
            public int A(lx0 lx0Var, String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(mx0.k);
                    parcelObtain.writeStrongInterface(lx0Var);
                    parcelObtain.writeString(str);
                    b.d(parcelObtain, bundle, 0);
                    this.a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.mx0
            public boolean Q0(lx0 lx0Var, Uri uri) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(mx0.k);
                    parcelObtain.writeStrongInterface(lx0Var);
                    b.d(parcelObtain, uri, 0);
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.mx0
            public boolean a0(lx0 lx0Var) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(mx0.k);
                    parcelObtain.writeStrongInterface(lx0Var);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // defpackage.mx0
            public boolean e(lx0 lx0Var, Uri uri, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(mx0.k);
                    parcelObtain.writeStrongInterface(lx0Var);
                    b.d(parcelObtain, uri, 0);
                    b.d(parcelObtain, bundle, 0);
                    this.a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.mx0
            public boolean p0(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(mx0.k);
                    parcelObtain.writeLong(j);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.mx0
            public boolean q0(lx0 lx0Var, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(mx0.k);
                    parcelObtain.writeStrongInterface(lx0Var);
                    b.d(parcelObtain, bundle, 0);
                    this.a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, mx0.k);
        }

        public static mx0 x0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(mx0.k);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof mx0)) ? new C0060a(iBinder) : (mx0) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = mx0.k;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 2:
                    boolean zP0 = p0(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(zP0 ? 1 : 0);
                    return true;
                case 3:
                    boolean zA0 = a0(lx0.a.x0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA0 ? 1 : 0);
                    return true;
                case 4:
                    lx0 lx0VarX0 = lx0.a.x0(parcel.readStrongBinder());
                    Uri uri = (Uri) b.c(parcel, Uri.CREATOR);
                    Parcelable.Creator creator = Bundle.CREATOR;
                    boolean zU0 = U0(lx0VarX0, uri, (Bundle) b.c(parcel, creator), parcel.createTypedArrayList(creator));
                    parcel2.writeNoException();
                    parcel2.writeInt(zU0 ? 1 : 0);
                    return true;
                case 5:
                    Bundle bundleC0 = c0(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.d(parcel2, bundleC0, 1);
                    return true;
                case 6:
                    boolean zF1 = F1(lx0.a.x0(parcel.readStrongBinder()), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zF1 ? 1 : 0);
                    return true;
                case 7:
                    boolean zQ0 = Q0(lx0.a.x0(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zQ0 ? 1 : 0);
                    return true;
                case 8:
                    int iA = A(lx0.a.x0(parcel.readStrongBinder()), parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iA);
                    return true;
                case 9:
                    boolean zO1 = o1(lx0.a.x0(parcel.readStrongBinder()), parcel.readInt(), (Uri) b.c(parcel, Uri.CREATOR), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zO1 ? 1 : 0);
                    return true;
                case 10:
                    boolean zQ02 = q0(lx0.a.x0(parcel.readStrongBinder()), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zQ02 ? 1 : 0);
                    return true;
                case 11:
                    boolean zE = e(lx0.a.x0(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zE ? 1 : 0);
                    return true;
                case 12:
                    boolean zG0 = G0(lx0.a.x0(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zG0 ? 1 : 0);
                    return true;
                case 13:
                    boolean zB1 = b1(lx0.a.x0(parcel.readStrongBinder()), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zB1 ? 1 : 0);
                    return true;
                case 14:
                    boolean zY0 = y0(lx0.a.x0(parcel.readStrongBinder()), parcel.readStrongBinder(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zY0 ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
