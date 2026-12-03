package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.Serialization;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class KeySerializer<KeyT extends Key, SerializationT extends Serialization> {
    public final Class a;
    public final Class b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface KeySerializationFunction<KeyT extends Key, SerializationT extends Serialization> {
        Serialization a(Key key, SecretKeyAccess secretKeyAccess);
    }

    public KeySerializer(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static KeySerializer a(final KeySerializationFunction keySerializationFunction, Class cls, Class cls2) {
        return new KeySerializer<Key, Serialization>(cls, cls2) { // from class: com.google.crypto.tink.internal.KeySerializer.1
            @Override // com.google.crypto.tink.internal.KeySerializer
            public Serialization d(Key key, SecretKeyAccess secretKeyAccess) {
                return keySerializationFunction.a(key, secretKeyAccess);
            }
        };
    }

    public Class b() {
        return this.a;
    }

    public Class c() {
        return this.b;
    }

    public abstract Serialization d(Key key, SecretKeyAccess secretKeyAccess);
}
