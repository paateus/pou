package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class qu1 {
    public static void a(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            return;
        }
        kn.a("byteBuffer must be a direct ByteBuffer.");
    }

    public static void b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return;
        }
        kn.a("ByteBuffer is already full.");
    }
}
