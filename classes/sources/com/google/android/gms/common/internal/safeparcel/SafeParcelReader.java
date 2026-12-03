package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class SafeParcelReader {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb.append(str);
            sb.append(" Parcel: pos=");
            sb.append(iDataPosition);
            sb.append(" size=");
            sb.append(iDataSize);
            super(sb.toString());
        }
    }

    private SafeParcelReader() {
    }

    public static int A(Parcel parcel, int i) {
        I(parcel, i, 4);
        return parcel.readInt();
    }

    public static Integer B(Parcel parcel, int i) {
        int iF = F(parcel, i);
        if (iF == 0) {
            return null;
        }
        J(parcel, i, iF, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long C(Parcel parcel, int i) {
        I(parcel, i, 8);
        return parcel.readLong();
    }

    public static Long D(Parcel parcel, int i) {
        int iF = F(parcel, i);
        if (iF == 0) {
            return null;
        }
        J(parcel, i, iF, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static short E(Parcel parcel, int i) {
        I(parcel, i, 4);
        return (short) parcel.readInt();
    }

    public static int F(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void G(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + F(parcel, i));
    }

    public static int H(Parcel parcel) {
        int iY = y(parcel);
        int iF = F(parcel, iY);
        int iU = u(iY);
        int iDataPosition = parcel.dataPosition();
        if (iU != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iY))), parcel);
        }
        int i = iF + iDataPosition;
        if (i >= iDataPosition && i <= parcel.dataSize()) {
            return i;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i);
        throw new ParseException(sb.toString(), parcel);
    }

    public static void I(Parcel parcel, int i, int i2) {
        int iF = F(parcel, i);
        if (iF == i2) {
            return;
        }
        String hexString = Integer.toHexString(iF);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(iF).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iF);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }

    public static void J(Parcel parcel, int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        String hexString = Integer.toHexString(i2);
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i2).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i3);
        sb.append(" got ");
        sb.append(i2);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }

    public static BigDecimal a(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i2 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iF);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i2);
    }

    public static BigDecimal[] b(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bigDecimalArr[i3] = new BigDecimal(new BigInteger(bArrCreateByteArray), parcel.readInt());
        }
        parcel.setDataPosition(iDataPosition + iF);
        return bigDecimalArr;
    }

    public static BigInteger c(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iF);
        return new BigInteger(bArrCreateByteArray);
    }

    public static BigInteger[] d(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bigIntegerArr[i3] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(iDataPosition + iF);
        return bigIntegerArr;
    }

    public static boolean[] e(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iF);
        return zArrCreateBooleanArray;
    }

    public static Bundle f(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iF);
        return bundle;
    }

    public static byte[] g(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iF);
        return bArrCreateByteArray;
    }

    public static double[] h(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(iDataPosition + iF);
        return dArrCreateDoubleArray;
    }

    public static float[] i(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iF);
        return fArrCreateFloatArray;
    }

    public static int[] j(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iF);
        return iArrCreateIntArray;
    }

    public static long[] k(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iF);
        return jArrCreateLongArray;
    }

    public static Parcel l(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(parcel, iDataPosition, iF);
        parcel.setDataPosition(iDataPosition + iF);
        return parcelObtain;
    }

    public static Parcel[] m(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        Parcel[] parcelArr = new Parcel[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = parcel.readInt();
            if (i4 != 0) {
                int iDataPosition2 = parcel.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(parcel, iDataPosition2, i4);
                parcelArr[i3] = parcelObtain;
                parcel.setDataPosition(iDataPosition2 + i4);
            } else {
                parcelArr[i3] = null;
            }
        }
        parcel.setDataPosition(iDataPosition + iF);
        return parcelArr;
    }

    public static Parcelable n(Parcel parcel, int i, Parcelable.Creator creator) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iF);
        return parcelable;
    }

    public static String o(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iF);
        return string;
    }

    public static String[] p(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iF);
        return strArrCreateStringArray;
    }

    public static ArrayList q(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iF);
        return arrayListCreateStringArrayList;
    }

    public static Object[] r(Parcel parcel, int i, Parcelable.Creator creator) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iF);
        return objArrCreateTypedArray;
    }

    public static ArrayList s(Parcel parcel, int i, Parcelable.Creator creator) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iF);
        return arrayListCreateTypedArrayList;
    }

    public static void t(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i);
        throw new ParseException(sb.toString(), parcel);
    }

    public static int u(int i) {
        return (char) i;
    }

    public static boolean v(Parcel parcel, int i) {
        I(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static double w(Parcel parcel, int i) {
        I(parcel, i, 8);
        return parcel.readDouble();
    }

    public static float x(Parcel parcel, int i) {
        I(parcel, i, 4);
        return parcel.readFloat();
    }

    public static int y(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder z(Parcel parcel, int i) {
        int iF = F(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iF == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iF);
        return strongBinder;
    }
}
