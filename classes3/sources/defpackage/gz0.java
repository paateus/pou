package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class gz0 implements cp2 {
    public final InputStream a;
    public final cw2 b;

    public gz0(InputStream inputStream, cw2 cw2Var) {
        inputStream.getClass();
        cw2Var.getClass();
        this.a = inputStream;
        this.b = cw2Var;
    }

    @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // defpackage.cp2
    public long read(pn pnVar, long j) throws IOException {
        pnVar.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            nn.a("byteCount < 0: ", j);
            return 0L;
        }
        try {
            this.b.f();
            u72 u72VarH0 = pnVar.h0(1);
            int i = this.a.read(u72VarH0.a, u72VarH0.c, (int) Math.min(j, 8192 - u72VarH0.c));
            if (i != -1) {
                u72VarH0.c += i;
                long j2 = i;
                pnVar.W(pnVar.size() + j2);
                return j2;
            }
            if (u72VarH0.b != u72VarH0.c) {
                return -1L;
            }
            pnVar.a = u72VarH0.b();
            x72.b(u72VarH0);
            return -1L;
        } catch (AssertionError e) {
            if (bm1.e(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // defpackage.cp2
    public cw2 timeout() {
        return this.b;
    }

    public String toString() {
        return "source(" + this.a + ')';
    }
}
