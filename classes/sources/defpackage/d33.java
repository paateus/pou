package defpackage;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class d33 {
    public final fj a;
    public final fj b;
    public final fj c;

    public d33(fj fjVar, fj fjVar2, fj fjVar3) {
        this.a = fjVar;
        this.b = fjVar2;
        this.c = fjVar3;
    }

    public abstract void A(byte[] bArr);

    public void B(byte[] bArr, int i) {
        w(i);
        A(bArr);
    }

    public abstract void C(CharSequence charSequence);

    public void D(CharSequence charSequence, int i) {
        w(i);
        C(charSequence);
    }

    public abstract void E(int i);

    public void F(int i, int i2) {
        w(i2);
        E(i);
    }

    public abstract void G(Parcelable parcelable);

    public void H(Parcelable parcelable, int i) {
        w(i);
        G(parcelable);
    }

    public abstract void I(String str);

    public void J(String str, int i) {
        w(i);
        I(str);
    }

    public void K(f33 f33Var, d33 d33Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            e(f33Var.getClass()).invoke(null, f33Var, d33Var);
        } catch (ClassNotFoundException e) {
            en3.a("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            en3.a("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            en3.a("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            en3.a("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public void L(f33 f33Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f33Var == null) {
            I(null);
            return;
        }
        N(f33Var);
        d33 d33VarB = b();
        K(f33Var, d33VarB);
        d33VarB.a();
    }

    public void M(f33 f33Var, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        w(i);
        L(f33Var);
    }

    public final void N(f33 f33Var) {
        try {
            I(c(f33Var.getClass()).getName());
        } catch (ClassNotFoundException e) {
            en3.a(f33Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e);
        }
    }

    public abstract void a();

    public abstract d33 b();

    public final Class c(Class cls) throws ClassNotFoundException {
        Class cls2 = (Class) this.c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.c.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method d(String str) throws NoSuchMethodException, SecurityException {
        Method method = (Method) this.a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, d33.class.getClassLoader()).getDeclaredMethod("read", d33.class);
        this.a.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method e(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method = (Method) this.b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsC = c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsC.getDeclaredMethod("write", cls, d33.class);
        this.b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public boolean h(boolean z, int i) {
        return !m(i) ? z : g();
    }

    public abstract byte[] i();

    public byte[] j(byte[] bArr, int i) {
        return !m(i) ? bArr : i();
    }

    public abstract CharSequence k();

    public CharSequence l(CharSequence charSequence, int i) {
        return !m(i) ? charSequence : k();
    }

    public abstract boolean m(int i);

    public f33 n(String str, d33 d33Var) {
        try {
            return (f33) d(str).invoke(null, d33Var);
        } catch (ClassNotFoundException e) {
            en3.a("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            en3.a("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            en3.a("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            en3.a("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract int o();

    public int p(int i, int i2) {
        return !m(i2) ? i : o();
    }

    public abstract Parcelable q();

    public Parcelable r(Parcelable parcelable, int i) {
        return !m(i) ? parcelable : q();
    }

    public abstract String s();

    public String t(String str, int i) {
        return !m(i) ? str : s();
    }

    public f33 u() {
        String strS = s();
        if (strS == null) {
            return null;
        }
        return n(strS, b());
    }

    public f33 v(f33 f33Var, int i) {
        return !m(i) ? f33Var : u();
    }

    public abstract void w(int i);

    public abstract void y(boolean z);

    public void z(boolean z, int i) {
        w(i);
        y(z);
    }

    public void x(boolean z, boolean z2) {
    }
}
