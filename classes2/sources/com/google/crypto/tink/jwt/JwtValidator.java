package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import java.time.Clock;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class JwtValidator {
    public static final Duration j = Duration.ofMinutes(10);
    public final Optional a;
    public final boolean b;
    public final Optional c;
    public final boolean d;
    public final Optional e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final Duration i;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Clock i = Clock.systemUTC();
        public Duration j = Duration.ZERO;
        public Optional a = Optional.empty();
        public boolean b = false;
        public Optional c = Optional.empty();
        public boolean d = false;
        public Optional e = Optional.empty();
        public boolean f = false;
        public boolean g = false;
        public boolean h = false;

        private Builder() {
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.a.isPresent()) {
            arrayList.add("expectedTypeHeader=" + ((String) this.a.get()));
        }
        if (this.b) {
            arrayList.add("ignoreTypeHeader");
        }
        if (this.c.isPresent()) {
            arrayList.add("expectedIssuer=" + ((String) this.c.get()));
        }
        if (this.d) {
            arrayList.add("ignoreIssuer");
        }
        if (this.e.isPresent()) {
            arrayList.add("expectedAudience=" + ((String) this.e.get()));
        }
        if (this.f) {
            arrayList.add("ignoreAudiences");
        }
        if (this.g) {
            arrayList.add("allowMissingExpiration");
        }
        if (this.h) {
            arrayList.add("expectIssuedInThePast");
        }
        if (!this.i.isZero()) {
            arrayList.add("clockSkew=" + this.i);
        }
        StringBuilder sb = new StringBuilder("JwtValidator{");
        int size = arrayList.size();
        String str = "";
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append(str);
            sb.append((String) obj);
            str = ",";
        }
        sb.append("}");
        return sb.toString();
    }
}
