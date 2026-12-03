package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class mn0 extends ip implements ln0, o61 {
    private final int arity;
    private final int flags;

    public mn0(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }

    @Override // defpackage.ip
    public k61 computeReflected() {
        return g12.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mn0) {
            mn0 mn0Var = (mn0) obj;
            return getName().equals(mn0Var.getName()) && getSignature().equals(mn0Var.getSignature()) && this.flags == mn0Var.flags && this.arity == mn0Var.arity && vz0.a(getBoundReceiver(), mn0Var.getBoundReceiver()) && vz0.a(getOwner(), mn0Var.getOwner());
        }
        if (obj instanceof o61) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.ln0
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.ip
    public o61 getReflected() {
        return (o61) super.getReflected();
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // defpackage.o61
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.o61
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.o61
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.o61
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.ip, defpackage.k61
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        k61 k61VarCompute = compute();
        if (k61VarCompute != this) {
            return k61VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
