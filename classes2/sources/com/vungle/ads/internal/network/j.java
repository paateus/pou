package com.vungle.ads.internal.network;

import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j extends i32 {
    public final i32 a;
    public final xn b;
    public IOException c;

    public j(i32 i32Var) {
        i32Var.getClass();
        this.a = i32Var;
        this.b = bm1.d(new i(this, i32Var.source()));
    }

    public final void a() throws IOException {
        IOException iOException = this.c;
        if (iOException != null) {
            throw iOException;
        }
    }

    public final void close() {
        this.a.close();
    }

    public final long contentLength() {
        return this.a.contentLength();
    }

    public final nd1 contentType() {
        return this.a.contentType();
    }

    public final xn source() {
        return this.b;
    }

    public final void a(IOException iOException) {
        this.c = iOException;
    }
}
