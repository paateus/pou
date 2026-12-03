package defpackage;

import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class tq0 implements jm2 {
    public final r02 a;
    public final Deflater b;
    public final r50 c;
    public boolean d;
    public final CRC32 e;

    public tq0(jm2 jm2Var) {
        jm2Var.getClass();
        r02 r02Var = new r02(jm2Var);
        this.a = r02Var;
        Deflater deflater = new Deflater(-1, true);
        this.b = deflater;
        this.c = new r50(r02Var, deflater);
        this.e = new CRC32();
        pn pnVar = r02Var.b;
        pnVar.writeShort(8075);
        pnVar.writeByte(8);
        pnVar.writeByte(0);
        pnVar.writeInt(0);
        pnVar.writeByte(0);
        pnVar.writeByte(0);
    }

    public final void a(pn pnVar, long j) {
        u72 u72Var = pnVar.a;
        u72Var.getClass();
        while (j > 0) {
            int iMin = (int) Math.min(j, u72Var.c - u72Var.b);
            this.e.update(u72Var.a, u72Var.b, iMin);
            j -= iMin;
            u72Var = u72Var.f;
            u72Var.getClass();
        }
    }

    public final void b() {
        this.a.a((int) this.e.getValue());
        this.a.a((int) this.b.getBytesRead());
    }

    @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.d) {
            return;
        }
        try {
            this.c.b();
            b();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.d = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.jm2, java.io.Flushable
    public void flush() {
        this.c.flush();
    }

    @Override // defpackage.jm2
    public void m0(pn pnVar, long j) {
        pnVar.getClass();
        if (j < 0) {
            nn.a("byteCount < 0: ", j);
        } else {
            if (j == 0) {
                return;
            }
            a(pnVar, j);
            this.c.m0(pnVar, j);
        }
    }

    @Override // defpackage.jm2
    public cw2 timeout() {
        return this.a.timeout();
    }
}
