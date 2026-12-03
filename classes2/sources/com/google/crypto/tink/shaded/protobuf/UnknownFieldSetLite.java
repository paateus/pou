package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Writer;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class UnknownFieldSetLite {
    public static final UnknownFieldSetLite f = new UnknownFieldSetLite(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    public UnknownFieldSetLite(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static UnknownFieldSetLite c() {
        return f;
    }

    public static int f(int[] iArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        return i2;
    }

    public static int g(Object[] objArr, int i) {
        int iHashCode = 17;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + objArr[i2].hashCode();
        }
        return iHashCode;
    }

    public static UnknownFieldSetLite j(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        int i = unknownFieldSetLite.a + unknownFieldSetLite2.a;
        int[] iArrCopyOf = Arrays.copyOf(unknownFieldSetLite.b, i);
        System.arraycopy(unknownFieldSetLite2.b, 0, iArrCopyOf, unknownFieldSetLite.a, unknownFieldSetLite2.a);
        Object[] objArrCopyOf = Arrays.copyOf(unknownFieldSetLite.c, i);
        System.arraycopy(unknownFieldSetLite2.c, 0, objArrCopyOf, unknownFieldSetLite.a, unknownFieldSetLite2.a);
        return new UnknownFieldSetLite(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static UnknownFieldSetLite k() {
        return new UnknownFieldSetLite();
    }

    public static boolean l(Object[] objArr, Object[] objArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    public static boolean o(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public static void q(int i, Object obj, Writer writer) {
        int iA = WireFormat.a(i);
        int iB = WireFormat.b(i);
        if (iB == 0) {
            writer.writeInt64(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            writer.writeFixed64(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            writer.A(iA, (ByteString) obj);
            return;
        }
        if (iB != 3) {
            if (iB == 5) {
                writer.writeFixed32(iA, ((Integer) obj).intValue());
                return;
            } else {
                cx0.a(InvalidProtocolBufferException.e());
                return;
            }
        }
        if (writer.e() == Writer.FieldOrder.ASCENDING) {
            writer.i(iA);
            ((UnknownFieldSetLite) obj).r(writer);
            writer.p(iA);
        } else {
            writer.p(iA);
            ((UnknownFieldSetLite) obj).r(writer);
            writer.i(iA);
        }
    }

    public void a() {
        if (this.e) {
            return;
        }
        pg3.a();
    }

    public final void b(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public int d() {
        int iX0;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int iA = WireFormat.a(i4);
            int iB = WireFormat.b(i4);
            if (iB == 0) {
                iX0 = CodedOutputStream.x0(iA, ((Long) this.c[i3]).longValue());
            } else if (iB == 1) {
                iX0 = CodedOutputStream.R(iA, ((Long) this.c[i3]).longValue());
            } else if (iB == 2) {
                iX0 = CodedOutputStream.J(iA, (ByteString) this.c[i3]);
            } else if (iB == 3) {
                iX0 = (CodedOutputStream.u0(iA) * 2) + ((UnknownFieldSetLite) this.c[i3]).d();
            } else {
                if (iB != 5) {
                    jr3.a(InvalidProtocolBufferException.e());
                    return 0;
                }
                iX0 = CodedOutputStream.P(iA, ((Integer) this.c[i3]).intValue());
            }
            i2 += iX0;
        }
        this.d = i2;
        return i2;
    }

    public int e() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iJ0 = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            iJ0 += CodedOutputStream.j0(WireFormat.a(this.b[i2]), (ByteString) this.c[i2]);
        }
        this.d = iJ0;
        return iJ0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnknownFieldSetLite)) {
            return false;
        }
        UnknownFieldSetLite unknownFieldSetLite = (UnknownFieldSetLite) obj;
        int i = this.a;
        return i == unknownFieldSetLite.a && o(this.b, unknownFieldSetLite.b, i) && l(this.c, unknownFieldSetLite.c, this.a);
    }

    public void h() {
        if (this.e) {
            this.e = false;
        }
    }

    public int hashCode() {
        int i = this.a;
        return ((((527 + i) * 31) + f(this.b, i)) * 31) + g(this.c, this.a);
    }

    public UnknownFieldSetLite i(UnknownFieldSetLite unknownFieldSetLite) {
        if (unknownFieldSetLite.equals(c())) {
            return this;
        }
        a();
        int i = this.a + unknownFieldSetLite.a;
        b(i);
        System.arraycopy(unknownFieldSetLite.b, 0, this.b, this.a, unknownFieldSetLite.a);
        System.arraycopy(unknownFieldSetLite.c, 0, this.c, this.a, unknownFieldSetLite.a);
        this.a = i;
        return this;
    }

    public final void m(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            MessageLiteToString.d(sb, i, String.valueOf(WireFormat.a(this.b[i2])), this.c[i2]);
        }
    }

    public void n(int i, Object obj) {
        a();
        b(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public void p(Writer writer) {
        if (writer.e() == Writer.FieldOrder.DESCENDING) {
            for (int i = this.a - 1; i >= 0; i--) {
                writer.b(WireFormat.a(this.b[i]), this.c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            writer.b(WireFormat.a(this.b[i2]), this.c[i2]);
        }
    }

    public void r(Writer writer) {
        if (this.a == 0) {
            return;
        }
        if (writer.e() == Writer.FieldOrder.ASCENDING) {
            for (int i = 0; i < this.a; i++) {
                q(this.b[i], this.c[i], writer);
            }
            return;
        }
        for (int i2 = this.a - 1; i2 >= 0; i2--) {
            q(this.b[i2], this.c[i2], writer);
        }
    }

    private UnknownFieldSetLite() {
        this(0, new int[8], new Object[8], true);
    }
}
