package com.google.crypto.tink.internal;

import com.google.errorprone.annotations.Immutable;
import defpackage.i71;
import java.lang.Enum;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class EnumTypeProtoConverter<E extends Enum<E>, O> {
    public final Map a;
    public final Map b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder<E extends Enum<E>, O> {
        public Map a;
        public Map b;

        private Builder() {
            this.a = new HashMap();
            this.b = new HashMap();
        }

        public Builder a(Enum r2, Object obj) {
            this.a.put(r2, obj);
            this.b.put(obj, r2);
            return this;
        }

        public EnumTypeProtoConverter b() {
            return new EnumTypeProtoConverter(Collections.unmodifiableMap(this.a), Collections.unmodifiableMap(this.b));
        }
    }

    public EnumTypeProtoConverter(Map map, Map map2) {
        this.a = map;
        this.b = map2;
    }

    public static Builder a() {
        return new Builder();
    }

    public Object b(Enum r1) throws GeneralSecurityException {
        Object obj = this.a.get(r1);
        if (obj != null) {
            return obj;
        }
        i71.a("Unable to convert proto enum: ", r1);
        return null;
    }

    public Enum c(Object obj) throws GeneralSecurityException {
        Enum r0 = (Enum) this.b.get(obj);
        if (r0 != null) {
            return r0;
        }
        i71.a("Unable to convert object enum: ", obj);
        return null;
    }
}
