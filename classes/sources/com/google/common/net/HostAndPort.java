package com.google.common.net;

import com.google.common.base.Objects;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class HostAndPort implements Serializable {
    private static final long serialVersionUID = 0;
    public final String a;
    public final int b;

    public boolean a() {
        return this.b >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HostAndPort) {
            HostAndPort hostAndPort = (HostAndPort) obj;
            if (Objects.a(this.a, hostAndPort.a) && this.b == hostAndPort.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.b(this.a, Integer.valueOf(this.b));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.a.length() + 8);
        if (this.a.indexOf(58) >= 0) {
            sb.append('[');
            sb.append(this.a);
            sb.append(']');
        } else {
            sb.append(this.a);
        }
        if (a()) {
            sb.append(':');
            sb.append(this.b);
        }
        return sb.toString();
    }
}
