package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.Serialization;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ParametersSerializer<ParametersT extends Parameters, SerializationT extends Serialization> {
    public final Class a;
    public final Class b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface ParametersSerializationFunction<ParametersT extends Parameters, SerializationT extends Serialization> {
        Serialization a(Parameters parameters);
    }

    public ParametersSerializer(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static ParametersSerializer a(final ParametersSerializationFunction parametersSerializationFunction, Class cls, Class cls2) {
        return new ParametersSerializer<Parameters, Serialization>(cls, cls2) { // from class: com.google.crypto.tink.internal.ParametersSerializer.1
            @Override // com.google.crypto.tink.internal.ParametersSerializer
            public Serialization d(Parameters parameters) {
                return parametersSerializationFunction.a(parameters);
            }
        };
    }

    public Class b() {
        return this.a;
    }

    public Class c() {
        return this.b;
    }

    public abstract Serialization d(Parameters parameters);
}
