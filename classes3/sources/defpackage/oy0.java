package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class oy0 implements cp2 {
    public final xn a;
    public final Inflater b;
    public int c;
    public boolean d;

    public oy0(xn xnVar, Inflater inflater) {
        xnVar.getClass();
        inflater.getClass();
        this.a = xnVar;
        this.b = inflater;
    }

    public final long a(pn pnVar, long j) throws DataFormatException, IOException {
        pnVar.getClass();
        if (j < 0) {
            nn.a("byteCount < 0: ", j);
            return 0L;
        }
        if (this.d) {
            t72.a("closed");
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        try {
            u72 u72VarH0 = pnVar.h0(1);
            int iMin = (int) Math.min(j, 8192 - u72VarH0.c);
            b();
            int iInflate = this.b.inflate(u72VarH0.a, u72VarH0.c, iMin);
            c();
            if (iInflate > 0) {
                u72VarH0.c += iInflate;
                long j2 = iInflate;
                pnVar.W(pnVar.size() + j2);
                return j2;
            }
            if (u72VarH0.b == u72VarH0.c) {
                pnVar.a = u72VarH0.b();
                x72.b(u72VarH0);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    public final boolean b() {
        if (!this.b.needsInput()) {
            return false;
        }
        if (this.a.K()) {
            return true;
        }
        u72 u72Var = this.a.i().a;
        u72Var.getClass();
        int i = u72Var.c;
        int i2 = u72Var.b;
        int i3 = i - i2;
        this.c = i3;
        this.b.setInput(u72Var.a, i2, i3);
        return false;
    }

    public final void c() {
        int i = this.c;
        if (i == 0) {
            return;
        }
        int remaining = i - this.b.getRemaining();
        this.c -= remaining;
        this.a.skip(remaining);
    }

    @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }

    @Override // defpackage.cp2
    public long read(pn pnVar, long j) throws DataFormatException, IOException {
        pnVar.getClass();
        do {
            long jA = a(pnVar, j);
            if (jA > 0) {
                return jA;
            }
            if (this.b.finished() || this.b.needsDictionary()) {
                return -1L;
            }
        } while (!this.a.K());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // defpackage.cp2
    public cw2 timeout() {
        return this.a.timeout();
    }
}
