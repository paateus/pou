package com.google.protobuf;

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
        int tagFieldNumber = WireFormat.getTagFieldNumber(iQ);
        int tagWireType = WireFormat.getTagWireType(iQ);
        if (tagWireType == 0) {
            e(obj, tagFieldNumber, reader.G());
            return true;
        }
        if (tagWireType == 1) {
            b(obj, tagFieldNumber, reader.c());
            return true;
        }
        if (tagWireType == 2) {
            d(obj, tagFieldNumber, reader.z());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            a(obj, tagFieldNumber, reader.g());
            return true;
        }
        Object objN = n();
        int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
        int i2 = i + 1;
        if (i2 >= a) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        l(objN, reader, i2);
        if (iMakeTag != reader.q()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        c(obj, tagFieldNumber, r(objN));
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
