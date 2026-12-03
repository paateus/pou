package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Internal;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class ListFieldSchemaLite implements ListFieldSchema {
    public static Internal.ProtobufList d(Object obj, long j) {
        return (Internal.ProtobufList) UnsafeUtil.H(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
    public void a(Object obj, Object obj2, long j) {
        Internal.ProtobufList protobufListD = d(obj, j);
        Internal.ProtobufList protobufListD2 = d(obj2, j);
        int size = protobufListD.size();
        int size2 = protobufListD2.size();
        if (size > 0 && size2 > 0) {
            if (!protobufListD.isModifiable()) {
                protobufListD = protobufListD.mutableCopyWithCapacity(size2 + size);
            }
            protobufListD.addAll(protobufListD2);
        }
        if (size > 0) {
            protobufListD2 = protobufListD;
        }
        UnsafeUtil.Y(obj, j, protobufListD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
    public void b(Object obj, long j) {
        d(obj, j).makeImmutable();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
    public List c(Object obj, long j) {
        Internal.ProtobufList protobufListD = d(obj, j);
        if (protobufListD.isModifiable()) {
            return protobufListD;
        }
        int size = protobufListD.size();
        Internal.ProtobufList protobufListMutableCopyWithCapacity = protobufListD.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        UnsafeUtil.Y(obj, j, protobufListMutableCopyWithCapacity);
        return protobufListMutableCopyWithCapacity;
    }
}
