package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class k03 implements y61 {
    public static final k03 b = new k03();
    public final /* synthetic */ sl1 a = new sl1("kotlin.Unit", j03.a);

    public void a(w40 w40Var) {
        w40Var.getClass();
        this.a.deserialize(w40Var);
    }

    @Override // defpackage.l92
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, j03 j03Var) {
        yb0Var.getClass();
        j03Var.getClass();
        this.a.serialize(yb0Var, j03Var);
    }

    @Override // defpackage.b60
    public /* bridge */ /* synthetic */ Object deserialize(w40 w40Var) {
        a(w40Var);
        return j03.a;
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.a.getDescriptor();
    }
}
