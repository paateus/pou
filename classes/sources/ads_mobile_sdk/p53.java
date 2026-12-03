package ads_mobile_sdk;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p53 implements Closeable {
    public final byte[] a;

    public p53(byte[] bArr) {
        bArr.getClass();
        this.a = bArr;
    }

    public static String a(p53 p53Var) {
        Charset charset = defpackage.zs.b;
        p53Var.getClass();
        charset.getClass();
        return new String(p53Var.a, charset);
    }

    public final ByteArrayInputStream a() {
        return new ByteArrayInputStream(this.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
