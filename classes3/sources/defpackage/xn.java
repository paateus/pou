package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public interface xn extends cp2, ReadableByteChannel {
    int E0(en1 en1Var);

    void H0(long j);

    byte[] I();

    boolean K();

    long L0();

    InputStream M0();

    long T();

    String U(long j);

    long e0(jm2 jm2Var);

    pn i();

    String k0(Charset charset);

    uo o0();

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j);

    String t0();

    byte[] u0(long j);

    uo x(long j);
}
