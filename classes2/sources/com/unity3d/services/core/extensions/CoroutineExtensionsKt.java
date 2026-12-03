package com.unity3d.services.core.extensions;

import defpackage.bn0;
import defpackage.bo;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nm0;
import defpackage.o20;
import defpackage.o50;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.tg1;
import defpackage.xz0;
import defpackage.zy0;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CoroutineExtensionsKt {
    private static final LinkedHashMap<Object, o50> deferreds = new LinkedHashMap<Object, o50>() { // from class: com.unity3d.services.core.extensions.CoroutineExtensionsKt$deferreds$1
        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof o50) {
                return containsValue((o50) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<Object, o50>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<Object, o50>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Object> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<o50> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Object> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (obj != null && (obj2 instanceof o50)) {
                return remove(obj, (o50) obj2);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Object, o50> entry) {
            entry.getClass();
            return size() > 100;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<o50> values() {
            return getValues();
        }

        public /* bridge */ boolean containsValue(o50 o50Var) {
            return super.containsValue((Object) o50Var);
        }

        public /* bridge */ boolean remove(Object obj, o50 o50Var) {
            return super.remove(obj, (Object) o50Var);
        }
    };
    private static final ng1 mutex = tg1.b(false, 1, null);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2", f = "CoroutineExtensions.kt", l = {53, 45}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ nm0 $action;
        final /* synthetic */ Object $key;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, nm0 nm0Var, r10 r10Var) {
            super(2, r10Var);
            this.$key = obj;
            this.$action = nm0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$key, this.$action, r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            o20 o20Var;
            ng1 mutex;
            nm0 nm0Var;
            Object obj2;
            Object objF = xz0.f();
            int i = this.label;
            try {
                if (i == 0) {
                    n32.b(obj);
                    o20Var = (o20) this.L$0;
                    mutex = CoroutineExtensionsKt.getMutex();
                    Object obj3 = this.$key;
                    nm0Var = this.$action;
                    this.L$0 = o20Var;
                    this.L$1 = mutex;
                    this.L$2 = obj3;
                    this.L$3 = nm0Var;
                    this.label = 1;
                    if (mutex.c((Object) null, this) != objF) {
                        obj2 = obj3;
                    }
                }
                if (i != 1) {
                    if (i == 2) {
                        n32.b(obj);
                        return obj;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                nm0Var = (nm0) this.L$3;
                obj2 = this.L$2;
                mutex = (ng1) this.L$1;
                o20Var = (o20) this.L$0;
                n32.b(obj);
                LinkedHashMap<Object, o50> deferreds = CoroutineExtensionsKt.getDeferreds();
                o50 o50VarB = deferreds.get(obj2);
                if (o50VarB == null) {
                    o50VarB = bo.b(o20Var, null, null, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(nm0Var, null), 3, null);
                    deferreds.put(obj2, o50VarB);
                }
                o50 o50Var = o50VarB;
                mutex.b((Object) null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                Object objG = o50Var.G(this);
                return objG == objF ? objF : objG;
            } catch (Throwable th) {
                mutex.b((Object) null);
                throw th;
            }
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            o20 o20Var = (o20) this.L$0;
            zy0.a(10);
            ng1 mutex = CoroutineExtensionsKt.getMutex();
            Object obj2 = this.$key;
            nm0 nm0Var = this.$action;
            zy0.a(0);
            mutex.c((Object) null, this);
            zy0.a(1);
            try {
                LinkedHashMap<Object, o50> deferreds = CoroutineExtensionsKt.getDeferreds();
                o50 o50VarB = deferreds.get(obj2);
                if (o50VarB == null) {
                    o50VarB = bo.b(o20Var, null, null, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(nm0Var, null), 3, null);
                    deferreds.put(obj2, o50VarB);
                }
                o50 o50Var = o50VarB;
                mutex.b((Object) null);
                zy0.a(0);
                Object objG = o50Var.G(this);
                zy0.a(1);
                return objG;
            } catch (Throwable th) {
                mutex.b((Object) null);
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt", f = "CoroutineExtensions.kt", l = {49}, m = "runReturnSuspendCatching")
    /* renamed from: com.unity3d.services.core.extensions.CoroutineExtensionsKt$runReturnSuspendCatching$1, reason: invalid class name */
    public static final class AnonymousClass1<R> extends s10 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objRunReturnSuspendCatching = CoroutineExtensionsKt.runReturnSuspendCatching(null, this);
            return objRunReturnSuspendCatching == xz0.f() ? objRunReturnSuspendCatching : l32.a(objRunReturnSuspendCatching);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt", f = "CoroutineExtensions.kt", l = {15}, m = "runSuspendCatching")
    /* renamed from: com.unity3d.services.core.extensions.CoroutineExtensionsKt$runSuspendCatching$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01701<R> extends s10 {
        int label;
        /* synthetic */ Object result;

        public C01701(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objRunSuspendCatching = CoroutineExtensionsKt.runSuspendCatching(null, this);
            return objRunSuspendCatching == xz0.f() ? objRunSuspendCatching : l32.a(objRunSuspendCatching);
        }
    }

    public static final LinkedHashMap<Object, o50> getDeferreds() {
        return deferreds;
    }

    public static final ng1 getMutex() {
        return mutex;
    }

    public static final <T> Object memoize(Object obj, nm0 nm0Var, r10 r10Var) {
        return p20.e(new AnonymousClass2(obj, nm0Var, null), r10Var);
    }

    private static final <T> Object memoize$$forInline(Object obj, nm0 nm0Var, r10 r10Var) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(obj, nm0Var, null);
        zy0.a(0);
        Object objE = p20.e(anonymousClass2, r10Var);
        zy0.a(1);
        return objE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object runReturnSuspendCatching(nm0 nm0Var, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objB;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objInvoke = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                n32.b(objInvoke);
                l32.a aVar = l32.b;
                anonymousClass1.label = 1;
                objInvoke = nm0Var.invoke(anonymousClass1);
                if (objInvoke == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(objInvoke);
            }
            objB = l32.b(objInvoke);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.h(objB)) {
            return l32.b(objB);
        }
        Throwable thE = l32.e(objB);
        return thE != null ? l32.b(n32.a(thE)) : objB;
    }

    private static final <R> Object runReturnSuspendCatching$$forInline(nm0 nm0Var, r10 r10Var) {
        Object objB;
        try {
            l32.a aVar = l32.b;
            objB = l32.b(nm0Var.invoke(r10Var));
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.h(objB)) {
            return l32.b(objB);
        }
        Throwable thE = l32.e(objB);
        return thE != null ? l32.b(n32.a(thE)) : objB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object runSuspendCatching(nm0 nm0Var, r10 r10Var) throws Throwable {
        C01701 c01701;
        if (r10Var instanceof C01701) {
            c01701 = (C01701) r10Var;
            int i = c01701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01701.label = i - Integer.MIN_VALUE;
            } else {
                c01701 = new C01701(r10Var);
            }
        }
        Object objInvoke = c01701.result;
        Object objF = xz0.f();
        int i2 = c01701.label;
        try {
            if (i2 == 0) {
                n32.b(objInvoke);
                l32.a aVar = l32.b;
                c01701.label = 1;
                objInvoke = nm0Var.invoke(c01701);
                if (objInvoke == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(objInvoke);
            }
            return l32.b(objInvoke);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            return l32.b(n32.a(th));
        }
    }

    private static final <R> Object runSuspendCatching$$forInline(nm0 nm0Var, r10 r10Var) {
        try {
            l32.a aVar = l32.b;
            return l32.b(nm0Var.invoke(r10Var));
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            return l32.b(n32.a(th));
        }
    }
}
