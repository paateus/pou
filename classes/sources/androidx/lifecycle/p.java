package androidx.lifecycle;

import android.app.Application;
import defpackage.ag1;
import defpackage.b30;
import defpackage.gd;
import defpackage.p33;
import defpackage.r33;
import defpackage.s33;
import defpackage.t33;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class p {
    public final s33 a;
    public final b b;
    public final b30 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface b {
        public static final a a = a.a;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a {
            public static final /* synthetic */ a a = new a();
        }

        default p33 a(Class cls) {
            cls.getClass();
            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        }

        default p33 b(Class cls, b30 b30Var) {
            cls.getClass();
            b30Var.getClass();
            return a(cls);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public abstract void c(p33 p33Var);
    }

    public p(s33 s33Var, b bVar, b30 b30Var) {
        s33Var.getClass();
        bVar.getClass();
        b30Var.getClass();
        this.a = s33Var;
        this.b = bVar;
        this.c = b30Var;
    }

    public p33 a(Class cls) {
        cls.getClass();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName), cls);
        }
        kn.a("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public p33 b(String str, Class cls) {
        p33 p33VarA;
        str.getClass();
        cls.getClass();
        p33 p33VarB = this.a.b(str);
        if (!cls.isInstance(p33VarB)) {
            ag1 ag1Var = new ag1(this.c);
            ag1Var.c(c.d, str);
            try {
                p33VarA = this.b.b(cls, ag1Var);
            } catch (AbstractMethodError unused) {
                p33VarA = this.b.a(cls);
            }
            this.a.d(str, p33VarA);
            return p33VarA;
        }
        Object obj = this.b;
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            p33VarB.getClass();
            dVar.c(p33VarB);
        }
        p33VarB.getClass();
        return p33VarB;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a extends c {
        public static a g;
        public final Application e;
        public static final C0019a f = new C0019a(null);
        public static final b30.b h = C0019a.C0020a.a;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            application.getClass();
        }

        @Override // androidx.lifecycle.p.c, androidx.lifecycle.p.b
        public p33 a(Class cls) {
            cls.getClass();
            Application application = this.e;
            if (application != null) {
                return g(cls, application);
            }
            nk.a("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }

        @Override // androidx.lifecycle.p.b
        public p33 b(Class cls, b30 b30Var) {
            cls.getClass();
            b30Var.getClass();
            if (this.e != null) {
                return a(cls);
            }
            Application application = (Application) b30Var.a(h);
            if (application != null) {
                return g(cls, application);
            }
            if (!gd.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            kn.a("CreationExtras must have an application by `APPLICATION_KEY`");
            return null;
        }

        public final p33 g(Class cls, Application application) {
            if (!gd.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                p33 p33Var = (p33) cls.getConstructor(Application.class).newInstance(application);
                p33Var.getClass();
                return p33Var;
            } catch (IllegalAccessException e) {
                uz0.a("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                uz0.a("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                uz0.a("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                uz0.a("Cannot create an instance of ", cls, e4);
                return null;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: androidx.lifecycle.p$a$a, reason: collision with other inner class name */
        public static final class C0019a {

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: androidx.lifecycle.p$a$a$a, reason: collision with other inner class name */
            public static final class C0020a implements b30.b {
                public static final C0020a a = new C0020a();
            }

            public /* synthetic */ C0019a(d50 d50Var) {
                this();
            }

            public final a a(Application application) {
                application.getClass();
                if (a.g == null) {
                    a.g = new a(application);
                }
                a aVar = a.g;
                aVar.getClass();
                return aVar;
            }

            public C0019a() {
            }
        }

        public a() {
            this(null, 0);
        }

        public a(Application application, int i) {
            this.e = application;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c implements b {
        public static c c;
        public static final a b = new a(null);
        public static final b30.b d = a.C0021a.a;

        @Override // androidx.lifecycle.p.b
        public p33 a(Class cls) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            cls.getClass();
            try {
                Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                objNewInstance.getClass();
                return (p33) objNewInstance;
            } catch (IllegalAccessException e) {
                uz0.a("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                uz0.a("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                uz0.a("Cannot create an instance of ", cls, e3);
                return null;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a {

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: androidx.lifecycle.p$c$a$a, reason: collision with other inner class name */
            public static final class C0021a implements b30.b {
                public static final C0021a a = new C0021a();
            }

            public /* synthetic */ a(d50 d50Var) {
                this();
            }

            public final c a() {
                if (c.c == null) {
                    c.c = new c();
                }
                c cVar = c.c;
                cVar.getClass();
                return cVar;
            }

            public a() {
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(s33 s33Var, b bVar) {
        this(s33Var, bVar, null, 4, null);
        s33Var.getClass();
        bVar.getClass();
    }

    public /* synthetic */ p(s33 s33Var, b bVar, b30 b30Var, int i, d50 d50Var) {
        this(s33Var, bVar, (i & 4) != 0 ? b30.a.b : b30Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(t33 t33Var, b bVar) {
        this(t33Var.getViewModelStore(), bVar, r33.a(t33Var));
        t33Var.getClass();
        bVar.getClass();
    }
}
