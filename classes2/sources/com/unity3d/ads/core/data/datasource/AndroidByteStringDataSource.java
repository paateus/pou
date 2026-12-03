package com.unity3d.ads.core.data.datasource;

import com.google.protobuf.ByteString;
import com.unity3d.ads.datastore.ByteStringStoreKt;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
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
public final class AndroidByteStringDataSource implements ByteStringDataSource {
    private final n40 dataStore;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource$get$2", f = "AndroidByteStringDataSource.kt", l = {18}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource$get$2, reason: invalid class name */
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
                ByteStringStoreKt.Dsl.Companion companion = ByteStringStoreKt.Dsl.Companion;
                ByteStringStoreOuterClass.ByteStringStore.Builder builderNewBuilder = ByteStringStoreOuterClass.ByteStringStore.newBuilder();
                builderNewBuilder.getClass();
                ByteStringStoreKt.Dsl dsl_create = companion._create(builderNewBuilder);
                ByteString byteString = ByteString.EMPTY;
                byteString.getClass();
                dsl_create.setData(byteString);
                ByteStringStoreOuterClass.ByteStringStore byteStringStore_build = dsl_create._build();
                this.L$0 = null;
                this.label = 1;
                if (nh0Var.emit(byteStringStore_build, this) == objF) {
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
    @r40(c = "com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource$set$2", f = "AndroidByteStringDataSource.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource$set$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00752 extends lt2 implements bn0 {
        final /* synthetic */ ByteString $data;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00752(ByteString byteString, r10 r10Var) {
            super(2, r10Var);
            this.$data = byteString;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            C00752 c00752 = new C00752(this.$data, r10Var);
            c00752.L$0 = obj;
            return c00752;
        }

        @Override // defpackage.bn0
        public final Object invoke(ByteStringStoreOuterClass.ByteStringStore byteStringStore, r10 r10Var) {
            return ((C00752) create(byteStringStore, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            ByteStringStoreOuterClass.ByteStringStore byteStringStoreBuild = ((ByteStringStoreOuterClass.ByteStringStore) this.L$0).toBuilder().setData(this.$data).build();
            byteStringStoreBuild.getClass();
            return byteStringStoreBuild;
        }
    }

    public AndroidByteStringDataSource(n40 n40Var) {
        n40Var.getClass();
        this.dataStore = n40Var;
    }

    @Override // com.unity3d.ads.core.data.datasource.ByteStringDataSource
    public Object get(r10 r10Var) {
        return rh0.r(rh0.f(this.dataStore.getData(), new AnonymousClass2(null)), r10Var);
    }

    @Override // com.unity3d.ads.core.data.datasource.ByteStringDataSource
    public Object set(ByteString byteString, r10 r10Var) {
        Object objA = this.dataStore.a(new C00752(byteString, null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
