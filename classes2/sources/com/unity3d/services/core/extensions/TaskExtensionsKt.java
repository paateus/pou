package com.unity3d.services.core.extensions;

import com.unity3d.services.core.log.DeviceLog;
import defpackage.bn0;
import defpackage.d12;
import defpackage.fn;
import defpackage.l32;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.t50;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class TaskExtensionsKt {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.core.extensions.TaskExtensionsKt", f = "TaskExtensions.kt", l = {17, 30}, m = "withRetry")
    /* renamed from: com.unity3d.services.core.extensions.TaskExtensionsKt$withRetry$1, reason: invalid class name */
    public static final class AnonymousClass1<T> extends s10 {
        double D$0;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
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
            return TaskExtensionsKt.withRetry(0L, 0, 0.0d, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0122 -> B:45:0x012a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0141 -> B:49:0x014e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object withRetry(long j, int i, double d, Exception exc, bn0 bn0Var, r10 r10Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        long j2;
        double d2;
        bn0 bn0Var2;
        d12 d12Var;
        AnonymousClass1 anonymousClass12;
        int i2;
        int i3;
        Exception exc2;
        Exception exc3;
        bn0 bn0Var3;
        d12 d12Var2;
        long j3;
        int i4;
        double d3;
        int i5;
        int i6;
        Throwable th;
        Object objB;
        int i7;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i8 = anonymousClass1.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i8 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objInvoke = anonymousClass1.result;
        Object objF = xz0.f();
        int i9 = anonymousClass1.label;
        Object obj = null;
        int i10 = 2;
        int i11 = 1;
        if (i9 == 0) {
            n32.b(objInvoke);
            d12 d12Var3 = new d12();
            j2 = j;
            d12Var3.a = j2;
            d2 = d;
            bn0Var2 = bn0Var;
            d12Var = d12Var3;
            anonymousClass12 = anonymousClass1;
            i2 = 0;
            i3 = i;
            exc2 = exc;
            if (i2 >= i3) {
            }
        } else if (i9 == 1) {
            i6 = anonymousClass1.I$2;
            i5 = anonymousClass1.I$1;
            d3 = anonymousClass1.D$0;
            i4 = anonymousClass1.I$0;
            j3 = anonymousClass1.J$0;
            d12Var2 = (d12) anonymousClass1.L$2;
            bn0Var3 = (bn0) anonymousClass1.L$1;
            exc3 = (Exception) anonymousClass1.L$0;
            try {
                n32.b(objInvoke);
            } catch (Throwable th2) {
                th = th2;
                l32.a aVar = l32.b;
                objB = l32.b(n32.a(th));
                int i12 = i5;
                int i13 = i6;
                i7 = i12;
                if (l32.h(objB)) {
                }
            }
            objB = l32.b(objInvoke);
            int i122 = i5;
            int i132 = i6;
            i7 = i122;
            if (l32.h(objB)) {
            }
        } else {
            if (i9 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i7 = anonymousClass1.I$1;
            double d4 = anonymousClass1.D$0;
            int i14 = anonymousClass1.I$0;
            long j4 = anonymousClass1.J$0;
            d12 d12Var4 = (d12) anonymousClass1.L$2;
            bn0 bn0Var4 = (bn0) anonymousClass1.L$1;
            Exception exc4 = (Exception) anonymousClass1.L$0;
            n32.b(objInvoke);
            Object obj2 = null;
            int i15 = 1;
            d12Var4.a = (long) (j4 * d4);
            d12 d12Var5 = d12Var4;
            anonymousClass12 = anonymousClass1;
            i3 = i14;
            bn0 bn0Var5 = bn0Var4;
            d12Var2 = d12Var5;
            bn0Var2 = bn0Var5;
            d2 = d4;
            j2 = j4;
            int i16 = i7 + 1;
            i11 = i15;
            obj = obj2;
            exc2 = exc4;
            i10 = 2;
            d12Var = d12Var2;
            i2 = i16;
            if (i2 >= i3) {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    exc3 = exc2;
                    i6 = i2;
                    d12Var2 = d12Var;
                    bn0Var3 = bn0Var2;
                    i4 = i3;
                    anonymousClass1 = anonymousClass12;
                    j3 = j2;
                    d3 = d2;
                    i5 = i6;
                    l32.a aVar2 = l32.b;
                    objB = l32.b(n32.a(th));
                    int i1222 = i5;
                    int i1322 = i6;
                    i7 = i1222;
                    if (l32.h(objB)) {
                    }
                }
                l32.a aVar3 = l32.b;
                Integer numC = fn.c(i2);
                anonymousClass12.L$0 = exc2;
                anonymousClass12.L$1 = bn0Var2;
                anonymousClass12.L$2 = d12Var;
                anonymousClass12.J$0 = j2;
                anonymousClass12.I$0 = i3;
                anonymousClass12.D$0 = d2;
                anonymousClass12.I$1 = i2;
                anonymousClass12.I$2 = i2;
                anonymousClass12.label = i11;
                objInvoke = bn0Var2.invoke(numC, anonymousClass12);
                if (objInvoke != objF) {
                    exc3 = exc2;
                    i6 = i2;
                    d12Var2 = d12Var;
                    bn0Var3 = bn0Var2;
                    i4 = i3;
                    anonymousClass1 = anonymousClass12;
                    j3 = j2;
                    d3 = d2;
                    i5 = i6;
                    objB = l32.b(objInvoke);
                    int i12222 = i5;
                    int i13222 = i6;
                    i7 = i12222;
                    if (l32.h(objB)) {
                        n32.b(objB);
                        return objB;
                    }
                    if (l32.g(objB)) {
                        Throwable thE = l32.e(objB);
                        obj2 = obj;
                        if (thE instanceof AbortRetryException) {
                            throw thE;
                        }
                        if (i13222 + i11 == i4) {
                            throw exc3;
                        }
                        StringBuilder sb = new StringBuilder("Unity Ads init: retrying in ");
                        int i17 = i11;
                        sb.append(d12Var2.a);
                        sb.append(" milliseconds");
                        DeviceLog.debug(sb.toString());
                        long j5 = d12Var2.a;
                        anonymousClass1.L$0 = exc3;
                        anonymousClass1.L$1 = bn0Var3;
                        anonymousClass1.L$2 = d12Var2;
                        anonymousClass1.J$0 = j3;
                        anonymousClass1.I$0 = i4;
                        anonymousClass1.D$0 = d3;
                        anonymousClass1.I$1 = i7;
                        anonymousClass1.label = i10;
                        if (t50.a(j5, anonymousClass1) != objF) {
                            i15 = i17;
                            d4 = d3;
                            i14 = i4;
                            j4 = j3;
                            d12Var4 = d12Var2;
                            bn0Var4 = bn0Var3;
                            exc4 = exc3;
                            d12Var4.a = (long) (j4 * d4);
                            d12 d12Var52 = d12Var4;
                            anonymousClass12 = anonymousClass1;
                            i3 = i14;
                            bn0 bn0Var52 = bn0Var4;
                            d12Var2 = d12Var52;
                            bn0Var2 = bn0Var52;
                            d2 = d4;
                            j2 = j4;
                            int i162 = i7 + 1;
                            i11 = i15;
                            obj = obj2;
                            exc2 = exc4;
                            i10 = 2;
                            d12Var = d12Var2;
                            i2 = i162;
                            if (i2 >= i3) {
                                Object obj3 = obj;
                                t72.a("Unknown exception from withRetry");
                                return obj3;
                            }
                        }
                    } else {
                        obj2 = obj;
                        i15 = i11;
                        anonymousClass12 = anonymousClass1;
                        i3 = i4;
                        d2 = d3;
                        j2 = j3;
                        bn0Var2 = bn0Var3;
                        exc4 = exc3;
                        int i1622 = i7 + 1;
                        i11 = i15;
                        obj = obj2;
                        exc2 = exc4;
                        i10 = 2;
                        d12Var = d12Var2;
                        i2 = i1622;
                        if (i2 >= i3) {
                        }
                    }
                }
                return objF;
            }
        }
    }

    public static /* synthetic */ Object withRetry$default(long j, int i, double d, Exception exc, bn0 bn0Var, r10 r10Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = 5000;
        }
        if ((i2 & 2) != 0) {
            i = 6;
        }
        if ((i2 & 4) != 0) {
            d = 2.0d;
        }
        int i3 = i;
        return withRetry(j, i3, d, exc, bn0Var, r10Var);
    }
}
