package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    public static int a(Parcel parcel) {
        return w(parcel, 20293);
    }

    public static void b(Parcel parcel, int i) {
        x(parcel, i);
    }

    public static void c(Parcel parcel, int i, boolean z) {
        v(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    public static void d(Parcel parcel, int i, Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                v(parcel, i, 0);
            }
        } else {
            int iW = w(parcel, i);
            parcel.writeBundle(bundle);
            x(parcel, iW);
        }
    }

    public static void e(Parcel parcel, int i, byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                v(parcel, i, 0);
            }
        } else {
            int iW = w(parcel, i);
            parcel.writeByteArray(bArr);
            x(parcel, iW);
        }
    }

    public static void f(Parcel parcel, int i, double d) {
        v(parcel, i, 8);
        parcel.writeDouble(d);
    }

    public static void g(Parcel parcel, int i, float f) {
        v(parcel, i, 4);
        parcel.writeFloat(f);
    }

    public static void h(Parcel parcel, int i, IBinder iBinder, boolean z) {
        if (iBinder == null) {
            if (z) {
                v(parcel, i, 0);
            }
        } else {
            int iW = w(parcel, i);
            parcel.writeStrongBinder(iBinder);
            x(parcel, iW);
        }
    }

    public static void i(Parcel parcel, int i, int i2) {
        v(parcel, i, 4);
        parcel.writeInt(i2);
    }

    public static void j(Parcel parcel, int i, int[] iArr, boolean z) {
        if (iArr == null) {
            if (z) {
                v(parcel, i, 0);
            }
        } else {
            int iW = w(parcel, i);
            parcel.writeIntArray(iArr);
            x(parcel, iW);
        }
    }

    public static void k(Parcel parcel, int i, Integer num, boolean z) {
        if (num != null) {
            v(parcel, i, 4);
            parcel.writeInt(num.intValue());
        } else if (z) {
            v(parcel, i, 0);
        }
    }

    public static void l(Parcel parcel, int i, long j) {
        v(parcel, i, 8);
        parcel.writeLong(j);
    }

    public static void m(Parcel parcel, int i, Long l, boolean z) {
        if (l != null) {
            v(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else if (z) {
            v(parcel, i, 0);
        }
    }

    public static void n(Parcel parcel, int i, Parcel parcel2, boolean z) {
        if (parcel2 == null) {
            if (z) {
                v(parcel, i, 0);
            }
        } else {
            int iW = w(parcel, i);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            x(parcel, iW);
        }
    }

    public static void o(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                v(parcel, i, 0);
            }
        } else {
            int iW = w(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            x(parcel, iW);
        }
    }

    public static void p(Parcel parcel, int i, short s) {
        v(parcel, i, 4);
        parcel.writeInt(s);
    }

    public static void q(Parcel parcel, int i, String str, boolean z) {
        if (str == null) {
            if (z) {
                v(parcel, i, 0);
            }
        } else {
            int iW = w(parcel, i);
            parcel.writeString(str);
            x(parcel, iW);
        }
    }

    public static void r(Parcel parcel, int i, String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                v(parcel, i, 0);
            }
        } else {
            int iW = w(parcel, i);
            parcel.writeStringArray(strArr);
            x(parcel, iW);
        }
    }

    public static void s(Parcel parcel, int i, List list, boolean z) {
        if (list == null) {
            if (z) {
                v(parcel, i, 0);
            }
        } else {
            int iW = w(parcel, i);
            parcel.writeStringList(list);
            x(parcel, iW);
        }
    }

    public static void t(Parcel parcel, int i, Parcelable[] parcelableArr, int i2, boolean z) {
        if (parcelableArr == null) {
            if (z) {
                v(parcel, i, 0);
                return;
            }
            return;
        }
        int iW = w(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                y(parcel, parcelable, i2);
            }
        }
        x(parcel, iW);
    }

    public static void u(Parcel parcel, int i, List list, boolean z) {
        if (list == null) {
            if (z) {
                v(parcel, i, 0);
                return;
            }
            return;
        }
        int iW = w(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                y(parcel, parcelable, 0);
            }
        }
        x(parcel, iW);
    }

    public static void v(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    public static int w(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void x(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    public static void y(Parcel parcel, Parcelable parcelable, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
