package defpackage;

import androidx.work.OverwritingInputMerger;
import defpackage.ja3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xm1 extends ja3 {
    public xm1(a aVar) {
        super(aVar.b, aVar.c, aVar.d);
    }

    public static xm1 d(Class cls) {
        return (xm1) new a(cls).b();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends ja3.a {
        public a(Class cls) {
            super(cls);
            this.c.d = OverwritingInputMerger.class.getName();
        }

        @Override // ja3.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public xm1 c() {
            if (!this.a || !this.c.j.h()) {
                return new xm1(this);
            }
            kn.a("Cannot set backoff criteria on an idle mode job");
            return null;
        }

        @Override // ja3.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a d() {
            return this;
        }
    }
}
