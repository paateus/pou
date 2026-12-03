package defpackage;

import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class z30 {
    public final String a;
    public final String b;
    public final Set c;

    public z30(String str, String str2, Set set) {
        this.a = str;
        this.b = str2;
        this.c = set;
    }

    public String a() {
        return this.a;
    }

    public Set b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z30)) {
            return false;
        }
        z30 z30Var = (z30) obj;
        return Objects.equals(this.a, z30Var.a) && Objects.equals(this.b, z30Var.b) && Objects.equals(this.c, z30Var.c);
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
