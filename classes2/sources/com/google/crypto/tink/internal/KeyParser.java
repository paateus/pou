package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.util.Bytes;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class KeyParser<SerializationT extends Serialization> {
    public final Bytes a;
    public final Class b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface KeyParsingFunction<SerializationT extends Serialization> {
        Key a(Serialization serialization, SecretKeyAccess secretKeyAccess);
    }

    public KeyParser(Bytes bytes, Class cls) {
        this.a = bytes;
        this.b = cls;
    }

    public static KeyParser a(final KeyParsingFunction keyParsingFunction, Bytes bytes, Class cls) {
        return new KeyParser<Serialization>(bytes, cls) { // from class: com.google.crypto.tink.internal.KeyParser.1
            @Override // com.google.crypto.tink.internal.KeyParser
            public Key d(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return keyParsingFunction.a(serialization, secretKeyAccess);
            }
        };
    }

    public final Bytes b() {
        return this.a;
    }

    public final Class c() {
        return this.b;
    }

    public abstract Key d(Serialization serialization, SecretKeyAccess secretKeyAccess);
}
