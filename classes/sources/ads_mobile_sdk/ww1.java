package ads_mobile_sdk;

import ads_mobile_sdk.ao;
import ads_mobile_sdk.du;
import ads_mobile_sdk.gu1;
import ads_mobile_sdk.np1;
import ads_mobile_sdk.u24;
import ads_mobile_sdk.yh1;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.gz3;
import defpackage.lc4;
import defpackage.o64;
import defpackage.um3;
import defpackage.v44;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class ww1<T> implements vc {
    private static final int[] q = new int[0];
    private static final Unsafe r = hw3.c();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final eo e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final int[] i;
    private final int j;
    private final int k;
    private final um3 l;
    private final defpackage.w04 m;
    private final yv3<?, ?> n;
    private final u5 o;
    private final fc p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[u24.a.values().length];
            a = iArr;
            try {
                iArr[u24.a.j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[u24.a.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[u24.a.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[u24.a.i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[u24.a.q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[u24.a.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[u24.a.r.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[u24.a.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[u24.a.p.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[u24.a.g.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[u24.a.o.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[u24.a.e.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[u24.a.f.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[u24.a.m.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[u24.a.s.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[u24.a.t.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[u24.a.k.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private ww1(int[] iArr, Object[] objArr, int i, int i2, eo eoVar, boolean z, int[] iArr2, int i3, int i4, um3 um3Var, defpackage.w04 w04Var, yv3<?, ?> yv3Var, u5 u5Var, fc fcVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = eoVar instanceof vz0;
        this.f = u5Var != null && u5Var.h(eoVar);
        this.h = z;
        this.i = iArr2;
        this.j = i3;
        this.k = i4;
        this.l = um3Var;
        this.m = w04Var;
        this.n = yv3Var;
        this.o = u5Var;
        this.e = eoVar;
        this.p = fcVar;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private <UT, UB, ET extends ads_mobile_sdk.qr0.b> void a(ads_mobile_sdk.yv3<UT, UB> r18, ads_mobile_sdk.u5 r19, T r20, ads_mobile_sdk.ny r21, ads_mobile_sdk.er0 r22) {
        /*
            Method dump skipped, instructions count: 2036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ww1.a(ads_mobile_sdk.yv3, ads_mobile_sdk.u5, java.lang.Object, ads_mobile_sdk.ny, ads_mobile_sdk.er0):void");
    }

    private void e(T t, T t2, int i) {
        int iL = l(i);
        long jH = h(iL);
        int iG = g(i);
        switch (k(iL)) {
            case 0:
                if (a((ww1<T>) t2, i)) {
                    hw3.a(t, jH, hw3.f(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 1:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.g(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 2:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.i(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 3:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.i(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 4:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.h(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 5:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.i(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 6:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.h(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 7:
                if (a((ww1<T>) t2, i)) {
                    hw3.a(t, jH, hw3.a(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 8:
                if (a((ww1<T>) t2, i)) {
                    hw3.a(t, jH, hw3.j(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 9:
                c(t, t2, i);
                break;
            case 10:
                if (a((ww1<T>) t2, i)) {
                    hw3.a(t, jH, hw3.j(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 11:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.h(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 12:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.h(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 13:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.h(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 14:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.i(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 15:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.h(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 16:
                if (a((ww1<T>) t2, i)) {
                    hw3.a((Object) t, jH, hw3.i(t2, jH));
                    c((ww1<T>) t, i);
                    break;
                }
                break;
            case 17:
                c(t, t2, i);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.m.b(t, t2, jH);
                break;
            case 50:
                ma3.a(this.p, t, t2, jH);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (c((ww1<T>) t2, iG, i)) {
                    hw3.a(t, jH, hw3.j(t2, jH));
                    e((ww1<T>) t, iG, i);
                    break;
                }
                break;
            case 60:
                d(t, t2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (c((ww1<T>) t2, iG, i)) {
                    hw3.a(t, jH, hw3.j(t2, jH));
                    e((ww1<T>) t, iG, i);
                    break;
                }
                break;
            case 68:
                d(t, t2, i);
                break;
        }
    }

    public static zv3 f(Object obj) {
        vz0 vz0Var = (vz0) obj;
        zv3 zv3Var = vz0Var.b;
        if (zv3Var != zv3.b()) {
            return zv3Var;
        }
        zv3 zv3VarF = zv3.f();
        vz0Var.b = zv3VarF;
        return zv3VarF;
    }

    private static boolean g(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof vz0) {
            return ((vz0) obj).p();
        }
        return true;
    }

    private static <T> long h(T t, long j) {
        return ((Long) hw3.j(t, j)).longValue();
    }

    private int i(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return b(i, 0);
    }

    private int j(int i) {
        return this.a[i + 2];
    }

    private static int k(int i) {
        return (i & 267386880) >>> 20;
    }

    private int l(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // ads_mobile_sdk.vc
    public int b(T t) {
        int i;
        int iA;
        int iA2;
        int iD;
        int iH;
        int i2;
        int i3;
        ww1<T> ww1Var = this;
        T t2 = t;
        Unsafe unsafe = r;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (i5 < ww1Var.a.length) {
            int iL = ww1Var.l(i5);
            int iK = k(iL);
            int iG = ww1Var.g(i5);
            int i9 = ww1Var.a[i5 + 2];
            int i10 = i9 & i4;
            if (iK <= 17) {
                if (i10 != i8) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(t2, i10);
                    i8 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = i7;
            long jH = h(iL);
            if (iK < rr0.O.e() || iK > rr0.b0.e()) {
                i10 = 0;
            }
            switch (iK) {
                case 0:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.a(iG, 0.0d);
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 1:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.a(iG, 0.0f);
                        ww1Var = this;
                        t2 = t;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 2:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.b(iG, unsafe.getLong(t2, jH));
                        ww1Var = this;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    i7 = i11;
                    break;
                case 3:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.e(iG, unsafe.getLong(t2, jH));
                        ww1Var = this;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    i7 = i11;
                    break;
                case 4:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.c(iG, unsafe.getInt(t2, jH));
                        ww1Var = this;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    i7 = i11;
                    break;
                case 5:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.a(iG, 0L);
                        ww1Var = this;
                        t2 = t;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 6:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.b(iG, 0);
                        ww1Var = this;
                        t2 = t;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 7:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.a(iG, true);
                        ww1Var = this;
                        t2 = t;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 8:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        Object object = unsafe.getObject(t2, jH);
                        iA = object instanceof du ? oy.a(iG, (du) object) : oy.a(iG, (String) object);
                        ww1Var = this;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    i7 = i11;
                    break;
                case 9:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA2 = ma3.a(iG, unsafe.getObject(t2, jH), ww1Var.c(i5));
                        i3 = i11;
                        i11 = iA2;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 10:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.a(iG, (du) unsafe.getObject(t2, jH));
                        ww1Var = this;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    i7 = i11;
                    break;
                case 11:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.f(iG, unsafe.getInt(t2, jH));
                        ww1Var = this;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    i7 = i11;
                    break;
                case 12:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.a(iG, unsafe.getInt(t2, jH));
                        ww1Var = this;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    i7 = i11;
                    break;
                case 13:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.d(iG, 0);
                        ww1Var = this;
                        t2 = t;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 14:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.c(iG, 0L);
                        ww1Var = this;
                        t2 = t;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 15:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.e(iG, unsafe.getInt(t2, jH));
                        ww1Var = this;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    i7 = i11;
                    break;
                case 16:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA = oy.d(iG, unsafe.getLong(t2, jH));
                        ww1Var = this;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    ww1Var = this;
                    i7 = i11;
                    break;
                case 17:
                    if (ww1Var.a((ww1<T>) t2, i5, i8, i6, i)) {
                        iA2 = ma3.a(iG, (eo) unsafe.getObject(t2, jH), ww1Var.c(i5));
                        i3 = i11;
                        i11 = iA2;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 18:
                    iA2 = ma3.d(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 19:
                    iA2 = ma3.c(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 20:
                    iA2 = ma3.f(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 21:
                    iA2 = ma3.j(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 22:
                    iA2 = ma3.e(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 23:
                    iA2 = ma3.d(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 24:
                    iA2 = ma3.c(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 25:
                    iA2 = ma3.a(iG, (List<?>) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 26:
                    iA2 = ma3.b(iG, (List) unsafe.getObject(t2, jH));
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 27:
                    iA2 = ma3.b(iG, (List<?>) unsafe.getObject(t2, jH), ww1Var.c(i5));
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 28:
                    iA2 = ma3.a(iG, (List<du>) unsafe.getObject(t2, jH));
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 29:
                    iA2 = ma3.i(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 30:
                    iA2 = ma3.b(iG, (List<Integer>) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 31:
                    iA2 = ma3.c(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 32:
                    iA2 = ma3.d(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 33:
                    iA2 = ma3.g(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 34:
                    iA2 = ma3.h(iG, (List) unsafe.getObject(t2, jH), false);
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 35:
                    iD = ma3.d((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 36:
                    iD = ma3.c((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 37:
                    iD = ma3.f((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 38:
                    iD = ma3.j((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 39:
                    iD = ma3.e((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 40:
                    iD = ma3.d((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 41:
                    iD = ma3.c((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 42:
                    iD = ma3.a((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 43:
                    iD = ma3.i((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 44:
                    iD = ma3.b((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 45:
                    iD = ma3.c((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 46:
                    iD = ma3.d((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 47:
                    iD = ma3.g((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 48:
                    iD = ma3.h((List) unsafe.getObject(t2, jH));
                    if (iD > 0) {
                        if (ww1Var.h) {
                            unsafe.putInt(t2, i10, iD);
                        }
                        iH = oy.h(iG);
                        i2 = oy.i(iD);
                        iA = iD + i2 + iH;
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 49:
                    iA2 = ma3.a(iG, (List<eo>) unsafe.getObject(t2, jH), ww1Var.c(i5));
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 50:
                    iA2 = ww1Var.p.a(iG, unsafe.getObject(t2, jH), ww1Var.b(i5));
                    i3 = i11;
                    i11 = iA2;
                    i7 = i3 + i11;
                    break;
                case 51:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.a(iG, 0.0d);
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 52:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.a(iG, 0.0f);
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 53:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.b(iG, h(t2, jH));
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 54:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.e(iG, h(t2, jH));
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 55:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.c(iG, g(t2, jH));
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 56:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.a(iG, 0L);
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 57:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.b(iG, 0);
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 58:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.a(iG, true);
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 59:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        Object object2 = unsafe.getObject(t2, jH);
                        iA = object2 instanceof du ? oy.a(iG, (du) object2) : oy.a(iG, (String) object2);
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 60:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA2 = ma3.a(iG, unsafe.getObject(t2, jH), ww1Var.c(i5));
                        i3 = i11;
                        i11 = iA2;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 61:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.a(iG, (du) unsafe.getObject(t2, jH));
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 62:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.f(iG, g(t2, jH));
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 63:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.a(iG, g(t2, jH));
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 64:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.d(iG, 0);
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 65:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.c(iG, 0L);
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 66:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.e(iG, g(t2, jH));
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 67:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA = oy.d(iG, h(t2, jH));
                        i3 = iA;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                case 68:
                    if (ww1Var.c((ww1<T>) t2, iG, i5)) {
                        iA2 = ma3.a(iG, (eo) unsafe.getObject(t2, jH), ww1Var.c(i5));
                        i3 = i11;
                        i11 = iA2;
                        i7 = i3 + i11;
                        break;
                    }
                    i7 = i11;
                    break;
                default:
                    i7 = i11;
                    break;
            }
            i5 += 3;
            i4 = 1048575;
        }
        int iA3 = i7 + ww1Var.a(ww1Var.n, (yv3) t2);
        return ww1Var.f ? iA3 + ww1Var.o.b(t2).b() : iA3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    @Override // ads_mobile_sdk.vc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(T t) {
        if (g(t)) {
            if (t instanceof vz0) {
                vz0 vz0Var = (vz0) t;
                vz0Var.f();
                vz0Var.e();
                vz0Var.r();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iL = l(i);
                long jH = h(iL);
                int iK = k(iL);
                if (iK != 9) {
                    if (iK != 60 && iK != 68) {
                        switch (iK) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.m.c(t, jH);
                                break;
                            case 50:
                                Unsafe unsafe = r;
                                Object object = unsafe.getObject(t, jH);
                                if (object != null) {
                                    unsafe.putObject(t, jH, this.p.f(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (c((ww1<T>) t, g(i), i)) {
                        c(i).c(r.getObject(t, jH));
                    }
                } else if (a((ww1<T>) t, i)) {
                    c(i).c(r.getObject(t, jH));
                }
            }
            this.n.e(t);
            if (this.f) {
                this.o.j(t);
            }
        }
    }

    @Override // ads_mobile_sdk.vc
    public int d(T t) {
        int i;
        int iA;
        int i2;
        int length = this.a.length;
        int iHashCode = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iL = l(i3);
            int iK = k(iL);
            if (iK <= 50 || iK >= 69) {
                long jH = h(iL);
                int iH = 37;
                switch (iK) {
                    case 0:
                        i = iHashCode * 53;
                        iA = yh1.a(Double.doubleToLongBits(hw3.f(t, jH)));
                        iHashCode = iA + i;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iA = Float.floatToIntBits(hw3.g(t, jH));
                        iHashCode = iA + i;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        iA = yh1.a(hw3.i(t, jH));
                        iHashCode = iA + i;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        iA = yh1.a(hw3.i(t, jH));
                        iHashCode = iA + i;
                        break;
                    case 4:
                        i2 = iHashCode * 53;
                        iH = hw3.h(t, jH);
                        iHashCode = i2 + iH;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        iA = yh1.a(hw3.i(t, jH));
                        iHashCode = iA + i;
                        break;
                    case 6:
                        i2 = iHashCode * 53;
                        iH = hw3.h(t, jH);
                        iHashCode = i2 + iH;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        iA = yh1.a(hw3.a(t, jH));
                        iHashCode = iA + i;
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iA = ((String) hw3.j(t, jH)).hashCode();
                        iHashCode = iA + i;
                        break;
                    case 9:
                        Object objJ = hw3.j(t, jH);
                        if (objJ != null) {
                            iH = objJ.hashCode();
                        }
                        i2 = iHashCode * 53;
                        iHashCode = i2 + iH;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iA = hw3.j(t, jH).hashCode();
                        iHashCode = iA + i;
                        break;
                    case 11:
                        i2 = iHashCode * 53;
                        iH = hw3.h(t, jH);
                        iHashCode = i2 + iH;
                        break;
                    case 12:
                        i2 = iHashCode * 53;
                        iH = hw3.h(t, jH);
                        iHashCode = i2 + iH;
                        break;
                    case 13:
                        i2 = iHashCode * 53;
                        iH = hw3.h(t, jH);
                        iHashCode = i2 + iH;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        iA = yh1.a(hw3.i(t, jH));
                        iHashCode = iA + i;
                        break;
                    case 15:
                        i2 = iHashCode * 53;
                        iH = hw3.h(t, jH);
                        iHashCode = i2 + iH;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        iA = yh1.a(hw3.i(t, jH));
                        iHashCode = iA + i;
                        break;
                    case 17:
                        Object objJ2 = hw3.j(t, jH);
                        if (objJ2 != null) {
                            iH = objJ2.hashCode();
                        }
                        i2 = iHashCode * 53;
                        iHashCode = i2 + iH;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i = iHashCode * 53;
                        iA = hw3.j(t, jH).hashCode();
                        iHashCode = iA + i;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iA = hw3.j(t, jH).hashCode();
                        iHashCode = iA + i;
                        break;
                }
            }
        }
        int i4 = this.k;
        while (true) {
            int[] iArr = this.i;
            if (i4 >= iArr.length) {
                int iHashCode2 = this.n.b(t).hashCode() + (iHashCode * 53);
                return this.f ? (iHashCode2 * 53) + this.o.b(t).hashCode() : iHashCode2;
            }
            int i5 = iArr[i4];
            if (!c((ww1<T>) t, 0, i5)) {
                iHashCode = hw3.j(t, h(l(i5))).hashCode() + (iHashCode * 53);
            }
            i4++;
        }
    }

    private static long h(int i) {
        return i & 1048575;
    }

    private static boolean f(int i) {
        return (i & 268435456) != 0;
    }

    private int g(int i) {
        return this.a[i];
    }

    private static <T> float f(T t, long j) {
        return ((Float) hw3.j(t, j)).floatValue();
    }

    private static <T> int g(T t, long j) {
        return ((Integer) hw3.j(t, j)).intValue();
    }

    private vc c(int i) {
        int i2 = (i / 3) * 2;
        vc vcVar = (vc) this.b[i2];
        if (vcVar != null) {
            return vcVar;
        }
        vc vcVarB = aw2.a().b((Class) this.b[i2 + 1]);
        this.b[i2] = vcVarB;
        return vcVarB;
    }

    private boolean c(T t, int i, int i2) {
        return hw3.h(t, (long) (j(i2) & 1048575)) == i;
    }

    private static <T> float c(T t, long j) {
        return hw3.g(t, j);
    }

    private void c(T t, T t2, int i) {
        if (a((ww1<T>) t2, i)) {
            long jH = h(l(i));
            Unsafe unsafe = r;
            Object object = unsafe.getObject(t2, jH);
            if (object != null) {
                vc vcVarC = c(i);
                if (!a((ww1<T>) t, i)) {
                    if (!g(object)) {
                        unsafe.putObject(t, jH, object);
                    } else {
                        Object objA = vcVarC.a();
                        vcVarC.a(objA, object);
                        unsafe.putObject(t, jH, objA);
                    }
                    c((ww1<T>) t, i);
                    return;
                }
                Object object2 = unsafe.getObject(t, jH);
                if (!g(object2)) {
                    Object objA2 = vcVarC.a();
                    vcVarC.a(objA2, object2);
                    unsafe.putObject(t, jH, objA2);
                    object2 = objA2;
                }
                vcVarC.a(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + g(i) + " is present but null: " + String.valueOf(t2));
        }
    }

    private void c(T t, int i) {
        int iJ = j(i);
        long j = 1048575 & iJ;
        if (j == 1048575) {
            return;
        }
        hw3.a((Object) t, j, (1 << (iJ >>> 20)) | hw3.h(t, j));
    }

    private boolean a(T t, T t2, int i) {
        return a((ww1<T>) t, i) == a((ww1<T>) t2, i);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x009d. Please report as an issue. */
    public int a(T t, byte[] bArr, int i, int i2, int i3, ao.a aVar) {
        T t2;
        int i4;
        int i5;
        Unsafe unsafe;
        ww1<T> ww1Var;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ao.a aVar2;
        int i13;
        int i14;
        T t3;
        int iA;
        long j;
        ao.a aVar3;
        int i15;
        Unsafe unsafe2;
        int i16;
        int iE;
        Unsafe unsafe3;
        int iE2;
        ao.a aVar4;
        T t4;
        byte[] bArr2;
        int i17;
        byte[] bArr3;
        int i18;
        ao.a aVar5;
        int i19;
        int i20;
        int i21;
        int iA2;
        ww1<T> ww1Var2 = this;
        T t5 = t;
        byte[] bArr4 = bArr;
        int i22 = i2;
        ao.a aVar6 = aVar;
        e(t5);
        Unsafe unsafe4 = r;
        int i23 = -1;
        int iA3 = i;
        int i24 = -1;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 1048575;
        while (true) {
            if (iA3 < i22) {
                int iA4 = iA3 + 1;
                int i29 = bArr4[iA3];
                if (i29 < 0) {
                    iA4 = ao.a(i29, bArr4, iA4, aVar6);
                    i29 = aVar6.a;
                }
                int i30 = iA4;
                int i31 = i29;
                int i32 = i31 >>> 3;
                int i33 = i31 & 7;
                if (i32 > i24) {
                    i7 = ww1Var2.a(i32, i25 / 3);
                } else {
                    i7 = ww1Var2.i(i32);
                }
                if (i7 == i23) {
                    i8 = i30;
                    i5 = i28;
                    unsafe = unsafe4;
                    i9 = i23;
                    i10 = i32;
                    i11 = 0;
                    ww1Var = ww1Var2;
                    i12 = i31;
                    aVar2 = aVar;
                } else {
                    int i34 = ww1Var2.a[i7 + 1];
                    int i35 = i23;
                    int iK = k(i34);
                    long jH = h(i34);
                    if (iK <= 17) {
                        int i36 = ww1Var2.a[i7 + 2];
                        int i37 = 1 << (i36 >>> 20);
                        i13 = i36 & 1048575;
                        if (i13 != i28) {
                            i10 = i32;
                            j = jH;
                            if (i28 != 1048575) {
                                unsafe4.putInt(t5, i28, i26);
                            }
                            i26 = i13 == 1048575 ? 0 : unsafe4.getInt(t5, i13);
                        } else {
                            j = jH;
                            i10 = i32;
                            i13 = i28;
                        }
                        switch (iK) {
                            case 0:
                                aVar3 = aVar;
                                i15 = i7;
                                unsafe2 = unsafe4;
                                i16 = i30;
                                long j2 = j;
                                if (i33 == 1) {
                                    hw3.a(t5, j2, ao.a(bArr, i16));
                                    iE = i16 + 8;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                }
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                            case 1:
                                aVar3 = aVar;
                                i15 = i7;
                                unsafe2 = unsafe4;
                                i16 = i30;
                                long j3 = j;
                                if (i33 == 5) {
                                    hw3.a((Object) t5, j3, ao.d(bArr, i16));
                                    iE = i16 + 4;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                }
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                            case 2:
                            case 3:
                                aVar3 = aVar;
                                i15 = i7;
                                unsafe3 = unsafe4;
                                i16 = i30;
                                long j4 = j;
                                if (i33 == 0) {
                                    iE2 = ao.e(bArr, i16, aVar3);
                                    T t6 = t5;
                                    unsafe3.putLong(t6, j4, aVar3.b);
                                    unsafe2 = unsafe3;
                                    t5 = t6;
                                    iE = iE2;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                }
                                unsafe2 = unsafe3;
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                            case 4:
                            case 11:
                                aVar3 = aVar;
                                i15 = i7;
                                unsafe3 = unsafe4;
                                i16 = i30;
                                long j5 = j;
                                if (i33 == 0) {
                                    int iD = ao.d(bArr, i16, aVar3);
                                    unsafe3.putInt(t5, j5, aVar3.a);
                                    unsafe2 = unsafe3;
                                    iE = iD;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                }
                                unsafe2 = unsafe3;
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                            case 5:
                            case 14:
                                T t7 = t5;
                                i15 = i7;
                                i16 = i30;
                                long j6 = j;
                                if (i33 == 1) {
                                    Unsafe unsafe5 = unsafe4;
                                    unsafe5.putLong(t7, j6, ao.c(bArr, i16));
                                    t5 = t7;
                                    unsafe2 = unsafe5;
                                    iE = i16 + 8;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                } else {
                                    unsafe3 = unsafe4;
                                    aVar3 = aVar;
                                    unsafe2 = unsafe3;
                                    ww1Var = ww1Var2;
                                    unsafe = unsafe2;
                                    i5 = i13;
                                    i12 = i31;
                                    i8 = i16;
                                    i9 = i35;
                                    aVar2 = aVar3;
                                    i11 = i15;
                                    break;
                                }
                            case 6:
                            case 13:
                                aVar4 = aVar;
                                t4 = t5;
                                i15 = i7;
                                i16 = i30;
                                long j7 = j;
                                bArr2 = bArr;
                                if (i33 == 5) {
                                    unsafe4.putInt(t4, j7, ao.b(bArr2, i16));
                                    iE = i16 + 4;
                                    t5 = t4;
                                    unsafe2 = unsafe4;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                } else {
                                    aVar3 = aVar4;
                                    unsafe2 = unsafe4;
                                    ww1Var = ww1Var2;
                                    unsafe = unsafe2;
                                    i5 = i13;
                                    i12 = i31;
                                    i8 = i16;
                                    i9 = i35;
                                    aVar2 = aVar3;
                                    i11 = i15;
                                    break;
                                }
                            case 7:
                                aVar4 = aVar;
                                t4 = t5;
                                i15 = i7;
                                i17 = i30;
                                long j8 = j;
                                bArr2 = bArr;
                                if (i33 == 0) {
                                    iE = ao.e(bArr2, i17, aVar4);
                                    hw3.a(t4, j8, aVar4.b != 0);
                                    t5 = t4;
                                    unsafe2 = unsafe4;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                }
                                aVar3 = aVar4;
                                unsafe2 = unsafe4;
                                i16 = i17;
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                            case 8:
                                aVar4 = aVar;
                                t4 = t5;
                                i15 = i7;
                                i17 = i30;
                                long j9 = j;
                                bArr2 = bArr;
                                if (i33 == 2) {
                                    if (d(i34)) {
                                        iE = ao.c(bArr2, i17, aVar4);
                                    } else {
                                        iE = ao.b(bArr2, i17, aVar4);
                                    }
                                    unsafe4.putObject(t4, j9, aVar4.c);
                                    t5 = t4;
                                    unsafe2 = unsafe4;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                }
                                aVar3 = aVar4;
                                unsafe2 = unsafe4;
                                i16 = i17;
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                            case 9:
                                i15 = i7;
                                Unsafe unsafe6 = unsafe4;
                                if (i33 == 2) {
                                    T t8 = t5;
                                    Object objB = ww1Var2.b((ww1<T>) t8, i15);
                                    t4 = t8;
                                    unsafe4 = unsafe6;
                                    iE = ao.a(objB, ww1Var2.c(i15), bArr, i30, i2, aVar);
                                    bArr2 = bArr;
                                    aVar4 = aVar;
                                    ww1Var2.a((ww1<T>) t4, i15, objB);
                                    t5 = t4;
                                    unsafe2 = unsafe4;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                } else {
                                    t4 = t5;
                                    bArr2 = bArr;
                                    unsafe4 = unsafe6;
                                    i17 = i30;
                                    aVar4 = aVar;
                                    aVar3 = aVar4;
                                    unsafe2 = unsafe4;
                                    i16 = i17;
                                    ww1Var = ww1Var2;
                                    unsafe = unsafe2;
                                    i5 = i13;
                                    i12 = i31;
                                    i8 = i16;
                                    i9 = i35;
                                    aVar2 = aVar3;
                                    i11 = i15;
                                    break;
                                }
                            case 10:
                                bArr3 = bArr;
                                i15 = i7;
                                unsafe3 = unsafe4;
                                i18 = i30;
                                long j10 = j;
                                aVar5 = aVar;
                                if (i33 == 2) {
                                    iA3 = ao.a(bArr3, i18, aVar5);
                                    unsafe3.putObject(t5, j10, aVar5.c);
                                    int i38 = iA3;
                                    unsafe2 = unsafe3;
                                    iE = i38;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                }
                                aVar3 = aVar5;
                                i16 = i18;
                                unsafe2 = unsafe3;
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                            case 12:
                                bArr3 = bArr;
                                i15 = i7;
                                unsafe3 = unsafe4;
                                i18 = i30;
                                long j11 = j;
                                aVar5 = aVar;
                                if (i33 == 0) {
                                    iA3 = ao.d(bArr3, i18, aVar5);
                                    int i39 = aVar5.a;
                                    yh1.b bVarA = ww1Var2.a(i15);
                                    if (e(i34) && bVarA != null && !bVarA.a(i39)) {
                                        f(t5).a(i31, Long.valueOf(i39));
                                        i14 = i2;
                                        ww1Var = ww1Var2;
                                        t3 = t5;
                                        unsafe = unsafe3;
                                        i11 = i15;
                                        i12 = i31;
                                        i9 = i35;
                                        bArr4 = bArr;
                                        i27 = i12;
                                        t5 = t3;
                                        i22 = i14;
                                        i25 = i11;
                                        ww1Var2 = ww1Var;
                                        i28 = i13;
                                        i23 = i9;
                                        i24 = i10;
                                        unsafe4 = unsafe;
                                        aVar6 = aVar;
                                    } else {
                                        unsafe3.putInt(t5, j11, i39);
                                        int i382 = iA3;
                                        unsafe2 = unsafe3;
                                        iE = i382;
                                        i14 = i2;
                                        ww1Var = ww1Var2;
                                        t3 = t5;
                                        unsafe = unsafe2;
                                        i26 |= i37;
                                        i11 = i15;
                                        i12 = i31;
                                        i9 = i35;
                                        iA3 = iE;
                                        bArr4 = bArr;
                                        i27 = i12;
                                        t5 = t3;
                                        i22 = i14;
                                        i25 = i11;
                                        ww1Var2 = ww1Var;
                                        i28 = i13;
                                        i23 = i9;
                                        i24 = i10;
                                        unsafe4 = unsafe;
                                        aVar6 = aVar;
                                        break;
                                    }
                                }
                                aVar3 = aVar5;
                                i16 = i18;
                                unsafe2 = unsafe3;
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                            case 15:
                                bArr3 = bArr;
                                i15 = i7;
                                unsafe3 = unsafe4;
                                i18 = i30;
                                long j12 = j;
                                aVar5 = aVar;
                                if (i33 == 0) {
                                    iA3 = ao.d(bArr3, i18, aVar5);
                                    unsafe3.putInt(t5, j12, my.b(aVar5.a));
                                    int i3822 = iA3;
                                    unsafe2 = unsafe3;
                                    iE = i3822;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                }
                                aVar3 = aVar5;
                                i16 = i18;
                                unsafe2 = unsafe3;
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                            case 16:
                                bArr3 = bArr;
                                i15 = i7;
                                i18 = i30;
                                if (i33 == 0) {
                                    iE2 = ao.e(bArr3, i18, aVar);
                                    T t9 = t5;
                                    Unsafe unsafe7 = unsafe4;
                                    unsafe7.putLong(t9, j, my.a(aVar.b));
                                    t5 = t9;
                                    unsafe2 = unsafe7;
                                    iE = iE2;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                } else {
                                    Unsafe unsafe8 = unsafe4;
                                    aVar5 = aVar;
                                    unsafe3 = unsafe8;
                                    aVar3 = aVar5;
                                    i16 = i18;
                                    unsafe2 = unsafe3;
                                    ww1Var = ww1Var2;
                                    unsafe = unsafe2;
                                    i5 = i13;
                                    i12 = i31;
                                    i8 = i16;
                                    i9 = i35;
                                    aVar2 = aVar3;
                                    i11 = i15;
                                    break;
                                }
                            case 17:
                                if (i33 == 3) {
                                    Object objB2 = ww1Var2.b((ww1<T>) t5, i7);
                                    i15 = i7;
                                    int iA5 = ao.a(objB2, ww1Var2.c(i7), bArr, i30, i2, (i10 << 3) | 4, aVar);
                                    ww1Var2.a((ww1<T>) t5, i15, objB2);
                                    iE = iA5;
                                    unsafe2 = unsafe4;
                                    i14 = i2;
                                    ww1Var = ww1Var2;
                                    t3 = t5;
                                    unsafe = unsafe2;
                                    i26 |= i37;
                                    i11 = i15;
                                    i12 = i31;
                                    i9 = i35;
                                    iA3 = iE;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    t5 = t3;
                                    i22 = i14;
                                    i25 = i11;
                                    ww1Var2 = ww1Var;
                                    i28 = i13;
                                    i23 = i9;
                                    i24 = i10;
                                    unsafe4 = unsafe;
                                    aVar6 = aVar;
                                    break;
                                } else {
                                    i15 = i7;
                                    aVar3 = aVar;
                                    unsafe2 = unsafe4;
                                    i16 = i30;
                                    ww1Var = ww1Var2;
                                    unsafe = unsafe2;
                                    i5 = i13;
                                    i12 = i31;
                                    i8 = i16;
                                    i9 = i35;
                                    aVar2 = aVar3;
                                    i11 = i15;
                                    break;
                                }
                            default:
                                aVar3 = aVar;
                                i15 = i7;
                                unsafe2 = unsafe4;
                                i16 = i30;
                                ww1Var = ww1Var2;
                                unsafe = unsafe2;
                                i5 = i13;
                                i12 = i31;
                                i8 = i16;
                                i9 = i35;
                                aVar2 = aVar3;
                                i11 = i15;
                                break;
                        }
                    } else {
                        i13 = i28;
                        i10 = i32;
                        i11 = i7;
                        Unsafe unsafe9 = unsafe4;
                        if (iK != 27) {
                            i20 = i30;
                            if (iK <= 49) {
                                unsafe = unsafe9;
                                i5 = i13;
                                i9 = i35;
                                i21 = i26;
                                iA2 = ww1Var2.a((ww1<T>) t, bArr, i20, i2, i31, i10, i33, i11, i34, iK, jH, aVar);
                                i19 = i31;
                                if (iA2 != i20) {
                                    aVar2 = aVar;
                                    iA3 = iA2;
                                    i12 = i19;
                                    ww1Var = this;
                                    t5 = t;
                                    bArr4 = bArr;
                                    i22 = i2;
                                    i25 = i11;
                                    aVar6 = aVar2;
                                    i28 = i5;
                                    i26 = i21;
                                    i23 = i9;
                                    i24 = i10;
                                    i27 = i12;
                                    ww1Var2 = ww1Var;
                                    unsafe4 = unsafe;
                                } else {
                                    aVar2 = aVar;
                                    i12 = i19;
                                    ww1Var = this;
                                    i8 = iA2;
                                    i26 = i21;
                                }
                            } else {
                                unsafe = unsafe9;
                                i5 = i13;
                                i9 = i35;
                                i19 = i31;
                                i21 = i26;
                                if (iK != 50) {
                                    aVar2 = aVar;
                                    iA2 = a((ww1<T>) t, bArr, i20, i2, i19, i10, i33, i34, iK, jH, i11, aVar2);
                                    ww1Var = this;
                                    i12 = i19;
                                    i11 = i11;
                                    if (iA2 != i20) {
                                        iA3 = iA2;
                                        t5 = t;
                                        bArr4 = bArr;
                                        i22 = i2;
                                        i25 = i11;
                                        aVar6 = aVar2;
                                        i28 = i5;
                                        i26 = i21;
                                        i23 = i9;
                                        i24 = i10;
                                        i27 = i12;
                                        ww1Var2 = ww1Var;
                                        unsafe4 = unsafe;
                                    } else {
                                        i8 = iA2;
                                        i26 = i21;
                                    }
                                } else if (i33 == 2) {
                                    iA2 = a((ww1<T>) t, bArr, i20, i2, i11, jH, aVar);
                                    i11 = i11;
                                    if (iA2 != i20) {
                                        aVar2 = aVar;
                                        iA3 = iA2;
                                        i12 = i19;
                                        ww1Var = this;
                                        t5 = t;
                                        bArr4 = bArr;
                                        i22 = i2;
                                        i25 = i11;
                                        aVar6 = aVar2;
                                        i28 = i5;
                                        i26 = i21;
                                        i23 = i9;
                                        i24 = i10;
                                        i27 = i12;
                                        ww1Var2 = ww1Var;
                                        unsafe4 = unsafe;
                                    } else {
                                        aVar2 = aVar;
                                        i12 = i19;
                                        ww1Var = this;
                                        i8 = iA2;
                                        i26 = i21;
                                    }
                                }
                            }
                        } else if (i33 == 2) {
                            yh1.f fVarA = (yh1.f) unsafe9.getObject(t5, jH);
                            if (!fVarA.b()) {
                                int size = fVarA.size();
                                fVarA = fVarA.a(size == 0 ? 10 : size * 2);
                                unsafe9.putObject(t5, jH, fVarA);
                            }
                            t3 = t;
                            i14 = i2;
                            iA3 = ao.b(ww1Var2.c(i11), i31, bArr, i30, i2, fVarA, aVar);
                            unsafe = unsafe9;
                            i9 = i35;
                            ww1Var = ww1Var2;
                            i12 = i31;
                            bArr4 = bArr;
                            i27 = i12;
                            t5 = t3;
                            i22 = i14;
                            i25 = i11;
                            ww1Var2 = ww1Var;
                            i28 = i13;
                            i23 = i9;
                            i24 = i10;
                            unsafe4 = unsafe;
                            aVar6 = aVar;
                        } else {
                            unsafe = unsafe9;
                            i5 = i13;
                            i19 = i31;
                            i20 = i30;
                            i9 = i35;
                            i21 = i26;
                        }
                        aVar2 = aVar;
                        i8 = i20;
                        i12 = i19;
                        i26 = i21;
                        ww1Var = this;
                    }
                }
                if (i12 != i3 || i3 == 0) {
                    if (ww1Var.f && aVar2.d != er0.a()) {
                        iA = ao.a(i12, bArr, i8, i2, t, ww1Var.e, ww1Var.n, aVar2);
                        t3 = t;
                        i14 = i2;
                    } else {
                        t3 = t;
                        iA = ao.a(i12, bArr, i8, i2, f(t3), aVar);
                        i14 = i2;
                    }
                    iA3 = iA;
                    i13 = i5;
                    bArr4 = bArr;
                    i27 = i12;
                    t5 = t3;
                    i22 = i14;
                    i25 = i11;
                    ww1Var2 = ww1Var;
                    i28 = i13;
                    i23 = i9;
                    i24 = i10;
                    unsafe4 = unsafe;
                    aVar6 = aVar;
                } else {
                    t2 = t;
                    i4 = i2;
                    i27 = i12;
                    i6 = i8;
                }
            } else {
                t2 = t5;
                i4 = i22;
                i5 = i28;
                unsafe = unsafe4;
                ww1Var = ww1Var2;
                i6 = iA3;
            }
        }
        int i40 = i5;
        if (i40 != 1048575) {
            unsafe.putInt(t2, i40, i26);
        }
        zv3 zv3Var = null;
        for (int i41 = ww1Var.j; i41 < ww1Var.k; i41++) {
            zv3Var = (zv3) ww1Var.a((Object) t2, ww1Var.i[i41], (int) zv3Var, (yv3<UT, int>) ww1Var.n, (Object) t);
        }
        T t10 = t2;
        ww1<T> ww1Var3 = ww1Var;
        if (zv3Var != null) {
            ww1Var3.n.b((Object) t10, (T) zv3Var);
        }
        if (i3 == 0) {
            if (i6 != i4) {
                throw np1.h();
            }
        } else if (i6 > i4 || i27 != i3) {
            throw np1.h();
        }
        return i6;
    }

    private static <T> boolean a(T t, long j) {
        return hw3.a(t, j);
    }

    private int a(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, ao.a aVar) throws np1 {
        Unsafe unsafe = r;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(ao.a(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(ao.d(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iE = ao.e(bArr, i, aVar);
                unsafe.putObject(t, j, Long.valueOf(aVar.b));
                unsafe.putInt(t, j2, i4);
                return iE;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iD = ao.d(bArr, i, aVar);
                unsafe.putObject(t, j, Integer.valueOf(aVar.a));
                unsafe.putInt(t, j2, i4);
                return iD;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(ao.c(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(ao.b(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iE2 = ao.e(bArr, i, aVar);
                unsafe.putObject(t, j, Boolean.valueOf(aVar.b != 0));
                unsafe.putInt(t, j2, i4);
                return iE2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iA = ao.a(bArr, i, bArr.length, aVar);
                int i13 = aVar.a;
                if (i13 == 0) {
                    unsafe.putObject(t, j, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                } else {
                    if ((i6 & 536870912) != 0 && !hx3.b(bArr, iA, iA + i13)) {
                        throw np1.d();
                    }
                    unsafe.putObject(t, j, new String(bArr, iA, i13, StandardCharsets.UTF_8));
                    iA += i13;
                }
                unsafe.putInt(t, j2, i4);
                return iA;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objD = d((ww1<T>) t, i4, i8);
                int iA2 = ao.a(objD, c(i8), bArr, i, i2, aVar);
                a((ww1<T>) t, i4, i8, objD);
                return iA2;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iA3 = ao.a(bArr, i, aVar);
                unsafe.putObject(t, j, aVar.c);
                unsafe.putInt(t, j2, i4);
                return iA3;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iD2 = ao.d(bArr, i, aVar);
                int i14 = aVar.a;
                yh1.b bVarA = a(i8);
                if (bVarA != null && !bVarA.a(i14)) {
                    f(t).a(i3, Long.valueOf(i14));
                    return iD2;
                }
                unsafe.putObject(t, j, Integer.valueOf(i14));
                unsafe.putInt(t, j2, i4);
                return iD2;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iD3 = ao.d(bArr, i, aVar);
                unsafe.putObject(t, j, Integer.valueOf(my.b(aVar.a)));
                unsafe.putInt(t, j2, i4);
                return iD3;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iE3 = ao.e(bArr, i, aVar);
                unsafe.putObject(t, j, Long.valueOf(my.a(aVar.b)));
                unsafe.putInt(t, j2, i4);
                return iE3;
            case 68:
                if (i5 == 3) {
                    Object objD2 = d((ww1<T>) t, i4, i8);
                    int iA4 = ao.a(objD2, c(i8), bArr, i, i2, (i3 & (-8)) | 4, aVar);
                    a((ww1<T>) t, i4, i8, objD2);
                    return iA4;
                }
                break;
        }
        return i;
    }

    private static boolean d(int i) {
        return (i & 536870912) != 0;
    }

    private void d(T t, T t2, int i) {
        int iG = g(i);
        if (c((ww1<T>) t2, iG, i)) {
            long jH = h(l(i));
            Unsafe unsafe = r;
            Object object = unsafe.getObject(t2, jH);
            if (object != null) {
                vc vcVarC = c(i);
                if (!c((ww1<T>) t, iG, i)) {
                    if (!g(object)) {
                        unsafe.putObject(t, jH, object);
                    } else {
                        Object objA = vcVarC.a();
                        vcVarC.a(objA, object);
                        unsafe.putObject(t, jH, objA);
                    }
                    e((ww1<T>) t, iG, i);
                    return;
                }
                Object object2 = unsafe.getObject(t, jH);
                if (!g(object2)) {
                    Object objA2 = vcVarC.a();
                    vcVarC.a(objA2, object2);
                    unsafe.putObject(t, jH, objA2);
                    object2 = objA2;
                }
                vcVarC.a(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + g(i) + " is present but null: " + String.valueOf(t2));
        }
    }

    private Object d(T t, int i, int i2) {
        vc vcVarC = c(i2);
        if (!c((ww1<T>) t, i, i2)) {
            return vcVarC.a();
        }
        Object object = r.getObject(t, h(l(i2)));
        if (g(object)) {
            return object;
        }
        Object objA = vcVarC.a();
        if (object != null) {
            vcVarC.a(objA, object);
        }
        return objA;
    }

    private static <T> boolean d(T t, long j) {
        return ((Boolean) hw3.j(t, j)).booleanValue();
    }

    private static void e(Object obj) {
        if (g(obj)) {
            return;
        }
        kn.a("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private static boolean e(int i) {
        return (i & Integer.MIN_VALUE) != 0;
    }

    private static <T> double e(T t, long j) {
        return ((Double) hw3.j(t, j)).doubleValue();
    }

    private void e(T t, int i, int i2) {
        hw3.a((Object) t, j(i2) & 1048575, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int a(byte[] bArr, int i, int i2, gu1.a<K, V> aVar, Map<K, V> map, ao.a aVar2) throws np1 {
        int iA = ao.a(bArr, i, i2, aVar2);
        int i3 = iA + aVar2.a;
        Object obj = aVar.b;
        Object obj2 = aVar.d;
        while (iA < i3) {
            int iA2 = iA + 1;
            int i4 = bArr[iA];
            if (i4 < 0) {
                iA2 = ao.a(i4, bArr, iA2, aVar2);
                i4 = aVar2.a;
            }
            int i5 = iA2;
            int i6 = i4 >>> 3;
            int i7 = i4 & 7;
            if (i6 != 1) {
                if (i6 == 2 && i7 == aVar.c.f()) {
                    iA = a(bArr, i5, i2, aVar.c, aVar.d.getClass(), aVar2);
                    obj2 = aVar2.c;
                } else {
                    iA = ao.a(i4, bArr, i5, i2, aVar2);
                }
            } else if (i7 == aVar.a.f()) {
                iA = a(bArr, i5, i2, aVar.a, (Class<?>) null, aVar2);
                obj = aVar2.c;
            } else {
                iA = ao.a(i4, bArr, i5, i2, aVar2);
            }
        }
        if (iA == i3) {
            map.put(obj, obj2);
            return i3;
        }
        throw np1.h();
    }

    private boolean a(T t, T t2, int i, int i2, long j) {
        switch (i2) {
            case 0:
                if (!a(t, t2, i) || Double.doubleToLongBits(hw3.f(t, j)) != Double.doubleToLongBits(hw3.f(t2, j))) {
                }
                break;
            case 1:
                if (!a(t, t2, i) || Float.floatToIntBits(hw3.g(t, j)) != Float.floatToIntBits(hw3.g(t2, j))) {
                }
                break;
            case 2:
                if (!a(t, t2, i) || hw3.i(t, j) != hw3.i(t2, j)) {
                }
                break;
            case 3:
                if (!a(t, t2, i) || hw3.i(t, j) != hw3.i(t2, j)) {
                }
                break;
            case 4:
                if (!a(t, t2, i) || hw3.h(t, j) != hw3.h(t2, j)) {
                }
                break;
            case 5:
                if (!a(t, t2, i) || hw3.i(t, j) != hw3.i(t2, j)) {
                }
                break;
            case 6:
                if (!a(t, t2, i) || hw3.h(t, j) != hw3.h(t2, j)) {
                }
                break;
            case 7:
                if (!a(t, t2, i) || hw3.a(t, j) != hw3.a(t2, j)) {
                }
                break;
            case 8:
                if (!a(t, t2, i) || !ma3.a(hw3.j(t, j), hw3.j(t2, j))) {
                }
                break;
            case 9:
                if (!a(t, t2, i) || !ma3.a(hw3.j(t, j), hw3.j(t2, j))) {
                }
                break;
            case 10:
                if (!a(t, t2, i) || !ma3.a(hw3.j(t, j), hw3.j(t2, j))) {
                }
                break;
            case 11:
                if (!a(t, t2, i) || hw3.h(t, j) != hw3.h(t2, j)) {
                }
                break;
            case 12:
                if (!a(t, t2, i) || hw3.h(t, j) != hw3.h(t2, j)) {
                }
                break;
            case 13:
                if (!a(t, t2, i) || hw3.h(t, j) != hw3.h(t2, j)) {
                }
                break;
            case 14:
                if (!a(t, t2, i) || hw3.i(t, j) != hw3.i(t2, j)) {
                }
                break;
            case 15:
                if (!a(t, t2, i) || hw3.h(t, j) != hw3.h(t2, j)) {
                }
                break;
            case 16:
                if (!a(t, t2, i) || hw3.i(t, j) != hw3.i(t2, j)) {
                }
                break;
            case 17:
                if (!a(t, t2, i) || !ma3.a(hw3.j(t, j), hw3.j(t2, j))) {
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                if (!b(t, t2, i) || !ma3.a(hw3.j(t, j), hw3.j(t2, j))) {
                }
                break;
        }
        return true;
    }

    private int a(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return b(i, i2);
    }

    private <UT, UB> UB a(Object obj, int i, UB ub, yv3<UT, UB> yv3Var, Object obj2) {
        yh1.b bVarA;
        int iG = g(i);
        Object objJ = hw3.j(obj, h(l(i)));
        return (objJ == null || (bVarA = a(i)) == null) ? ub : (UB) a(i, iG, this.p.c(objJ), bVarA, (yh1.b) ub, (yv3<UT, yh1.b>) yv3Var, obj2);
    }

    private <E> void a(Object obj, long j, ny nyVar, vc vcVar, er0 er0Var) throws np1.a {
        nyVar.a(this.m.a(obj, j), vcVar, er0Var);
    }

    private <K, V, UT, UB> UB a(int i, int i2, Map<K, V> map, yh1.b bVar, UB ub, yv3<UT, UB> yv3Var, Object obj) {
        gu1.a aVarE = this.p.e(b(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!bVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = yv3Var.a(obj);
                }
                du.h hVarE = du.e(gu1.a(aVarE, next.getKey(), next.getValue()));
                try {
                    gu1.a(hVarE.b(), aVarE, next.getKey(), next.getValue());
                    yv3Var.a((yv3<UT, UB>) ub, i2, hVarE.a());
                    it.remove();
                } catch (IOException e) {
                    cx0.a(e);
                    return null;
                }
            }
        }
        return ub;
    }

    private <E> void a(Object obj, int i, ny nyVar, vc vcVar, er0 er0Var) throws np1.a {
        nyVar.b(this.m.a(obj, h(i)), vcVar, er0Var);
    }

    private yh1.b a(int i) {
        return (yh1.b) this.b[((i / 3) * 2) + 1];
    }

    private <UT, UB> int a(yv3<UT, UB> yv3Var, T t) {
        return yv3Var.c(yv3Var.b(t));
    }

    private void a(Object obj, int i, ny nyVar) {
        if (d(i)) {
            hw3.a(obj, h(i), nyVar.r());
        } else if (this.g) {
            hw3.a(obj, h(i), nyVar.q());
        } else {
            hw3.a(obj, h(i), nyVar.e());
        }
    }

    private static Field a(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            lc4.a(str, cls.getName(), Arrays.toString(declaredFields), e);
            return null;
        }
    }

    private boolean a(T t, int i) {
        boolean zEquals;
        int iJ = j(i);
        long j = 1048575 & iJ;
        if (j != 1048575) {
            return ((1 << (iJ >>> 20)) & hw3.h(t, j)) != 0;
        }
        int iL = l(i);
        long jH = h(iL);
        switch (k(iL)) {
            case 0:
                return Double.doubleToRawLongBits(hw3.f(t, jH)) != 0;
            case 1:
                return Float.floatToRawIntBits(hw3.g(t, jH)) != 0;
            case 2:
                return hw3.i(t, jH) != 0;
            case 3:
                return hw3.i(t, jH) != 0;
            case 4:
                return hw3.h(t, jH) != 0;
            case 5:
                return hw3.i(t, jH) != 0;
            case 6:
                return hw3.h(t, jH) != 0;
            case 7:
                return hw3.a(t, jH);
            case 8:
                Object objJ = hw3.j(t, jH);
                if (objJ instanceof String) {
                    zEquals = ((String) objJ).isEmpty();
                    break;
                } else if (objJ instanceof du) {
                    zEquals = du.b.equals(objJ);
                    break;
                } else {
                    return b();
                }
            case 9:
                return hw3.j(t, jH) != null;
            case 10:
                zEquals = du.b.equals(hw3.j(t, jH));
                break;
            case 11:
                return hw3.h(t, jH) != 0;
            case 12:
                return hw3.h(t, jH) != 0;
            case 13:
                return hw3.h(t, jH) != 0;
            case 14:
                return hw3.i(t, jH) != 0;
            case 15:
                return hw3.h(t, jH) != 0;
            case 16:
                return hw3.i(t, jH) != 0;
            case 17:
                return hw3.j(t, jH) != null;
            default:
                return b();
        }
        return !zEquals;
    }

    private void a(T t, int i, Object obj) {
        r.putObject(t, h(l(i)), obj);
        c((ww1<T>) t, i);
    }

    private boolean a(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return a((ww1<T>) t, i);
        }
        return (i3 & i4) != 0;
    }

    private void a(T t, int i, int i2, Object obj) {
        r.putObject(t, h(l(i2)), obj);
        e((ww1<T>) t, i, i2);
    }

    private <K, V> void a(py pyVar, int i, Object obj, int i2) {
        if (obj != null) {
            pyVar.e(i, this.p.e(b(i2)), this.p.a(obj));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    @Override // ads_mobile_sdk.vc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.j) {
            int i6 = this.i[i4];
            int iL = this.l(i6);
            int i7 = this.a[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = r.getInt(t, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            ww1<T> ww1Var = this;
            T t2 = t;
            if (f(iL) && !ww1Var.a((ww1<T>) t2, i6, i, i2, i9)) {
                return false;
            }
            int iK = k(iL);
            if (iK == 9 || iK == 17) {
                if (ww1Var.a((ww1<T>) t2, i6, i, i2, i9) && !a((Object) t2, iL, ww1Var.c(i6))) {
                    return false;
                }
            } else if (iK == 27) {
                if (!ww1Var.a(t2, iL, i6)) {
                    return false;
                }
            } else if (iK == 60 || iK == 68) {
                if (ww1Var.c((ww1<T>) t2, ww1Var.g(i6), i6) && !a((Object) t2, iL, ww1Var.c(i6))) {
                    return false;
                }
            } else if (iK != 49) {
                if (iK == 50 && !ww1Var.b((ww1<T>) t2, iL, i6)) {
                    return false;
                }
            }
            i4++;
            this = ww1Var;
            t = t2;
            i3 = i;
            i5 = i2;
        }
        ww1<T> ww1Var2 = this;
        return !ww1Var2.f || ww1Var2.o.b(t).d();
    }

    private void a(int i, Object obj, py pyVar) {
        if (obj instanceof String) {
            pyVar.a(i, (String) obj);
        } else {
            pyVar.a(i, (du) obj);
        }
    }

    private static boolean a(Object obj, int i, vc vcVar) {
        return vcVar.a(hw3.j(obj, h(i)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    @Override // ads_mobile_sdk.vc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(T t, py pyVar) {
        Map.Entry entry;
        Iterator it;
        boolean z;
        Map.Entry entry2;
        int i;
        int i2;
        int i3;
        boolean z2;
        ww1<T> ww1Var = this;
        if (ww1Var.f) {
            qr0 qr0VarB = ww1Var.o.b(t);
            if (qr0VarB.c()) {
                entry = null;
                it = null;
            } else {
                Iterator itE = qr0VarB.e();
                entry = (Map.Entry) itE.next();
                it = itE;
            }
        }
        int length = ww1Var.a.length;
        Unsafe unsafe = r;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iL = ww1Var.l(i5);
            int iG = ww1Var.g(i5);
            int iK = k(iL);
            if (iK <= 17) {
                int i7 = ww1Var.a[i5 + 2];
                z = true;
                int i8 = i7 & 1048575;
                if (i8 != i4) {
                    i6 = i8 == 1048575 ? 0 : unsafe.getInt(t, i8);
                    i4 = i8;
                }
                int i9 = 1 << (i7 >>> 20);
                entry2 = entry;
                i = i4;
                i2 = i6;
                i3 = i9;
            } else {
                z = true;
                entry2 = entry;
                i = i4;
                i2 = i6;
                i3 = 0;
            }
            while (entry2 != null && ww1Var.o.a(entry2) <= iG) {
                ww1Var.o.g(pyVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jH = h(iL);
            switch (iK) {
                case 0:
                    if (!ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        break;
                    } else {
                        pyVar.a(iG, b(t, jH));
                        break;
                    }
                case 1:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.a(iG, c(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 2:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.b(iG, unsafe.getLong(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 3:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.e(iG, unsafe.getLong(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 4:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.c(iG, unsafe.getInt(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 5:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.a(iG, unsafe.getLong(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 6:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.b(iG, unsafe.getInt(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 7:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.a(iG, a(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 8:
                    if (!ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        break;
                    } else {
                        ww1Var.a(iG, unsafe.getObject(t, jH), pyVar);
                        break;
                    }
                case 9:
                    if (!ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        break;
                    } else {
                        pyVar.b(iG, unsafe.getObject(t, jH), ww1Var.c(i5));
                        break;
                    }
                case 10:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.a(iG, (du) unsafe.getObject(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 11:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.f(iG, unsafe.getInt(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 12:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.a(iG, unsafe.getInt(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 13:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.d(iG, unsafe.getInt(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 14:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.c(iG, unsafe.getLong(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 15:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.e(iG, unsafe.getInt(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 16:
                    if (ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        pyVar.d(iG, unsafe.getLong(t, jH));
                    }
                    ww1Var = this;
                    break;
                case 17:
                    if (!ww1Var.a((ww1<T>) t, i5, i, i2, i3)) {
                        break;
                    } else {
                        pyVar.a(iG, unsafe.getObject(t, jH), ww1Var.c(i5));
                        break;
                    }
                case 18:
                    ma3.b(ww1Var.g(i5), (List<Double>) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 19:
                    ma3.f(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 20:
                    ma3.h(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 21:
                    ma3.n(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 22:
                    ma3.g(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 23:
                    ma3.e(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 24:
                    ma3.d(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 25:
                    ma3.a(ww1Var.g(i5), (List<Boolean>) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 26:
                    ma3.b(ww1Var.g(i5), (List<String>) unsafe.getObject(t, jH), pyVar);
                    break;
                case 27:
                    ma3.b(ww1Var.g(i5), (List<?>) unsafe.getObject(t, jH), pyVar, ww1Var.c(i5));
                    break;
                case 28:
                    ma3.a(ww1Var.g(i5), (List<du>) unsafe.getObject(t, jH), pyVar);
                    break;
                case 29:
                    z2 = false;
                    ma3.m(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 30:
                    z2 = false;
                    ma3.c(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 31:
                    z2 = false;
                    ma3.i(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 32:
                    z2 = false;
                    ma3.j(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 33:
                    z2 = false;
                    ma3.k(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 34:
                    z2 = false;
                    ma3.l(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, false);
                    break;
                case 35:
                    ma3.b(ww1Var.g(i5), (List<Double>) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 36:
                    ma3.f(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 37:
                    ma3.h(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 38:
                    ma3.n(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 39:
                    ma3.g(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 40:
                    ma3.e(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 41:
                    ma3.d(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 42:
                    ma3.a(ww1Var.g(i5), (List<Boolean>) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 43:
                    ma3.m(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 44:
                    ma3.c(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 45:
                    ma3.i(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 46:
                    ma3.j(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 47:
                    ma3.k(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 48:
                    ma3.l(ww1Var.g(i5), (List) unsafe.getObject(t, jH), pyVar, z);
                    break;
                case 49:
                    ma3.a(ww1Var.g(i5), (List<?>) unsafe.getObject(t, jH), pyVar, ww1Var.c(i5));
                    break;
                case 50:
                    ww1Var.a(pyVar, iG, unsafe.getObject(t, jH), i5);
                    break;
                case 51:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.a(iG, e(t, jH));
                    }
                    break;
                case 52:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.a(iG, f(t, jH));
                    }
                    break;
                case 53:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.b(iG, h(t, jH));
                    }
                    break;
                case 54:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.e(iG, h(t, jH));
                    }
                    break;
                case 55:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.c(iG, g(t, jH));
                    }
                    break;
                case 56:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.a(iG, h(t, jH));
                    }
                    break;
                case 57:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.b(iG, g(t, jH));
                    }
                    break;
                case 58:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.a(iG, d(t, jH));
                    }
                    break;
                case 59:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        ww1Var.a(iG, unsafe.getObject(t, jH), pyVar);
                    }
                    break;
                case 60:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.b(iG, unsafe.getObject(t, jH), ww1Var.c(i5));
                    }
                    break;
                case 61:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.a(iG, (du) unsafe.getObject(t, jH));
                    }
                    break;
                case 62:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.f(iG, g(t, jH));
                    }
                    break;
                case 63:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.a(iG, g(t, jH));
                    }
                    break;
                case 64:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.d(iG, g(t, jH));
                    }
                    break;
                case 65:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.c(iG, h(t, jH));
                    }
                    break;
                case 66:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.e(iG, g(t, jH));
                    }
                    break;
                case 67:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.d(iG, h(t, jH));
                    }
                    break;
                case 68:
                    if (ww1Var.c((ww1<T>) t, iG, i5)) {
                        pyVar.a(iG, unsafe.getObject(t, jH), ww1Var.c(i5));
                    }
                    break;
            }
            i5 += 3;
            i6 = i2;
            i4 = i;
            entry = entry2;
        }
        while (entry != null) {
            ww1Var.o.g(pyVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ww1Var.a(ww1Var.n, (yv3) t, pyVar);
    }

    private <N> boolean a(Object obj, int i, int i2) {
        List list = (List) hw3.j(obj, h(i));
        if (list.isEmpty()) {
            return true;
        }
        vc vcVarC = c(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!vcVarC.a(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    private <UT, UB> void a(yv3<UT, UB> yv3Var, T t, py pyVar) {
        yv3Var.b((yv3<UT, UB>) yv3Var.b(t), pyVar);
    }

    public static <T> ww1<T> a(Class<T> cls, o64 o64Var, um3 um3Var, defpackage.w04 w04Var, yv3<?, ?> yv3Var, u5 u5Var, fc fcVar) {
        if (r != null) {
            if (o64Var instanceof i13) {
                return a((i13) o64Var, um3Var, w04Var, yv3Var, u5Var, fcVar);
            }
            defpackage.hl3.a(o64Var);
            return a((gz3) null, um3Var, w04Var, yv3Var, u5Var, fcVar);
        }
        v44.a("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        return null;
    }

    private int a(byte[] bArr, int i, int i2, u24.a aVar, Class<?> cls, ao.a aVar2) {
        switch (a.a[aVar.ordinal()]) {
            case 1:
                int iE = ao.e(bArr, i, aVar2);
                aVar2.c = Boolean.valueOf(aVar2.b != 0);
                return iE;
            case 2:
                return ao.a(bArr, i, aVar2);
            case 3:
                aVar2.c = Double.valueOf(ao.a(bArr, i));
                return i + 8;
            case 4:
            case 5:
                aVar2.c = Integer.valueOf(ao.b(bArr, i));
                return i + 4;
            case 6:
            case 7:
                aVar2.c = Long.valueOf(ao.c(bArr, i));
                return i + 8;
            case 8:
                aVar2.c = Float.valueOf(ao.d(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iD = ao.d(bArr, i, aVar2);
                aVar2.c = Integer.valueOf(aVar2.a);
                return iD;
            case 12:
            case 13:
                int iE2 = ao.e(bArr, i, aVar2);
                aVar2.c = Long.valueOf(aVar2.b);
                return iE2;
            case 14:
                return ao.a(aw2.a().b(cls), bArr, i, i2, aVar2);
            case 15:
                int iD2 = ao.d(bArr, i, aVar2);
                aVar2.c = Integer.valueOf(my.b(aVar2.a));
                return iD2;
            case 16:
                int iE3 = ao.e(bArr, i, aVar2);
                aVar2.c = Long.valueOf(my.a(aVar2.b));
                return iE3;
            case 17:
                return ao.c(bArr, i, aVar2);
            default:
                v44.a("unsupported field type.");
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int a(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, ao.a aVar) throws np1 {
        int iK;
        Unsafe unsafe = r;
        yh1.f fVarA = (yh1.f) unsafe.getObject(t, j2);
        if (!fVarA.b()) {
            fVarA = fVarA.a(fVarA.size() * 2);
            unsafe.putObject(t, j2, fVarA);
        }
        yh1.f fVar = fVarA;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return ao.b(bArr, i, fVar, aVar);
                }
                if (i5 == 1) {
                    return ao.c(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return ao.e(bArr, i, fVar, aVar);
                }
                if (i5 == 5) {
                    return ao.f(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return ao.i(bArr, i, fVar, aVar);
                }
                if (i5 == 0) {
                    return ao.l(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return ao.h(bArr, i, fVar, aVar);
                }
                if (i5 == 0) {
                    return ao.k(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return ao.d(bArr, i, fVar, aVar);
                }
                if (i5 == 1) {
                    return ao.e(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return ao.c(bArr, i, fVar, aVar);
                }
                if (i5 == 5) {
                    return ao.d(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return ao.a(bArr, i, fVar, aVar);
                }
                if (i5 == 0) {
                    return ao.a(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        return ao.i(i3, bArr, i, i2, fVar, aVar);
                    }
                    return ao.j(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return ao.b(c(i6), i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    return ao.b(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iK = ao.k(i3, bArr, i, i2, fVar, aVar);
                    }
                    return i;
                }
                iK = ao.h(bArr, i, fVar, aVar);
                ma3.a(t, i4, fVar, a(i6), null, this.n);
                return iK;
            case 33:
            case 47:
                if (i5 == 2) {
                    return ao.f(bArr, i, fVar, aVar);
                }
                if (i5 == 0) {
                    return ao.g(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return ao.g(bArr, i, fVar, aVar);
                }
                if (i5 == 0) {
                    return ao.h(i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            case 49:
                if (i5 == 3) {
                    return ao.a(c(i6), i3, bArr, i, i2, fVar, aVar);
                }
                return i;
            default:
                return i;
        }
    }

    @Override // ads_mobile_sdk.vc
    public void a(T t, ny nyVar, er0 er0Var) {
        yh1.a(er0Var);
        e(t);
        a(this.n, this.o, (u5) t, nyVar, er0Var);
    }

    @Override // ads_mobile_sdk.vc
    public void a(T t, T t2) {
        e(t);
        yh1.a(t2);
        for (int i = 0; i < this.a.length; i += 3) {
            e(t, t2, i);
        }
        ma3.a(this.n, t, t2);
        if (this.f) {
            ma3.a(this.o, t, t2);
        }
    }

    @Override // ads_mobile_sdk.vc
    public void a(T t, byte[] bArr, int i, int i2, ao.a aVar) {
        a((ww1<T>) t, bArr, i, i2, 0, aVar);
    }

    private <K, V> int a(T t, byte[] bArr, int i, int i2, int i3, long j, ao.a aVar) {
        Unsafe unsafe = r;
        Object objB = b(i3);
        Object object = unsafe.getObject(t, j);
        if (this.p.d(object)) {
            Object objB2 = this.p.b(objB);
            this.p.a(objB2, object);
            unsafe.putObject(t, j, objB2);
            object = objB2;
        }
        return a(bArr, i, i2, this.p.e(objB), this.p.c(object), aVar);
    }

    private final <K, V> void a(Object obj, int i, Object obj2, er0 er0Var, ny nyVar) throws np1.a {
        long jH = h(l(i));
        Object objJ = hw3.j(obj, jH);
        fc fcVar = this.p;
        if (objJ == null) {
            objJ = fcVar.b(obj2);
            hw3.a(obj, jH, objJ);
        } else if (fcVar.d(objJ)) {
            Object objB = this.p.b(obj2);
            this.p.a(objB, objJ);
            hw3.a(obj, jH, objB);
            objJ = objB;
        }
        nyVar.a(this.p.c(objJ), this.p.e(obj2), er0Var);
    }

    @Override // ads_mobile_sdk.vc
    public T a() {
        return (T) this.l.a(this.e);
    }

    private static <T> ww1<T> a(gz3 gz3Var, um3 um3Var, defpackage.w04 w04Var, yv3<?, ?> yv3Var, u5 u5Var, fc fcVar) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x036d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static <T> ww1<T> a(i13 i13Var, um3 um3Var, defpackage.w04 w04Var, yv3<?, ?> yv3Var, u5 u5Var, fc fcVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        char cCharAt;
        int i8;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        int i16;
        int i17;
        int i18;
        Object[] objArr;
        int i19;
        int i20;
        int iObjectFieldOffset;
        String str;
        int i21;
        int iObjectFieldOffset2;
        int i22;
        int i23;
        int i24;
        Field fieldA;
        int i25;
        char cCharAt8;
        int i26;
        int i27;
        Object obj;
        Field fieldA2;
        Object obj2;
        Field fieldA3;
        int i28;
        char cCharAt9;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        String strE = i13Var.e();
        int length = strE.length();
        char c = '\ud800';
        if (strE.charAt(0) >= '\ud800') {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (strE.charAt(i32) < '\ud800') {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt4 = strE.charAt(i);
        if (iCharAt4 >= 55296) {
            int i34 = iCharAt4 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt12 = strE.charAt(i33);
                if (cCharAt12 < '\ud800') {
                    break;
                }
                i34 |= (cCharAt12 & '\u1fff') << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt4 = i34 | (cCharAt12 << i35);
            i33 = i31;
        }
        if (iCharAt4 == 0) {
            iCharAt2 = 0;
            iCharAt3 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i2 = i33;
            iArr = q;
            iCharAt = 0;
        } else {
            int i36 = i33 + 1;
            iCharAt = strE.charAt(i33);
            if (iCharAt >= 55296) {
                int i37 = iCharAt & 8191;
                int i38 = 13;
                while (true) {
                    i14 = i36 + 1;
                    cCharAt7 = strE.charAt(i36);
                    if (cCharAt7 < '\ud800') {
                        break;
                    }
                    i37 |= (cCharAt7 & '\u1fff') << i38;
                    i38 += 13;
                    i36 = i14;
                }
                iCharAt = i37 | (cCharAt7 << i38);
                i36 = i14;
            }
            int i39 = i36 + 1;
            int iCharAt5 = strE.charAt(i36);
            if (iCharAt5 >= 55296) {
                int i40 = iCharAt5 & 8191;
                int i41 = 13;
                while (true) {
                    i13 = i39 + 1;
                    cCharAt6 = strE.charAt(i39);
                    if (cCharAt6 < '\ud800') {
                        break;
                    }
                    i40 |= (cCharAt6 & '\u1fff') << i41;
                    i41 += 13;
                    i39 = i13;
                }
                iCharAt5 = i40 | (cCharAt6 << i41);
                i39 = i13;
            }
            int i42 = i39 + 1;
            int iCharAt6 = strE.charAt(i39);
            if (iCharAt6 >= 55296) {
                int i43 = iCharAt6 & 8191;
                int i44 = 13;
                while (true) {
                    i12 = i42 + 1;
                    cCharAt5 = strE.charAt(i42);
                    if (cCharAt5 < '\ud800') {
                        break;
                    }
                    i43 |= (cCharAt5 & '\u1fff') << i44;
                    i44 += 13;
                    i42 = i12;
                }
                iCharAt6 = i43 | (cCharAt5 << i44);
                i42 = i12;
            }
            int i45 = i42 + 1;
            int iCharAt7 = strE.charAt(i42);
            if (iCharAt7 >= 55296) {
                int i46 = iCharAt7 & 8191;
                int i47 = 13;
                while (true) {
                    i11 = i45 + 1;
                    cCharAt4 = strE.charAt(i45);
                    if (cCharAt4 < '\ud800') {
                        break;
                    }
                    i46 |= (cCharAt4 & '\u1fff') << i47;
                    i47 += 13;
                    i45 = i11;
                }
                iCharAt7 = i46 | (cCharAt4 << i47);
                i45 = i11;
            }
            int i48 = i45 + 1;
            iCharAt2 = strE.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i10 = i48 + 1;
                    cCharAt3 = strE.charAt(i48);
                    if (cCharAt3 < '\ud800') {
                        break;
                    }
                    i49 |= (cCharAt3 & '\u1fff') << i50;
                    i50 += 13;
                    i48 = i10;
                }
                iCharAt2 = i49 | (cCharAt3 << i50);
                i48 = i10;
            }
            int i51 = i48 + 1;
            iCharAt3 = strE.charAt(i48);
            if (iCharAt3 >= 55296) {
                int i52 = iCharAt3 & 8191;
                int i53 = 13;
                while (true) {
                    i9 = i51 + 1;
                    cCharAt2 = strE.charAt(i51);
                    if (cCharAt2 < '\ud800') {
                        break;
                    }
                    i52 |= (cCharAt2 & '\u1fff') << i53;
                    i53 += 13;
                    i51 = i9;
                }
                iCharAt3 = i52 | (cCharAt2 << i53);
                i51 = i9;
            }
            int i54 = i51 + 1;
            if (strE.charAt(i51) >= '\ud800') {
                while (true) {
                    i8 = i54 + 1;
                    if (strE.charAt(i54) < '\ud800') {
                        break;
                    }
                    i54 = i8;
                }
                i54 = i8;
            }
            i2 = i54 + 1;
            int iCharAt8 = strE.charAt(i54);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i7 = i2 + 1;
                    cCharAt = strE.charAt(i2);
                    if (cCharAt < '\ud800') {
                        break;
                    }
                    i55 |= (cCharAt & '\u1fff') << i56;
                    i56 += 13;
                    i2 = i7;
                }
                iCharAt8 = i55 | (cCharAt << i56);
                i2 = i7;
            }
            i3 = (iCharAt * 2) + iCharAt5;
            i4 = iCharAt6;
            i5 = iCharAt7;
            i6 = iCharAt8;
            iArr = new int[iCharAt8 + iCharAt3 + iCharAt];
        }
        Unsafe unsafe = r;
        Object[] objArrD = i13Var.d();
        Class<?> cls = i13Var.b().getClass();
        int[] iArr2 = new int[iCharAt2 * 3];
        Object[] objArr2 = new Object[iCharAt2 * 2];
        int i57 = i6 + iCharAt3;
        int i58 = 0;
        int i59 = 0;
        int i60 = i6;
        int i61 = i57;
        while (i2 < length) {
            int i62 = i2 + 1;
            int iCharAt9 = strE.charAt(i2);
            if (iCharAt9 >= c) {
                int i63 = iCharAt9 & 8191;
                int i64 = i62;
                int i65 = 13;
                while (true) {
                    i30 = i64 + 1;
                    cCharAt11 = strE.charAt(i64);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i63 |= (cCharAt11 & '\u1fff') << i65;
                    i65 += 13;
                    i64 = i30;
                }
                iCharAt9 = i63 | (cCharAt11 << i65);
                i15 = i30;
            } else {
                i15 = i62;
            }
            int i66 = i15 + 1;
            int iCharAt10 = strE.charAt(i15);
            if (iCharAt10 >= c) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i29 = i68 + 1;
                    cCharAt10 = strE.charAt(i68);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i67 |= (cCharAt10 & '\u1fff') << i69;
                    i69 += 13;
                    i68 = i29;
                }
                iCharAt10 = i67 | (cCharAt10 << i69);
                i16 = i29;
            } else {
                i16 = i66;
            }
            int i70 = iCharAt10 & 255;
            if ((iCharAt10 & 1024) != 0) {
                iArr[i58] = i59;
                i58++;
            }
            int i71 = length;
            if (i70 >= 51) {
                int i72 = i16 + 1;
                int iCharAt11 = strE.charAt(i16);
                char c2 = '\ud800';
                if (iCharAt11 >= 55296) {
                    int i73 = iCharAt11 & 8191;
                    int i74 = 13;
                    while (true) {
                        i28 = i72 + 1;
                        cCharAt9 = strE.charAt(i72);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i73 |= (cCharAt9 & '\u1fff') << i74;
                        i74 += 13;
                        i72 = i28;
                        c2 = '\ud800';
                    }
                    iCharAt11 = i73 | (cCharAt9 << i74);
                    i72 = i28;
                }
                int i75 = i70 - 51;
                i17 = iCharAt;
                if (i75 != 9 && i75 != 17) {
                    if (i75 == 12 && (i13Var.a().equals(zv2.PROTO2) || (iCharAt10 & 2048) != 0)) {
                        i27 = i3 + 1;
                        objArr2[((i59 / 3) * 2) + 1] = objArrD[i3];
                    }
                    int i76 = iCharAt11 * 2;
                    obj = objArrD[i76];
                    if (!(obj instanceof Field)) {
                        fieldA2 = (Field) obj;
                    } else {
                        fieldA2 = a(cls, (String) obj);
                        objArrD[i76] = fieldA2;
                        iArr[i61] = i59;
                        i61++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldA2);
                    int i77 = i76 + 1;
                    obj2 = objArrD[i77];
                    if (!(obj2 instanceof Field)) {
                        fieldA3 = (Field) obj2;
                    } else {
                        fieldA3 = a(cls, (String) obj2);
                        objArrD[i77] = fieldA3;
                    }
                    str = strE;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA3);
                    i22 = iObjectFieldOffset3;
                    i24 = 0;
                    i21 = i3;
                    objArr = objArr2;
                    i23 = i72;
                    i19 = i58;
                } else {
                    i27 = i3 + 1;
                    objArr2[((i59 / 3) * 2) + 1] = objArrD[i3];
                }
                i3 = i27;
                int i762 = iCharAt11 * 2;
                obj = objArrD[i762];
                if (!(obj instanceof Field)) {
                }
                int iObjectFieldOffset32 = (int) unsafe.objectFieldOffset(fieldA2);
                int i772 = i762 + 1;
                obj2 = objArrD[i772];
                if (!(obj2 instanceof Field)) {
                }
                str = strE;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA3);
                i22 = iObjectFieldOffset32;
                i24 = 0;
                i21 = i3;
                objArr = objArr2;
                i23 = i72;
                i19 = i58;
            } else {
                i17 = iCharAt;
                int i78 = i3 + 1;
                Field fieldA4 = a(cls, (String) objArrD[i3]);
                if (i70 == 9 || i70 == 17) {
                    i18 = i78;
                    objArr2[((i59 / 3) * 2) + 1] = fieldA4.getType();
                } else {
                    if (i70 == 27 || i70 == 49) {
                        i26 = i3 + 2;
                        objArr2[((i59 / 3) * 2) + 1] = objArrD[i78];
                    } else if (i70 == 12 || i70 == 30 || i70 == 44) {
                        i18 = i78;
                        if (i13Var.a() == zv2.PROTO2 || (iCharAt10 & 2048) != 0) {
                            i26 = i3 + 2;
                            objArr2[((i59 / 3) * 2) + 1] = objArrD[i18];
                        }
                    } else if (i70 == 50) {
                        int i79 = i60 + 1;
                        iArr[i60] = i59;
                        int i80 = (i59 / 3) * 2;
                        i18 = i3 + 2;
                        objArr2[i80] = objArrD[i78];
                        if ((iCharAt10 & 2048) != 0) {
                            i20 = i3 + 3;
                            objArr2[i80 + 1] = objArrD[i18];
                            i60 = i79;
                            objArr = objArr2;
                            i19 = i58;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA4);
                            if ((iCharAt10 & 4096) == 0 || i70 > 17) {
                                str = strE;
                                i21 = i20;
                                iObjectFieldOffset2 = 1048575;
                                i22 = iObjectFieldOffset;
                                i23 = i16;
                                i24 = 0;
                            } else {
                                i23 = i16 + 1;
                                int iCharAt12 = strE.charAt(i16);
                                if (iCharAt12 >= 55296) {
                                    int i81 = iCharAt12 & 8191;
                                    int i82 = 13;
                                    while (true) {
                                        i25 = i23 + 1;
                                        cCharAt8 = strE.charAt(i23);
                                        if (cCharAt8 < '\ud800') {
                                            break;
                                        }
                                        i81 |= (cCharAt8 & '\u1fff') << i82;
                                        i82 += 13;
                                        i23 = i25;
                                    }
                                    iCharAt12 = i81 | (cCharAt8 << i82);
                                    i23 = i25;
                                }
                                int i83 = (iCharAt12 / 32) + (i17 * 2);
                                Object obj3 = objArrD[i83];
                                str = strE;
                                if (obj3 instanceof Field) {
                                    fieldA = (Field) obj3;
                                } else {
                                    fieldA = a(cls, (String) obj3);
                                    objArrD[i83] = fieldA;
                                }
                                i21 = i20;
                                i24 = iCharAt12 % 32;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA);
                                i22 = iObjectFieldOffset;
                            }
                        } else {
                            i60 = i79;
                        }
                    } else {
                        i18 = i78;
                    }
                    i19 = i58;
                    i20 = i26;
                    objArr = objArr2;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA4);
                    if ((iCharAt10 & 4096) == 0) {
                        str = strE;
                        i21 = i20;
                        iObjectFieldOffset2 = 1048575;
                        i22 = iObjectFieldOffset;
                        i23 = i16;
                        i24 = 0;
                    }
                }
                objArr = objArr2;
                i19 = i58;
                i20 = i18;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA4);
                if ((iCharAt10 & 4096) == 0) {
                }
            }
            int i84 = i59 + 1;
            iArr2[i59] = iCharAt9;
            int i85 = i59 + 2;
            int i86 = iObjectFieldOffset2;
            iArr2[i84] = ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i70 << 20) | i22;
            i59 += 3;
            iArr2[i85] = (i24 << 20) | i86;
            i58 = i19;
            i2 = i23;
            objArr2 = objArr;
            i3 = i21;
            strE = str;
            length = i71;
            iCharAt = i17;
            c = '\ud800';
        }
        return new ww1<>(iArr2, objArr2, i4, i5, i13Var.b(), false, iArr, i6, i57, um3Var, w04Var, yv3Var, u5Var, fcVar);
    }

    @Override // ads_mobile_sdk.vc
    public boolean b(T t, T t2) {
        ww1<T> ww1Var;
        T t3;
        T t4;
        int length = this.a.length;
        int i = 0;
        while (i < length) {
            int iL = this.l(i);
            int iK = k(iL);
            if (iK <= 50 || iK >= 69) {
                long jH = h(iL);
                ww1Var = this;
                t3 = t;
                t4 = t2;
                if (!ww1Var.a(t3, t4, i, iK, jH)) {
                    return false;
                }
            } else {
                ww1Var = this;
                t3 = t;
                t4 = t2;
            }
            i += 3;
            this = ww1Var;
            t = t3;
            t2 = t4;
        }
        ww1<T> ww1Var2 = this;
        T t5 = t;
        T t6 = t2;
        int i2 = ww1Var2.k;
        while (true) {
            int[] iArr = ww1Var2.i;
            if (i2 < iArr.length) {
                int i3 = iArr[i2];
                if (!ww1Var2.b(t5, t6, i3)) {
                    return false;
                }
                if (!ww1Var2.c((ww1<T>) t5, 0, i3)) {
                    long jH2 = h(ww1Var2.l(i3));
                    if (!ma3.a(hw3.j(t5, jH2), hw3.j(t6, jH2))) {
                        return false;
                    }
                }
                i2++;
            } else {
                if (!ww1Var2.n.b(t5).equals(ww1Var2.n.b(t6))) {
                    return false;
                }
                if (ww1Var2.f) {
                    return ww1Var2.o.b(t5).equals(ww1Var2.o.b(t6));
                }
                return true;
            }
        }
    }

    private Object b(int i) {
        return this.b[(i / 3) * 2];
    }

    private static <T> double b(T t, long j) {
        return hw3.f(t, j);
    }

    private boolean b(T t, int i, int i2) {
        Map mapA = this.p.a(hw3.j(t, h(i)));
        if (mapA.isEmpty()) {
            return true;
        }
        if (this.p.e(b(i2)).c.e() != u24.b.MESSAGE) {
            return true;
        }
        vc vcVarB = null;
        for (Object obj : mapA.values()) {
            if (vcVarB == null) {
                vcVarB = aw2.a().b(((vz0) obj).getClass());
            }
            if (!vcVarB.a(obj)) {
                return false;
            }
        }
        return true;
    }

    private boolean b(T t, T t2, int i) {
        long j = j(i) & 1048575;
        return hw3.h(t, j) == hw3.h(t2, j);
    }

    private Object b(T t, int i) {
        vc vcVarC = c(i);
        long jH = h(l(i));
        if (!a((ww1<T>) t, i)) {
            return vcVarC.a();
        }
        Object object = r.getObject(t, jH);
        if (g(object)) {
            return object;
        }
        Object objA = vcVarC.a();
        if (object != null) {
            vcVarC.a(objA, object);
        }
        return objA;
    }

    private void b(Object obj, int i, ny nyVar) throws np1.a {
        boolean zD = d(i);
        defpackage.w04 w04Var = this.m;
        if (zD) {
            nyVar.o(w04Var.a(obj, h(i)));
        } else {
            nyVar.n(w04Var.a(obj, h(i)));
        }
    }

    private int b(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iG = g(i4);
            if (i == iG) {
                return i4;
            }
            if (i < iG) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private boolean b() {
        throw new IllegalArgumentException();
    }
}
