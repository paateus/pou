package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class x21 implements y61 {
    public static final x21 a = new x21();
    public static final y82 b = a.b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements y82 {
        public static final a b = new a();
        public static final String c = "kotlinx.serialization.json.JsonArray";
        public final /* synthetic */ y82 a = co.h(m31.a).getDescriptor();

        @Override // defpackage.y82
        public String a() {
            return c;
        }

        @Override // defpackage.y82
        public boolean c() {
            return this.a.c();
        }

        @Override // defpackage.y82
        public int d(String str) {
            str.getClass();
            return this.a.d(str);
        }

        @Override // defpackage.y82
        public int e() {
            return this.a.e();
        }

        @Override // defpackage.y82
        public String f(int i) {
            return this.a.f(i);
        }

        @Override // defpackage.y82
        public List g(int i) {
            return this.a.g(i);
        }

        @Override // defpackage.y82
        public List getAnnotations() {
            return this.a.getAnnotations();
        }

        @Override // defpackage.y82
        public f92 getKind() {
            return this.a.getKind();
        }

        @Override // defpackage.y82
        public y82 h(int i) {
            return this.a.h(i);
        }

        @Override // defpackage.y82
        public boolean i(int i) {
            return this.a.i(i);
        }

        @Override // defpackage.y82
        public boolean isInline() {
            return this.a.isInline();
        }
    }

    @Override // defpackage.b60
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public w21 deserialize(w40 w40Var) {
        w40Var.getClass();
        n31.g(w40Var);
        return new w21((List) co.h(m31.a).deserialize(w40Var));
    }

    @Override // defpackage.l92
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, w21 w21Var) {
        yb0Var.getClass();
        w21Var.getClass();
        n31.h(yb0Var);
        co.h(m31.a).serialize(yb0Var, w21Var);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }
}
