package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.SerializationRegistry;
import com.google.crypto.tink.internal.TinkBugException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MutableSerializationRegistry {
    public static final MutableSerializationRegistry b = (MutableSerializationRegistry) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: ig1
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return MutableSerializationRegistry.b();
        }
    });
    public final AtomicReference a = new AtomicReference(new SerializationRegistry.Builder().e());

    public static MutableSerializationRegistry b() {
        MutableSerializationRegistry mutableSerializationRegistry = new MutableSerializationRegistry();
        mutableSerializationRegistry.k(KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: jg1
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return ((LegacyProtoKey) key).e(secretKeyAccess);
            }
        }, LegacyProtoKey.class, ProtoKeySerialization.class));
        return mutableSerializationRegistry;
    }

    public static MutableSerializationRegistry c() {
        return b;
    }

    public boolean d(Serialization serialization) {
        return ((SerializationRegistry) this.a.get()).e(serialization);
    }

    public boolean e(Serialization serialization) {
        return ((SerializationRegistry) this.a.get()).f(serialization);
    }

    public Key f(Serialization serialization, SecretKeyAccess secretKeyAccess) {
        return ((SerializationRegistry) this.a.get()).g(serialization, secretKeyAccess);
    }

    public Key g(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) {
        return !d(protoKeySerialization) ? new LegacyProtoKey(protoKeySerialization, secretKeyAccess) : f(protoKeySerialization, secretKeyAccess);
    }

    public Parameters h(Serialization serialization) {
        return ((SerializationRegistry) this.a.get()).h(serialization);
    }

    public Parameters i(ProtoParametersSerialization protoParametersSerialization) {
        return !e(protoParametersSerialization) ? new LegacyProtoParameters(protoParametersSerialization) : h(protoParametersSerialization);
    }

    public synchronized void j(KeyParser keyParser) {
        this.a.set(new SerializationRegistry.Builder((SerializationRegistry) this.a.get()).f(keyParser).e());
    }

    public synchronized void k(KeySerializer keySerializer) {
        this.a.set(new SerializationRegistry.Builder((SerializationRegistry) this.a.get()).g(keySerializer).e());
    }

    public synchronized void l(ParametersParser parametersParser) {
        this.a.set(new SerializationRegistry.Builder((SerializationRegistry) this.a.get()).h(parametersParser).e());
    }

    public synchronized void m(ParametersSerializer parametersSerializer) {
        this.a.set(new SerializationRegistry.Builder((SerializationRegistry) this.a.get()).i(parametersSerializer).e());
    }

    public Serialization n(Key key, Class cls, SecretKeyAccess secretKeyAccess) {
        return ((SerializationRegistry) this.a.get()).i(key, cls, secretKeyAccess);
    }

    public Serialization o(Parameters parameters, Class cls) {
        return ((SerializationRegistry) this.a.get()).j(parameters, cls);
    }
}
