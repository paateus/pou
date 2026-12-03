package defpackage;

import defpackage.a20;
import defpackage.dd0;
import java.io.Closeable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class dd0 extends h20 implements Closeable, AutoCloseable {
    public static final a c = new a(null);

    public abstract Executor u();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends i {
        public a() {
            super(h20.b, new nm0() { // from class: cd0
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return dd0.a.c((a20.b) obj);
                }
            });
        }

        public static dd0 c(a20.b bVar) {
            if (bVar instanceof dd0) {
                return (dd0) bVar;
            }
            return null;
        }

        public /* synthetic */ a(d50 d50Var) {
            this();
        }
    }
}
