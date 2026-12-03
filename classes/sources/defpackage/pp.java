package defpackage;

import android.graphics.Typeface;
import defpackage.xi0;
import defpackage.zi0;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class pp {
    public final zi0.c a;
    public final Executor b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public final /* synthetic */ zi0.c a;
        public final /* synthetic */ Typeface b;

        public a(zi0.c cVar, Typeface typeface) {
            this.a = cVar;
            this.b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements Runnable {
        public final /* synthetic */ zi0.c a;
        public final /* synthetic */ int b;

        public b(zi0.c cVar, int i) {
            this.a = cVar;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b);
        }
    }

    public pp(zi0.c cVar, Executor executor) {
        this.a = cVar;
        this.b = executor;
    }

    public final void a(int i) {
        this.b.execute(new b(this.a, i));
    }

    public void b(xi0.e eVar) {
        if (eVar.a()) {
            c(eVar.a);
        } else {
            a(eVar.b);
        }
    }

    public final void c(Typeface typeface) {
        this.b.execute(new a(this.a, typeface));
    }
}
