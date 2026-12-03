package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class m41 implements y61 {
    private final y61 tSerializer;

    public m41(y61 y61Var) {
        y61Var.getClass();
        this.tSerializer = y61Var;
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        w40Var.getClass();
        e31 e31VarD = n31.d(w40Var);
        return e31VarD.d().d(this.tSerializer, transformDeserialize(e31VarD.j()));
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        obj.getClass();
        o31 o31VarE = n31.e(yb0Var);
        o31VarE.D(transformSerialize(ix2.c(o31VarE.d(), obj, this.tSerializer)));
    }

    public abstract i31 transformDeserialize(i31 i31Var);

    public i31 transformSerialize(i31 i31Var) {
        i31Var.getClass();
        return i31Var;
    }
}
