package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class s02 implements xn {
    public final cp2 a;
    public final pn b;
    public boolean c;

    public s02(cp2 cp2Var) {
        cp2Var.getClass();
        this.a = cp2Var;
        this.b = new pn();
    }

    @Override // defpackage.xn
    public int E0(en1 en1Var) throws EOFException {
        en1Var.getClass();
        if (this.c) {
            t72.a("closed");
            return 0;
        }
        do {
            int iC = xb3.c(this.b, en1Var, true);
            if (iC != -2) {
                if (iC == -1) {
                    return -1;
                }
                this.b.skip(en1Var.g()[iC].B());
                return iC;
            }
        } while (this.a.read(this.b, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.xn
    public void H0(long j) throws EOFException {
        if (!e(j)) {
            throw new EOFException();
        }
    }

    @Override // defpackage.xn
    public byte[] I() {
        this.b.R(this.a);
        return this.b.I();
    }

    @Override // defpackage.xn
    public boolean K() {
        if (!this.c) {
            return this.b.K() && this.a.read(this.b, 8192L) == -1;
        }
        t72.a("closed");
        return false;
    }

    @Override // defpackage.xn
    public long L0() throws EOFException {
        byte bM;
        H0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!e(i2)) {
                break;
            }
            bM = this.b.m(i);
            if ((bM < 48 || bM > 57) && ((bM < 97 || bM > 102) && (bM < 65 || bM > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            String string = Integer.toString(bM, xs.a(xs.a(16)));
            string.getClass();
            ln.a("Expected leading [0-9a-fA-F] character but was 0x", string);
            return 0L;
        }
        return this.b.L0();
    }

    @Override // defpackage.xn
    public InputStream M0() {
        return new a();
    }

    @Override // defpackage.xn
    public long T() throws EOFException {
        byte bM;
        H0(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!e(j2)) {
                break;
            }
            bM = this.b.m(j);
            if ((bM < 48 || bM > 57) && !(j == 0 && bM == 45)) {
                break;
            }
            j = j2;
        }
        if (j == 0) {
            String string = Integer.toString(bM, xs.a(xs.a(16)));
            string.getClass();
            ln.a("Expected a digit or '-' but was 0x", string);
            return 0L;
        }
        return this.b.T();
    }

    @Override // defpackage.xn
    public String U(long j) throws EOFException {
        if (j < 0) {
            nn.a("limit < 0: ", j);
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jB = b((byte) 10, 0L, j2);
        if (jB != -1) {
            return xb3.b(this.b, jB);
        }
        if (j2 < Long.MAX_VALUE && e(j2) && this.b.m(j2 - 1) == 13 && e(j2 + 1) && this.b.m(j2) == 10) {
            return xb3.b(this.b, j2);
        }
        pn pnVar = new pn();
        pn pnVar2 = this.b;
        pnVar2.h(pnVar, 0L, Math.min(32L, pnVar2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.b.size(), j) + " content=" + pnVar.o0().q() + '\u2026');
    }

    public long a(byte b) {
        return b(b, 0L, Long.MAX_VALUE);
    }

    public long b(byte b, long j, long j2) {
        if (this.c) {
            t72.a("closed");
            return 0L;
        }
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long jMax = j;
        while (jMax < j2) {
            byte b2 = b;
            long j3 = j2;
            long jN = this.b.n(b2, jMax, j3);
            if (jN != -1) {
                return jN;
            }
            long size = this.b.size();
            if (size >= j3 || this.a.read(this.b, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    public int c() throws EOFException {
        H0(4L);
        return this.b.A();
    }

    @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.close();
        this.b.c();
    }

    public short d() throws EOFException {
        H0(2L);
        return this.b.G();
    }

    public boolean e(long j) {
        if (j < 0) {
            nn.a("byteCount < 0: ", j);
            return false;
        }
        if (this.c) {
            t72.a("closed");
            return false;
        }
        while (this.b.size() < j) {
            if (this.a.read(this.b, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.xn
    public long e0(jm2 jm2Var) {
        pn pnVar;
        jm2Var.getClass();
        long j = 0;
        while (true) {
            long j2 = this.a.read(this.b, 8192L);
            pnVar = this.b;
            if (j2 == -1) {
                break;
            }
            long jF = pnVar.f();
            if (jF > 0) {
                j += jF;
                jm2Var.m0(this.b, jF);
            }
        }
        if (pnVar.size() <= 0) {
            return j;
        }
        long size = j + this.b.size();
        pn pnVar2 = this.b;
        jm2Var.m0(pnVar2, pnVar2.size());
        return size;
    }

    @Override // defpackage.xn, defpackage.wn
    public pn i() {
        return this.b;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.xn
    public String k0(Charset charset) {
        charset.getClass();
        this.b.R(this.a);
        return this.b.k0(charset);
    }

    @Override // defpackage.xn
    public uo o0() {
        this.b.R(this.a);
        return this.b.o0();
    }

    @Override // defpackage.cp2
    public long read(pn pnVar, long j) {
        pnVar.getClass();
        if (j < 0) {
            nn.a("byteCount < 0: ", j);
            return 0L;
        }
        if (this.c) {
            t72.a("closed");
            return 0L;
        }
        if (this.b.size() == 0 && this.a.read(this.b, 8192L) == -1) {
            return -1L;
        }
        return this.b.read(pnVar, Math.min(j, this.b.size()));
    }

    @Override // defpackage.xn
    public byte readByte() throws EOFException {
        H0(1L);
        return this.b.readByte();
    }

    @Override // defpackage.xn
    public int readInt() throws EOFException {
        H0(4L);
        return this.b.readInt();
    }

    @Override // defpackage.xn
    public short readShort() throws EOFException {
        H0(2L);
        return this.b.readShort();
    }

    @Override // defpackage.xn
    public void skip(long j) throws EOFException {
        if (this.c) {
            t72.a("closed");
            return;
        }
        while (j > 0) {
            if (this.b.size() == 0 && this.a.read(this.b, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.b.size());
            this.b.skip(jMin);
            j -= jMin;
        }
    }

    @Override // defpackage.xn
    public String t0() {
        return U(Long.MAX_VALUE);
    }

    @Override // defpackage.cp2
    public cw2 timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // defpackage.xn
    public byte[] u0(long j) throws EOFException {
        H0(j);
        return this.b.u0(j);
    }

    @Override // defpackage.xn
    public uo x(long j) throws EOFException {
        H0(j);
        return this.b.x(j);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            s02 s02Var = s02.this;
            if (!s02Var.c) {
                return (int) Math.min(s02Var.b.size(), 2147483647L);
            }
            uq0.a("closed");
            return 0;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            s02.this.close();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            bArr.getClass();
            if (s02.this.c) {
                uq0.a("closed");
                return 0;
            }
            dc3.b(bArr.length, i, i2);
            if (s02.this.b.size() == 0) {
                s02 s02Var = s02.this;
                if (s02Var.a.read(s02Var.b, 8192L) == -1) {
                    return -1;
                }
            }
            return s02.this.b.read(bArr, i, i2);
        }

        public String toString() {
            return s02.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            s02 s02Var = s02.this;
            if (!s02Var.c) {
                if (s02Var.b.size() == 0) {
                    s02 s02Var2 = s02.this;
                    if (s02Var2.a.read(s02Var2.b, 8192L) == -1) {
                        return -1;
                    }
                }
                return s02.this.b.readByte() & 255;
            }
            uq0.a("closed");
            return 0;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.b.size() == 0 && this.a.read(this.b, 8192L) == -1) {
            return -1;
        }
        return this.b.read(byteBuffer);
    }
}
