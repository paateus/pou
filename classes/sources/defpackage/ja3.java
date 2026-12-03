package defpackage;

import androidx.work.b;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ja3 {
    public UUID a;
    public ka3 b;
    public Set c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class a {
        public ka3 c;
        public Class e;
        public boolean a = false;
        public Set d = new HashSet();
        public UUID b = UUID.randomUUID();

        public a(Class cls) {
            this.e = cls;
            this.c = new ka3(this.b.toString(), cls.getName());
            a(cls.getName());
        }

        public final a a(String str) {
            this.d.add(str);
            return d();
        }

        public final ja3 b() {
            ja3 ja3VarC = c();
            nz nzVar = this.c.j;
            boolean z = nzVar.e() || nzVar.f() || nzVar.g() || nzVar.h();
            if (this.c.q && z) {
                kn.a("Expedited jobs only support network and storage constraints");
                return null;
            }
            this.b = UUID.randomUUID();
            ka3 ka3Var = new ka3(this.c);
            this.c = ka3Var;
            ka3Var.a = this.b.toString();
            return ja3VarC;
        }

        public abstract ja3 c();

        public abstract a d();

        public final a e(nz nzVar) {
            this.c.j = nzVar;
            return d();
        }

        public final a f(b bVar) {
            this.c.e = bVar;
            return d();
        }
    }

    public ja3(UUID uuid, ka3 ka3Var, Set set) {
        this.a = uuid;
        this.b = ka3Var;
        this.c = set;
    }

    public String a() {
        return this.a.toString();
    }

    public Set b() {
        return this.c;
    }

    public ka3 c() {
        return this.b;
    }
}
