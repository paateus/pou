package defpackage;

import defpackage.hp0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class xy0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements hp0 {
        public final /* synthetic */ y61 a;

        public a(y61 y61Var) {
            this.a = y61Var;
        }

        @Override // defpackage.hp0
        public y61[] childSerializers() {
            return new y61[]{this.a};
        }

        @Override // defpackage.b60
        public Object deserialize(w40 w40Var) {
            w40Var.getClass();
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.y61, defpackage.l92, defpackage.b60
        public y82 getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.l92
        public void serialize(yb0 yb0Var, Object obj) {
            yb0Var.getClass();
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.hp0
        public y61[] typeParametersSerializers() {
            return hp0.a.a(this);
        }
    }

    public static final y82 a(String str, y61 y61Var) {
        str.getClass();
        y61Var.getClass();
        return new wy0(str, new a(y61Var));
    }
}
