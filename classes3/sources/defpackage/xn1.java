package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class xn1 implements jm2 {
    public final OutputStream a;
    public final cw2 b;

    public xn1(OutputStream outputStream, cw2 cw2Var) {
        outputStream.getClass();
        cw2Var.getClass();
        this.a = outputStream;
        this.b = cw2Var;
    }

    @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // defpackage.jm2, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    @Override // defpackage.jm2
    public void m0(pn pnVar, long j) throws IOException {
        pnVar.getClass();
        dc3.b(pnVar.size(), 0L, j);
        while (j > 0) {
            this.b.f();
            u72 u72Var = pnVar.a;
            u72Var.getClass();
            int iMin = (int) Math.min(j, u72Var.c - u72Var.b);
            this.a.write(u72Var.a, u72Var.b, iMin);
            u72Var.b += iMin;
            long j2 = iMin;
            j -= j2;
            pnVar.W(pnVar.size() - j2);
            if (u72Var.b == u72Var.c) {
                pnVar.a = u72Var.b();
                x72.b(u72Var);
            }
        }
    }

    @Override // defpackage.jm2
    public cw2 timeout() {
        return this.b;
    }

    public String toString() {
        return "sink(" + this.a + ')';
    }
}
