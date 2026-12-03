package defpackage;

import defpackage.ht2;
import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class q52 implements ht2.c {
    public final String a;
    public final File b;
    public final ht2.c c;

    public q52(String str, File file, ht2.c cVar) {
        this.a = str;
        this.b = file;
        this.c = cVar;
    }

    @Override // ht2.c
    public ht2 a(ht2.b bVar) {
        return new p52(bVar.a, this.a, this.b, bVar.c.a, this.c.a(bVar));
    }
}
