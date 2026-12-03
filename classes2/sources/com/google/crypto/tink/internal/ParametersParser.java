package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.util.Bytes;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ParametersParser<SerializationT extends Serialization> {
    public final Bytes a;
    public final Class b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface ParametersParsingFunction<SerializationT extends Serialization> {
        Parameters a(Serialization serialization);
    }

    public ParametersParser(Bytes bytes, Class cls) {
        this.a = bytes;
        this.b = cls;
    }

    public static ParametersParser a(final ParametersParsingFunction parametersParsingFunction, Bytes bytes, Class cls) {
        return new ParametersParser<Serialization>(bytes, cls) { // from class: com.google.crypto.tink.internal.ParametersParser.1
            @Override // com.google.crypto.tink.internal.ParametersParser
            public Parameters d(Serialization serialization) {
                return parametersParsingFunction.a(serialization);
            }
        };
    }

    public final Bytes b() {
        return this.a;
    }

    public final Class c() {
        return this.b;
    }

    public abstract Parameters d(Serialization serialization);
}
