package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
abstract class UnknownFieldSchema<T, B> {
    public static volatile int a = 100;

    public abstract void a(Object obj, int i, int i2);

    public abstract void b(Object obj, int i, long j);

    public abstract void c(Object obj, int i, Object obj2);

    public abstract void d(Object obj, int i, ByteString byteString);

    public abstract void e(Object obj, int i, long j);

    public abstract Object f(Object obj);

    public abstract Object g(Object obj);

    public abstract int h(Object obj);

    public abstract int i(Object obj);

    public abstract void j(Object obj);

    public abstract Object k(Object obj, Object obj2);

    public final void l(Object obj, Reader reader, int i) {
        while (reader.w() != Integer.MAX_VALUE && m(obj, reader, i)) {
        }
    }

    public final boolean m(Object obj, Reader reader, int i) throws InvalidProtocolBufferException {
        int iQ = reader.q();
        int iA = WireFormat.a(iQ);
        int iB = WireFormat.b(iQ);
        if (iB == 0) {
            e(obj, iA, reader.G());
            return true;
        }
        if (iB == 1) {
            b(obj, iA, reader.c());
            return true;
        }
        if (iB == 2) {
            d(obj, iA, reader.z());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                if (i != 0) {
                    return false;
                }
                throw InvalidProtocolBufferException.b();
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(obj, iA, reader.g());
            return true;
        }
        Object objN = n();
        int iC = WireFormat.c(iA, 4);
        int i2 = i + 1;
        if (i2 >= a) {
            throw InvalidProtocolBufferException.i();
        }
        l(objN, reader, i2);
        if (iC != reader.q()) {
            throw InvalidProtocolBufferException.b();
        }
        c(obj, iA, r(objN));
        return true;
    }

    public abstract Object n();

    public abstract void o(Object obj, Object obj2);

    public abstract void p(Object obj, Object obj2);

    public abstract boolean q(Reader reader);

    public abstract Object r(Object obj);

    public abstract void s(Object obj, Writer writer);

    public abstract void t(Object obj, Writer writer);
}
