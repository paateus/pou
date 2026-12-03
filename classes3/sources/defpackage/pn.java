package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class pn implements xn, wn, Cloneable, ByteChannel {
    public u72 a;
    public long b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Closeable {
        public pn a;
        public u72 b;
        public byte[] d;
        public long c = -1;
        public int e = -1;
        public int f = -1;

        public final void a(u72 u72Var) {
            this.b = u72Var;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.a == null) {
                t72.a("not attached to a buffer");
                return;
            }
            this.a = null;
            a(null);
            this.c = -1L;
            this.d = null;
            this.e = -1;
            this.f = -1;
        }
    }

    public int A() {
        return dc3.f(readInt());
    }

    public pn B0(int i) {
        return writeInt(dc3.f(i));
    }

    @Override // defpackage.wn
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public pn writeShort(int i) {
        u72 u72VarH0 = h0(2);
        byte[] bArr = u72VarH0.a;
        int i2 = u72VarH0.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        u72VarH0.c = i2 + 2;
        W(size() + 2);
        return this;
    }

    @Override // defpackage.xn
    public int E0(en1 en1Var) throws EOFException {
        en1Var.getClass();
        int iD = xb3.d(this, en1Var, false, 2, null);
        if (iD == -1) {
            return -1;
        }
        skip(en1Var.g()[iD].B());
        return iD;
    }

    public pn F0(String str, int i, int i2, Charset charset) {
        str.getClass();
        charset.getClass();
        if (i < 0) {
            d23.a("beginIndex < 0: ", i);
            return null;
        }
        if (i2 < i) {
            c23.a("endIndex < beginIndex: ", i2, " < ", i);
            return null;
        }
        if (i2 > str.length()) {
            c23.a("endIndex > string.length: ", i2, " > ", str.length());
            return null;
        }
        if (vz0.a(charset, zs.b)) {
            return O0(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        bytes.getClass();
        return write(bytes, 0, bytes.length);
    }

    public short G() {
        return dc3.g(readShort());
    }

    @Override // defpackage.xn
    public void H0(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    @Override // defpackage.xn
    public byte[] I() {
        return u0(size());
    }

    public pn I0(String str, Charset charset) {
        str.getClass();
        charset.getClass();
        return F0(str, 0, str.length(), charset);
    }

    @Override // defpackage.xn
    public boolean K() {
        return this.b == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085 A[EDGE_INSN: B:43:0x0085->B:37:0x0085 BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // defpackage.xn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long L0() throws EOFException {
        int i;
        if (size() == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            u72 u72Var = this.a;
            u72Var.getClass();
            byte[] bArr = u72Var.a;
            int i3 = u72Var.b;
            int i4 = u72Var.c;
            while (i3 < i4) {
                byte b2 = bArr[i3];
                if (b2 >= 48 && b2 <= 57) {
                    i = b2 - 48;
                } else if (b2 >= 97 && b2 <= 102) {
                    i = b2 - 87;
                } else if (b2 >= 65 && b2 <= 70) {
                    i = b2 - 55;
                } else {
                    if (i2 == 0) {
                        ln.a("Expected leading [0-9a-fA-F] character but was 0x", dc3.h(b2));
                        return 0L;
                    }
                    z = true;
                    if (i3 != i4) {
                        this.a = u72Var.b();
                        x72.b(u72Var);
                    } else {
                        u72Var.b = i3;
                    }
                    if (!z) {
                        break;
                    }
                }
                if (((-1152921504606846976L) & j) != 0) {
                    ln.a("Number too large: ", new pn().n0(j).writeByte(b2).O());
                    return 0L;
                }
                j = (j << 4) | i;
                i3++;
                i2++;
            }
            if (i3 != i4) {
            }
            if (!z) {
            }
        } while (this.a != null);
        W(size() - i2);
        return j;
    }

    public String M(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            nn.a("byteCount: ", j);
            return null;
        }
        if (this.b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        u72 u72Var = this.a;
        u72Var.getClass();
        int i = u72Var.b;
        if (i + j > u72Var.c) {
            return new String(u0(j), charset);
        }
        int i2 = (int) j;
        String str = new String(u72Var.a, i, i2, charset);
        int i3 = u72Var.b + i2;
        u72Var.b = i3;
        this.b -= j;
        if (i3 == u72Var.c) {
            this.a = u72Var.b();
            x72.b(u72Var);
        }
        return str;
    }

    @Override // defpackage.xn
    public InputStream M0() {
        return new b();
    }

    @Override // defpackage.wn
    /* renamed from: N0, reason: merged with bridge method [inline-methods] */
    public pn d0(String str) {
        str.getClass();
        return O0(str, 0, str.length());
    }

    public String O() {
        return M(this.b, zs.b);
    }

    public pn O0(String str, int i, int i2) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            d23.a("beginIndex < 0: ", i);
            return null;
        }
        if (i2 < i) {
            c23.a("endIndex < beginIndex: ", i2, " < ", i);
            return null;
        }
        if (i2 > str.length()) {
            c23.a("endIndex > string.length: ", i2, " > ", str.length());
            return null;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < '\u0080') {
                u72 u72VarH0 = h0(1);
                byte[] bArr = u72VarH0.a;
                int i3 = u72VarH0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= '\u0080') {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = u72VarH0.c;
                int i6 = (i3 + i) - i5;
                u72VarH0.c = i5 + i6;
                W(size() + i6);
            } else {
                if (cCharAt2 < '\u0800') {
                    u72 u72VarH02 = h0(2);
                    byte[] bArr2 = u72VarH02.a;
                    int i7 = u72VarH02.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    u72VarH02.c = i7 + 2;
                    W(size() + 2);
                } else if (cCharAt2 < '\ud800' || cCharAt2 > '\udfff') {
                    u72 u72VarH03 = h0(3);
                    byte[] bArr3 = u72VarH03.a;
                    int i8 = u72VarH03.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    u72VarH03.c = i8 + 3;
                    W(size() + 3);
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > '\udbff' || '\udc00' > cCharAt3 || cCharAt3 >= '\ue000') {
                        writeByte(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & '\u03ff') << 10) | (cCharAt3 & '\u03ff')) + 65536;
                        u72 u72VarH04 = h0(4);
                        byte[] bArr4 = u72VarH04.a;
                        int i11 = u72VarH04.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        u72VarH04.c = i11 + 4;
                        W(size() + 4);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    public pn P0(int i) {
        if (i < 128) {
            writeByte(i);
            return this;
        }
        if (i < 2048) {
            u72 u72VarH0 = h0(2);
            byte[] bArr = u72VarH0.a;
            int i2 = u72VarH0.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            u72VarH0.c = i2 + 2;
            W(size() + 2);
            return this;
        }
        if (55296 <= i && i < 57344) {
            writeByte(63);
            return this;
        }
        if (i < 65536) {
            u72 u72VarH02 = h0(3);
            byte[] bArr2 = u72VarH02.a;
            int i3 = u72VarH02.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            u72VarH02.c = i3 + 3;
            W(size() + 3);
            return this;
        }
        if (i > 1114111) {
            on.a("Unexpected code point: 0x", dc3.i(i));
            return null;
        }
        u72 u72VarH03 = h0(4);
        byte[] bArr3 = u72VarH03.a;
        int i4 = u72VarH03.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        u72VarH03.c = i4 + 4;
        W(size() + 4);
        return this;
    }

    public String Q(long j) throws EOFException {
        return M(j, zs.b);
    }

    @Override // defpackage.wn
    public long R(cp2 cp2Var) {
        cp2Var.getClass();
        long j = 0;
        while (true) {
            long j2 = cp2Var.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        r0 = new defpackage.pn().w0(r8).r0(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r2 != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r0.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        defpackage.ln.a("Number too large: ", r0.O());
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        return r17;
     */
    @Override // defpackage.xn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long T() throws EOFException {
        long j;
        long j2 = 0;
        if (size() == 0) {
            throw new EOFException();
        }
        int i = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        loop0: while (true) {
            u72 u72Var = this.a;
            u72Var.getClass();
            byte[] bArr = u72Var.a;
            int i2 = u72Var.b;
            int i3 = u72Var.c;
            while (i2 < i3) {
                byte b2 = bArr[i2];
                if (b2 < 48 || b2 > 57) {
                    j = j2;
                    if (b2 != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                } else {
                    int i4 = 48 - b2;
                    j = j2;
                    if (j3 < -922337203685477580L || (j3 == -922337203685477580L && i4 < j4)) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + i4;
                }
                i2++;
                i++;
                j2 = j;
            }
            j = j2;
            if (i2 == i3) {
                this.a = u72Var.b();
                x72.b(u72Var);
            } else {
                u72Var.b = i2;
            }
            if (z2 || this.a == null) {
                break;
            }
            j2 = j;
        }
        W(size() - i);
        if (i >= (z ? 2 : 1)) {
            return z ? j3 : -j3;
        }
        if (size() == j) {
            throw new EOFException();
        }
        throw new NumberFormatException((z ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + dc3.h(m(j)));
    }

    @Override // defpackage.xn
    public String U(long j) throws EOFException {
        if (j < 0) {
            nn.a("limit < 0: ", j);
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jN = n((byte) 10, 0L, j2);
        if (jN != -1) {
            return xb3.b(this, jN);
        }
        if (j2 < size() && m(j2 - 1) == 13 && m(j2) == 10) {
            return xb3.b(this, j2);
        }
        pn pnVar = new pn();
        h(pnVar, 0L, Math.min(32L, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + pnVar.o0().q() + '\u2026');
    }

    public final void W(long j) {
        this.b = j;
    }

    public final uo a0() {
        if (size() <= 2147483647L) {
            return c0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    public final void c() throws EOFException {
        skip(size());
    }

    public final uo c0(int i) {
        if (i == 0) {
            return uo.e;
        }
        dc3.b(size(), 0L, i);
        u72 u72Var = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            u72Var.getClass();
            int i5 = u72Var.c;
            int i6 = u72Var.b;
            if (i5 == i6) {
                mn.a("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            u72Var = u72Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        u72 u72Var2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            u72Var2.getClass();
            bArr[i7] = u72Var2.a;
            i2 += u72Var2.c - u72Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = u72Var2.b;
            u72Var2.d = true;
            i7++;
            u72Var2 = u72Var2.f;
        }
        return new y72(bArr, iArr);
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public pn clone() {
        return g();
    }

    @Override // defpackage.xn
    public long e0(jm2 jm2Var) {
        jm2Var.getClass();
        long size = size();
        if (size > 0) {
            jm2Var.m0(this, size);
        }
        return size;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn)) {
            return false;
        }
        pn pnVar = (pn) obj;
        if (size() != pnVar.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        u72 u72Var = this.a;
        u72Var.getClass();
        u72 u72Var2 = pnVar.a;
        u72Var2.getClass();
        int i = u72Var.b;
        int i2 = u72Var2.b;
        long j = 0;
        while (j < size()) {
            long jMin = Math.min(u72Var.c - i, u72Var2.c - i2);
            long j2 = 0;
            while (j2 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (u72Var.a[i] != u72Var2.a[i2]) {
                    return false;
                }
                j2++;
                i = i3;
                i2 = i4;
            }
            if (i == u72Var.c) {
                u72Var = u72Var.f;
                u72Var.getClass();
                i = u72Var.b;
            }
            if (i2 == u72Var2.c) {
                u72Var2 = u72Var2.f;
                u72Var2.getClass();
                i2 = u72Var2.b;
            }
            j += jMin;
        }
        return true;
    }

    public final long f() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        u72 u72Var = this.a;
        u72Var.getClass();
        u72 u72Var2 = u72Var.g;
        u72Var2.getClass();
        return (u72Var2.c >= 8192 || !u72Var2.e) ? size : size - (r2 - u72Var2.b);
    }

    public final pn g() {
        pn pnVar = new pn();
        if (size() == 0) {
            return pnVar;
        }
        u72 u72Var = this.a;
        u72Var.getClass();
        u72 u72VarD = u72Var.d();
        pnVar.a = u72VarD;
        u72VarD.g = u72VarD;
        u72VarD.f = u72VarD;
        for (u72 u72Var2 = u72Var.f; u72Var2 != u72Var; u72Var2 = u72Var2.f) {
            u72 u72Var3 = u72VarD.g;
            u72Var3.getClass();
            u72Var2.getClass();
            u72Var3.c(u72Var2.d());
        }
        pnVar.W(size());
        return pnVar;
    }

    public final pn h(pn pnVar, long j, long j2) {
        pnVar.getClass();
        long j3 = j;
        dc3.b(size(), j3, j2);
        if (j2 != 0) {
            pnVar.W(pnVar.size() + j2);
            u72 u72Var = this.a;
            while (true) {
                u72Var.getClass();
                int i = u72Var.c;
                int i2 = u72Var.b;
                if (j3 < i - i2) {
                    break;
                }
                j3 -= i - i2;
                u72Var = u72Var.f;
            }
            u72 u72Var2 = u72Var;
            long j4 = j2;
            while (j4 > 0) {
                u72Var2.getClass();
                u72 u72VarD = u72Var2.d();
                int i3 = u72VarD.b + ((int) j3);
                u72VarD.b = i3;
                u72VarD.c = Math.min(i3 + ((int) j4), u72VarD.c);
                u72 u72Var3 = pnVar.a;
                if (u72Var3 == null) {
                    u72VarD.g = u72VarD;
                    u72VarD.f = u72VarD;
                    pnVar.a = u72VarD;
                } else {
                    u72Var3.getClass();
                    u72 u72Var4 = u72Var3.g;
                    u72Var4.getClass();
                    u72Var4.c(u72VarD);
                }
                j4 -= u72VarD.c - u72VarD.b;
                u72Var2 = u72Var2.f;
                j3 = 0;
            }
        }
        return this;
    }

    public final u72 h0(int i) {
        if (i < 1 || i > 8192) {
            kn.a("unexpected capacity");
            return null;
        }
        u72 u72Var = this.a;
        if (u72Var != null) {
            u72Var.getClass();
            u72 u72Var2 = u72Var.g;
            u72Var2.getClass();
            return (u72Var2.c + i > 8192 || !u72Var2.e) ? u72Var2.c(x72.c()) : u72Var2;
        }
        u72 u72VarC = x72.c();
        this.a = u72VarC;
        u72VarC.g = u72VarC;
        u72VarC.f = u72VarC;
        return u72VarC;
    }

    public int hashCode() {
        u72 u72Var = this.a;
        if (u72Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = u72Var.c;
            for (int i3 = u72Var.b; i3 < i2; i3++) {
                i = (i * 31) + u72Var.a[i3];
            }
            u72Var = u72Var.f;
            u72Var.getClass();
        } while (u72Var != this.a);
        return i;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // defpackage.wn
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public pn i0(uo uoVar) {
        uoVar.getClass();
        uoVar.F(this, 0, uoVar.B());
        return this;
    }

    @Override // defpackage.xn
    public String k0(Charset charset) {
        charset.getClass();
        return M(this.b, charset);
    }

    public final byte m(long j) {
        dc3.b(size(), j, 1L);
        u72 u72Var = this.a;
        u72Var.getClass();
        if (size() - j < j) {
            long size = size();
            while (size > j) {
                u72Var = u72Var.g;
                u72Var.getClass();
                size -= u72Var.c - u72Var.b;
            }
            return u72Var.a[(int) ((u72Var.b + j) - size)];
        }
        long j2 = 0;
        while (true) {
            int i = u72Var.c;
            int i2 = u72Var.b;
            long j3 = (i - i2) + j2;
            if (j3 > j) {
                return u72Var.a[(int) ((i2 + j) - j2)];
            }
            u72Var = u72Var.f;
            u72Var.getClass();
            j2 = j3;
        }
    }

    @Override // defpackage.jm2
    public void m0(pn pnVar, long j) {
        u72 u72Var;
        pnVar.getClass();
        if (pnVar == this) {
            kn.a("source == this");
            return;
        }
        dc3.b(pnVar.size(), 0L, j);
        while (j > 0) {
            u72 u72Var2 = pnVar.a;
            u72Var2.getClass();
            int i = u72Var2.c;
            pnVar.a.getClass();
            if (j < i - r1.b) {
                u72 u72Var3 = this.a;
                if (u72Var3 != null) {
                    u72Var3.getClass();
                    u72Var = u72Var3.g;
                } else {
                    u72Var = null;
                }
                if (u72Var != null && u72Var.e) {
                    if ((u72Var.c + j) - (u72Var.d ? 0 : u72Var.b) <= 8192) {
                        u72 u72Var4 = pnVar.a;
                        u72Var4.getClass();
                        u72Var4.f(u72Var, (int) j);
                        pnVar.W(pnVar.size() - j);
                        W(size() + j);
                        return;
                    }
                }
                u72 u72Var5 = pnVar.a;
                u72Var5.getClass();
                pnVar.a = u72Var5.e((int) j);
            }
            u72 u72Var6 = pnVar.a;
            u72Var6.getClass();
            long j2 = u72Var6.c - u72Var6.b;
            pnVar.a = u72Var6.b();
            u72 u72Var7 = this.a;
            if (u72Var7 == null) {
                this.a = u72Var6;
                u72Var6.g = u72Var6;
                u72Var6.f = u72Var6;
            } else {
                u72Var7.getClass();
                u72 u72Var8 = u72Var7.g;
                u72Var8.getClass();
                u72Var8.c(u72Var6).a();
            }
            pnVar.W(pnVar.size() - j2);
            W(size() + j2);
            j -= j2;
        }
    }

    public long n(byte b2, long j, long j2) {
        u72 u72Var;
        int i;
        long size = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        if (j2 > size()) {
            j2 = size();
        }
        if (j == j2 || (u72Var = this.a) == null) {
            return -1L;
        }
        if (size() - j < j) {
            size = size();
            while (size > j) {
                u72Var = u72Var.g;
                u72Var.getClass();
                size -= u72Var.c - u72Var.b;
            }
            while (size < j2) {
                byte[] bArr = u72Var.a;
                int iMin = (int) Math.min(u72Var.c, (u72Var.b + j2) - size);
                i = (int) ((u72Var.b + j) - size);
                while (i < iMin) {
                    if (bArr[i] != b2) {
                        i++;
                    }
                }
                size += u72Var.c - u72Var.b;
                u72Var = u72Var.f;
                u72Var.getClass();
                j = size;
            }
            return -1L;
        }
        while (true) {
            long j3 = (u72Var.c - u72Var.b) + size;
            if (j3 > j) {
                break;
            }
            u72Var = u72Var.f;
            u72Var.getClass();
            size = j3;
        }
        while (size < j2) {
            byte[] bArr2 = u72Var.a;
            int iMin2 = (int) Math.min(u72Var.c, (u72Var.b + j2) - size);
            i = (int) ((u72Var.b + j) - size);
            while (i < iMin2) {
                if (bArr2[i] != b2) {
                    i++;
                }
            }
            size += u72Var.c - u72Var.b;
            u72Var = u72Var.f;
            u72Var.getClass();
            j = size;
        }
        return -1L;
        return (i - u72Var.b) + size;
    }

    @Override // defpackage.xn
    public uo o0() {
        return x(size());
    }

    public long p(uo uoVar) {
        uoVar.getClass();
        return t(uoVar, 0L);
    }

    @Override // defpackage.wn
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public pn write(byte[] bArr) {
        bArr.getClass();
        return write(bArr, 0, bArr.length);
    }

    @Override // defpackage.wn
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public pn write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        dc3.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            u72 u72VarH0 = h0(1);
            int iMin = Math.min(i3 - i, 8192 - u72VarH0.c);
            int i4 = i + iMin;
            mj.d(bArr, u72VarH0.a, u72VarH0.c, i, i4);
            u72VarH0.c += iMin;
            i = i4;
        }
        W(size() + j);
        return this;
    }

    @Override // defpackage.wn
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public pn writeByte(int i) {
        u72 u72VarH0 = h0(1);
        byte[] bArr = u72VarH0.a;
        int i2 = u72VarH0.c;
        u72VarH0.c = i2 + 1;
        bArr[i2] = (byte) i;
        W(size() + 1);
        return this;
    }

    public int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        dc3.b(bArr.length, i, i2);
        u72 u72Var = this.a;
        if (u72Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, u72Var.c - u72Var.b);
        byte[] bArr2 = u72Var.a;
        int i3 = u72Var.b;
        mj.d(bArr2, bArr, i, i3, i3 + iMin);
        u72Var.b += iMin;
        W(size() - iMin);
        if (u72Var.b == u72Var.c) {
            this.a = u72Var.b();
            x72.b(u72Var);
        }
        return iMin;
    }

    @Override // defpackage.xn
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        u72 u72Var = this.a;
        u72Var.getClass();
        int i = u72Var.b;
        int i2 = u72Var.c;
        int i3 = i + 1;
        byte b2 = u72Var.a[i];
        W(size() - 1);
        if (i3 != i2) {
            u72Var.b = i3;
            return b2;
        }
        this.a = u72Var.b();
        x72.b(u72Var);
        return b2;
    }

    @Override // defpackage.xn
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        u72 u72Var = this.a;
        u72Var.getClass();
        int i = u72Var.b;
        int i2 = u72Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = u72Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        W(size() - 4);
        if (i5 != i2) {
            u72Var.b = i5;
            return i6;
        }
        this.a = u72Var.b();
        x72.b(u72Var);
        return i6;
    }

    @Override // defpackage.xn
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        u72 u72Var = this.a;
        u72Var.getClass();
        int i = u72Var.b;
        int i2 = u72Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = u72Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        W(size() - 2);
        if (i5 == i2) {
            this.a = u72Var.b();
            x72.b(u72Var);
        } else {
            u72Var.b = i5;
        }
        return (short) i6;
    }

    public final long size() {
        return this.b;
    }

    @Override // defpackage.xn
    public void skip(long j) throws EOFException {
        while (j > 0) {
            u72 u72Var = this.a;
            if (u72Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, u72Var.c - u72Var.b);
            long j2 = iMin;
            W(size() - j2);
            j -= j2;
            int i = u72Var.b + iMin;
            u72Var.b = i;
            if (i == u72Var.c) {
                this.a = u72Var.b();
                x72.b(u72Var);
            }
        }
    }

    public long t(uo uoVar, long j) {
        int i;
        int i2;
        uoVar.getClass();
        long size = 0;
        if (j < 0) {
            nn.a("fromIndex < 0: ", j);
            return 0L;
        }
        u72 u72Var = this.a;
        if (u72Var == null) {
            return -1L;
        }
        if (size() - j < j) {
            size = size();
            while (size > j) {
                u72Var = u72Var.g;
                u72Var.getClass();
                size -= u72Var.c - u72Var.b;
            }
            if (uoVar.B() == 2) {
                byte bJ = uoVar.j(0);
                byte bJ2 = uoVar.j(1);
                while (size < size()) {
                    byte[] bArr = u72Var.a;
                    i = (int) ((u72Var.b + j) - size);
                    int i3 = u72Var.c;
                    while (i < i3) {
                        byte b2 = bArr[i];
                        if (b2 == bJ || b2 == bJ2) {
                            i2 = u72Var.b;
                        } else {
                            i++;
                        }
                    }
                    size += u72Var.c - u72Var.b;
                    u72Var = u72Var.f;
                    u72Var.getClass();
                    j = size;
                }
            } else {
                byte[] bArrR = uoVar.r();
                while (size < size()) {
                    byte[] bArr2 = u72Var.a;
                    i = (int) ((u72Var.b + j) - size);
                    int i4 = u72Var.c;
                    while (i < i4) {
                        byte b3 = bArr2[i];
                        for (byte b4 : bArrR) {
                            if (b3 == b4) {
                                i2 = u72Var.b;
                            }
                        }
                        i++;
                    }
                    size += u72Var.c - u72Var.b;
                    u72Var = u72Var.f;
                    u72Var.getClass();
                    j = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j2 = (u72Var.c - u72Var.b) + size;
            if (j2 > j) {
                break;
            }
            u72Var = u72Var.f;
            u72Var.getClass();
            size = j2;
        }
        if (uoVar.B() == 2) {
            byte bJ3 = uoVar.j(0);
            byte bJ4 = uoVar.j(1);
            while (size < size()) {
                byte[] bArr3 = u72Var.a;
                i = (int) ((u72Var.b + j) - size);
                int i5 = u72Var.c;
                while (i < i5) {
                    byte b5 = bArr3[i];
                    if (b5 == bJ3 || b5 == bJ4) {
                        i2 = u72Var.b;
                    } else {
                        i++;
                    }
                }
                size += u72Var.c - u72Var.b;
                u72Var = u72Var.f;
                u72Var.getClass();
                j = size;
            }
        } else {
            byte[] bArrR2 = uoVar.r();
            while (size < size()) {
                byte[] bArr4 = u72Var.a;
                i = (int) ((u72Var.b + j) - size);
                int i6 = u72Var.c;
                while (i < i6) {
                    byte b6 = bArr4[i];
                    for (byte b7 : bArrR2) {
                        if (b6 == b7) {
                            i2 = u72Var.b;
                        }
                    }
                    i++;
                }
                size += u72Var.c - u72Var.b;
                u72Var = u72Var.f;
                u72Var.getClass();
                j = size;
            }
        }
        return -1L;
        return (i - i2) + size;
    }

    @Override // defpackage.xn
    public String t0() {
        return U(Long.MAX_VALUE);
    }

    @Override // defpackage.cp2
    public cw2 timeout() {
        return cw2.e;
    }

    public String toString() {
        return a0().toString();
    }

    public void u(byte[] bArr) throws EOFException {
        bArr.getClass();
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // defpackage.xn
    public byte[] u0(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            nn.a("byteCount: ", j);
            return null;
        }
        if (size() < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        u(bArr);
        return bArr;
    }

    @Override // defpackage.wn
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public pn J0(long j) {
        boolean z;
        if (j == 0) {
            return writeByte(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return d0("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        u72 u72VarH0 = h0(i);
        byte[] bArr = u72VarH0.a;
        int i2 = u72VarH0.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = xb3.a()[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        u72VarH0.c += i;
        W(size() + i);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            u72 u72VarH0 = h0(1);
            int iMin = Math.min(i, 8192 - u72VarH0.c);
            byteBuffer.get(u72VarH0.a, u72VarH0.c, iMin);
            i -= iMin;
            u72VarH0.c += iMin;
        }
        this.b += iRemaining;
        return iRemaining;
    }

    @Override // defpackage.xn
    public uo x(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            nn.a("byteCount: ", j);
            return null;
        }
        if (size() < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new uo(u0(j));
        }
        uo uoVarC0 = c0((int) j);
        skip(j);
        return uoVarC0;
    }

    @Override // defpackage.wn
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public pn n0(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        u72 u72VarH0 = h0(i);
        byte[] bArr = u72VarH0.a;
        int i2 = u72VarH0.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = xb3.a()[(int) (15 & j)];
            j >>>= 4;
        }
        u72VarH0.c += i;
        W(size() + i);
        return this;
    }

    @Override // defpackage.wn
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public pn writeInt(int i) {
        u72 u72VarH0 = h0(4);
        byte[] bArr = u72VarH0.a;
        int i2 = u72VarH0.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        u72VarH0.c = i2 + 4;
        W(size() + 4);
        return this;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(pn.this.size(), 2147483647L);
        }

        @Override // java.io.InputStream
        public int read() {
            if (pn.this.size() > 0) {
                return pn.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return pn.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            bArr.getClass();
            return pn.this.read(bArr, i, i2);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        u72 u72Var = this.a;
        if (u72Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), u72Var.c - u72Var.b);
        byteBuffer.put(u72Var.a, u72Var.b, iMin);
        int i = u72Var.b + iMin;
        u72Var.b = i;
        this.b -= iMin;
        if (i == u72Var.c) {
            this.a = u72Var.b();
            x72.b(u72Var);
        }
        return iMin;
    }

    @Override // defpackage.cp2
    public long read(pn pnVar, long j) {
        pnVar.getClass();
        if (j < 0) {
            nn.a("byteCount < 0: ", j);
            return 0L;
        }
        if (size() == 0) {
            return -1L;
        }
        if (j > size()) {
            j = size();
        }
        pnVar.m0(this, j);
        return j;
    }

    @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // defpackage.wn, defpackage.jm2, java.io.Flushable
    public void flush() {
    }

    @Override // defpackage.xn, defpackage.wn
    public pn i() {
        return this;
    }

    @Override // defpackage.wn
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public pn B() {
        return this;
    }

    @Override // defpackage.wn
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public pn S() {
        return this;
    }
}
