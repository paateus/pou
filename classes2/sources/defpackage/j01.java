package defpackage;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j01 implements h92 {
    public final InputStreamReader a;

    public j01(InputStream inputStream, Charset charset) {
        inputStream.getClass();
        charset.getClass();
        this.a = new InputStreamReader(inputStream, charset);
    }

    @Override // defpackage.h92
    public int a(char[] cArr, int i, int i2) {
        cArr.getClass();
        return this.a.read(cArr, i, i2);
    }

    public /* synthetic */ j01(InputStream inputStream, Charset charset, int i, d50 d50Var) {
        this(inputStream, (i & 2) != 0 ? zs.b : charset);
    }
}
