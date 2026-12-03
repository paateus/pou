package defpackage;

import defpackage.js2;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class sl1 implements y61 {
    public final Object a;
    public List b;
    public final g81 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements lm0 {
        public final /* synthetic */ String i;
        public final /* synthetic */ sl1 j;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: sl1$a$a, reason: collision with other inner class name */
        public static final class C0039a extends t71 implements nm0 {
            public final /* synthetic */ sl1 i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0039a(sl1 sl1Var) {
                super(1);
                this.i = sl1Var;
            }

            public final void a(ot otVar) {
                otVar.getClass();
                otVar.h(this.i.b);
            }

            @Override // defpackage.nm0
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ot) obj);
                return j03.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, sl1 sl1Var) {
            super(0);
            this.i = str;
            this.j = sl1Var;
        }

        @Override // defpackage.lm0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final y82 invoke() {
            return c92.c(this.i, js2.d.a, new y82[0], new C0039a(this.j));
        }
    }

    public sl1(String str, Object obj) {
        str.getClass();
        obj.getClass();
        this.a = obj;
        this.b = tv.l();
        this.c = i81.b(k81.b, new a(str, this));
    }

    @Override // defpackage.b60
    public Object deserialize(w40 w40Var) {
        w40Var.getClass();
        y82 descriptor = getDescriptor();
        xx xxVarC = w40Var.c(descriptor);
        int i = xxVarC.i(getDescriptor());
        if (i == -1) {
            j03 j03Var = j03.a;
            xxVarC.b(descriptor);
            return this.a;
        }
        throw new k92("Unexpected index " + i);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return (y82) this.c.getValue();
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        obj.getClass();
        yb0Var.c(getDescriptor()).b(getDescriptor());
    }
}
