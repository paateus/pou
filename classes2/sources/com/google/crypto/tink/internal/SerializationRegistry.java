package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.util.Bytes;
import defpackage.i71;
import defpackage.mw0;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class SerializationRegistry {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ParserIndex {
        public final Class a;
        public final Bytes b;

        public ParserIndex(Class cls, Bytes bytes) {
            this.a = cls;
            this.b = bytes;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ParserIndex)) {
                return false;
            }
            ParserIndex parserIndex = (ParserIndex) obj;
            return parserIndex.a.equals(this.a) && parserIndex.b.equals(this.b);
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b);
        }

        public String toString() {
            return this.a.getSimpleName() + ", object identifier: " + this.b;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SerializerIndex {
        public final Class a;
        public final Class b;

        public SerializerIndex(Class cls, Class cls2) {
            this.a = cls;
            this.b = cls2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SerializerIndex)) {
                return false;
            }
            SerializerIndex serializerIndex = (SerializerIndex) obj;
            return serializerIndex.a.equals(this.a) && serializerIndex.b.equals(this.b);
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b);
        }

        public String toString() {
            return this.a.getSimpleName() + " with serialization type: " + this.b.getSimpleName();
        }
    }

    public SerializationRegistry(Builder builder) {
        this.a = new HashMap(builder.a);
        this.b = new HashMap(builder.b);
        this.c = new HashMap(builder.c);
        this.d = new HashMap(builder.d);
    }

    public boolean e(Serialization serialization) {
        return this.b.containsKey(new ParserIndex(serialization.getClass(), serialization.a()));
    }

    public boolean f(Serialization serialization) {
        return this.d.containsKey(new ParserIndex(serialization.getClass(), serialization.a()));
    }

    public Key g(Serialization serialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        ParserIndex parserIndex = new ParserIndex(serialization.getClass(), serialization.a());
        if (this.b.containsKey(parserIndex)) {
            return ((KeyParser) this.b.get(parserIndex)).d(serialization, secretKeyAccess);
        }
        mw0.a("No Key Parser for requested key type ", parserIndex, " available");
        return null;
    }

    public Parameters h(Serialization serialization) throws GeneralSecurityException {
        ParserIndex parserIndex = new ParserIndex(serialization.getClass(), serialization.a());
        if (this.d.containsKey(parserIndex)) {
            return ((ParametersParser) this.d.get(parserIndex)).d(serialization);
        }
        mw0.a("No Parameters Parser for requested key type ", parserIndex, " available");
        return null;
    }

    public Serialization i(Key key, Class cls, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        SerializerIndex serializerIndex = new SerializerIndex(key.getClass(), cls);
        if (this.a.containsKey(serializerIndex)) {
            return ((KeySerializer) this.a.get(serializerIndex)).d(key, secretKeyAccess);
        }
        mw0.a("No Key serializer for ", serializerIndex, " available");
        return null;
    }

    public Serialization j(Parameters parameters, Class cls) throws GeneralSecurityException {
        SerializerIndex serializerIndex = new SerializerIndex(parameters.getClass(), cls);
        if (this.c.containsKey(serializerIndex)) {
            return ((ParametersSerializer) this.c.get(serializerIndex)).d(parameters);
        }
        mw0.a("No Key Format serializer for ", serializerIndex, " available");
        return null;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public final Map a;
        public final Map b;
        public final Map c;
        public final Map d;

        public Builder(SerializationRegistry serializationRegistry) {
            this.a = new HashMap(serializationRegistry.a);
            this.b = new HashMap(serializationRegistry.b);
            this.c = new HashMap(serializationRegistry.c);
            this.d = new HashMap(serializationRegistry.d);
        }

        public SerializationRegistry e() {
            return new SerializationRegistry(this);
        }

        public Builder f(KeyParser keyParser) throws GeneralSecurityException {
            ParserIndex parserIndex = new ParserIndex(keyParser.c(), keyParser.b());
            boolean zContainsKey = this.b.containsKey(parserIndex);
            Map map = this.b;
            if (!zContainsKey) {
                map.put(parserIndex, keyParser);
                return this;
            }
            KeyParser keyParser2 = (KeyParser) map.get(parserIndex);
            if (keyParser2.equals(keyParser) && keyParser.equals(keyParser2)) {
                return this;
            }
            i71.a("Attempt to register non-equal parser for already existing object of type: ", parserIndex);
            return null;
        }

        public Builder g(KeySerializer keySerializer) throws GeneralSecurityException {
            SerializerIndex serializerIndex = new SerializerIndex(keySerializer.b(), keySerializer.c());
            boolean zContainsKey = this.a.containsKey(serializerIndex);
            Map map = this.a;
            if (!zContainsKey) {
                map.put(serializerIndex, keySerializer);
                return this;
            }
            KeySerializer keySerializer2 = (KeySerializer) map.get(serializerIndex);
            if (keySerializer2.equals(keySerializer) && keySerializer.equals(keySerializer2)) {
                return this;
            }
            i71.a("Attempt to register non-equal serializer for already existing object of type: ", serializerIndex);
            return null;
        }

        public Builder h(ParametersParser parametersParser) throws GeneralSecurityException {
            ParserIndex parserIndex = new ParserIndex(parametersParser.c(), parametersParser.b());
            boolean zContainsKey = this.d.containsKey(parserIndex);
            Map map = this.d;
            if (!zContainsKey) {
                map.put(parserIndex, parametersParser);
                return this;
            }
            ParametersParser parametersParser2 = (ParametersParser) map.get(parserIndex);
            if (parametersParser2.equals(parametersParser) && parametersParser.equals(parametersParser2)) {
                return this;
            }
            i71.a("Attempt to register non-equal parser for already existing object of type: ", parserIndex);
            return null;
        }

        public Builder i(ParametersSerializer parametersSerializer) throws GeneralSecurityException {
            SerializerIndex serializerIndex = new SerializerIndex(parametersSerializer.b(), parametersSerializer.c());
            boolean zContainsKey = this.c.containsKey(serializerIndex);
            Map map = this.c;
            if (!zContainsKey) {
                map.put(serializerIndex, parametersSerializer);
                return this;
            }
            ParametersSerializer parametersSerializer2 = (ParametersSerializer) map.get(serializerIndex);
            if (parametersSerializer2.equals(parametersSerializer) && parametersSerializer.equals(parametersSerializer2)) {
                return this;
            }
            i71.a("Attempt to register non-equal serializer for already existing object of type: ", serializerIndex);
            return null;
        }

        public Builder() {
            this.a = new HashMap();
            this.b = new HashMap();
            this.c = new HashMap();
            this.d = new HashMap();
        }
    }
}
