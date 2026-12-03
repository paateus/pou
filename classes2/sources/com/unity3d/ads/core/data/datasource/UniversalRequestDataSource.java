package com.unity3d.ads.core.data.datasource;

import com.google.protobuf.ByteString;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import defpackage.bn0;
import defpackage.cn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nh0;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.u20;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class UniversalRequestDataSource {
    private final UniversalRequestDataStoreProvider universalRequestStoreProvider;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$get$2", f = "UniversalRequestDataSource.kt", l = {15}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$get$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements cn0 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(3, r10Var);
        }

        @Override // defpackage.cn0
        public final Object invoke(nh0 nh0Var, Throwable th, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(r10Var);
            anonymousClass2.L$0 = nh0Var;
            anonymousClass2.L$1 = th;
            return anonymousClass2.invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                nh0 nh0Var = (nh0) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (!(th instanceof u20)) {
                    throw th;
                }
                UniversalRequestStoreOuterClass.UniversalRequestStore defaultInstance = UniversalRequestStoreOuterClass.UniversalRequestStore.getDefaultInstance();
                defaultInstance.getClass();
                this.L$0 = null;
                this.label = 1;
                if (nh0Var.emit(defaultInstance, this) == objF) {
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
    @r40(c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$remove$2", f = "UniversalRequestDataSource.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$remove$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00772 extends lt2 implements bn0 {
        final /* synthetic */ String $key;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00772(String str, r10 r10Var) {
            super(2, r10Var);
            this.$key = str;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            C00772 c00772 = new C00772(this.$key, r10Var);
            c00772.L$0 = obj;
            return c00772;
        }

        @Override // defpackage.bn0
        public final Object invoke(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, r10 r10Var) {
            return ((C00772) create(universalRequestStore, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            UniversalRequestStoreOuterClass.UniversalRequestStore.Builder builder = ((UniversalRequestStoreOuterClass.UniversalRequestStore) this.L$0).toBuilder();
            builder.removeUniversalRequestMap(this.$key);
            UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStoreBuild = builder.build();
            universalRequestStoreBuild.getClass();
            return universalRequestStoreBuild;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$set$2", f = "UniversalRequestDataSource.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$set$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00782 extends lt2 implements bn0 {
        final /* synthetic */ ByteString $data;
        final /* synthetic */ String $key;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00782(String str, ByteString byteString, r10 r10Var) {
            super(2, r10Var);
            this.$key = str;
            this.$data = byteString;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            C00782 c00782 = new C00782(this.$key, this.$data, r10Var);
            c00782.L$0 = obj;
            return c00782;
        }

        @Override // defpackage.bn0
        public final Object invoke(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, r10 r10Var) {
            return ((C00782) create(universalRequestStore, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            UniversalRequestStoreOuterClass.UniversalRequestStore.Builder builder = ((UniversalRequestStoreOuterClass.UniversalRequestStore) this.L$0).toBuilder();
            builder.putUniversalRequestMap(this.$key, this.$data);
            UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStoreBuild = builder.build();
            universalRequestStoreBuild.getClass();
            return universalRequestStoreBuild;
        }
    }

    public UniversalRequestDataSource(UniversalRequestDataStoreProvider universalRequestDataStoreProvider) {
        universalRequestDataStoreProvider.getClass();
        this.universalRequestStoreProvider = universalRequestDataStoreProvider;
    }

    public final Object get(r10 r10Var) {
        return rh0.r(rh0.f(this.universalRequestStoreProvider.invoke().getData(), new AnonymousClass2(null)), r10Var);
    }

    public final Object remove(String str, r10 r10Var) {
        Object objA = this.universalRequestStoreProvider.invoke().a(new C00772(str, null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public final Object set(String str, ByteString byteString, r10 r10Var) {
        Object objA = this.universalRequestStoreProvider.invoke().a(new C00782(str, byteString, null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
