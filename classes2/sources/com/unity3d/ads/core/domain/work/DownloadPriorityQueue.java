package com.unity3d.ads.core.domain.work;

import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import defpackage.bn0;
import defpackage.dq2;
import defpackage.fn;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.n32;
import defpackage.nm0;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s10;
import defpackage.tg1;
import defpackage.xz0;
import defpackage.yw;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class DownloadPriorityQueue {
    private final ng1 mutex;
    private final mg1 nextTurn;
    private final PriorityQueue<PriorityItem> queue;
    private final SessionRepository sessionRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class PriorityItem {
        private final int priority;

        public PriorityItem(int i) {
            this.priority = i;
        }

        public final int getPriority() {
            return this.priority;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.work.DownloadPriorityQueue", f = "DownloadPriorityQueue.kt", l = {55, 32, 35, 72}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.work.DownloadPriorityQueue$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DownloadPriorityQueue.this.invoke(0, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.work.DownloadPriorityQueue$invoke$3", f = "DownloadPriorityQueue.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.work.DownloadPriorityQueue$invoke$3, reason: invalid class name */
    public static final class AnonymousClass3 extends lt2 implements bn0 {
        final /* synthetic */ PriorityItem $priorityItem;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(PriorityItem priorityItem, r10 r10Var) {
            super(2, r10Var);
            this.$priorityItem = priorityItem;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$priorityItem, r10Var);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // defpackage.bn0
        public final Object invoke(PriorityItem priorityItem, r10 r10Var) {
            return ((AnonymousClass3) create(priorityItem, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label == 0) {
                n32.b(obj);
                return fn.a(((PriorityItem) this.L$0) == this.$priorityItem);
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public DownloadPriorityQueue(SessionRepository sessionRepository) {
        sessionRepository.getClass();
        this.sessionRepository = sessionRepository;
        this.mutex = tg1.a(false);
        this.nextTurn = dq2.a(null);
        this.queue = new PriorityQueue<>(50, new Comparator() { // from class: com.unity3d.ads.core.domain.work.DownloadPriorityQueue$special$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return yw.a(Integer.valueOf(((DownloadPriorityQueue.PriorityItem) t).getPriority()), Integer.valueOf(((DownloadPriorityQueue.PriorityItem) t2).getPriority()));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17, types: [com.unity3d.ads.core.domain.work.DownloadPriorityQueue$PriorityItem] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(int i, nm0 nm0Var, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objB;
        ?? r10;
        ng1 ng1Var;
        PriorityItem priorityItem;
        ng1 ng1Var2;
        ng1 ng1Var3;
        nm0 nm0Var2;
        PriorityItem priorityItem2;
        ?? r102;
        nm0 nm0Var3;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object obj = anonymousClass1.result;
        Object objF = xz0.f();
        int i3 = anonymousClass1.label;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            l32.a aVar = l32.b;
            objB = l32.b(n32.a(th));
            r10 = i;
        }
        try {
            if (i3 == 0) {
                n32.b(obj);
                PriorityItem priorityItem3 = new PriorityItem(i);
                ng1Var3 = this.mutex;
                anonymousClass1.L$0 = nm0Var;
                anonymousClass1.L$1 = priorityItem3;
                anonymousClass1.L$2 = ng1Var3;
                anonymousClass1.label = 1;
                if (ng1Var3.c((Object) null, anonymousClass1) != objF) {
                    nm0Var2 = nm0Var;
                    priorityItem2 = priorityItem3;
                }
                return objF;
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    PriorityItem priorityItem4 = (PriorityItem) anonymousClass1.L$1;
                    nm0Var3 = (nm0) anonymousClass1.L$0;
                    n32.b(obj);
                    r102 = priorityItem4;
                    l32.a aVar2 = l32.b;
                    anonymousClass1.L$0 = r102;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    i = r102;
                    if (nm0Var3.invoke(anonymousClass1) == objF) {
                        return objF;
                    }
                    objB = l32.b(j03.a);
                    r10 = i;
                    if (!this.sessionRepository.getFeatureFlags().getUseTryCatchInDownloadQueue()) {
                    }
                    ng1Var = this.mutex;
                    anonymousClass1.L$0 = r10;
                    anonymousClass1.L$1 = ng1Var;
                    anonymousClass1.label = 4;
                    if (ng1Var.c((Object) null, anonymousClass1) != objF) {
                    }
                    return objF;
                }
                if (i3 != 3) {
                    if (i3 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1Var2 = (ng1) anonymousClass1.L$1;
                    priorityItem = (PriorityItem) anonymousClass1.L$0;
                    n32.b(obj);
                    try {
                        this.queue.remove(priorityItem);
                        this.nextTurn.setValue(this.queue.peek());
                        j03 j03Var = j03.a;
                        ng1Var2.b((Object) null);
                        return j03.a;
                    } finally {
                    }
                }
                ?? r103 = (PriorityItem) anonymousClass1.L$0;
                n32.b(obj);
                i = r103;
                objB = l32.b(j03.a);
                r10 = i;
                if (!this.sessionRepository.getFeatureFlags().getUseTryCatchInDownloadQueue()) {
                    n32.b(objB);
                }
                ng1Var = this.mutex;
                anonymousClass1.L$0 = r10;
                anonymousClass1.L$1 = ng1Var;
                anonymousClass1.label = 4;
                if (ng1Var.c((Object) null, anonymousClass1) != objF) {
                    priorityItem = r10;
                    ng1Var2 = ng1Var;
                    this.queue.remove(priorityItem);
                    this.nextTurn.setValue(this.queue.peek());
                    j03 j03Var2 = j03.a;
                    ng1Var2.b((Object) null);
                    return j03.a;
                }
                return objF;
            }
            ng1Var3 = (ng1) anonymousClass1.L$2;
            priorityItem2 = (PriorityItem) anonymousClass1.L$1;
            nm0Var2 = (nm0) anonymousClass1.L$0;
            n32.b(obj);
            this.queue.offer(priorityItem2);
            this.nextTurn.setValue(this.queue.peek());
            j03 j03Var3 = j03.a;
            ng1Var3.b((Object) null);
            mg1 mg1Var = this.nextTurn;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(priorityItem2, null);
            anonymousClass1.L$0 = nm0Var2;
            anonymousClass1.L$1 = priorityItem2;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 2;
            if (rh0.s(mg1Var, anonymousClass3, anonymousClass1) != objF) {
                r102 = priorityItem2;
                nm0Var3 = nm0Var2;
                l32.a aVar22 = l32.b;
                anonymousClass1.L$0 = r102;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                i = r102;
                if (nm0Var3.invoke(anonymousClass1) == objF) {
                }
                objB = l32.b(j03.a);
                r10 = i;
                if (!this.sessionRepository.getFeatureFlags().getUseTryCatchInDownloadQueue()) {
                }
                ng1Var = this.mutex;
                anonymousClass1.L$0 = r10;
                anonymousClass1.L$1 = ng1Var;
                anonymousClass1.label = 4;
                if (ng1Var.c((Object) null, anonymousClass1) != objF) {
                }
            }
            return objF;
        } finally {
        }
    }
}
