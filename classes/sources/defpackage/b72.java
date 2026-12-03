package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class b72 implements AutoCloseable {
    public b72(String str) {
        Trace.beginSection(str.length() > 127 ? str.substring(0, 124).concat("...") : str);
    }

    public static b72 a(String str) {
        return new b72(str);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Trace.endSection();
    }
}
