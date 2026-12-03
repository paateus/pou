package defpackage;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.f92;
import defpackage.ws1;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ys1 extends f0 {
    public final l61 a;
    public List b;
    public final g81 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements lm0 {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: ys1$a$a, reason: collision with other inner class name */
        public static final class C0042a extends t71 implements nm0 {
            public final /* synthetic */ ys1 i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0042a(ys1 ys1Var) {
                super(1);
                this.i = ys1Var;
            }

            public final void a(ot otVar) {
                otVar.getClass();
                ot.b(otVar, HandleInvocationsFromAdViewer.KEY_AD_TYPE, co.C(jr2.a).getDescriptor(), null, false, 12, null);
                ot.b(otVar, "value", c92.d("kotlinx.serialization.Polymorphic<" + this.i.e().c() + '>', f92.a.a, new y82[0], null, 8, null), null, false, 12, null);
                otVar.h(this.i.b);
            }

            @Override // defpackage.nm0
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ot) obj);
                return j03.a;
            }
        }

        public a() {
            super(0);
        }

        @Override // defpackage.lm0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final y82 invoke() {
            return l10.c(c92.c("kotlinx.serialization.Polymorphic", ws1.a.a, new y82[0], new C0042a(ys1.this)), ys1.this.e());
        }
    }

    public ys1(l61 l61Var) {
        l61Var.getClass();
        this.a = l61Var;
        this.b = tv.l();
        this.c = i81.b(k81.b, new a());
    }

    @Override // defpackage.f0
    public l61 e() {
        return this.a;
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return (y82) this.c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + e() + ')';
    }
}
