package com.google.crypto.tink.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import defpackage.i71;
import defpackage.mw0;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class PrimitiveRegistry {
    public final Map a;
    public final Map b;
    public final boolean c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class PrimitiveConstructorIndex {
        public final Class a;
        public final Class b;

        public PrimitiveConstructorIndex(Class cls, Class cls2) {
            this.a = cls;
            this.b = cls2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof PrimitiveConstructorIndex)) {
                return false;
            }
            PrimitiveConstructorIndex primitiveConstructorIndex = (PrimitiveConstructorIndex) obj;
            return primitiveConstructorIndex.a.equals(this.a) && primitiveConstructorIndex.b.equals(this.b);
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b);
        }

        public String toString() {
            return this.a.getSimpleName() + " with primitive type: " + this.b.getSimpleName();
        }
    }

    public PrimitiveRegistry(Builder builder) {
        this.a = new HashMap(builder.a);
        this.b = new HashMap(builder.b);
        this.c = builder.c;
    }

    public static /* synthetic */ Object a(PrimitiveRegistry primitiveRegistry, PrimitiveWrapper primitiveWrapper, KeysetHandleInterface.Entry entry) {
        primitiveRegistry.getClass();
        return primitiveRegistry.f(entry.getKey(), primitiveWrapper.b());
    }

    public static Builder d() {
        return new Builder();
    }

    public static Builder e(PrimitiveRegistry primitiveRegistry) {
        return new Builder();
    }

    public Object f(Key key, Class cls) {
        return (this.c && (key instanceof LegacyProtoKey)) ? g(MutableSerializationRegistry.c().f(((LegacyProtoKey) key).e(InsecureSecretKeyAccess.a()), InsecureSecretKeyAccess.a()), cls) : g(key, cls);
    }

    public final Object g(Key key, Class cls) throws GeneralSecurityException {
        PrimitiveConstructorIndex primitiveConstructorIndex = new PrimitiveConstructorIndex(key.getClass(), cls);
        if (this.a.containsKey(primitiveConstructorIndex)) {
            return ((PrimitiveConstructor) this.a.get(primitiveConstructorIndex)).a(key);
        }
        mw0.a("No PrimitiveConstructor for ", primitiveConstructorIndex, " available, see https://developers.google.com/tink/faq/registration_errors");
        return null;
    }

    public Object h(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, Class cls) throws GeneralSecurityException {
        if (this.b.containsKey(cls)) {
            return i(keysetHandleInterface, monitoringAnnotations, (PrimitiveWrapper) this.b.get(cls));
        }
        i71.a("No wrapper found for ", cls);
        return null;
    }

    public final Object i(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, final PrimitiveWrapper primitiveWrapper) {
        return primitiveWrapper.c(keysetHandleInterface, monitoringAnnotations, new PrimitiveWrapper.PrimitiveFactory() { // from class: fx1
            @Override // com.google.crypto.tink.internal.PrimitiveWrapper.PrimitiveFactory
            public final Object a(KeysetHandleInterface.Entry entry) {
                return PrimitiveRegistry.a(this.a, primitiveWrapper, entry);
            }
        });
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public final Map a;
        public final Map b;
        public boolean c;

        public Builder(PrimitiveRegistry primitiveRegistry) {
            this.c = false;
            this.a = new HashMap(primitiveRegistry.a);
            this.b = new HashMap(primitiveRegistry.b);
        }

        public Builder d() {
            this.c = true;
            return this;
        }

        public PrimitiveRegistry e() {
            return new PrimitiveRegistry(this);
        }

        public Builder f(PrimitiveConstructor primitiveConstructor) throws GeneralSecurityException {
            if (primitiveConstructor == null) {
                vo.a("primitive constructor must be non-null");
                return null;
            }
            PrimitiveConstructorIndex primitiveConstructorIndex = new PrimitiveConstructorIndex(primitiveConstructor.c(), primitiveConstructor.d());
            boolean zContainsKey = this.a.containsKey(primitiveConstructorIndex);
            Map map = this.a;
            if (!zContainsKey) {
                map.put(primitiveConstructorIndex, primitiveConstructor);
                return this;
            }
            PrimitiveConstructor primitiveConstructor2 = (PrimitiveConstructor) map.get(primitiveConstructorIndex);
            if (primitiveConstructor2.equals(primitiveConstructor) && primitiveConstructor.equals(primitiveConstructor2)) {
                return this;
            }
            i71.a("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ", primitiveConstructorIndex);
            return null;
        }

        public Builder g(PrimitiveWrapper primitiveWrapper) throws GeneralSecurityException {
            if (primitiveWrapper == null) {
                vo.a("wrapper must be non-null");
                return null;
            }
            Class clsA = primitiveWrapper.a();
            boolean zContainsKey = this.b.containsKey(clsA);
            Map map = this.b;
            if (!zContainsKey) {
                map.put(clsA, primitiveWrapper);
                return this;
            }
            PrimitiveWrapper primitiveWrapper2 = (PrimitiveWrapper) map.get(clsA);
            if (primitiveWrapper2.equals(primitiveWrapper) && primitiveWrapper.equals(primitiveWrapper2)) {
                return this;
            }
            i71.a("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type", clsA);
            return null;
        }

        private Builder() {
            this.c = false;
            this.a = new HashMap();
            this.b = new HashMap();
        }
    }
}
