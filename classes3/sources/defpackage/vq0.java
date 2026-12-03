package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class vq0 implements cp2 {
    public byte a;
    public final s02 b;
    public final Inflater c;
    public final oy0 d;
    public final CRC32 e;

    public vq0(cp2 cp2Var) {
        cp2Var.getClass();
        s02 s02Var = new s02(cp2Var);
        this.b = s02Var;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new oy0(s02Var, inflater);
        this.e = new CRC32();
    }

    public final void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    public final void b() throws IOException {
        this.b.H0(10L);
        byte bM = this.b.b.m(3L);
        boolean z = ((bM >> 1) & 1) == 1;
        if (z) {
            d(this.b.b, 0L, 10L);
        }
        a("ID1ID2", 8075, this.b.readShort());
        this.b.skip(8L);
        if (((bM >> 2) & 1) == 1) {
            this.b.H0(2L);
            if (z) {
                d(this.b.b, 0L, 2L);
            }
            long jG = this.b.b.G();
            this.b.H0(jG);
            if (z) {
                d(this.b.b, 0L, jG);
            }
            this.b.skip(jG);
        }
        if (((bM >> 3) & 1) == 1) {
            long jA = this.b.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z) {
                d(this.b.b, 0L, jA + 1);
            }
            this.b.skip(jA + 1);
        }
        if (((bM >> 4) & 1) == 1) {
            long jA2 = this.b.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z) {
                d(this.b.b, 0L, jA2 + 1);
            }
            this.b.skip(jA2 + 1);
        }
        if (z) {
            a("FHCRC", this.b.d(), (short) this.e.getValue());
            this.e.reset();
        }
    }

    public final void c() throws IOException {
        a("CRC", this.b.c(), (int) this.e.getValue());
        a("ISIZE", this.b.c(), (int) this.c.getBytesWritten());
    }

    @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d.close();
    }

    public final void d(pn pnVar, long j, long j2) {
        u72 u72Var = pnVar.a;
        u72Var.getClass();
        while (true) {
            int i = u72Var.c;
            int i2 = u72Var.b;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            u72Var = u72Var.f;
            u72Var.getClass();
        }
        while (j2 > 0) {
            int iMin = (int) Math.min(u72Var.c - r6, j2);
            this.e.update(u72Var.a, (int) (u72Var.b + j), iMin);
            j2 -= iMin;
            u72Var = u72Var.f;
            u72Var.getClass();
            j = 0;
        }
    }

    @Override // defpackage.cp2
    public long read(pn pnVar, long j) throws DataFormatException, IOException {
        pnVar.getClass();
        if (j < 0) {
            nn.a("byteCount < 0: ", j);
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        if (this.a == 0) {
            b();
            this.a = (byte) 1;
        }
        if (this.a == 1) {
            long size = pnVar.size();
            long j2 = this.d.read(pnVar, j);
            if (j2 != -1) {
                d(pnVar, size, j2);
                return j2;
            }
            this.a = (byte) 2;
        }
        if (this.a == 2) {
            c();
            this.a = (byte) 3;
            if (!this.b.K()) {
                uq0.a("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // defpackage.cp2
    public cw2 timeout() {
        return this.b.timeout();
    }
}
