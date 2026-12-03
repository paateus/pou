package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class d41 implements y61 {
    public static final d41 a = new d41();
    public static final y82 b = a.b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements y82 {
        public static final a b = new a();
        public static final String c = "kotlinx.serialization.json.JsonObject";
        public final /* synthetic */ y82 a = co.k(co.C(jr2.a), m31.a).getDescriptor();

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
    public b41 deserialize(w40 w40Var) {
        w40Var.getClass();
        n31.g(w40Var);
        return new b41((Map) co.k(co.C(jr2.a), m31.a).deserialize(w40Var));
    }

    @Override // defpackage.l92
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, b41 b41Var) {
        yb0Var.getClass();
        b41Var.getClass();
        n31.h(yb0Var);
        co.k(co.C(jr2.a), m31.a).serialize(yb0Var, b41Var);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }
}
