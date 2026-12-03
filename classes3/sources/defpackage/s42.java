package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class s42 extends RuntimeException {
    public final IOException a;
    public IOException b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s42(IOException iOException) {
        super(iOException);
        iOException.getClass();
        this.a = iOException;
        this.b = iOException;
    }

    public final void a(IOException iOException) {
        iOException.getClass();
        xc0.a(this.a, iOException);
        this.b = iOException;
    }

    public final IOException b() {
        return this.a;
    }

    public final IOException c() {
        return this.b;
    }
}
