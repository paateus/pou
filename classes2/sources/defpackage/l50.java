package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l50 extends x62 {
    public static final l50 i = new l50();

    public l50() {
        super(wu2.c, wu2.d, wu2.e, wu2.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.h20
    public h20 o(int i2, String str) {
        k91.a(i2);
        return i2 >= wu2.c ? k91.b(this, str) : super.o(i2, str);
    }

    @Override // defpackage.h20
    public String toString() {
        return "Dispatchers.Default";
    }
}
