package defpackage;

import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public interface wn extends jm2, WritableByteChannel {
    wn B();

    wn J0(long j);

    long R(cp2 cp2Var);

    wn S();

    wn d0(String str);

    @Override // defpackage.jm2, java.io.Flushable
    void flush();

    pn i();

    wn i0(uo uoVar);

    wn n0(long j);

    wn write(byte[] bArr);

    wn write(byte[] bArr, int i, int i2);

    wn writeByte(int i);

    wn writeInt(int i);

    wn writeShort(int i);
}
