package com.unity3d.ads.core.data.model;

import com.google.protobuf.InvalidProtocolBufferException;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import defpackage.j03;
import defpackage.r10;
import defpackage.u20;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class UniversalRequestStoreSerializer implements p92 {
    private final UniversalRequestStoreOuterClass.UniversalRequestStore defaultValue;

    public UniversalRequestStoreSerializer() {
        UniversalRequestStoreOuterClass.UniversalRequestStore defaultInstance = UniversalRequestStoreOuterClass.UniversalRequestStore.getDefaultInstance();
        defaultInstance.getClass();
        this.defaultValue = defaultInstance;
    }

    public Object readFrom(InputStream inputStream, r10 r10Var) throws u20 {
        try {
            UniversalRequestStoreOuterClass.UniversalRequestStore from = UniversalRequestStoreOuterClass.UniversalRequestStore.parseFrom(inputStream);
            from.getClass();
            return from;
        } catch (InvalidProtocolBufferException e) {
            throw new u20("Cannot read proto.", e);
        } catch (Throwable th) {
            throw new u20("Error while reading proto file.", th);
        }
    }

    /* renamed from: getDefaultValue, reason: merged with bridge method [inline-methods] */
    public UniversalRequestStoreOuterClass.UniversalRequestStore m58getDefaultValue() {
        return this.defaultValue;
    }

    public Object writeTo(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, OutputStream outputStream, r10 r10Var) {
        universalRequestStore.writeTo(outputStream);
        return j03.a;
    }
}
