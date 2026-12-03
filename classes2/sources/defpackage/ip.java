package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ip implements k61, Serializable {
    public static final Object NO_RECEIVER = a.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient k61 reflected;
    private final String signature;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a implements Serializable {
        public static final a a = new a();

        private Object readResolve() {
            return a;
        }
    }

    public ip(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.k61
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.k61
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public k61 compute() {
        k61 k61Var = this.reflected;
        if (k61Var != null) {
            return k61Var;
        }
        k61 k61VarComputeReflected = computeReflected();
        this.reflected = k61VarComputeReflected;
        return k61VarComputeReflected;
    }

    public abstract k61 computeReflected();

    @Override // defpackage.j61
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public n61 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? g12.c(cls) : g12.b(cls);
    }

    @Override // defpackage.k61
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public k61 getReflected() {
        k61 k61VarCompute = compute();
        if (k61VarCompute != this) {
            return k61VarCompute;
        }
        throw new m71();
    }

    @Override // defpackage.k61
    public z61 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.k61
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.k61
    public c71 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.k61
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.k61
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.k61
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.k61
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
