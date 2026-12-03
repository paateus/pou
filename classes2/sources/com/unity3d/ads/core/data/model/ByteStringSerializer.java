package com.unity3d.ads.core.data.model;

import com.google.protobuf.InvalidProtocolBufferException;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import defpackage.j03;
import defpackage.r10;
import defpackage.u20;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ByteStringSerializer implements p92 {
    private final ByteStringStoreOuterClass.ByteStringStore defaultValue;

    public ByteStringSerializer() {
        ByteStringStoreOuterClass.ByteStringStore defaultInstance = ByteStringStoreOuterClass.ByteStringStore.getDefaultInstance();
        defaultInstance.getClass();
        this.defaultValue = defaultInstance;
    }

    public Object readFrom(InputStream inputStream, r10 r10Var) throws u20 {
        try {
            ByteStringStoreOuterClass.ByteStringStore from = ByteStringStoreOuterClass.ByteStringStore.parseFrom(inputStream);
            from.getClass();
            return from;
        } catch (InvalidProtocolBufferException e) {
            throw new u20("Cannot read proto.", e);
        }
    }

    /* renamed from: getDefaultValue, reason: merged with bridge method [inline-methods] */
    public ByteStringStoreOuterClass.ByteStringStore m43getDefaultValue() {
        return this.defaultValue;
    }

    public Object writeTo(ByteStringStoreOuterClass.ByteStringStore byteStringStore, OutputStream outputStream, r10 r10Var) {
        byteStringStore.writeTo(outputStream);
        return j03.a;
    }
}
