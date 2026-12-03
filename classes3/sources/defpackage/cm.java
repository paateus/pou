package defpackage;

import java.io.EOFException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class cm implements jm2 {
    @Override // defpackage.jm2
    public void m0(pn pnVar, long j) throws EOFException {
        pnVar.getClass();
        pnVar.skip(j);
    }

    @Override // defpackage.jm2
    public cw2 timeout() {
        return cw2.e;
    }

    @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // defpackage.jm2, java.io.Flushable
    public void flush() {
    }
}
