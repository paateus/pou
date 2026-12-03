package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class zf0 extends zj0 {
    public final nm0 b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf0(jm2 jm2Var, nm0 nm0Var) {
        super(jm2Var);
        jm2Var.getClass();
        nm0Var.getClass();
        this.b = nm0Var;
    }

    @Override // defpackage.zj0, defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.c) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.c = true;
            this.b.invoke(e);
        }
    }

    @Override // defpackage.zj0, defpackage.jm2, java.io.Flushable
    public void flush() {
        if (this.c) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.c = true;
            this.b.invoke(e);
        }
    }

    @Override // defpackage.zj0, defpackage.jm2
    public void m0(pn pnVar, long j) throws EOFException {
        pnVar.getClass();
        if (this.c) {
            pnVar.skip(j);
            return;
        }
        try {
            super.m0(pnVar, j);
        } catch (IOException e) {
            this.c = true;
            this.b.invoke(e);
        }
    }
}
