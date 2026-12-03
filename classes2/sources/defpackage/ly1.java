package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ly1 extends ip implements v61 {
    private final boolean syntheticJavaProperty;

    public ly1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = (i & 2) == 2;
    }

    @Override // defpackage.ip
    public k61 compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ly1) {
            ly1 ly1Var = (ly1) obj;
            return getOwner().equals(ly1Var.getOwner()) && getName().equals(ly1Var.getName()) && getSignature().equals(ly1Var.getSignature()) && vz0.a(getBoundReceiver(), ly1Var.getBoundReceiver());
        }
        if (obj instanceof v61) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.ip
    public v61 getReflected() {
        if (!this.syntheticJavaProperty) {
            return (v61) super.getReflected();
        }
        nk.a("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // defpackage.v61
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // defpackage.v61
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        k61 k61VarCompute = compute();
        if (k61VarCompute != this) {
            return k61VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
