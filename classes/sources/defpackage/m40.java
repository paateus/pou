package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class m40 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: m40$a$a, reason: collision with other inner class name */
        public static final class C0058a extends lt2 implements bn0 {
            public int t;
            public /* synthetic */ Object u;
            public final /* synthetic */ List v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0058a(List list, r10 r10Var) {
                super(2, r10Var);
                this.v = list;
            }

            public final r10 create(Object obj, r10 r10Var) {
                C0058a c0058a = new C0058a(this.v, r10Var);
                c0058a.u = obj;
                return c0058a;
            }

            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ty0 ty0Var, r10 r10Var) {
                return create(ty0Var, r10Var).invokeSuspend(j03.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = xz0.f();
                int i = this.t;
                if (i == 0) {
                    n32.b(obj);
                    ty0 ty0Var = (ty0) this.u;
                    a aVar = m40.a;
                    List list = this.v;
                    this.t = 1;
                    if (aVar.c(list, ty0Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                }
                return j03.a;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class b extends s10 {
            public Object t;
            public Object u;
            public /* synthetic */ Object v;
            public int x;

            public b(r10 r10Var) {
                super(r10Var);
            }

            public final Object invokeSuspend(Object obj) {
                this.v = obj;
                this.x |= Integer.MIN_VALUE;
                return a.this.c(null, null, this);
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class c extends lt2 implements bn0 {
            public Object t;
            public Object u;
            public Object v;
            public int w;
            public /* synthetic */ Object x;
            public final /* synthetic */ List y;
            public final /* synthetic */ List z;

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: m40$a$c$a, reason: collision with other inner class name */
            public static final class C0059a extends lt2 implements nm0 {
                public int t;
                public final /* synthetic */ l40 u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0059a(l40 l40Var, r10 r10Var) {
                    super(1, r10Var);
                    this.u = l40Var;
                }

                public final r10 create(r10 r10Var) {
                    return new C0059a(this.u, r10Var);
                }

                public final Object invoke(r10 r10Var) {
                    return create(r10Var).invokeSuspend(j03.a);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = xz0.f();
                    int i = this.t;
                    if (i == 0) {
                        n32.b(obj);
                        l40 l40Var = this.u;
                        this.t = 1;
                        if (l40Var.cleanUp(this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i != 1) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        n32.b(obj);
                    }
                    return j03.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list, List list2, r10 r10Var) {
                super(2, r10Var);
                this.y = list;
                this.z = list2;
            }

            public final r10 create(Object obj, r10 r10Var) {
                c cVar = new c(this.y, this.z, r10Var);
                cVar.x = obj;
                return cVar;
            }

            public final Object invoke(Object obj, r10 r10Var) {
                return create(obj, r10Var).invokeSuspend(j03.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x008c A[RETURN] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                List list;
                Iterator it;
                l40 l40Var;
                Iterator it2;
                Object obj2;
                Object objF = xz0.f();
                int i = this.w;
                if (i == 0) {
                    n32.b(obj);
                    obj = this.x;
                    List list2 = this.y;
                    list = this.z;
                    it = list2.iterator();
                } else if (i == 1) {
                    obj2 = this.v;
                    l40 l40Var2 = (l40) this.u;
                    it2 = (Iterator) this.t;
                    List list3 = (List) this.x;
                    n32.b(obj);
                    l40Var = l40Var2;
                    list = list3;
                    if (!((Boolean) obj).booleanValue()) {
                        list.add(new C0059a(l40Var, null));
                        this.x = list;
                        this.t = it2;
                        this.u = null;
                        this.v = null;
                        this.w = 2;
                        obj = l40Var.migrate(obj2, this);
                        if (obj != objF) {
                            it = it2;
                        }
                        return objF;
                    }
                    obj = obj2;
                    it = it2;
                } else {
                    if (i != 2) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (Iterator) this.t;
                    list = (List) this.x;
                    n32.b(obj);
                }
                if (!it.hasNext()) {
                    l40 l40Var3 = (l40) it.next();
                    this.x = list;
                    this.t = it;
                    this.u = l40Var3;
                    this.v = obj;
                    this.w = 1;
                    Object objShouldMigrate = l40Var3.shouldMigrate(obj, this);
                    if (objShouldMigrate != objF) {
                        Iterator it3 = it;
                        obj2 = obj;
                        obj = objShouldMigrate;
                        l40Var = l40Var3;
                        it2 = it3;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        if (!it.hasNext()) {
                            return obj;
                        }
                    }
                    return objF;
                }
            }
        }

        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final bn0 b(List list) {
            list.getClass();
            return new C0058a(list, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0087 -> B:25:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008a -> B:25:0x006a). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c(List list, ty0 ty0Var, r10 r10Var) throws Throwable {
            b bVar;
            List list2;
            Iterator it;
            e12 e12Var;
            Throwable th;
            if (r10Var instanceof b) {
                bVar = (b) r10Var;
                int i = bVar.x;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bVar.x = i - Integer.MIN_VALUE;
                } else {
                    bVar = new b(r10Var);
                }
            }
            Object obj = bVar.v;
            Object objF = xz0.f();
            int i2 = bVar.x;
            if (i2 == 0) {
                n32.b(obj);
                ArrayList arrayList = new ArrayList();
                c cVar = new c(list, arrayList, null);
                bVar.t = arrayList;
                bVar.x = 1;
                if (ty0Var.a(cVar, bVar) != objF) {
                    list2 = arrayList;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = (Iterator) bVar.u;
                e12Var = (e12) bVar.t;
                try {
                    n32.b(obj);
                } catch (Throwable th2) {
                    Object obj2 = e12Var.a;
                    if (obj2 == null) {
                        e12Var.a = th2;
                    } else {
                        obj2.getClass();
                        xc0.a((Throwable) e12Var.a, th2);
                    }
                }
                while (it.hasNext()) {
                    nm0 nm0Var = (nm0) it.next();
                    bVar.t = e12Var;
                    bVar.u = it;
                    bVar.x = 2;
                    if (nm0Var.invoke(bVar) == objF) {
                        return objF;
                    }
                }
                th = (Throwable) e12Var.a;
                if (th != null) {
                    return j03.a;
                }
                throw th;
            }
            list2 = (List) bVar.t;
            n32.b(obj);
            e12 e12Var2 = new e12();
            it = list2.iterator();
            e12Var = e12Var2;
            while (it.hasNext()) {
            }
            th = (Throwable) e12Var.a;
            if (th != null) {
            }
        }

        public a() {
        }
    }
}
