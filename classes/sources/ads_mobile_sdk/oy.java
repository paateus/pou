package ads_mobile_sdk;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class oy extends defpackage.ij3 {
    Object a;
    private boolean b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
    }

    public static int b(int i, du duVar) {
        return a(3, duVar) + f(2, i) + (h(1) * 2);
    }

    public static int c(int i, int i2) {
        return c(i2) + h(i);
    }

    public static int d(int i, int i2) {
        return f(i2) + h(i);
    }

    public static int e(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int f(int i, int i2) {
        return i(i2) + h(i);
    }

    public static int g(int i) {
        return i(j(i));
    }

    public static int h(int i) {
        return i(u24.a(i, 0));
    }

    public static int i(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public final void a() {
        if (d() > 0) {
            t72.a("Did not write as much data as expected.");
        } else {
            if (d() >= 0) {
                return;
            }
            t72.a("Wrote more data than expected.");
        }
    }

    public abstract void a(byte b2);

    public abstract void b();

    public abstract void b(int i, eo eoVar);

    public abstract void b(int i, String str);

    public abstract void b(int i, boolean z);

    public abstract void b(du duVar);

    public abstract void b(String str);

    public abstract void c(int i, du duVar);

    public abstract void c(eo eoVar);

    public abstract void c(byte[] bArr, int i, int i2);

    public abstract int d();

    public abstract void d(int i, du duVar);

    public abstract void f(int i, long j);

    public abstract void g(long j);

    public abstract void h(int i, int i2);

    public abstract void i(int i, int i2);

    public abstract void j(int i, long j);

    public final void j(long j) {
        k(f(j));
    }

    public final void k(int i, int i2) {
        m(i, j(i2));
    }

    public abstract void k(long j);

    public abstract void l(int i);

    public abstract void l(int i, int i2);

    public abstract void m(int i);

    public abstract void m(int i, int i2);

    public final void n(int i) {
        l(i);
    }

    public final void o(int i) {
        p(j(i));
    }

    public abstract void p(int i);

    private oy() {
    }

    public final void j(int i, int i2) {
        h(i, i2);
    }

    public final void k(int i) {
        m(i);
    }

    public static int j(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public final void g(int i, int i2) {
        i(i, i2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends oy {
        private final byte[] c;
        private final int d;
        private final int e;
        private int f;

        public a(byte[] bArr, int i, int i2, b bVar) {
            super();
            if (bArr == null) {
                vo.a("buffer");
                throw null;
            }
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) >= 0) {
                this.c = bArr;
                this.d = i;
                this.f = i;
                this.e = i3;
                return;
            }
            Locale locale = Locale.US;
            throw new IllegalArgumentException("Array range is invalid. Buffer.length=" + bArr.length + ", offset=" + i + ", length=" + i2);
        }

        @Override // ads_mobile_sdk.oy
        public final void a(byte b) throws c {
            int i = this.f;
            try {
                int i2 = i + 1;
                try {
                    this.c[i] = b;
                    this.f = i2;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    i = i2;
                    throw new c(i, this.e, 1, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
            }
        }

        @Override // ads_mobile_sdk.oy
        public final void b(String str) throws c {
            if (hx3.b) {
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                p(bytes.length);
                d(bytes, 0, bytes.length);
                return;
            }
            int i = this.f;
            try {
                int i2 = oy.i(str.length());
                int i3 = i + i2;
                this.f = i3;
                byte[] bArr = this.c;
                int iA = (hx3.a(str, bArr, i3, bArr.length - i3) - i) - i2;
                int i4 = oy.i(iA);
                if (i4 != i2) {
                    byte[] bArr2 = this.c;
                    System.arraycopy(bArr2, i3, bArr2, i + i4, iA);
                }
                this.f = i;
                p(iA);
                this.f = i + i4 + iA;
            } catch (IndexOutOfBoundsException e) {
                throw new c(e);
            }
        }

        @Override // ads_mobile_sdk.oy
        public final void c(eo eoVar) throws c {
            p(eoVar.getSerializedSize());
            eoVar.a(this);
        }

        public final void d(byte[] bArr, int i, int i2) throws c {
            try {
                System.arraycopy(bArr, i, this.c, this.f, i2);
                this.f += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new c(this.f, this.e, i2, (Throwable) e);
            }
        }

        @Override // ads_mobile_sdk.oy
        public final void f(int i, long j) throws c {
            l(i, 1);
            g(j);
        }

        @Override // ads_mobile_sdk.oy
        public final void g(long j) throws c {
            int i = this.f;
            try {
                byte[] bArr = this.c;
                bArr[i] = (byte) j;
                bArr[i + 1] = (byte) (j >> 8);
                bArr[i + 2] = (byte) (j >> 16);
                bArr[i + 3] = (byte) (j >> 24);
                bArr[i + 4] = (byte) (j >> 32);
                bArr[i + 5] = (byte) (j >> 40);
                bArr[i + 6] = (byte) (j >> 48);
                bArr[i + 7] = (byte) (j >> 56);
                this.f = i + 8;
            } catch (IndexOutOfBoundsException e) {
                throw new c(i, this.e, 8, (Throwable) e);
            }
        }

        @Override // ads_mobile_sdk.oy
        public final void h(int i, int i2) throws c {
            l(i, 5);
            l(i2);
        }

        @Override // ads_mobile_sdk.oy
        public final void i(int i, int i2) throws c {
            l(i, 0);
            m(i2);
        }

        @Override // ads_mobile_sdk.oy
        public final void j(int i, long j) throws c {
            l(i, 0);
            k(j);
        }

        @Override // ads_mobile_sdk.oy
        public final void k(long j) throws c {
            int i = this.f;
            long j2 = j & (-128);
            byte[] bArr = this.c;
            try {
                if (j2 == 0) {
                    bArr[i] = (byte) j;
                    this.f = i + 1;
                    return;
                }
                bArr[i] = (byte) (((int) j) | 128);
                long j3 = j >>> 7;
                if ((j3 & (-128)) == 0) {
                    bArr[i + 1] = (byte) j3;
                    this.f = i + 2;
                    return;
                }
                bArr[i + 1] = (byte) (((int) j3) | 128);
                long j4 = j >>> 14;
                if ((j4 & (-128)) == 0) {
                    bArr[i + 2] = (byte) j4;
                    this.f = i + 3;
                    return;
                }
                bArr[i + 2] = (byte) (((int) j4) | 128);
                long j5 = j >>> 21;
                if ((j5 & (-128)) == 0) {
                    bArr[i + 3] = (byte) j5;
                    this.f = i + 4;
                    return;
                }
                bArr[i + 3] = (byte) (((int) j5) | 128);
                long j6 = j >>> 28;
                if ((j6 & (-128)) == 0) {
                    bArr[i + 4] = (byte) j6;
                    this.f = i + 5;
                    return;
                }
                bArr[i + 4] = (byte) (((int) j6) | 128);
                long j7 = j >>> 35;
                if ((j7 & (-128)) == 0) {
                    bArr[i + 5] = (byte) j7;
                    this.f = i + 6;
                    return;
                }
                bArr[i + 5] = (byte) (((int) j7) | 128);
                long j8 = j >>> 42;
                if ((j8 & (-128)) == 0) {
                    bArr[i + 6] = (byte) j8;
                    this.f = i + 7;
                    return;
                }
                bArr[i + 6] = (byte) (((int) j8) | 128);
                long j9 = j >>> 49;
                if ((j9 & (-128)) == 0) {
                    bArr[i + 7] = (byte) j9;
                    this.f = i + 8;
                    return;
                }
                bArr[i + 7] = (byte) (((int) j9) | 128);
                long j10 = j >>> 56;
                if (((-128) & j10) == 0) {
                    bArr[i + 8] = (byte) j10;
                    this.f = i + 9;
                } else {
                    bArr[i + 8] = (byte) (((int) j10) | 128);
                    bArr[i + 9] = (byte) (j >>> 63);
                    this.f = i + 10;
                }
            } catch (IndexOutOfBoundsException e) {
                throw new c(i, this.e, 1, (Throwable) e);
            }
        }

        @Override // ads_mobile_sdk.oy
        public final void l(int i) throws c {
            int i2 = this.f;
            try {
                byte[] bArr = this.c;
                bArr[i2] = (byte) i;
                bArr[i2 + 1] = (byte) (i >> 8);
                bArr[i2 + 2] = (byte) (i >> 16);
                bArr[i2 + 3] = (byte) (i >> 24);
                this.f = i2 + 4;
            } catch (IndexOutOfBoundsException e) {
                throw new c(i2, this.e, 4, (Throwable) e);
            }
        }

        @Override // ads_mobile_sdk.oy
        public final void m(int i) throws c {
            int i2;
            IndexOutOfBoundsException e;
            byte[] bArr;
            int i3;
            if (i >= 0) {
                p(i);
                return;
            }
            long j = i;
            int i4 = this.f;
            try {
                bArr = this.c;
                i3 = i4 + 1;
                try {
                    bArr[i4] = (byte) (((int) j) | 128);
                    i2 = i4 + 2;
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                }
            } catch (IndexOutOfBoundsException e3) {
                i2 = i4;
                e = e3;
            }
            try {
                bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                int i5 = i4 + 3;
                bArr[i2] = (byte) (((int) (j >>> 14)) | 128);
                i2 = i4 + 4;
                bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                int i6 = i4 + 5;
                bArr[i2] = (byte) (((int) (j >>> 28)) | 128);
                int i7 = i4 + 6;
                try {
                    bArr[i6] = -1;
                    int i8 = i4 + 7;
                    bArr[i7] = -1;
                    i7 = i4 + 8;
                    bArr[i8] = -1;
                    i3 = i4 + 9;
                    bArr[i7] = -1;
                    i4 += 10;
                    bArr[i3] = 1;
                    this.f = i4;
                } catch (IndexOutOfBoundsException e4) {
                    e = e4;
                    i3 = i7;
                    i2 = i3;
                    throw new c(i2, this.e, 10, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e5) {
                e = e5;
                throw new c(i2, this.e, 10, (Throwable) e);
            }
        }

        @Override // ads_mobile_sdk.oy
        public final void p(int i) throws c {
            int i2;
            int i3 = this.f;
            int i4 = i & (-128);
            byte[] bArr = this.c;
            try {
                if (i4 == 0) {
                    int i5 = i3 + 1;
                    bArr[i3] = (byte) i;
                    this.f = i5;
                    return;
                }
                int i6 = i3 + 1;
                bArr[i3] = (byte) (i | 128);
                int i7 = i >>> 7;
                try {
                    if ((i7 & (-128)) == 0) {
                        int i8 = i3 + 2;
                        bArr[i6] = (byte) i7;
                        this.f = i8;
                        return;
                    }
                    int i9 = i3 + 2;
                    try {
                        bArr[i6] = (byte) (i7 | 128);
                        int i10 = i >>> 14;
                        if ((i10 & (-128)) == 0) {
                            int i11 = i3 + 3;
                            bArr[i9] = (byte) i10;
                            this.f = i11;
                            return;
                        }
                        int i12 = i3 + 3;
                        try {
                            bArr[i9] = (byte) (i10 | 128);
                            int i13 = i >>> 21;
                            if ((i13 & (-128)) == 0) {
                                int i14 = i3 + 4;
                                bArr[i12] = (byte) i13;
                                this.f = i14;
                                return;
                            }
                            i2 = i3 + 4;
                            try {
                                bArr[i12] = (byte) (i13 | 128);
                                int i15 = i3 + 5;
                                bArr[i2] = (byte) (i >>> 28);
                                this.f = i15;
                            } catch (IndexOutOfBoundsException e) {
                                e = e;
                                throw new c(i2, this.e, 1, (Throwable) e);
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                            i4 = i12;
                            i2 = i4;
                            throw new c(i2, this.e, 1, (Throwable) e);
                        }
                    } catch (IndexOutOfBoundsException e3) {
                        e = e3;
                        i4 = i9;
                    }
                } catch (IndexOutOfBoundsException e4) {
                    i4 = i;
                    e = e4;
                }
            } catch (IndexOutOfBoundsException e5) {
                e = e5;
            }
        }

        @Override // ads_mobile_sdk.oy
        public final void c(int i, du duVar) throws c {
            l(i, 2);
            b(duVar);
        }

        public final void c(int i, eo eoVar) throws c {
            l(i, 2);
            c(eoVar);
        }

        @Override // ads_mobile_sdk.oy
        public final void c(byte[] bArr, int i, int i2) throws c {
            p(i2);
            d(bArr, i, i2);
        }

        @Override // defpackage.ij3
        public final void a(byte[] bArr, int i, int i2) throws c {
            d(bArr, i, i2);
        }

        @Override // ads_mobile_sdk.oy
        public final int d() {
            return this.e - this.f;
        }

        @Override // ads_mobile_sdk.oy
        public final void d(int i, du duVar) throws c {
            l(1, 3);
            m(2, i);
            c(3, duVar);
            l(1, 4);
        }

        @Override // ads_mobile_sdk.oy
        public final void l(int i, int i2) throws c {
            p(u24.a(i, i2));
        }

        public a(byte[] bArr, int i, int i2) {
            this(bArr, i, i2, null);
        }

        @Override // ads_mobile_sdk.oy
        public final void b(int i, boolean z) throws c {
            l(i, 0);
            a(z ? (byte) 1 : (byte) 0);
        }

        @Override // ads_mobile_sdk.oy
        public final void b(du duVar) throws c {
            p(duVar.size());
            duVar.a(this);
        }

        @Override // ads_mobile_sdk.oy
        public final void b(int i, eo eoVar) throws c {
            l(1, 3);
            m(2, i);
            c(3, eoVar);
            l(1, 4);
        }

        @Override // ads_mobile_sdk.oy
        public final void b(int i, String str) throws c {
            l(i, 2);
            b(str);
        }

        @Override // ads_mobile_sdk.oy
        public void b() {
        }

        @Override // ads_mobile_sdk.oy
        public final void m(int i, int i2) throws c {
            l(i, 0);
            p(i2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends oy {
        private final byte[] c;
        private final int d;
        private int e;
        private int f;
        private final OutputStream g;

        public d(OutputStream outputStream, int i) {
            super();
            if (outputStream == null) {
                vo.a("out");
                throw null;
            }
            this.g = outputStream;
            if (i < 0) {
                kn.a("bufferSize must be >= 0");
                throw null;
            }
            int iMax = Math.max(i, 20);
            this.c = new byte[iMax];
            this.d = iMax;
        }

        private void e() throws IOException {
            this.g.write(this.c, 0, this.e);
            this.e = 0;
        }

        private void t(int i) throws IOException {
            if (this.d - this.e < i) {
                e();
            }
        }

        @Override // ads_mobile_sdk.oy
        public void a(byte b) throws IOException {
            if (this.e == this.d) {
                e();
            }
            b(b);
        }

        @Override // ads_mobile_sdk.oy
        public void b(String str) throws IOException {
            int iA;
            int length = str.length() * 3;
            int i = oy.i(length);
            int i2 = i + length;
            int i3 = this.d;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int iA2 = hx3.a(str, bArr, 0, length);
                p(iA2);
                a(bArr, 0, iA2);
                return;
            }
            if (i2 > i3 - this.e) {
                e();
            }
            int i4 = oy.i(str.length());
            int i5 = this.e;
            try {
                if (i4 == i) {
                    int i6 = i5 + i4;
                    this.e = i6;
                    int iA3 = hx3.a(str, this.c, i6, this.d - i6);
                    this.e = i5;
                    iA = (iA3 - i5) - i4;
                    s(iA);
                    this.e = iA3;
                } else {
                    iA = hx3.a(str);
                    s(iA);
                    this.e = hx3.a(str, this.c, this.e, iA);
                }
                this.f += iA;
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new c(e);
            }
        }

        @Override // ads_mobile_sdk.oy
        public void c(eo eoVar) throws IOException {
            p(eoVar.getSerializedSize());
            eoVar.a(this);
        }

        public void d(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.d;
            int i4 = this.e;
            int i5 = i3 - i4;
            byte[] bArr2 = this.c;
            if (i5 >= i2) {
                System.arraycopy(bArr, i, bArr2, i4, i2);
                this.e += i2;
                this.f += i2;
                return;
            }
            System.arraycopy(bArr, i, bArr2, i4, i5);
            int i6 = i + i5;
            int i7 = i2 - i5;
            this.e = this.d;
            this.f += i5;
            e();
            if (i7 <= this.d) {
                System.arraycopy(bArr, i6, this.c, 0, i7);
                this.e = i7;
            } else {
                this.g.write(bArr, i6, i7);
            }
            this.f += i7;
        }

        @Override // ads_mobile_sdk.oy
        public void f(int i, long j) throws IOException {
            t(18);
            n(i, 1);
            l(j);
        }

        @Override // ads_mobile_sdk.oy
        public void g(long j) throws IOException {
            t(8);
            l(j);
        }

        @Override // ads_mobile_sdk.oy
        public void h(int i, int i2) throws IOException {
            t(14);
            n(i, 5);
            q(i2);
        }

        @Override // ads_mobile_sdk.oy
        public void i(int i, int i2) throws IOException {
            t(20);
            n(i, 0);
            r(i2);
        }

        @Override // ads_mobile_sdk.oy
        public void j(int i, long j) throws IOException {
            t(20);
            n(i, 0);
            m(j);
        }

        @Override // ads_mobile_sdk.oy
        public void k(long j) throws IOException {
            t(10);
            m(j);
        }

        public final void l(long j) {
            int i = this.e;
            byte[] bArr = this.c;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.e = i + 8;
            this.f += 8;
        }

        public final void m(long j) {
            int i = this.e;
            int i2 = this.f;
            long j2 = j & (-128);
            byte[] bArr = this.c;
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.e = i + 1;
                this.f = i2 + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            long j3 = j >>> 7;
            if ((j3 & (-128)) == 0) {
                bArr[i + 1] = (byte) j3;
                this.e = i + 2;
                this.f = i2 + 2;
                return;
            }
            bArr[i + 1] = (byte) (((int) j3) | 128);
            long j4 = j >>> 14;
            if ((j4 & (-128)) == 0) {
                bArr[i + 2] = (byte) j4;
                this.e = i + 3;
                this.f = i2 + 3;
                return;
            }
            bArr[i + 2] = (byte) (((int) j4) | 128);
            long j5 = j >>> 21;
            if ((j5 & (-128)) == 0) {
                bArr[i + 3] = (byte) j5;
                this.e = i + 4;
                this.f = i2 + 4;
                return;
            }
            bArr[i + 3] = (byte) (((int) j5) | 128);
            long j6 = j >>> 28;
            if ((j6 & (-128)) == 0) {
                bArr[i + 4] = (byte) j6;
                this.e = i + 5;
                this.f = i2 + 5;
                return;
            }
            bArr[i + 4] = (byte) (((int) j6) | 128);
            long j7 = j >>> 35;
            if ((j7 & (-128)) == 0) {
                bArr[i + 5] = (byte) j7;
                this.e = i + 6;
                this.f = i2 + 6;
                return;
            }
            bArr[i + 5] = (byte) (((int) j7) | 128);
            long j8 = j >>> 42;
            if ((j8 & (-128)) == 0) {
                bArr[i + 6] = (byte) j8;
                this.e = i + 7;
                this.f = i2 + 7;
                return;
            }
            bArr[i + 6] = (byte) (((int) j8) | 128);
            long j9 = j >>> 49;
            if ((j9 & (-128)) == 0) {
                bArr[i + 7] = (byte) j9;
                this.e = i + 8;
                this.f = i2 + 8;
                return;
            }
            bArr[i + 7] = (byte) (((int) j9) | 128);
            long j10 = j >>> 56;
            if (((-128) & j10) == 0) {
                bArr[i + 8] = (byte) j10;
                this.e = i + 9;
                this.f = i2 + 9;
            } else {
                bArr[i + 8] = (byte) (((int) j10) | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.e = i + 10;
                this.f = i2 + 10;
            }
        }

        public final void n(int i, int i2) {
            s(u24.a(i, i2));
        }

        @Override // ads_mobile_sdk.oy
        public void p(int i) throws IOException {
            t(5);
            s(i);
        }

        public final void q(int i) {
            int i2 = this.e;
            byte[] bArr = this.c;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.e = i2 + 4;
            this.f += 4;
        }

        public final void r(int i) {
            if (i >= 0) {
                s(i);
            } else {
                m(i);
            }
        }

        public final void s(int i) {
            int i2 = this.e;
            int i3 = this.f;
            int i4 = i & (-128);
            byte[] bArr = this.c;
            if (i4 == 0) {
                bArr[i2] = (byte) i;
                this.e = i2 + 1;
                this.f = i3 + 1;
                return;
            }
            bArr[i2] = (byte) (i | 128);
            int i5 = i >>> 7;
            if ((i5 & (-128)) == 0) {
                bArr[i2 + 1] = (byte) i5;
                this.e = i2 + 2;
                this.f = i3 + 2;
                return;
            }
            bArr[i2 + 1] = (byte) (i5 | 128);
            int i6 = i >>> 14;
            if ((i6 & (-128)) == 0) {
                bArr[i2 + 2] = (byte) i6;
                this.e = i2 + 3;
                this.f = i3 + 3;
                return;
            }
            bArr[i2 + 2] = (byte) (i6 | 128);
            int i7 = i >>> 21;
            if ((i7 & (-128)) == 0) {
                bArr[i2 + 3] = (byte) i7;
                this.e = i2 + 4;
                this.f = i3 + 4;
            } else {
                bArr[i2 + 3] = (byte) (i7 | 128);
                bArr[i2 + 4] = (byte) (i >>> 28);
                this.e = i2 + 5;
                this.f = i3 + 5;
            }
        }

        @Override // ads_mobile_sdk.oy
        public void c(int i, du duVar) throws IOException {
            l(i, 2);
            b(duVar);
        }

        @Override // defpackage.ij3
        public void a(byte[] bArr, int i, int i2) throws IOException {
            d(bArr, i, i2);
        }

        public void c(int i, eo eoVar) throws IOException {
            l(i, 2);
            c(eoVar);
        }

        @Override // ads_mobile_sdk.oy
        public void c(byte[] bArr, int i, int i2) throws IOException {
            p(i2);
            d(bArr, i, i2);
        }

        @Override // ads_mobile_sdk.oy
        public void d(int i, du duVar) throws IOException {
            l(1, 3);
            m(2, i);
            c(3, duVar);
            l(1, 4);
        }

        @Override // ads_mobile_sdk.oy
        public final int d() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        @Override // ads_mobile_sdk.oy
        public void l(int i) throws IOException {
            t(4);
            q(i);
        }

        @Override // ads_mobile_sdk.oy
        public void l(int i, int i2) throws IOException {
            p(u24.a(i, i2));
        }

        @Override // ads_mobile_sdk.oy
        public void b() throws IOException {
            if (this.e > 0) {
                e();
            }
        }

        @Override // ads_mobile_sdk.oy
        public void b(int i, boolean z) throws IOException {
            t(11);
            n(i, 0);
            b(z ? (byte) 1 : (byte) 0);
        }

        @Override // ads_mobile_sdk.oy
        public void b(du duVar) throws IOException {
            p(duVar.size());
            duVar.a(this);
        }

        @Override // ads_mobile_sdk.oy
        public void b(int i, eo eoVar) throws IOException {
            l(1, 3);
            m(2, i);
            c(3, eoVar);
            l(1, 4);
        }

        @Override // ads_mobile_sdk.oy
        public void b(int i, String str) throws IOException {
            l(i, 2);
            b(str);
        }

        public final void b(byte b) {
            int i = this.e;
            this.c[i] = b;
            this.e = i + 1;
            this.f++;
        }

        @Override // ads_mobile_sdk.oy
        public void m(int i) throws IOException {
            if (i >= 0) {
                p(i);
            } else {
                k(i);
            }
        }

        @Override // ads_mobile_sdk.oy
        public void m(int i, int i2) throws IOException {
            t(20);
            n(i, 0);
            s(i2);
        }
    }

    public static int c(long j) {
        return 8;
    }

    public static int d(int i) {
        return i(i) + i;
    }

    public static long f(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public final void g(int i, long j) {
        j(i, j);
    }

    public final void h(long j) {
        k(j);
    }

    public static int c(int i) {
        return e(i);
    }

    public static int d(int i, long j) {
        return d(j) + h(i);
    }

    public static int e(int i, int i2) {
        return g(i2) + h(i);
    }

    public static int f(int i) {
        return 4;
    }

    public final void h(int i, long j) {
        f(i, j);
    }

    public final void i(long j) {
        g(j);
    }

    public static int c(int i, long j) {
        return c(j) + h(i);
    }

    public static int d(long j) {
        return e(f(j));
    }

    public static int e(int i, long j) {
        return e(j) + h(i);
    }

    public final void i(int i, long j) {
        j(i, f(j));
    }

    public static int e(int i) {
        if (i > 4096) {
            return 4096;
        }
        return i;
    }

    public boolean c() {
        return this.b;
    }

    public final void c(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    public static int b(int i, int i2) {
        return b(i2) + h(i);
    }

    public static int b(int i, long j) {
        return b(j) + h(i);
    }

    public static int b(long j) {
        return e(j);
    }

    public static int b(int i) {
        return 4;
    }

    public static oy b(byte[] bArr) {
        return b(bArr, 0, bArr.length);
    }

    public final void b(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    public static int a(float f) {
        return 4;
    }

    public final void b(int i, double d2) {
        f(i, Double.doubleToRawLongBits(d2));
    }

    public static int a(long j) {
        return 8;
    }

    public final void b(double d2) {
        g(Double.doubleToRawLongBits(d2));
    }

    public static int a(boolean z) {
        return 1;
    }

    public final void b(int i, float f) {
        h(i, Float.floatToRawIntBits(f));
    }

    public static int a(double d2) {
        return 8;
    }

    public final void b(float f) {
        l(Float.floatToRawIntBits(f));
    }

    public static int a(int i, boolean z) {
        return a(z) + h(i);
    }

    @Deprecated
    public final void b(eo eoVar) {
        eoVar.a(this);
    }

    public static int a(byte[] bArr) {
        return d(bArr.length);
    }

    public static oy b(byte[] bArr, int i, int i2) {
        return new a(bArr, i, i2);
    }

    public static int a(int i, du duVar) {
        return a(duVar) + h(i);
    }

    public static int a(du duVar) {
        return d(duVar.size());
    }

    public static int a(int i, double d2) {
        return a(d2) + h(i);
    }

    public static int a(int i, int i2) {
        return a(i2) + h(i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c extends IOException {
        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public c(long j, long j2, int i, Throwable th) {
            this("Pos: " + j + ", limit: " + j2 + ", len: " + i, th);
            Locale locale = Locale.US;
        }

        public c(int i, int i2, int i3, Throwable th) {
            this(i, i2, i3, th);
        }

        public c(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }

        public c(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    public static int a(int i) {
        return c(i);
    }

    public static int a(int i, long j) {
        return a(j) + h(i);
    }

    public static int a(int i, float f) {
        return a(f) + h(i);
    }

    public static int a(eo eoVar) {
        return d(eoVar.getSerializedSize());
    }

    public static int a(int i, String str) {
        return a(str) + h(i);
    }

    public static int a(String str) {
        return d(hx3.a(str));
    }

    @Deprecated
    public final void a(int i, eo eoVar) {
        l(i, 3);
        b(eoVar);
        l(i, 4);
    }

    public static oy a(OutputStream outputStream, int i) {
        return new d(outputStream, i);
    }
}
