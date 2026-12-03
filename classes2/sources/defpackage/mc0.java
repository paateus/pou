package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class mc0 implements y61 {
    public final Enum[] a;
    public y82 b;
    public final g81 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements lm0 {
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.j = str;
        }

        @Override // defpackage.lm0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final y82 invoke() {
            y82 y82Var = mc0.this.b;
            return y82Var == null ? mc0.this.c(this.j) : y82Var;
        }
    }

    public mc0(String str, Enum[] enumArr) {
        str.getClass();
        enumArr.getClass();
        this.a = enumArr;
        this.c = i81.a(new a(str));
    }

    public final y82 c(String str) {
        hc0 hc0Var = new hc0(str, this.a.length);
        for (Enum r0 : this.a) {
            ns1.l(hc0Var, r0.name(), false, 2, null);
        }
        return hc0Var;
    }

    @Override // defpackage.b60
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Enum deserialize(w40 w40Var) {
        w40Var.getClass();
        int iV = w40Var.v(getDescriptor());
        if (iV >= 0) {
            Enum[] enumArr = this.a;
            if (iV < enumArr.length) {
                return enumArr[iV];
            }
        }
        throw new k92(iV + " is not among valid " + getDescriptor().a() + " enum values, values size is " + this.a.length);
    }

    @Override // defpackage.l92
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, Enum r4) {
        yb0Var.getClass();
        r4.getClass();
        int iS = oj.S(this.a, r4);
        if (iS != -1) {
            yb0Var.t(getDescriptor(), iS);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r4);
        String strA = getDescriptor().a();
        String string = Arrays.toString(this.a);
        string.getClass();
        sb.append(" is not a valid enum ");
        sb.append(strA);
        sb.append(", must be one of ");
        sb.append(string);
        throw new k92(sb.toString());
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return (y82) this.c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().a() + '>';
    }
}
