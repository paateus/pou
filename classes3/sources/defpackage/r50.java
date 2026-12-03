package defpackage;

import java.util.zip.Deflater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class r50 implements jm2 {
    public final wn a;
    public final Deflater b;
    public boolean c;

    public r50(wn wnVar, Deflater deflater) {
        wnVar.getClass();
        deflater.getClass();
        this.a = wnVar;
        this.b = deflater;
    }

    public final void a(boolean z) {
        u72 u72VarH0;
        int iDeflate;
        pn pnVarI = this.a.i();
        while (true) {
            u72VarH0 = pnVarI.h0(1);
            Deflater deflater = this.b;
            if (z) {
                byte[] bArr = u72VarH0.a;
                int i = u72VarH0.c;
                iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                byte[] bArr2 = u72VarH0.a;
                int i2 = u72VarH0.c;
                iDeflate = deflater.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                u72VarH0.c += iDeflate;
                pnVarI.W(pnVarI.size() + iDeflate);
                this.a.S();
            } else if (this.b.needsInput()) {
                break;
            }
        }
        if (u72VarH0.b == u72VarH0.c) {
            pnVarI.a = u72VarH0.b();
            x72.b(u72VarH0);
        }
    }

    public final void b() {
        this.b.finish();
        a(false);
    }

    @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.c) {
            return;
        }
        try {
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
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.jm2, java.io.Flushable
    public void flush() {
        a(true);
        this.a.flush();
    }

    @Override // defpackage.jm2
    public void m0(pn pnVar, long j) {
        pnVar.getClass();
        dc3.b(pnVar.size(), 0L, j);
        while (j > 0) {
            u72 u72Var = pnVar.a;
            u72Var.getClass();
            int iMin = (int) Math.min(j, u72Var.c - u72Var.b);
            this.b.setInput(u72Var.a, u72Var.b, iMin);
            a(false);
            long j2 = iMin;
            pnVar.W(pnVar.size() - j2);
            int i = u72Var.b + iMin;
            u72Var.b = i;
            if (i == u72Var.c) {
                pnVar.a = u72Var.b();
                x72.b(u72Var);
            }
            j -= j2;
        }
    }

    @Override // defpackage.jm2
    public cw2 timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.a + ')';
    }
}
