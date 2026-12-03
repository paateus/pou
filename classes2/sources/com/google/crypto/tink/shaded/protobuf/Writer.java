package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.MapEntryLite;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
interface Writer {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum FieldOrder {
        ASCENDING,
        DESCENDING
    }

    void A(int i, ByteString byteString);

    void a(int i, List list, boolean z);

    void b(int i, Object obj);

    void c(int i, List list, boolean z);

    void d(int i, List list, boolean z);

    FieldOrder e();

    void f(int i, List list);

    void g(int i, Object obj);

    void h(int i, List list, boolean z);

    void i(int i);

    void j(int i, List list, boolean z);

    void k(int i, List list, boolean z);

    void l(int i, List list, boolean z);

    void m(int i, List list, boolean z);

    void n(int i, List list, boolean z);

    void o(int i, List list, boolean z);

    void p(int i);

    void q(int i, List list, boolean z);

    void r(int i, List list, boolean z);

    void s(int i, List list, boolean z);

    void t(int i, List list, boolean z);

    void u(int i, List list);

    void v(int i, Object obj, Schema schema);

    void w(int i, MapEntryLite.Metadata metadata, Map map);

    void writeBool(int i, boolean z);

    void writeDouble(int i, double d);

    void writeEnum(int i, int i2);

    void writeFixed32(int i, int i2);

    void writeFixed64(int i, long j);

    void writeFloat(int i, float f);

    void writeInt32(int i, int i2);

    void writeInt64(int i, long j);

    void writeSFixed32(int i, int i2);

    void writeSFixed64(int i, long j);

    void writeSInt32(int i, int i2);

    void writeSInt64(int i, long j);

    void writeString(int i, String str);

    void writeUInt32(int i, int i2);

    void writeUInt64(int i, long j);

    void x(int i, Object obj, Schema schema);

    void y(int i, List list, Schema schema);

    void z(int i, List list, Schema schema);
}
