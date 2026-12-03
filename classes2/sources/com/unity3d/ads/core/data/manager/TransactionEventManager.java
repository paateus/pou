package com.unity3d.ads.core.data.manager;

import com.google.protobuf.Timestamp;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.manager.TransactionEventManager;
import com.unity3d.ads.core.data.model.exception.TransactionException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.billing.IsBillingClientAvailable;
import com.unity3d.ads.core.domain.billing.ProductDetailsFetcher;
import com.unity3d.ads.core.domain.billing.ProductDetailsResult;
import com.unity3d.ads.core.domain.events.GetTransactionData;
import com.unity3d.ads.core.domain.events.GetTransactionRequest;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientAdapter;
import com.unity3d.services.store.gpbl.listeners.BillingInitializationListener;
import com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ax;
import defpackage.bn0;
import defpackage.bo;
import defpackage.cx;
import defpackage.d50;
import defpackage.dq2;
import defpackage.es2;
import defpackage.fn;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.n32;
import defpackage.o20;
import defpackage.o50;
import defpackage.r10;
import defpackage.r40;
import defpackage.s80;
import defpackage.t40;
import defpackage.tv;
import defpackage.u80;
import defpackage.uv;
import defpackage.wz0;
import defpackage.xj;
import defpackage.xp;
import defpackage.xz0;
import defpackage.zp;
import gatewayprotocol.v1.TransactionEventRequestOuterClass;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class TransactionEventManager {
    public static final String BILLING_SERVICE_UNAVAILABLE = "Billing client is not available";
    public static final Companion Companion = new Companion(null);
    private static final String INAPP = "inapp";
    private static final String SUBS = "subs";
    private final BillingClientAdapter billingClientAdapter;
    private final GetTransactionData getTransactionData;
    private final GetTransactionRequest getTransactionRequest;
    private final ByteStringDataSource iapTransactionStore;
    private final IsBillingClientAvailable isBillingClientAvailable;
    private final Logger logger;
    private final ProductDetailsFetcher productDetailsFetcher;
    private final o20 scope;
    private final SessionRepository sessionRepository;
    private final TransactionEventRepository transactionEventRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1", f = "TransactionEventManager.kt", l = {162}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        Object L$0;
        int label;

        public AnonymousClass1(r10 r10Var) {
            super(2, r10Var);
        }

        public static void f(TransactionEventManager transactionEventManager, BillingResultBridge billingResultBridge, List list) {
            transactionEventManager.onPurchasesReceived(billingResultBridge, list, TransactionEventRequestOuterClass.TransactionOrigin.TRANSACTION_ORIGIN_HISTORICAL);
        }

        public static void g(TransactionEventManager transactionEventManager, BillingResultBridge billingResultBridge, List list) {
            transactionEventManager.onPurchasesReceived(billingResultBridge, list, TransactionEventRequestOuterClass.TransactionOrigin.TRANSACTION_ORIGIN_HISTORICAL);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return TransactionEventManager.this.new AnonymousClass1(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            try {
            } catch (Exception e) {
                TransactionEventManager.this.logger.trace(TransactionEventManager.BILLING_SERVICE_UNAVAILABLE, e);
            }
            if (i == 0) {
                n32.b(obj);
                if (!TransactionEventManager.this.billingClientAdapter.isInitialized()) {
                    final TransactionEventManager transactionEventManager = TransactionEventManager.this;
                    this.L$0 = transactionEventManager;
                    this.label = 1;
                    final zp zpVar = new zp(wz0.c(this), 1);
                    zpVar.G();
                    transactionEventManager.billingClientAdapter.initialize(new BillingInitializationListener() { // from class: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1$1$1
                        private final mg1 hasBeenResumed = dq2.a(Boolean.FALSE);

                        private final void tryResume() {
                            Object value;
                            Boolean bool;
                            if (zpVar.isActive()) {
                                mg1 mg1Var = this.hasBeenResumed;
                                do {
                                    value = mg1Var.getValue();
                                    bool = (Boolean) value;
                                    bool.getClass();
                                } while (!mg1Var.a(value, Boolean.TRUE));
                                if (bool.booleanValue()) {
                                    return;
                                }
                                xp xpVar = zpVar;
                                l32.a aVar = l32.b;
                                xpVar.resumeWith(l32.b(j03.a));
                            }
                        }

                        private final void tryResumeWithException(Exception exc) {
                            Object value;
                            Boolean bool;
                            if (zpVar.isActive()) {
                                mg1 mg1Var = this.hasBeenResumed;
                                do {
                                    value = mg1Var.getValue();
                                    bool = (Boolean) value;
                                    bool.getClass();
                                } while (!mg1Var.a(value, Boolean.TRUE));
                                if (bool.booleanValue()) {
                                    return;
                                }
                                xp xpVar = zpVar;
                                l32.a aVar = l32.b;
                                xpVar.resumeWith(l32.b(n32.a(exc)));
                            }
                        }

                        public final mg1 getHasBeenResumed() {
                            return this.hasBeenResumed;
                        }

                        @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                        public void onBillingServiceDisconnected() {
                            tryResumeWithException(new TransactionException("Billing service disconnected"));
                        }

                        @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                        public void onBillingSetupFinished(BillingResultBridge billingResultBridge) {
                            billingResultBridge.getClass();
                            if (billingResultBridge.getResponseCode() != BillingResultResponseCode.OK) {
                                tryResumeWithException(new TransactionException("Billing setup failed"));
                            } else {
                                tryResume();
                            }
                        }

                        @Override // com.unity3d.services.store.gpbl.listeners.BillingInitializationListener
                        public void onIsAlreadyInitialized() {
                            tryResume();
                        }

                        @Override // com.unity3d.services.store.gpbl.listeners.PurchaseUpdatedResponseListener
                        public void onPurchaseUpdated(BillingResultBridge billingResultBridge, List<? extends PurchaseBridge> list) {
                            billingResultBridge.getClass();
                            transactionEventManager.onPurchasesReceived(billingResultBridge, list, TransactionEventRequestOuterClass.TransactionOrigin.TRANSACTION_ORIGIN_LIVE_UPDATE);
                        }
                    });
                    Object objA = zpVar.A();
                    if (objA == xz0.f()) {
                        t40.c(this);
                    }
                    if (objA == objF) {
                        return objF;
                    }
                }
                return j03.a;
            }
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            if (TransactionEventManager.this.sessionRepository.getNativeConfiguration().getFeatureFlags().getShouldSendIapHistory()) {
                BillingClientAdapter billingClientAdapter = TransactionEventManager.this.billingClientAdapter;
                final TransactionEventManager transactionEventManager2 = TransactionEventManager.this;
                billingClientAdapter.queryPurchasesAsync(TransactionEventManager.INAPP, new PurchasesResponseListener() { // from class: com.unity3d.ads.core.data.manager.a
                    @Override // com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener
                    public final void onPurchaseResponse(BillingResultBridge billingResultBridge, List list) {
                        TransactionEventManager.AnonymousClass1.g(transactionEventManager2, billingResultBridge, list);
                    }
                });
                BillingClientAdapter billingClientAdapter2 = TransactionEventManager.this.billingClientAdapter;
                final TransactionEventManager transactionEventManager3 = TransactionEventManager.this;
                billingClientAdapter2.queryPurchasesAsync(TransactionEventManager.SUBS, new PurchasesResponseListener() { // from class: com.unity3d.ads.core.data.manager.b
                    @Override // com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener
                    public final void onPurchaseResponse(BillingResultBridge billingResultBridge, List list) {
                        TransactionEventManager.AnonymousClass1.f(transactionEventManager3, billingResultBridge, list);
                    }
                });
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1", f = "TransactionEventManager.kt", l = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, Sdk.SDKError.Reason.STORE_REGION_CODE_ERROR_VALUE, 147, 150}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00851 extends lt2 implements bn0 {
        final /* synthetic */ List<PurchaseBridge> $purchases;
        final /* synthetic */ TransactionEventRequestOuterClass.TransactionOrigin $transactionOrigin;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ TransactionEventManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00851(List<? extends PurchaseBridge> list, TransactionEventManager transactionEventManager, TransactionEventRequestOuterClass.TransactionOrigin transactionOrigin, r10 r10Var) {
            super(2, r10Var);
            this.$purchases = list;
            this.this$0 = transactionEventManager;
            this.$transactionOrigin = transactionOrigin;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C00851(this.$purchases, this.this$0, this.$transactionOrigin, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00851) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(21:28|(1:30)|31|110|32|33|98|34|35|(1:38)|(2:96|40)(1:43)|44|(1:46)(1:47)|(2:53|(4:56|102|57|(5:59|60|106|61|(10:64|108|65|(0)|71|72|80|81|26|(2:82|(4:85|(0)|91|92))(0)))(7:70|71|72|80|81|26|(0)(0))))|75|112|76|77|81|26|(0)(0)) */
        /* JADX WARN: Can't wrap try/catch for region: R(5:59|60|106|61|(10:64|108|65|(0)|71|72|80|81|26|(2:82|(4:85|(0)|91|92))(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x01a9, code lost:
        
            r12 = r4;
            r11 = r13;
            r13 = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x01c0, code lost:
        
            r14 = 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x01c1, code lost:
        
            r5 = r2;
            r2 = r4;
            r9 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x01d3, code lost:
        
            r14 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0233, code lost:
        
            if (r2 == r1) goto L89;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x016c A[Catch: Exception -> 0x01ad, TRY_LEAVE, TryCatch #3 {Exception -> 0x01ad, blocks: (B:57:0x0152, B:59:0x016c), top: B:102:0x0152 }] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0197 A[Catch: Exception -> 0x01d5, TryCatch #6 {Exception -> 0x01d5, blocks: (B:65:0x0191, B:67:0x0197, B:71:0x01b3), top: B:108:0x0191 }] */
        /* JADX WARN: Removed duplicated region for block: B:70:0x01af  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x01e6  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0218  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x018d -> B:108:0x0191). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x01af -> B:71:0x01b3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x01d1 -> B:81:0x01e2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x01d5 -> B:72:0x01be). Please report as a decompilation issue!!! */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<TransactionEventRequestOuterClass.TransactionData> arrayList;
            Iterator it;
            List list;
            TransactionEventManager transactionEventManager;
            int i;
            char c;
            int i2;
            List<TransactionEventRequestOuterClass.TransactionData> list2;
            int i3;
            List list3;
            Object obj2;
            Iterator it2;
            PurchaseBridge purchaseBridge;
            String str;
            s80 s80Var;
            TransactionEventManager transactionEventManager2;
            Object objFetchProductDetails;
            s80 s80VarK;
            Object objInvoke;
            Object objF = xz0.f();
            int i4 = this.label;
            char c2 = 2;
            if (i4 == 0) {
                n32.b(obj);
                arrayList = new ArrayList<>();
                List<PurchaseBridge> list4 = this.$purchases;
                ArrayList arrayList2 = new ArrayList(uv.w(list4, 10));
                for (PurchaseBridge purchaseBridge2 : list4) {
                    arrayList2.add(cx.c(null, 1, null));
                }
                List<PurchaseBridge> list5 = this.$purchases;
                TransactionEventManager transactionEventManager3 = this.this$0;
                it = list5.iterator();
                list = arrayList2;
                transactionEventManager = transactionEventManager3;
                i = 0;
                if (!it.hasNext()) {
                }
                return objF;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        n32.b(obj);
                        objInvoke = obj;
                        this.this$0.transactionEventRepository.addTransactionEvent((TransactionEventRequestOuterClass.TransactionEventRequest) objInvoke);
                        return j03.a;
                    }
                    arrayList = (List) this.L$0;
                    n32.b(obj);
                    if (!arrayList.isEmpty()) {
                        GetTransactionRequest getTransactionRequest = this.this$0.getTransactionRequest;
                        String adapterVersion = this.this$0.billingClientAdapter.getAdapterVersion();
                        TransactionEventRequestOuterClass.TransactionOrigin transactionOrigin = this.$transactionOrigin;
                        this.L$0 = null;
                        this.label = 4;
                        objInvoke = getTransactionRequest.invoke(arrayList, adapterVersion, transactionOrigin, this);
                    }
                    return j03.a;
                }
                i3 = this.I$1;
                i2 = this.I$0;
                PurchaseBridge purchaseBridge3 = (PurchaseBridge) this.L$4;
                it = (Iterator) this.L$3;
                transactionEventManager = (TransactionEventManager) this.L$2;
                list = (List) this.L$1;
                List<TransactionEventRequestOuterClass.TransactionData> list6 = (List) this.L$0;
                try {
                    n32.b(obj);
                    list2 = list6;
                    c = 2;
                    objFetchProductDetails = obj;
                } catch (Exception unused) {
                    list2 = list6;
                }
                ProductDetailsResult productDetailsResult = (ProductDetailsResult) objFetchProductDetails;
                if (productDetailsResult instanceof ProductDetailsResult.Success) {
                    list2.add(transactionEventManager.getTransactionData.invoke(purchaseBridge3, ((ProductDetailsResult.Success) productDetailsResult).getProductDetailsJson()));
                }
                ((ax) list.get(i3)).L(j03.a);
                arrayList = list2;
                i = i2;
                c2 = c;
                if (!it.hasNext()) {
                    Object next = it.next();
                    int i5 = i + 1;
                    if (i < 0) {
                        tv.v();
                    }
                    PurchaseBridge purchaseBridge4 = (PurchaseBridge) next;
                    Long lD = fn.d(purchaseBridge4.getOriginalJson().optLong("purchaseTime", -1L));
                    if (lD.longValue() < 0) {
                        lD = null;
                    }
                    if (lD != null) {
                        try {
                        } catch (Exception unused2) {
                            list2 = arrayList;
                            i3 = i;
                            i2 = i5;
                            c = 2;
                        }
                        s80.a aVar = s80.b;
                        s80VarK = s80.k(u80.t(lD.longValue(), w80.d));
                    } else {
                        s80VarK = null;
                    }
                    String strOptString = purchaseBridge4.getOriginalJson().optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    strOptString.getClass();
                    if (es2.f0(strOptString)) {
                        strOptString = null;
                    }
                    if (s80VarK != null && strOptString != null && !es2.f0(strOptString)) {
                        ByteStringDataSource byteStringDataSource = transactionEventManager.iapTransactionStore;
                        this.L$0 = arrayList;
                        this.L$1 = list;
                        this.L$2 = transactionEventManager;
                        this.L$3 = it;
                        this.L$4 = purchaseBridge4;
                        this.L$5 = strOptString;
                        this.L$6 = s80VarK;
                        this.I$0 = i5;
                        this.I$1 = i;
                        this.label = 1;
                        obj2 = byteStringDataSource.get(this);
                        if (obj2 != objF) {
                            s80 s80Var2 = s80VarK;
                            list2 = arrayList;
                            i3 = i;
                            transactionEventManager2 = transactionEventManager;
                            purchaseBridge = purchaseBridge4;
                            i2 = i5;
                            s80Var = s80Var2;
                            list3 = list;
                            it2 = it;
                            str = strOptString;
                            try {
                            } catch (Exception unused3) {
                                c = 2;
                            }
                            if (Timestamp.parseFrom(((ByteStringStoreOuterClass.ByteStringStore) obj2).getData()).getSeconds() >= s80.A(s80Var.W())) {
                                ProductDetailsFetcher productDetailsFetcher = transactionEventManager2.productDetailsFetcher;
                                this.L$0 = list2;
                                this.L$1 = list3;
                                this.L$2 = transactionEventManager2;
                                this.L$3 = it2;
                                this.L$4 = purchaseBridge;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.I$0 = i2;
                                this.I$1 = i3;
                                c = 2;
                                this.label = 2;
                                objFetchProductDetails = productDetailsFetcher.fetchProductDetails(str, this);
                                if (objFetchProductDetails != objF) {
                                    purchaseBridge3 = purchaseBridge;
                                    it = it2;
                                    list = list3;
                                    transactionEventManager = transactionEventManager2;
                                    ProductDetailsResult productDetailsResult2 = (ProductDetailsResult) objFetchProductDetails;
                                    if (productDetailsResult2 instanceof ProductDetailsResult.Success) {
                                    }
                                    ((ax) list.get(i3)).L(j03.a);
                                    arrayList = list2;
                                    i = i2;
                                    c2 = c;
                                    if (!it.hasNext()) {
                                        ax[] axVarArr = (ax[]) list.toArray(new ax[0]);
                                        o50[] o50VarArr = (o50[]) Arrays.copyOf(axVarArr, axVarArr.length);
                                        this.L$0 = arrayList;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.label = 3;
                                        if (xj.b(o50VarArr, this) != objF) {
                                            if (!arrayList.isEmpty()) {
                                            }
                                            return j03.a;
                                        }
                                    }
                                }
                            } else {
                                c = 2;
                                transactionEventManager = transactionEventManager2;
                                it = it2;
                                list = list3;
                                ((ax) list.get(i3)).L(j03.a);
                                arrayList = list2;
                                i = i2;
                                c2 = c;
                                if (!it.hasNext()) {
                                }
                            }
                        }
                    }
                    c = 2;
                    ((ax) list.get(i)).L(j03.a);
                    i = i5;
                    c2 = c;
                    if (!it.hasNext()) {
                    }
                }
                return objF;
            }
            i3 = this.I$1;
            i2 = this.I$0;
            s80Var = (s80) this.L$6;
            str = (String) this.L$5;
            purchaseBridge = (PurchaseBridge) this.L$4;
            it2 = (Iterator) this.L$3;
            TransactionEventManager transactionEventManager4 = (TransactionEventManager) this.L$2;
            list3 = (List) this.L$1;
            List<TransactionEventRequestOuterClass.TransactionData> list7 = (List) this.L$0;
            try {
                n32.b(obj);
                list2 = list7;
                transactionEventManager2 = transactionEventManager4;
                obj2 = obj;
            } catch (Exception unused4) {
                list2 = list7;
                it = it2;
                transactionEventManager = transactionEventManager4;
                list = list3;
            }
            if (Timestamp.parseFrom(((ByteStringStoreOuterClass.ByteStringStore) obj2).getData()).getSeconds() >= s80.A(s80Var.W())) {
            }
            c = 2;
            ((ax) list.get(i3)).L(j03.a);
            arrayList = list2;
            i = i2;
            c2 = c;
            if (!it.hasNext()) {
            }
            return objF;
        }
    }

    public TransactionEventManager(o20 o20Var, BillingClientAdapter billingClientAdapter, GetTransactionData getTransactionData, GetTransactionRequest getTransactionRequest, TransactionEventRepository transactionEventRepository, ByteStringDataSource byteStringDataSource, IsBillingClientAvailable isBillingClientAvailable, SessionRepository sessionRepository, ProductDetailsFetcher productDetailsFetcher, Logger logger) {
        o20Var.getClass();
        getTransactionData.getClass();
        getTransactionRequest.getClass();
        transactionEventRepository.getClass();
        byteStringDataSource.getClass();
        isBillingClientAvailable.getClass();
        sessionRepository.getClass();
        productDetailsFetcher.getClass();
        logger.getClass();
        this.scope = o20Var;
        this.billingClientAdapter = billingClientAdapter;
        this.getTransactionData = getTransactionData;
        this.getTransactionRequest = getTransactionRequest;
        this.transactionEventRepository = transactionEventRepository;
        this.iapTransactionStore = byteStringDataSource;
        this.isBillingClientAvailable = isBillingClientAvailable;
        this.sessionRepository = sessionRepository;
        this.productDetailsFetcher = productDetailsFetcher;
        this.logger = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPurchasesReceived(BillingResultBridge billingResultBridge, List<? extends PurchaseBridge> list, TransactionEventRequestOuterClass.TransactionOrigin transactionOrigin) {
        List<? extends PurchaseBridge> list2;
        if (billingResultBridge.getResponseCode() != BillingResultResponseCode.OK || (list2 = list) == null || list2.isEmpty() || this.billingClientAdapter == null) {
            return;
        }
        bo.d(this.scope, null, null, new C00851(list, this, transactionOrigin, null), 3, null);
    }

    public final void invoke() {
        if (!this.isBillingClientAvailable.invoke() || this.billingClientAdapter == null) {
            Logger.DefaultImpls.trace$default(this.logger, BILLING_SERVICE_UNAVAILABLE, null, 2, null);
        } else {
            bo.d(this.scope, null, null, new AnonymousClass1(null), 3, null);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }
}
