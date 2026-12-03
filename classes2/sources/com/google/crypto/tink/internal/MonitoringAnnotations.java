package com.google.crypto.tink.internal;

import com.google.errorprone.annotations.Immutable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class MonitoringAnnotations {
    public static final MonitoringAnnotations b = b().a();
    public final Map a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public HashMap a = new HashMap();

        public MonitoringAnnotations a() {
            if (this.a == null) {
                t72.a("cannot call build() twice");
                return null;
            }
            MonitoringAnnotations monitoringAnnotations = new MonitoringAnnotations(Collections.unmodifiableMap(this.a));
            this.a = null;
            return monitoringAnnotations;
        }
    }

    public MonitoringAnnotations(Map map) {
        this.a = map;
    }

    public static Builder b() {
        return new Builder();
    }

    public boolean a() {
        return this.a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (obj instanceof MonitoringAnnotations) {
            return this.a.equals(((MonitoringAnnotations) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
