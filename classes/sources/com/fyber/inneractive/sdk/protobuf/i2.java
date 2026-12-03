package com.fyber.inneractive.sdk.protobuf;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.i42;
import defpackage.oo3;
import defpackage.s72;
import defpackage.t54;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i2 implements t2 {
    public static final int[] q = new int[0];
    public static final Unsafe r;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final d2 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final int[] i;
    public final int j;
    public final int k;
    public final k2 l;
    public final t1 m;
    public final o3 n;
    public final j0 o;
    public final z1 p;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new s3());
        } catch (Throwable unused) {
            unsafe = null;
        }
        r = unsafe;
    }

    public i2(int[] iArr, Object[] objArr, int i, int i2, d2 d2Var, boolean z, int[] iArr2, int i3, int i4, k2 k2Var, t1 t1Var, o3 o3Var, j0 j0Var, z1 z1Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = d2Var instanceof z0;
        this.h = z;
        this.f = j0Var != null && (d2Var instanceof GeneratedMessageLite$ExtendableMessage);
        this.i = iArr2;
        this.j = i3;
        this.k = i4;
        this.l = k2Var;
        this.m = t1Var;
        this.n = o3Var;
        this.o = j0Var;
        this.e = d2Var;
        this.p = z1Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0945  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x09b9  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x09c9  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x09da  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x09eb  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x09fc  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0a1e  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0a40  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0a51  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0a75  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0a97  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0aa9  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0abb  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0acd  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0af9  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0b09  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0b1d  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0b2e  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0b3f  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0b50  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0b61  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0b72  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0b83  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x05f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02f6  */
    @Override // com.fyber.inneractive.sdk.protobuf.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, c0 c0Var) {
        Iterator itD;
        Map.Entry entry;
        int i;
        int i2;
        int i3;
        int i4;
        Map.Entry entry2;
        Iterator w2Var;
        c0Var.getClass();
        int i5 = 267386880;
        int i6 = 0;
        int i7 = 1;
        int i8 = 1048575;
        if (q4.ASCENDING == q4.DESCENDING) {
            this.n.getClass();
            ((z0) obj).unknownFields.a(c0Var);
            if (this.f) {
                this.o.getClass();
                n0 n0Var = ((GeneratedMessageLite$ExtendableMessage) obj).extensions;
                if (n0Var.a.isEmpty()) {
                    entry2 = null;
                    w2Var = null;
                } else {
                    boolean z = n0Var.c;
                    e3 e3Var = n0Var.a;
                    if (z) {
                        if (e3Var.g == null) {
                            e3Var.g = new x2(e3Var);
                        }
                        w2Var = new o1(new w2(e3Var.g.b));
                    } else {
                        if (e3Var.g == null) {
                            e3Var.g = new x2(e3Var);
                        }
                        w2Var = new w2(e3Var.g.b);
                    }
                    entry2 = (Map.Entry) w2Var.next();
                }
            }
            for (int length = this.a.length - 3; length >= 0; length -= 3) {
                int[] iArr = this.a;
                int i9 = iArr[length + 1];
                int i10 = iArr[length];
                while (entry2 != null) {
                    this.o.getClass();
                    if (((w0) entry2.getKey()).b > i10) {
                        this.o.getClass();
                        j0.a(c0Var, entry2);
                        entry2 = w2Var.hasNext() ? (Map.Entry) w2Var.next() : null;
                    } else {
                        switch ((i9 & 267386880) >>> 20) {
                            case 0:
                                if (a(length, obj)) {
                                    c0Var.a(i10, x3.c.c(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (a(length, obj)) {
                                    c0Var.a(i10, x3.c.d(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (a(length, obj)) {
                                    c0Var.a.b(i10, x3.d(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (a(length, obj)) {
                                    c0Var.a.b(i10, x3.d(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (a(length, obj)) {
                                    c0Var.a.b(i10, x3.c(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (a(length, obj)) {
                                    c0Var.a.a(i10, x3.d(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (a(length, obj)) {
                                    c0Var.a.a(i10, x3.c(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (a(length, obj)) {
                                    c0Var.a.a(i10, x3.c.a(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (a(length, obj)) {
                                    a(i10, x3.e(obj, i9 & 1048575), c0Var);
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                if (a(length, obj)) {
                                    c0Var.a.a(i10, (d2) x3.e(obj, i9 & 1048575), c(length));
                                    break;
                                } else {
                                    break;
                                }
                            case 10:
                                if (a(length, obj)) {
                                    c0Var.a.a(i10, (s) x3.e(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 11:
                                if (a(length, obj)) {
                                    c0Var.a.d(i10, x3.c(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (a(length, obj)) {
                                    c0Var.a.b(i10, x3.c(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (a(length, obj)) {
                                    c0Var.a.a(i10, x3.c(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (a(length, obj)) {
                                    c0Var.a.a(i10, x3.d(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (a(length, obj)) {
                                    c0Var.a(i10, x3.c(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (a(length, obj)) {
                                    c0Var.a(i10, x3.d(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (a(length, obj)) {
                                    c0Var.a(i10, x3.e(obj, i9 & 1048575), c(length));
                                    break;
                                } else {
                                    break;
                                }
                            case 18:
                                u2.b(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 19:
                                u2.f(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 20:
                                u2.h(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 21:
                                u2.n(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 22:
                                u2.g(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 23:
                                u2.e(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 24:
                                u2.d(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 25:
                                u2.a(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 26:
                                u2.b(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var);
                                break;
                            case 27:
                                u2.b(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, c(length));
                                break;
                            case 28:
                                u2.a(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var);
                                break;
                            case 29:
                                u2.m(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 30:
                                u2.c(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 31:
                                u2.i(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 32:
                                u2.j(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 33:
                                u2.k(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 34:
                                u2.l(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, false);
                                break;
                            case 35:
                                u2.b(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 36:
                                u2.f(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 37:
                                u2.h(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 38:
                                u2.n(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 39:
                                u2.g(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 40:
                                u2.e(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 41:
                                u2.d(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 42:
                                u2.a(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 43:
                                u2.m(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 44:
                                u2.c(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 45:
                                u2.i(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 46:
                                u2.j(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 47:
                                u2.k(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 48:
                                u2.l(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, true);
                                break;
                            case 49:
                                u2.a(this.a[length], (List) x3.e(obj, i9 & 1048575), c0Var, c(length));
                                break;
                            case 50:
                                if (x3.e(obj, i9 & 1048575) != null) {
                                    z1 z1Var = this.p;
                                    Object objB = b(length);
                                    z1Var.getClass();
                                    objB.getClass();
                                    t54.a();
                                    return;
                                }
                                break;
                            case 51:
                                if (a(obj, i10, length)) {
                                    c0Var.a(i10, ((Double) x3.e(obj, i9 & 1048575)).doubleValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 52:
                                if (a(obj, i10, length)) {
                                    c0Var.a(i10, ((Float) x3.e(obj, i9 & 1048575)).floatValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                if (a(obj, i10, length)) {
                                    c0Var.a.b(i10, ((Long) x3.e(obj, i9 & 1048575)).longValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                if (a(obj, i10, length)) {
                                    c0Var.a.b(i10, ((Long) x3.e(obj, i9 & 1048575)).longValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (a(obj, i10, length)) {
                                    c0Var.a.b(i10, ((Integer) x3.e(obj, i9 & 1048575)).intValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (a(obj, i10, length)) {
                                    c0Var.a.a(i10, ((Long) x3.e(obj, i9 & 1048575)).longValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (a(obj, i10, length)) {
                                    c0Var.a.a(i10, ((Integer) x3.e(obj, i9 & 1048575)).intValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (a(obj, i10, length)) {
                                    c0Var.a.a(i10, ((Boolean) x3.e(obj, i9 & 1048575)).booleanValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (a(obj, i10, length)) {
                                    a(i10, x3.e(obj, i9 & 1048575), c0Var);
                                    break;
                                } else {
                                    break;
                                }
                            case 60:
                                if (a(obj, i10, length)) {
                                    c0Var.a.a(i10, (d2) x3.e(obj, i9 & 1048575), c(length));
                                    break;
                                } else {
                                    break;
                                }
                            case 61:
                                if (a(obj, i10, length)) {
                                    c0Var.a.a(i10, (s) x3.e(obj, i9 & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 62:
                                if (a(obj, i10, length)) {
                                    c0Var.a.d(i10, ((Integer) x3.e(obj, i9 & 1048575)).intValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 63:
                                if (a(obj, i10, length)) {
                                    c0Var.a.b(i10, ((Integer) x3.e(obj, i9 & 1048575)).intValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (a(obj, i10, length)) {
                                    c0Var.a.a(i10, ((Integer) x3.e(obj, i9 & 1048575)).intValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 65:
                                if (a(obj, i10, length)) {
                                    c0Var.a.a(i10, ((Long) x3.e(obj, i9 & 1048575)).longValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 66:
                                if (a(obj, i10, length)) {
                                    c0Var.a(i10, ((Integer) x3.e(obj, i9 & 1048575)).intValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 67:
                                if (a(obj, i10, length)) {
                                    c0Var.a(i10, ((Long) x3.e(obj, i9 & 1048575)).longValue());
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (a(obj, i10, length)) {
                                    c0Var.a(i10, x3.e(obj, i9 & 1048575), c(length));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                switch ((i9 & 267386880) >>> 20) {
                }
            }
            while (entry2 != null) {
                this.o.getClass();
                j0.a(c0Var, entry2);
                entry2 = w2Var.hasNext() ? (Map.Entry) w2Var.next() : null;
            }
            return;
        }
        if (this.h) {
            b(obj, c0Var);
            return;
        }
        if (this.f) {
            this.o.getClass();
            n0 n0Var2 = ((GeneratedMessageLite$ExtendableMessage) obj).extensions;
            if (n0Var2.a.isEmpty()) {
                itD = null;
                entry = null;
            } else {
                itD = n0Var2.d();
                entry = (Map.Entry) itD.next();
            }
        }
        int length2 = this.a.length;
        Unsafe unsafe = r;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i11 < length2) {
            int[] iArr2 = this.a;
            int i14 = iArr2[i11 + 1];
            int i15 = i5;
            int i16 = iArr2[i11];
            int i17 = (i14 & i15) >>> 20;
            int i18 = i8;
            if (i17 <= 17) {
                int i19 = iArr2[i11 + 2];
                int i20 = i19 & i18;
                if (i20 != i13) {
                    i12 = unsafe.getInt(obj, i20);
                    i13 = i20;
                }
                i = i7 << (i19 >>> 20);
            } else {
                i = i6;
            }
            while (entry != null) {
                this.o.getClass();
                if (((w0) entry.getKey()).b > i16) {
                    long j = i14 & i18;
                    switch (i17) {
                        case 0:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a(i16, x3.c.c(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 1:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a(i16, x3.c.d(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 2:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.b(i16, unsafe.getLong(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 3:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.b(i16, unsafe.getLong(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 4:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.b(i16, unsafe.getInt(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 5:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.a(i16, unsafe.getLong(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 6:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.a(i16, unsafe.getInt(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 7:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.a(i16, x3.c.a(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 8:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                a(i16, unsafe.getObject(obj, j), c0Var);
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 9:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.a(i16, (d2) unsafe.getObject(obj, j), c(i11));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 10:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.a(i16, (s) unsafe.getObject(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 11:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.d(i16, unsafe.getInt(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 12:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.b(i16, unsafe.getInt(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 13:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.a(i16, unsafe.getInt(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 14:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a.a(i16, unsafe.getLong(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 15:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a(i16, unsafe.getInt(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 16:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a(i16, unsafe.getLong(obj, j));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 17:
                            i2 = 1;
                            i3 = 0;
                            if ((i12 & i) != 0) {
                                c0Var.a(i16, unsafe.getObject(obj, j), c(i11));
                            }
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 18:
                            i4 = 0;
                            i2 = 1;
                            u2.b(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 19:
                            i4 = 0;
                            i2 = 1;
                            u2.f(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 20:
                            i4 = 0;
                            i2 = 1;
                            u2.h(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 21:
                            i4 = 0;
                            i2 = 1;
                            u2.n(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 22:
                            i4 = 0;
                            i2 = 1;
                            u2.g(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 23:
                            i4 = 0;
                            i2 = 1;
                            u2.e(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 24:
                            i4 = 0;
                            i2 = 1;
                            u2.d(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 25:
                            i2 = 1;
                            i4 = 0;
                            u2.a(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 26:
                            i2 = 1;
                            u2.b(this.a[i11], (List) unsafe.getObject(obj, j), c0Var);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 27:
                            i2 = 1;
                            u2.b(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, c(i11));
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 28:
                            i2 = 1;
                            u2.a(this.a[i11], (List) unsafe.getObject(obj, j), c0Var);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 29:
                            i4 = 0;
                            i2 = 1;
                            u2.m(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 30:
                            i4 = 0;
                            i2 = 1;
                            u2.c(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 31:
                            i4 = 0;
                            i2 = 1;
                            u2.i(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 32:
                            i4 = 0;
                            i2 = 1;
                            u2.j(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 33:
                            i4 = 0;
                            i2 = 1;
                            u2.k(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 34:
                            i2 = 1;
                            i4 = 0;
                            u2.l(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, false);
                            i3 = i4;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 35:
                            i2 = 1;
                            u2.b(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 36:
                            i2 = 1;
                            u2.f(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 37:
                            i2 = 1;
                            u2.h(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 38:
                            i2 = 1;
                            u2.n(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 39:
                            i2 = 1;
                            u2.g(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 40:
                            i2 = 1;
                            u2.e(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 41:
                            i2 = 1;
                            u2.d(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 42:
                            i2 = 1;
                            u2.a(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 43:
                            i2 = 1;
                            u2.m(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 44:
                            i2 = 1;
                            u2.c(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 45:
                            i2 = 1;
                            u2.i(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 46:
                            i2 = 1;
                            u2.j(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 47:
                            i2 = 1;
                            u2.k(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 48:
                            i2 = 1;
                            u2.l(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, true);
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 49:
                            u2.a(this.a[i11], (List) unsafe.getObject(obj, j), c0Var, c(i11));
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 50:
                            if (unsafe.getObject(obj, j) != null) {
                                z1 z1Var2 = this.p;
                                Object objB2 = b(i11);
                                z1Var2.getClass();
                                objB2.getClass();
                                t54.a();
                                break;
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 51:
                            if (a(obj, i16, i11)) {
                                c0Var.a(i16, ((Double) x3.e(obj, j)).doubleValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 52:
                            if (a(obj, i16, i11)) {
                                c0Var.a(i16, ((Float) x3.e(obj, j)).floatValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 53:
                            if (a(obj, i16, i11)) {
                                c0Var.a.b(i16, ((Long) x3.e(obj, j)).longValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 54:
                            if (a(obj, i16, i11)) {
                                c0Var.a.b(i16, ((Long) x3.e(obj, j)).longValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 55:
                            if (a(obj, i16, i11)) {
                                c0Var.a.b(i16, ((Integer) x3.e(obj, j)).intValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 56:
                            if (a(obj, i16, i11)) {
                                c0Var.a.a(i16, ((Long) x3.e(obj, j)).longValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 57:
                            if (a(obj, i16, i11)) {
                                c0Var.a.a(i16, ((Integer) x3.e(obj, j)).intValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 58:
                            if (a(obj, i16, i11)) {
                                c0Var.a.a(i16, ((Boolean) x3.e(obj, j)).booleanValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 59:
                            if (a(obj, i16, i11)) {
                                a(i16, unsafe.getObject(obj, j), c0Var);
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 60:
                            if (a(obj, i16, i11)) {
                                c0Var.a.a(i16, (d2) unsafe.getObject(obj, j), c(i11));
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 61:
                            if (a(obj, i16, i11)) {
                                c0Var.a.a(i16, (s) unsafe.getObject(obj, j));
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 62:
                            if (a(obj, i16, i11)) {
                                c0Var.a.d(i16, ((Integer) x3.e(obj, j)).intValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 63:
                            if (a(obj, i16, i11)) {
                                c0Var.a.b(i16, ((Integer) x3.e(obj, j)).intValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 64:
                            if (a(obj, i16, i11)) {
                                c0Var.a.a(i16, ((Integer) x3.e(obj, j)).intValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 65:
                            if (a(obj, i16, i11)) {
                                c0Var.a.a(i16, ((Long) x3.e(obj, j)).longValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 66:
                            if (a(obj, i16, i11)) {
                                c0Var.a(i16, ((Integer) x3.e(obj, j)).intValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 67:
                            if (a(obj, i16, i11)) {
                                c0Var.a(i16, ((Long) x3.e(obj, j)).longValue());
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        case 68:
                            if (a(obj, i16, i11)) {
                                c0Var.a(i16, unsafe.getObject(obj, j), c(i11));
                            }
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                        default:
                            i2 = 1;
                            i3 = 0;
                            i11 += 3;
                            i7 = i2;
                            i6 = i3;
                            i5 = i15;
                            i8 = i18;
                    }
                    return;
                }
                this.o.getClass();
                j0.a(c0Var, entry);
                entry = itD.hasNext() ? (Map.Entry) itD.next() : null;
            }
            long j2 = i14 & i18;
            switch (i17) {
            }
            return;
        }
        while (entry != null) {
            this.o.getClass();
            j0.a(c0Var, entry);
            entry = itD.hasNext() ? (Map.Entry) itD.next() : null;
        }
        this.n.getClass();
        ((z0) obj).unknownFields.a(c0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0819 A[PHI: r10
      0x0819: PHI (r10v27 int) = (r10v5 int), (r10v28 int) binds: [B:496:0x0cf9, B:313:0x0812] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0a50 A[PHI: r22
      0x0a50: PHI (r22v30 int) = (r22v15 int), (r22v16 int), (r22v17 int), (r22v24 int), (r22v25 int), (r22v28 int), (r22v31 int) binds: [B:442:0x0bbf, B:438:0x0ba3, B:434:0x0b87, B:408:0x0abe, B:404:0x0aa4, B:397:0x0a6d, B:392:0x0a4e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0b0b A[PHI: r22
      0x0b0b: PHI (r22v48 int) = (r22v22 int), (r22v23 int), (r22v51 int) binds: [B:419:0x0b09, B:412:0x0ad8, B:343:0x08b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0186 A[PHI: r4
      0x0186: PHI (r4v102 int) = (r4v40 int), (r4v104 int) binds: [B:237:0x0632, B:61:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.fyber.inneractive.sdk.protobuf.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(Object obj) {
        int i;
        int i2;
        int iB;
        int iA;
        int i3;
        int iB2;
        int iA2;
        int iB3;
        int iB4;
        int iB5;
        int serializedSize;
        int iA3;
        int iB6;
        int iB7;
        int iA4;
        int iA5;
        int iB8;
        int iA6;
        int iA7;
        int iB9;
        int iC;
        int iB10;
        int iA8;
        int iB11;
        int i4 = 267386880;
        int i5 = 1048575;
        int i6 = 1;
        int i7 = 0;
        if (this.h) {
            Unsafe unsafe = r;
            int i8 = 0;
            int iB12 = 0;
            while (true) {
                int[] iArr = this.a;
                if (i8 >= iArr.length) {
                    this.n.getClass();
                    return ((z0) obj).unknownFields.a() + iB12;
                }
                int i9 = iArr[i8 + 1];
                int i10 = (i9 & i4) >>> 20;
                int i11 = iArr[i8];
                int i12 = i4;
                long j = i9 & 1048575;
                if (i10 >= FieldType.DOUBLE_LIST_PACKED.id() && i10 <= FieldType.SINT64_LIST_PACKED.id()) {
                    int i13 = this.a[i8 + 2];
                }
                switch (i10) {
                    case 0:
                        if (a(i8, obj)) {
                            iA5 = g2.a(i11, 8, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 1:
                        if (a(i8, obj)) {
                            iA5 = g2.a(i11, 4, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 2:
                        if (a(i8, obj)) {
                            long jD = x3.d(obj, j);
                            iB8 = b0.b(i11);
                            iA6 = b0.a(jD);
                            iA7 = iA6 + iB8;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 3:
                        if (a(i8, obj)) {
                            iA7 = b0.a(x3.d(obj, j)) + b0.b(i11);
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 4:
                        if (a(i8, obj)) {
                            int iC2 = x3.c(obj, j);
                            iB9 = b0.b(i11);
                            iC = iC2 >= 0 ? b0.c(iC2) : 10;
                            iA7 = iC + iB9;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 5:
                        if (a(i8, obj)) {
                            iA5 = g2.a(i11, 8, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 6:
                        if (a(i8, obj)) {
                            iA5 = g2.a(i11, 4, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 7:
                        if (a(i8, obj)) {
                            iA5 = g2.a(i11, 1, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 8:
                        if (a(i8, obj)) {
                            Object objE = x3.e(obj, j);
                            if (objE instanceof s) {
                                iB10 = b0.b(i11);
                                iA8 = b0.a((s) objE);
                            } else {
                                iB10 = b0.b(i11);
                                iA8 = b0.a((String) objE);
                            }
                            iA7 = iA8 + iB10;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 9:
                        if (a(i8, obj)) {
                            Object objE2 = x3.e(obj, j);
                            t2 t2VarC = c(i8);
                            Class cls = u2.a;
                            int iB13 = b0.b(i11);
                            int serializedSize2 = ((b) ((d2) objE2)).getSerializedSize(t2VarC);
                            iA5 = l0.a(serializedSize2, serializedSize2, iB13, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 10:
                        if (a(i8, obj)) {
                            s sVar = (s) x3.e(obj, j);
                            iB10 = b0.b(i11);
                            iA8 = b0.a(sVar);
                            iA7 = iA8 + iB10;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 11:
                        if (a(i8, obj)) {
                            int iC3 = x3.c(obj, j);
                            iB10 = b0.b(i11);
                            iA8 = b0.c(iC3);
                            iA7 = iA8 + iB10;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 12:
                        if (a(i8, obj)) {
                            int iC4 = x3.c(obj, j);
                            iB10 = b0.b(i11);
                            iA8 = b0.a(iC4);
                            iA7 = iA8 + iB10;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 13:
                        if (a(i8, obj)) {
                            iA5 = g2.a(i11, 4, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 14:
                        if (a(i8, obj)) {
                            iA5 = g2.a(i11, 8, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 15:
                        if (a(i8, obj)) {
                            int iC5 = x3.c(obj, j);
                            iB8 = b0.b(i11);
                            iA6 = b0.c(b0.d(iC5));
                            iA7 = iA6 + iB8;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 16:
                        if (a(i8, obj)) {
                            long jD2 = x3.d(obj, j);
                            iB8 = b0.b(i11);
                            iA6 = b0.a(b0.b(jD2));
                            iA7 = iA6 + iB8;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 17:
                        if (a(i8, obj)) {
                            d2 d2Var = (d2) x3.e(obj, j);
                            t2 t2VarC2 = c(i8);
                            iB8 = b0.b(i11) * 2;
                            iA6 = ((b) d2Var).getSerializedSize(t2VarC2);
                            iA7 = iA6 + iB8;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 18:
                        iA7 = u2.b(i11, (List) x3.e(obj, j));
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                    case 19:
                        iA7 = u2.a(i11, (List) x3.e(obj, j));
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                    case 20:
                        List list = (List) x3.e(obj, j);
                        Class cls2 = u2.a;
                        iA7 = list.size() == 0 ? 0 : h2.a(i11, list.size(), u2.c(list));
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                    case 21:
                        List list2 = (List) x3.e(obj, j);
                        Class cls3 = u2.a;
                        int size = list2.size();
                        if (size != 0) {
                            iA7 = h2.a(i11, size, u2.g(list2));
                        }
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                        break;
                    case 22:
                        List list3 = (List) x3.e(obj, j);
                        Class cls4 = u2.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            iA7 = h2.a(i11, size2, u2.b(list3));
                        }
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                        break;
                    case 23:
                        iA7 = u2.b(i11, (List) x3.e(obj, j));
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                    case 24:
                        iA7 = u2.a(i11, (List) x3.e(obj, j));
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                    case 25:
                        List list4 = (List) x3.e(obj, j);
                        Class cls5 = u2.a;
                        int size3 = list4.size();
                        iB12 = (size3 == 0 ? 0 : (b0.b(i11) + 1) * size3) + iB12;
                        i8 += 3;
                        i4 = i12;
                    case 26:
                        iA7 = u2.c(i11, (List) x3.e(obj, j));
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                    case 27:
                        List list5 = (List) x3.e(obj, j);
                        t2 t2VarC3 = c(i8);
                        Class cls6 = u2.a;
                        int size4 = list5.size();
                        if (size4 == 0) {
                            iB11 = 0;
                        } else {
                            iB11 = b0.b(i11) * size4;
                            for (int i14 = 0; i14 < size4; i14++) {
                                int serializedSize3 = ((b) ((d2) list5.get(i14))).getSerializedSize(t2VarC3);
                                iB11 = b0.c(serializedSize3) + serializedSize3 + iB11;
                            }
                        }
                        iB12 = iB11 + iB12;
                        i8 += 3;
                        i4 = i12;
                    case 28:
                        List list6 = (List) x3.e(obj, j);
                        Class cls7 = u2.a;
                        int size5 = list6.size();
                        if (size5 != 0) {
                            iB11 = b0.b(i11) * size5;
                            for (int i15 = 0; i15 < list6.size(); i15++) {
                                iB11 = b0.a((s) list6.get(i15)) + iB11;
                            }
                        }
                        iB12 = iB11 + iB12;
                        i8 += 3;
                        i4 = i12;
                        break;
                    case 29:
                        List list7 = (List) x3.e(obj, j);
                        Class cls8 = u2.a;
                        int size6 = list7.size();
                        if (size6 != 0) {
                            iA7 = h2.a(i11, size6, u2.f(list7));
                        }
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                        break;
                    case 30:
                        List list8 = (List) x3.e(obj, j);
                        Class cls9 = u2.a;
                        int size7 = list8.size();
                        if (size7 != 0) {
                            iA7 = h2.a(i11, size7, u2.a(list8));
                        }
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                        break;
                    case 31:
                        iA7 = u2.a(i11, (List) x3.e(obj, j));
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                    case 32:
                        iA7 = u2.b(i11, (List) x3.e(obj, j));
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                    case 33:
                        List list9 = (List) x3.e(obj, j);
                        Class cls10 = u2.a;
                        int size8 = list9.size();
                        if (size8 != 0) {
                            iA7 = h2.a(i11, size8, u2.d(list9));
                        }
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                        break;
                    case 34:
                        List list10 = (List) x3.e(obj, j);
                        Class cls11 = u2.a;
                        int size9 = list10.size();
                        if (size9 != 0) {
                            iA7 = h2.a(i11, size9, u2.e(list10));
                        }
                        iA5 = iA7 + iB12;
                        iB12 = iA5;
                        i8 += 3;
                        i4 = i12;
                        break;
                    case 35:
                        List list11 = (List) unsafe.getObject(obj, j);
                        Class cls12 = u2.a;
                        int size10 = list11.size() * 8;
                        if (size10 > 0) {
                            iA5 = l0.a(size10, b0.b(i11), size10, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 36:
                        List list12 = (List) unsafe.getObject(obj, j);
                        Class cls13 = u2.a;
                        int size11 = list12.size() * 4;
                        if (size11 > 0) {
                            iA5 = l0.a(size11, b0.b(i11), size11, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 37:
                        int iC6 = u2.c((List) unsafe.getObject(obj, j));
                        if (iC6 > 0) {
                            iA5 = l0.a(iC6, b0.b(i11), iC6, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 38:
                        int iG = u2.g((List) unsafe.getObject(obj, j));
                        if (iG > 0) {
                            iA5 = l0.a(iG, b0.b(i11), iG, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 39:
                        int iB14 = u2.b((List) unsafe.getObject(obj, j));
                        if (iB14 > 0) {
                            iA5 = l0.a(iB14, b0.b(i11), iB14, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 40:
                        List list13 = (List) unsafe.getObject(obj, j);
                        Class cls14 = u2.a;
                        int size12 = list13.size() * 8;
                        if (size12 > 0) {
                            iA5 = l0.a(size12, b0.b(i11), size12, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 41:
                        List list14 = (List) unsafe.getObject(obj, j);
                        Class cls15 = u2.a;
                        int size13 = list14.size() * 4;
                        if (size13 > 0) {
                            iA5 = l0.a(size13, b0.b(i11), size13, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 42:
                        List list15 = (List) unsafe.getObject(obj, j);
                        Class cls16 = u2.a;
                        int size14 = list15.size();
                        if (size14 > 0) {
                            iA5 = l0.a(size14, b0.b(i11), size14, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 43:
                        int iF = u2.f((List) unsafe.getObject(obj, j));
                        if (iF > 0) {
                            iA5 = l0.a(iF, b0.b(i11), iF, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 44:
                        int iA9 = u2.a((List) unsafe.getObject(obj, j));
                        if (iA9 > 0) {
                            iA5 = l0.a(iA9, b0.b(i11), iA9, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 45:
                        List list16 = (List) unsafe.getObject(obj, j);
                        Class cls17 = u2.a;
                        int size15 = list16.size() * 4;
                        if (size15 > 0) {
                            iA5 = l0.a(size15, b0.b(i11), size15, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 46:
                        List list17 = (List) unsafe.getObject(obj, j);
                        Class cls18 = u2.a;
                        int size16 = list17.size() * 8;
                        if (size16 > 0) {
                            iA5 = l0.a(size16, b0.b(i11), size16, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 47:
                        int iD = u2.d((List) unsafe.getObject(obj, j));
                        if (iD > 0) {
                            iA5 = l0.a(iD, b0.b(i11), iD, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 48:
                        int iE = u2.e((List) unsafe.getObject(obj, j));
                        if (iE > 0) {
                            iA5 = l0.a(iE, b0.b(i11), iE, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 49:
                        List list18 = (List) x3.e(obj, j);
                        t2 t2VarC4 = c(i8);
                        Class cls19 = u2.a;
                        int size17 = list18.size();
                        if (size17 != 0) {
                            iB11 = 0;
                            for (int i16 = 0; i16 < size17; i16++) {
                                iB11 = ((b) ((d2) list18.get(i16))).getSerializedSize(t2VarC4) + (b0.b(i11) * 2) + iB11;
                            }
                        }
                        iB12 = iB11 + iB12;
                        i8 += 3;
                        i4 = i12;
                        break;
                    case 50:
                        z1 z1Var = this.p;
                        Object objE3 = x3.e(obj, j);
                        Object objB = b(i8);
                        z1Var.getClass();
                        y1 y1Var = (y1) objE3;
                        if (objB != null) {
                            t54.a();
                            return 0;
                        }
                        if (y1Var.isEmpty()) {
                            continue;
                        } else {
                            Iterator it = y1Var.entrySet().iterator();
                            if (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                entry.getKey();
                                entry.getValue();
                                throw null;
                            }
                        }
                        i8 += 3;
                        i4 = i12;
                    case 51:
                        if (a(obj, i11, i8)) {
                            iA5 = g2.a(i11, 8, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 52:
                        if (a(obj, i11, i8)) {
                            iA5 = g2.a(i11, 4, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 53:
                        if (a(obj, i11, i8)) {
                            long jLongValue = ((Long) x3.e(obj, j)).longValue();
                            iB8 = b0.b(i11);
                            iA6 = b0.a(jLongValue);
                            iA7 = iA6 + iB8;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 54:
                        if (a(obj, i11, i8)) {
                            long jLongValue2 = ((Long) x3.e(obj, j)).longValue();
                            iB8 = b0.b(i11);
                            iA6 = b0.a(jLongValue2);
                            iA7 = iA6 + iB8;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 55:
                        if (a(obj, i11, i8)) {
                            int iIntValue = ((Integer) x3.e(obj, j)).intValue();
                            iB9 = b0.b(i11);
                            if (iIntValue >= 0) {
                                iC = b0.c(iIntValue);
                            }
                            iA7 = iC + iB9;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                        break;
                    case 56:
                        if (a(obj, i11, i8)) {
                            iA5 = g2.a(i11, 8, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 57:
                        if (a(obj, i11, i8)) {
                            iA5 = g2.a(i11, 4, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 58:
                        if (a(obj, i11, i8)) {
                            iA5 = g2.a(i11, 1, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 59:
                        if (a(obj, i11, i8)) {
                            Object objE4 = x3.e(obj, j);
                            if (objE4 instanceof s) {
                                iB10 = b0.b(i11);
                                iA8 = b0.a((s) objE4);
                            } else {
                                iB10 = b0.b(i11);
                                iA8 = b0.a((String) objE4);
                            }
                            iA7 = iA8 + iB10;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 60:
                        if (a(obj, i11, i8)) {
                            Object objE5 = x3.e(obj, j);
                            t2 t2VarC5 = c(i8);
                            Class cls20 = u2.a;
                            int iB15 = b0.b(i11);
                            int serializedSize4 = ((b) ((d2) objE5)).getSerializedSize(t2VarC5);
                            iA5 = l0.a(serializedSize4, serializedSize4, iB15, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 61:
                        if (a(obj, i11, i8)) {
                            s sVar2 = (s) x3.e(obj, j);
                            iB10 = b0.b(i11);
                            iA8 = b0.a(sVar2);
                            iA7 = iA8 + iB10;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 62:
                        if (a(obj, i11, i8)) {
                            int iIntValue2 = ((Integer) x3.e(obj, j)).intValue();
                            iB10 = b0.b(i11);
                            iA8 = b0.c(iIntValue2);
                            iA7 = iA8 + iB10;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 63:
                        if (a(obj, i11, i8)) {
                            int iIntValue3 = ((Integer) x3.e(obj, j)).intValue();
                            iB10 = b0.b(i11);
                            iA8 = b0.a(iIntValue3);
                            iA7 = iA8 + iB10;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 64:
                        if (a(obj, i11, i8)) {
                            iA5 = g2.a(i11, 4, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 65:
                        if (a(obj, i11, i8)) {
                            iA5 = g2.a(i11, 8, iB12);
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 66:
                        if (a(obj, i11, i8)) {
                            int iIntValue4 = ((Integer) x3.e(obj, j)).intValue();
                            iB8 = b0.b(i11);
                            iA6 = b0.c(b0.d(iIntValue4));
                            iA7 = iA6 + iB8;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 67:
                        if (a(obj, i11, i8)) {
                            long jLongValue3 = ((Long) x3.e(obj, j)).longValue();
                            iB8 = b0.b(i11);
                            iA6 = b0.a(b0.b(jLongValue3));
                            iA7 = iA6 + iB8;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    case 68:
                        if (a(obj, i11, i8)) {
                            d2 d2Var2 = (d2) x3.e(obj, j);
                            t2 t2VarC6 = c(i8);
                            iB8 = b0.b(i11) * 2;
                            iA6 = ((b) d2Var2).getSerializedSize(t2VarC6);
                            iA7 = iA6 + iB8;
                            iA5 = iA7 + iB12;
                            iB12 = iA5;
                            i8 += 3;
                            i4 = i12;
                        } else {
                            i8 += 3;
                            i4 = i12;
                        }
                    default:
                        i8 += 3;
                        i4 = i12;
                }
            }
        } else {
            Unsafe unsafe2 = r;
            int i17 = 1048575;
            int i18 = 0;
            int iA10 = 0;
            int i19 = 0;
            while (true) {
                int[] iArr2 = this.a;
                if (i18 >= iArr2.length) {
                    this.n.getClass();
                    int iA11 = ((z0) obj).unknownFields.a() + iA10;
                    if (!this.f) {
                        return iA11;
                    }
                    this.o.getClass();
                    return ((GeneratedMessageLite$ExtendableMessage) obj).extensions.b() + iA11;
                }
                int i20 = iArr2[i18 + 1];
                int i21 = iArr2[i18];
                int i22 = (i20 & 267386880) >>> 20;
                int i23 = i5;
                if (i22 <= 17) {
                    int i24 = iArr2[i18 + 2];
                    int i25 = i24 & i23;
                    i2 = i6 << (i24 >>> 20);
                    i = i7;
                    if (i25 != i17) {
                        i19 = unsafe2.getInt(obj, i25);
                        i17 = i25;
                    }
                } else {
                    i = i7;
                    i2 = i;
                }
                long j2 = i20 & i23;
                switch (i22) {
                    case 0:
                        if ((i2 & i19) != 0) {
                            iA10 = g2.a(i21, 8, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 1:
                        if ((i2 & i19) != 0) {
                            iA10 = g2.a(i21, 4, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 2:
                        if ((i2 & i19) != 0) {
                            long j3 = unsafe2.getLong(obj, j2);
                            iB = b0.b(i21);
                            iA = b0.a(j3);
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 3:
                        if ((i2 & i19) != 0) {
                            long j4 = unsafe2.getLong(obj, j2);
                            iB = b0.b(i21);
                            iA = b0.a(j4);
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 4:
                        if ((i2 & i19) != 0) {
                            int i26 = unsafe2.getInt(obj, j2);
                            iA = b0.b(i21);
                            iB = i26 >= 0 ? b0.c(i26) : 10;
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 5:
                        if ((i2 & i19) != 0) {
                            iA10 = g2.a(i21, 8, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 6:
                        if ((i2 & i19) != 0) {
                            iA10 = g2.a(i21, 4, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 7:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            i6 = i3;
                            iA10 = g2.a(i21, i6, iA10);
                        } else {
                            i6 = i3;
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 8:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            Object object = unsafe2.getObject(obj, j2);
                            if (object instanceof s) {
                                iB2 = b0.b(i21);
                                iA2 = b0.a((s) object);
                            } else {
                                iB2 = b0.b(i21);
                                iA2 = b0.a((String) object);
                            }
                            iB3 = iA2 + iB2;
                            i6 = i3;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 9:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            Object object2 = unsafe2.getObject(obj, j2);
                            t2 t2VarC7 = c(i18);
                            Class cls21 = u2.a;
                            int iB16 = b0.b(i21);
                            int serializedSize5 = ((b) ((d2) object2)).getSerializedSize(t2VarC7);
                            iA10 = l0.a(serializedSize5, serializedSize5, iB16, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 10:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            s sVar3 = (s) unsafe2.getObject(obj, j2);
                            iB2 = b0.b(i21);
                            iA2 = b0.a(sVar3);
                            iB3 = iA2 + iB2;
                            i6 = i3;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 11:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            int i27 = unsafe2.getInt(obj, j2);
                            iB2 = b0.b(i21);
                            iA2 = b0.c(i27);
                            iB3 = iA2 + iB2;
                            i6 = i3;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 12:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            int i28 = unsafe2.getInt(obj, j2);
                            iB2 = b0.b(i21);
                            iA2 = b0.a(i28);
                            iB3 = iA2 + iB2;
                            i6 = i3;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 13:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            iA10 = g2.a(i21, 4, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 14:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            iA10 = g2.a(i21, 8, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 15:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            int i29 = unsafe2.getInt(obj, j2);
                            iB4 = b0.b(i21);
                            iA = b0.c(b0.d(i29));
                            iB = iB4;
                            i6 = i3;
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 16:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            long j5 = unsafe2.getLong(obj, j2);
                            iB4 = b0.b(i21);
                            iA = b0.a(b0.b(j5));
                            iB = iB4;
                            i6 = i3;
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 17:
                        i3 = i6;
                        if ((i2 & i19) != 0) {
                            d2 d2Var3 = (d2) unsafe2.getObject(obj, j2);
                            t2 t2VarC8 = c(i18);
                            iB5 = b0.b(i21) * 2;
                            serializedSize = ((b) d2Var3).getSerializedSize(t2VarC8);
                            iB3 = serializedSize + iB5;
                            i6 = i3;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 18:
                        iB3 = u2.b(i21, (List) unsafe2.getObject(obj, j2));
                        iA10 = iB3 + iA10;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 19:
                        iB3 = u2.a(i21, (List) unsafe2.getObject(obj, j2));
                        iA10 = iB3 + iA10;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 20:
                        i3 = i6;
                        List list19 = (List) unsafe2.getObject(obj, j2);
                        Class cls22 = u2.a;
                        iA3 = list19.size() == 0 ? i : h2.a(i21, list19.size(), u2.c(list19));
                        iA10 = iA3 + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 21:
                        i3 = i6;
                        List list20 = (List) unsafe2.getObject(obj, j2);
                        Class cls23 = u2.a;
                        int size18 = list20.size();
                        if (size18 != 0) {
                            iA3 = h2.a(i21, size18, u2.g(list20));
                        }
                        iA10 = iA3 + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                        break;
                    case 22:
                        i3 = i6;
                        List list21 = (List) unsafe2.getObject(obj, j2);
                        Class cls24 = u2.a;
                        int size19 = list21.size();
                        if (size19 != 0) {
                            iA3 = h2.a(i21, size19, u2.b(list21));
                        }
                        iA10 = iA3 + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                        break;
                    case 23:
                        iB3 = u2.b(i21, (List) unsafe2.getObject(obj, j2));
                        iA10 = iB3 + iA10;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 24:
                        iB3 = u2.a(i21, (List) unsafe2.getObject(obj, j2));
                        iA10 = iB3 + iA10;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 25:
                        i3 = i6;
                        List list22 = (List) unsafe2.getObject(obj, j2);
                        Class cls25 = u2.a;
                        int size20 = list22.size();
                        iA10 = (size20 == 0 ? i : (b0.b(i21) + 1) * size20) + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 26:
                        iB3 = u2.c(i21, (List) unsafe2.getObject(obj, j2));
                        iA10 = iB3 + iA10;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 27:
                        i3 = i6;
                        List list23 = (List) unsafe2.getObject(obj, j2);
                        t2 t2VarC9 = c(i18);
                        Class cls26 = u2.a;
                        int size21 = list23.size();
                        if (size21 == 0) {
                            iB6 = i;
                        } else {
                            iB6 = b0.b(i21) * size21;
                            for (int i30 = i; i30 < size21; i30++) {
                                int serializedSize6 = ((b) ((d2) list23.get(i30))).getSerializedSize(t2VarC9);
                                iB6 += b0.c(serializedSize6) + serializedSize6;
                            }
                        }
                        iA10 = iB6 + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 28:
                        i3 = i6;
                        List list24 = (List) unsafe2.getObject(obj, j2);
                        Class cls27 = u2.a;
                        int size22 = list24.size();
                        if (size22 != 0) {
                            iB6 = b0.b(i21) * size22;
                            for (int i31 = i; i31 < list24.size(); i31++) {
                                iB6 += b0.a((s) list24.get(i31));
                            }
                        }
                        iA10 = iB6 + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                        break;
                    case 29:
                        i3 = i6;
                        List list25 = (List) unsafe2.getObject(obj, j2);
                        Class cls28 = u2.a;
                        int size23 = list25.size();
                        if (size23 != 0) {
                            iA3 = h2.a(i21, size23, u2.f(list25));
                        }
                        iA10 = iA3 + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                        break;
                    case 30:
                        i3 = i6;
                        List list26 = (List) unsafe2.getObject(obj, j2);
                        Class cls29 = u2.a;
                        int size24 = list26.size();
                        if (size24 != 0) {
                            iA3 = h2.a(i21, size24, u2.a(list26));
                        }
                        iA10 = iA3 + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                        break;
                    case 31:
                        iB3 = u2.a(i21, (List) unsafe2.getObject(obj, j2));
                        iA10 = iB3 + iA10;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 32:
                        iB3 = u2.b(i21, (List) unsafe2.getObject(obj, j2));
                        iA10 = iB3 + iA10;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 33:
                        i3 = i6;
                        List list27 = (List) unsafe2.getObject(obj, j2);
                        Class cls30 = u2.a;
                        int size25 = list27.size();
                        if (size25 != 0) {
                            iA3 = h2.a(i21, size25, u2.d(list27));
                        }
                        iA10 = iA3 + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                        break;
                    case 34:
                        i3 = i6;
                        List list28 = (List) unsafe2.getObject(obj, j2);
                        Class cls31 = u2.a;
                        int size26 = list28.size();
                        if (size26 != 0) {
                            iA3 = h2.a(i21, size26, u2.e(list28));
                        }
                        iA10 = iA3 + iA10;
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                        break;
                    case 35:
                        i3 = i6;
                        List list29 = (List) unsafe2.getObject(obj, j2);
                        Class cls32 = u2.a;
                        int size27 = list29.size() * 8;
                        if (size27 > 0) {
                            iA10 = l0.a(size27, b0.b(i21), size27, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 36:
                        i3 = i6;
                        List list30 = (List) unsafe2.getObject(obj, j2);
                        Class cls33 = u2.a;
                        int size28 = list30.size() * 4;
                        if (size28 > 0) {
                            iA10 = l0.a(size28, b0.b(i21), size28, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 37:
                        i3 = i6;
                        int iC7 = u2.c((List) unsafe2.getObject(obj, j2));
                        if (iC7 > 0) {
                            iA10 = l0.a(iC7, b0.b(i21), iC7, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 38:
                        i3 = i6;
                        int iG2 = u2.g((List) unsafe2.getObject(obj, j2));
                        if (iG2 > 0) {
                            iA10 = l0.a(iG2, b0.b(i21), iG2, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 39:
                        i3 = i6;
                        int iB17 = u2.b((List) unsafe2.getObject(obj, j2));
                        if (iB17 > 0) {
                            iA10 = l0.a(iB17, b0.b(i21), iB17, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 40:
                        i3 = i6;
                        List list31 = (List) unsafe2.getObject(obj, j2);
                        Class cls34 = u2.a;
                        int size29 = list31.size() * 8;
                        if (size29 > 0) {
                            iA10 = l0.a(size29, b0.b(i21), size29, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 41:
                        i3 = i6;
                        List list32 = (List) unsafe2.getObject(obj, j2);
                        Class cls35 = u2.a;
                        int size30 = list32.size() * 4;
                        if (size30 > 0) {
                            iA10 = l0.a(size30, b0.b(i21), size30, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 42:
                        i3 = i6;
                        List list33 = (List) unsafe2.getObject(obj, j2);
                        Class cls36 = u2.a;
                        int size31 = list33.size();
                        if (size31 > 0) {
                            iA10 = l0.a(size31, b0.b(i21), size31, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 43:
                        i3 = i6;
                        int iF2 = u2.f((List) unsafe2.getObject(obj, j2));
                        if (iF2 > 0) {
                            iA10 = l0.a(iF2, b0.b(i21), iF2, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 44:
                        i3 = i6;
                        int iA12 = u2.a((List) unsafe2.getObject(obj, j2));
                        if (iA12 > 0) {
                            iA10 = l0.a(iA12, b0.b(i21), iA12, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 45:
                        i3 = i6;
                        List list34 = (List) unsafe2.getObject(obj, j2);
                        Class cls37 = u2.a;
                        int size32 = list34.size() * 4;
                        if (size32 > 0) {
                            iA10 = l0.a(size32, b0.b(i21), size32, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 46:
                        i3 = i6;
                        List list35 = (List) unsafe2.getObject(obj, j2);
                        Class cls38 = u2.a;
                        int size33 = list35.size() * 8;
                        if (size33 > 0) {
                            iA10 = l0.a(size33, b0.b(i21), size33, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 47:
                        i3 = i6;
                        int iD2 = u2.d((List) unsafe2.getObject(obj, j2));
                        if (iD2 > 0) {
                            iA10 = l0.a(iD2, b0.b(i21), iD2, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 48:
                        i3 = i6;
                        int iE2 = u2.e((List) unsafe2.getObject(obj, j2));
                        if (iE2 > 0) {
                            iA10 = l0.a(iE2, b0.b(i21), iE2, iA10);
                        }
                        i6 = i3;
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 49:
                        List list36 = (List) unsafe2.getObject(obj, j2);
                        t2 t2VarC10 = c(i18);
                        Class cls39 = u2.a;
                        int size34 = list36.size();
                        if (size34 == 0) {
                            i3 = i6;
                            iB6 = i;
                            iA10 = iB6 + iA10;
                            i6 = i3;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            int i32 = i;
                            iB6 = i32;
                            while (i32 < size34) {
                                iB6 += ((b) ((d2) list36.get(i32))).getSerializedSize(t2VarC10) + (b0.b(i21) * 2);
                                i32++;
                                i6 = i6;
                            }
                            i3 = i6;
                            iA10 = iB6 + iA10;
                            i6 = i3;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 50:
                        z1 z1Var2 = this.p;
                        Object object3 = unsafe2.getObject(obj, j2);
                        Object objB2 = b(i18);
                        z1Var2.getClass();
                        y1 y1Var2 = (y1) object3;
                        if (objB2 != null) {
                            t54.a();
                            return i;
                        }
                        if (y1Var2.isEmpty()) {
                            continue;
                        } else {
                            Iterator it2 = y1Var2.entrySet().iterator();
                            if (it2.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it2.next();
                                entry2.getKey();
                                entry2.getValue();
                                throw null;
                            }
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 51:
                        if (a(obj, i21, i18)) {
                            iA10 = g2.a(i21, 8, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 52:
                        if (a(obj, i21, i18)) {
                            iA10 = g2.a(i21, 4, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 53:
                        if (a(obj, i21, i18)) {
                            long jLongValue4 = ((Long) x3.e(obj, j2)).longValue();
                            iB = b0.b(i21);
                            iA = b0.a(jLongValue4);
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 54:
                        if (a(obj, i21, i18)) {
                            long jLongValue5 = ((Long) x3.e(obj, j2)).longValue();
                            iB = b0.b(i21);
                            iA = b0.a(jLongValue5);
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 55:
                        if (a(obj, i21, i18)) {
                            int iIntValue5 = ((Integer) x3.e(obj, j2)).intValue();
                            iA = b0.b(i21);
                            if (iIntValue5 >= 0) {
                                iB = b0.c(iIntValue5);
                            }
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                        break;
                    case 56:
                        if (a(obj, i21, i18)) {
                            iA10 = g2.a(i21, 8, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 57:
                        if (a(obj, i21, i18)) {
                            iA10 = g2.a(i21, 4, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 58:
                        if (a(obj, i21, i18)) {
                            iA10 = g2.a(i21, i6, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 59:
                        if (a(obj, i21, i18)) {
                            Object object4 = unsafe2.getObject(obj, j2);
                            if (object4 instanceof s) {
                                iB7 = b0.b(i21);
                                iA4 = b0.a((s) object4);
                            } else {
                                iB7 = b0.b(i21);
                                iA4 = b0.a((String) object4);
                            }
                            iB3 = iA4 + iB7;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 60:
                        if (a(obj, i21, i18)) {
                            Object object5 = unsafe2.getObject(obj, j2);
                            t2 t2VarC11 = c(i18);
                            Class cls40 = u2.a;
                            int iB18 = b0.b(i21);
                            int serializedSize7 = ((b) ((d2) object5)).getSerializedSize(t2VarC11);
                            iA10 = l0.a(serializedSize7, serializedSize7, iB18, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 61:
                        if (a(obj, i21, i18)) {
                            s sVar4 = (s) unsafe2.getObject(obj, j2);
                            iB7 = b0.b(i21);
                            iA4 = b0.a(sVar4);
                            iB3 = iA4 + iB7;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 62:
                        if (a(obj, i21, i18)) {
                            int iIntValue6 = ((Integer) x3.e(obj, j2)).intValue();
                            iB7 = b0.b(i21);
                            iA4 = b0.c(iIntValue6);
                            iB3 = iA4 + iB7;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 63:
                        if (a(obj, i21, i18)) {
                            int iIntValue7 = ((Integer) x3.e(obj, j2)).intValue();
                            iB7 = b0.b(i21);
                            iA4 = b0.a(iIntValue7);
                            iB3 = iA4 + iB7;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 64:
                        if (a(obj, i21, i18)) {
                            iA10 = g2.a(i21, 4, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 65:
                        if (a(obj, i21, i18)) {
                            iA10 = g2.a(i21, 8, iA10);
                        }
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                    case 66:
                        if (a(obj, i21, i18)) {
                            int iIntValue8 = ((Integer) x3.e(obj, j2)).intValue();
                            int iB19 = b0.b(i21);
                            iA = b0.c(b0.d(iIntValue8));
                            iB = iB19;
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 67:
                        if (a(obj, i21, i18)) {
                            long jLongValue6 = ((Long) x3.e(obj, j2)).longValue();
                            iB = b0.b(i21);
                            iA = b0.a(b0.b(jLongValue6));
                            iB3 = iB + iA;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    case 68:
                        if (a(obj, i21, i18)) {
                            d2 d2Var4 = (d2) unsafe2.getObject(obj, j2);
                            t2 t2VarC12 = c(i18);
                            iB5 = b0.b(i21) * 2;
                            serializedSize = ((b) d2Var4).getSerializedSize(t2VarC12);
                            i3 = i6;
                            iB3 = serializedSize + iB5;
                            i6 = i3;
                            iA10 = iB3 + iA10;
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        } else {
                            i18 += 3;
                            i5 = i23;
                            i7 = i;
                        }
                    default:
                        i18 += 3;
                        i5 = i23;
                        i7 = i;
                }
            }
        }
    }

    public final void c(int i, Object obj, Object obj2) {
        long j = this.a[i + 1] & 1048575;
        Object objE = x3.e(obj, j);
        z1 z1Var = this.p;
        if (objE != null) {
            z1Var.getClass();
            if (!((y1) objE).a) {
                this.p.getClass();
                y1 y1Var = y1.b;
                y1 y1Var2 = y1Var.isEmpty() ? new y1() : new y1(y1Var);
                this.p.getClass();
                z1.a(y1Var2, objE);
                x3.a(j, obj, y1Var2);
                objE = y1Var2;
            }
        } else {
            z1Var.getClass();
            y1 y1Var3 = y1.b;
            objE = y1Var3.isEmpty() ? new y1() : new y1(y1Var3);
            x3.a(j, obj, objE);
        }
        this.p.getClass();
        this.p.getClass();
        obj2.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0100 A[PHI: r2
      0x0100: PHI (r2v30 int) = (r2v10 int), (r2v31 int) binds: [B:82:0x0227, B:40:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.fyber.inneractive.sdk.protobuf.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(Object obj) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int length = this.a.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int[] iArr = this.a;
            int i7 = iArr[i6 + 1];
            int i8 = iArr[i6];
            long j = 1048575 & i7;
            int iHashCode = 37;
            int i9 = 1237;
            switch ((i7 & 267386880) >>> 20) {
                case 0:
                    i = i5 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(x3.c.c(obj, j));
                    Charset charset = l1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 1:
                    i2 = i5 * 53;
                    iFloatToIntBits = Float.floatToIntBits(x3.c.d(obj, j));
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 2:
                    i = i5 * 53;
                    jDoubleToLongBits = x3.d(obj, j);
                    Charset charset2 = l1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 3:
                    i = i5 * 53;
                    jDoubleToLongBits = x3.d(obj, j);
                    Charset charset3 = l1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 4:
                    i2 = i5 * 53;
                    iFloatToIntBits = x3.c(obj, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 5:
                    i = i5 * 53;
                    jDoubleToLongBits = x3.d(obj, j);
                    Charset charset4 = l1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 6:
                    i2 = i5 * 53;
                    iFloatToIntBits = x3.c(obj, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 7:
                    i3 = i5 * 53;
                    boolean zA = x3.c.a(obj, j);
                    Charset charset5 = l1.a;
                    if (zA) {
                        i9 = 1231;
                    }
                    i4 = i9 + i3;
                    i5 = i4;
                    break;
                case 8:
                    i2 = i5 * 53;
                    iFloatToIntBits = ((String) x3.e(obj, j)).hashCode();
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 9:
                    Object objE = x3.e(obj, j);
                    if (objE != null) {
                        iHashCode = objE.hashCode();
                    }
                    iFloatToIntBits = i5 * 53;
                    i2 = iHashCode;
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 10:
                    i2 = i5 * 53;
                    iFloatToIntBits = x3.e(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 11:
                    i2 = i5 * 53;
                    iFloatToIntBits = x3.c(obj, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 12:
                    i2 = i5 * 53;
                    iFloatToIntBits = x3.c(obj, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 13:
                    i2 = i5 * 53;
                    iFloatToIntBits = x3.c(obj, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 14:
                    i = i5 * 53;
                    jDoubleToLongBits = x3.d(obj, j);
                    Charset charset6 = l1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 15:
                    i2 = i5 * 53;
                    iFloatToIntBits = x3.c(obj, j);
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 16:
                    i = i5 * 53;
                    jDoubleToLongBits = x3.d(obj, j);
                    Charset charset7 = l1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    i5 = i4;
                    break;
                case 17:
                    Object objE2 = x3.e(obj, j);
                    if (objE2 != null) {
                        iHashCode = objE2.hashCode();
                    }
                    iFloatToIntBits = i5 * 53;
                    i2 = iHashCode;
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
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
                    i2 = i5 * 53;
                    iFloatToIntBits = x3.e(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 50:
                    i2 = i5 * 53;
                    iFloatToIntBits = x3.e(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    i5 = i4;
                    break;
                case 51:
                    if (a(obj, i8, i6)) {
                        i = i5 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) x3.e(obj, j)).doubleValue());
                        Charset charset8 = l1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) x3.e(obj, j)).floatValue());
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (a(obj, i8, i6)) {
                        i = i5 * 53;
                        jDoubleToLongBits = ((Long) x3.e(obj, j)).longValue();
                        Charset charset9 = l1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (a(obj, i8, i6)) {
                        i = i5 * 53;
                        jDoubleToLongBits = ((Long) x3.e(obj, j)).longValue();
                        Charset charset10 = l1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ((Integer) x3.e(obj, j)).intValue();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (a(obj, i8, i6)) {
                        i = i5 * 53;
                        jDoubleToLongBits = ((Long) x3.e(obj, j)).longValue();
                        Charset charset11 = l1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ((Integer) x3.e(obj, j)).intValue();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (a(obj, i8, i6)) {
                        i3 = i5 * 53;
                        boolean zBooleanValue = ((Boolean) x3.e(obj, j)).booleanValue();
                        Charset charset12 = l1.a;
                        if (zBooleanValue) {
                        }
                        i4 = i9 + i3;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ((String) x3.e(obj, j)).hashCode();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = x3.e(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = x3.e(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ((Integer) x3.e(obj, j)).intValue();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ((Integer) x3.e(obj, j)).intValue();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ((Integer) x3.e(obj, j)).intValue();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (a(obj, i8, i6)) {
                        i = i5 * 53;
                        jDoubleToLongBits = ((Long) x3.e(obj, j)).longValue();
                        Charset charset13 = l1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = ((Integer) x3.e(obj, j)).intValue();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (a(obj, i8, i6)) {
                        i = i5 * 53;
                        jDoubleToLongBits = ((Long) x3.e(obj, j)).longValue();
                        Charset charset14 = l1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (a(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iFloatToIntBits = x3.e(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                        i5 = i4;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.n.getClass();
        int iHashCode2 = ((z0) obj).unknownFields.hashCode() + (i5 * 53);
        if (!this.f) {
            return iHashCode2;
        }
        this.o.getClass();
        return ((GeneratedMessageLite$ExtendableMessage) obj).extensions.a.hashCode() + (iHashCode2 * 53);
    }

    public final void e(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i + 1];
        int i3 = iArr[i];
        long j = i2 & 1048575;
        if (a(obj2, i3, i)) {
            Object objE = a(obj, i3, i) ? x3.e(obj, j) : null;
            Object objE2 = x3.e(obj2, j);
            if (objE != null && objE2 != null) {
                x3.a(j, obj, l1.a(objE, objE2));
                b(obj, i3, i);
            } else if (objE2 != null) {
                x3.a(j, obj, objE2);
                b(obj, i3, i);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.protobuf.t2
    public final void c(Object obj) {
        int i;
        int[] iArr;
        int i2 = this.j;
        while (true) {
            i = this.k;
            iArr = this.i;
            if (i2 >= i) {
                break;
            }
            long j = this.a[iArr[i2] + 1] & 1048575;
            Object objE = x3.e(obj, j);
            if (objE != null) {
                this.p.getClass();
                ((y1) objE).a = false;
                x3.a(j, obj, objE);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.m.a(obj, this.i[i]);
            i++;
        }
        this.n.getClass();
        ((z0) obj).unknownFields.e = false;
        if (this.f) {
            this.o.getClass();
            ((GeneratedMessageLite$ExtendableMessage) obj).extensions.e();
        }
    }

    public final t2 c(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        t2 t2Var = (t2) objArr[i2];
        if (t2Var != null) {
            return t2Var;
        }
        t2 t2VarA = p2.c.a((Class) objArr[i2 + 1]);
        this.b[i2] = t2VarA;
        return t2VarA;
    }

    public static long d(int i) {
        return i & 1048575;
    }

    public final void d(int i, Object obj, Object obj2) {
        long j = this.a[i + 1] & 1048575;
        if (a(i, obj2)) {
            Object objE = x3.e(obj, j);
            Object objE2 = x3.e(obj2, j);
            if (objE != null && objE2 != null) {
                x3.a(j, obj, l1.a(objE, objE2));
                b(i, obj);
            } else if (objE2 != null) {
                x3.a(j, obj, objE2);
                b(i, obj);
            }
        }
    }

    public static Field a(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    @Override // com.fyber.inneractive.sdk.protobuf.t2
    public final Object a() {
        k2 k2Var = this.l;
        d2 d2Var = this.e;
        k2Var.getClass();
        return ((z0) d2Var).dynamicMethod(y0.NEW_MUTABLE_INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // com.fyber.inneractive.sdk.protobuf.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object obj3;
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int i2 = iArr[i + 1];
                long j = 1048575 & i2;
                int i3 = iArr[i];
                switch ((i2 & 267386880) >>> 20) {
                    case 0:
                        if (!a(i, obj2)) {
                            obj3 = obj;
                            break;
                        } else {
                            w3 w3Var = x3.c;
                            obj3 = obj;
                            w3Var.a(obj3, j, w3Var.c(obj2, j));
                            b(i, obj3);
                            break;
                        }
                    case 1:
                        if (a(i, obj2)) {
                            w3 w3Var2 = x3.c;
                            w3Var2.a(obj, j, w3Var2.d(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 2:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.d(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 3:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.d(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 4:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.c(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 5:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.d(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 6:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.c(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 7:
                        if (a(i, obj2)) {
                            w3 w3Var3 = x3.c;
                            w3Var3.a(obj, j, w3Var3.a(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 8:
                        if (a(i, obj2)) {
                            x3.a(j, obj, x3.e(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 9:
                        d(i, obj, obj2);
                        obj3 = obj;
                        break;
                    case 10:
                        if (a(i, obj2)) {
                            x3.a(j, obj, x3.e(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 11:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.c(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 12:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.c(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 13:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.c(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 14:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.d(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 15:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.c(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 16:
                        if (a(i, obj2)) {
                            x3.a(obj, j, x3.d(obj2, j));
                            b(i, obj);
                        }
                        obj3 = obj;
                        break;
                    case 17:
                        d(i, obj, obj2);
                        obj3 = obj;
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
                        this.m.a(j, obj, obj2);
                        obj3 = obj;
                        break;
                    case 50:
                        z1 z1Var = this.p;
                        Class cls = u2.a;
                        Object objE = x3.e(obj, j);
                        Object objE2 = x3.e(obj2, j);
                        z1Var.getClass();
                        x3.a(j, obj, z1.a(objE, objE2));
                        obj3 = obj;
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
                        if (a(obj2, i3, i)) {
                            x3.a(j, obj, x3.e(obj2, j));
                            b(obj, i3, i);
                        }
                        obj3 = obj;
                        break;
                    case 60:
                        e(i, obj, obj2);
                        obj3 = obj;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (a(obj2, i3, i)) {
                            x3.a(j, obj, x3.e(obj2, j));
                            b(obj, i3, i);
                        }
                        obj3 = obj;
                        break;
                    case 68:
                        e(i, obj, obj2);
                        obj3 = obj;
                        break;
                }
                i += 3;
                obj = obj3;
            } else {
                Object obj4 = obj;
                o3 o3Var = this.n;
                Class cls2 = u2.a;
                o3Var.getClass();
                z0 z0Var = (z0) obj4;
                n3 n3VarA = z0Var.unknownFields;
                n3 n3Var = ((z0) obj2).unknownFields;
                if (!n3Var.equals(n3.f)) {
                    n3VarA = n3.a(n3VarA, n3Var);
                }
                z0Var.unknownFields = n3VarA;
                if (this.f) {
                    this.o.getClass();
                    n0 n0Var = ((GeneratedMessageLite$ExtendableMessage) obj2).extensions;
                    if (n0Var.a.isEmpty()) {
                        return;
                    }
                    ((GeneratedMessageLite$ExtendableMessage) obj4).ensureExtensionsAreMutable().a(n0Var);
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0387  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i2 a(r2 r2Var, k2 k2Var, t1 t1Var, o3 o3Var, j0 j0Var, z1 z1Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int iCharAt5;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i15;
        String str;
        int i16;
        int i17;
        int iObjectFieldOffset3;
        int i18;
        Field fieldA;
        char cCharAt9;
        int i19;
        Object obj;
        Field fieldA2;
        Object obj2;
        Field fieldA3;
        int i20;
        char cCharAt10;
        int i21;
        char cCharAt11;
        int i22;
        int i23;
        char cCharAt12;
        int i24;
        int i25;
        char cCharAt13;
        if (r2Var != null) {
            boolean z = ((r2Var.d & 1) == 1 ? o2.PROTO2 : o2.PROTO3) == o2.PROTO3;
            String str2 = r2Var.b;
            int length = str2.length();
            if (str2.charAt(0) >= '\ud800') {
                int i26 = 1;
                while (true) {
                    i = i26 + 1;
                    if (str2.charAt(i26) < '\ud800') {
                        break;
                    }
                    i26 = i;
                }
            } else {
                i = 1;
            }
            int i27 = i + 1;
            int iCharAt6 = str2.charAt(i);
            if (iCharAt6 >= 55296) {
                int i28 = iCharAt6 & 8191;
                int i29 = 13;
                while (true) {
                    i25 = i27 + 1;
                    cCharAt13 = str2.charAt(i27);
                    if (cCharAt13 < '\ud800') {
                        break;
                    }
                    i28 |= (cCharAt13 & '\u1fff') << i29;
                    i29 += 13;
                    i27 = i25;
                }
                iCharAt6 = i28 | (cCharAt13 << i29);
                i27 = i25;
            }
            if (iCharAt6 == 0) {
                i4 = 0;
                iCharAt2 = 0;
                iCharAt3 = 0;
                iCharAt4 = 0;
                i3 = 0;
                iCharAt5 = 0;
                i2 = i27;
                iArr = q;
                iCharAt = 0;
            } else {
                int i30 = i27 + 1;
                iCharAt = str2.charAt(i27);
                if (iCharAt >= 55296) {
                    int i31 = iCharAt & 8191;
                    int i32 = 13;
                    while (true) {
                        i12 = i30 + 1;
                        cCharAt8 = str2.charAt(i30);
                        if (cCharAt8 < '\ud800') {
                            break;
                        }
                        i31 |= (cCharAt8 & '\u1fff') << i32;
                        i32 += 13;
                        i30 = i12;
                    }
                    iCharAt = i31 | (cCharAt8 << i32);
                    i30 = i12;
                }
                int i33 = i30 + 1;
                int iCharAt7 = str2.charAt(i30);
                if (iCharAt7 >= 55296) {
                    int i34 = iCharAt7 & 8191;
                    int i35 = 13;
                    while (true) {
                        i11 = i33 + 1;
                        cCharAt7 = str2.charAt(i33);
                        if (cCharAt7 < '\ud800') {
                            break;
                        }
                        i34 |= (cCharAt7 & '\u1fff') << i35;
                        i35 += 13;
                        i33 = i11;
                    }
                    iCharAt7 = i34 | (cCharAt7 << i35);
                    i33 = i11;
                }
                int i36 = i33 + 1;
                iCharAt2 = str2.charAt(i33);
                if (iCharAt2 >= 55296) {
                    int i37 = iCharAt2 & 8191;
                    int i38 = 13;
                    while (true) {
                        i10 = i36 + 1;
                        cCharAt6 = str2.charAt(i36);
                        if (cCharAt6 < '\ud800') {
                            break;
                        }
                        i37 |= (cCharAt6 & '\u1fff') << i38;
                        i38 += 13;
                        i36 = i10;
                    }
                    iCharAt2 = i37 | (cCharAt6 << i38);
                    i36 = i10;
                }
                int i39 = i36 + 1;
                iCharAt3 = str2.charAt(i36);
                if (iCharAt3 >= 55296) {
                    int i40 = iCharAt3 & 8191;
                    int i41 = 13;
                    while (true) {
                        i9 = i39 + 1;
                        cCharAt5 = str2.charAt(i39);
                        if (cCharAt5 < '\ud800') {
                            break;
                        }
                        i40 |= (cCharAt5 & '\u1fff') << i41;
                        i41 += 13;
                        i39 = i9;
                    }
                    iCharAt3 = i40 | (cCharAt5 << i41);
                    i39 = i9;
                }
                int i42 = i39 + 1;
                int iCharAt8 = str2.charAt(i39);
                if (iCharAt8 >= 55296) {
                    int i43 = iCharAt8 & 8191;
                    int i44 = 13;
                    while (true) {
                        i8 = i42 + 1;
                        cCharAt4 = str2.charAt(i42);
                        if (cCharAt4 < '\ud800') {
                            break;
                        }
                        i43 |= (cCharAt4 & '\u1fff') << i44;
                        i44 += 13;
                        i42 = i8;
                    }
                    iCharAt8 = i43 | (cCharAt4 << i44);
                    i42 = i8;
                }
                int i45 = i42 + 1;
                iCharAt4 = str2.charAt(i42);
                if (iCharAt4 >= 55296) {
                    int i46 = iCharAt4 & 8191;
                    int i47 = 13;
                    while (true) {
                        i7 = i45 + 1;
                        cCharAt3 = str2.charAt(i45);
                        if (cCharAt3 < '\ud800') {
                            break;
                        }
                        i46 |= (cCharAt3 & '\u1fff') << i47;
                        i47 += 13;
                        i45 = i7;
                    }
                    iCharAt4 = i46 | (cCharAt3 << i47);
                    i45 = i7;
                }
                int i48 = i45 + 1;
                int iCharAt9 = str2.charAt(i45);
                if (iCharAt9 >= 55296) {
                    int i49 = iCharAt9 & 8191;
                    int i50 = 13;
                    while (true) {
                        i6 = i48 + 1;
                        cCharAt2 = str2.charAt(i48);
                        if (cCharAt2 < '\ud800') {
                            break;
                        }
                        i49 |= (cCharAt2 & '\u1fff') << i50;
                        i50 += 13;
                        i48 = i6;
                    }
                    iCharAt9 = i49 | (cCharAt2 << i50);
                    i48 = i6;
                }
                i2 = i48 + 1;
                iCharAt5 = str2.charAt(i48);
                if (iCharAt5 >= 55296) {
                    int i51 = iCharAt5 & 8191;
                    int i52 = i2;
                    int i53 = 13;
                    while (true) {
                        i5 = i52 + 1;
                        cCharAt = str2.charAt(i52);
                        if (cCharAt < '\ud800') {
                            break;
                        }
                        i51 |= (cCharAt & '\u1fff') << i53;
                        i53 += 13;
                        i52 = i5;
                    }
                    iCharAt5 = i51 | (cCharAt << i53);
                    i2 = i5;
                }
                int[] iArr2 = new int[iCharAt5 + iCharAt4 + iCharAt9];
                i3 = (iCharAt * 2) + iCharAt7;
                int i54 = iCharAt8;
                iArr = iArr2;
                i4 = i54;
            }
            Unsafe unsafe = r;
            Object[] objArr = r2Var.c;
            Class<?> cls = r2Var.a.getClass();
            int[] iArr3 = new int[i4 * 3];
            Object[] objArr2 = new Object[i4 * 2];
            int i55 = iCharAt4 + iCharAt5;
            int i56 = i2;
            int i57 = i55;
            int i58 = iCharAt5;
            int i59 = 0;
            int i60 = 0;
            while (i56 < length) {
                int i61 = i56 + 1;
                int iCharAt10 = str2.charAt(i56);
                int i62 = length;
                if (iCharAt10 >= 55296) {
                    int i63 = iCharAt10 & 8191;
                    int i64 = i61;
                    int i65 = 13;
                    while (true) {
                        i23 = i64 + 1;
                        cCharAt12 = str2.charAt(i64);
                        i24 = i63;
                        if (cCharAt12 < '\ud800') {
                            break;
                        }
                        i63 = i24 | ((cCharAt12 & '\u1fff') << i65);
                        i65 += 13;
                        i64 = i23;
                    }
                    iCharAt10 = i24 | (cCharAt12 << i65);
                    i13 = i23;
                } else {
                    i13 = i61;
                }
                int i66 = i13 + 1;
                int iCharAt11 = str2.charAt(i13);
                int i67 = iCharAt10;
                if (iCharAt11 >= 55296) {
                    int i68 = iCharAt11 & 8191;
                    int i69 = i66;
                    int i70 = 13;
                    while (true) {
                        i21 = i69 + 1;
                        cCharAt11 = str2.charAt(i69);
                        i22 = i68;
                        if (cCharAt11 < '\ud800') {
                            break;
                        }
                        i68 = i22 | ((cCharAt11 & '\u1fff') << i70);
                        i70 += 13;
                        i69 = i21;
                    }
                    iCharAt11 = i22 | (cCharAt11 << i70);
                    i14 = i21;
                } else {
                    i14 = i66;
                }
                Object[] objArr3 = objArr;
                int i71 = iCharAt11 & 255;
                int i72 = iCharAt;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i59] = i60;
                    i59++;
                }
                int[] iArr4 = iArr3;
                if (i71 >= 51) {
                    int i73 = i14 + 1;
                    int iCharAt12 = str2.charAt(i14);
                    char c = '\ud800';
                    if (iCharAt12 >= 55296) {
                        int i74 = iCharAt12 & 8191;
                        int i75 = 13;
                        while (true) {
                            i20 = i73 + 1;
                            cCharAt10 = str2.charAt(i73);
                            if (cCharAt10 < c) {
                                break;
                            }
                            i74 |= (cCharAt10 & '\u1fff') << i75;
                            i75 += 13;
                            i73 = i20;
                            c = '\ud800';
                        }
                        iCharAt12 = i74 | (cCharAt10 << i75);
                        i73 = i20;
                    }
                    int i76 = i71 - 51;
                    int i77 = iCharAt12;
                    if (i76 == 9 || i76 == 17) {
                        i19 = i3 + 1;
                        objArr2[((i60 / 3) * 2) + 1] = objArr3[i3];
                    } else {
                        if (i76 == 12 && !z) {
                            i19 = i3 + 1;
                            objArr2[((i60 / 3) * 2) + 1] = objArr3[i3];
                        }
                        int i78 = i77 * 2;
                        obj = objArr3[i78];
                        if (!(obj instanceof Field)) {
                            fieldA2 = (Field) obj;
                        } else {
                            fieldA2 = a((Class) cls, (String) obj);
                            objArr3[i78] = fieldA2;
                        }
                        int i79 = i73;
                        int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldA2);
                        int i80 = i78 + 1;
                        i17 = i79;
                        obj2 = objArr3[i80];
                        i16 = iObjectFieldOffset4;
                        if (!(obj2 instanceof Field)) {
                            fieldA3 = (Field) obj2;
                        } else {
                            fieldA3 = a((Class) cls, (String) obj2);
                            objArr3[i80] = fieldA3;
                        }
                        iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldA3);
                        str = str2;
                        i15 = 0;
                    }
                    i3 = i19;
                    int i782 = i77 * 2;
                    obj = objArr3[i782];
                    if (!(obj instanceof Field)) {
                    }
                    int i792 = i73;
                    int iObjectFieldOffset42 = (int) unsafe.objectFieldOffset(fieldA2);
                    int i802 = i782 + 1;
                    i17 = i792;
                    obj2 = objArr3[i802];
                    i16 = iObjectFieldOffset42;
                    if (!(obj2 instanceof Field)) {
                    }
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldA3);
                    str = str2;
                    i15 = 0;
                } else {
                    int i81 = i3 + 1;
                    Field fieldA4 = a((Class) cls, (String) objArr3[i3]);
                    if (i71 == 9 || i71 == 17) {
                        objArr2[((i60 / 3) * 2) + 1] = fieldA4.getType();
                    } else {
                        if (i71 == 27 || i71 == 49) {
                            i3 += 2;
                            objArr2[((i60 / 3) * 2) + 1] = objArr3[i81];
                        } else if (i71 == 12 || i71 == 30 || i71 == 44) {
                            if (!z) {
                                i3 += 2;
                                objArr2[((i60 / 3) * 2) + 1] = objArr3[i81];
                            }
                        } else if (i71 == 50) {
                            int i82 = i58 + 1;
                            iArr[i58] = i60;
                            int i83 = (i60 / 3) * 2;
                            int i84 = i3 + 2;
                            objArr2[i83] = objArr3[i81];
                            if ((iCharAt11 & 2048) != 0) {
                                objArr2[i83 + 1] = objArr3[i84];
                                i3 += 3;
                            } else {
                                i3 = i84;
                            }
                            i58 = i82;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA4);
                        if ((iCharAt11 & 4096) == 4096 || i71 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i15 = 0;
                        } else {
                            int i85 = i14 + 1;
                            int iCharAt13 = str2.charAt(i14);
                            if (iCharAt13 >= 55296) {
                                int i86 = iCharAt13 & 8191;
                                int i87 = 13;
                                while (true) {
                                    i18 = i85 + 1;
                                    cCharAt9 = str2.charAt(i85);
                                    if (cCharAt9 < '\ud800') {
                                        break;
                                    }
                                    i86 |= (cCharAt9 & '\u1fff') << i87;
                                    i87 += 13;
                                    i85 = i18;
                                }
                                iCharAt13 = i86 | (cCharAt9 << i87);
                            } else {
                                i18 = i85;
                            }
                            int i88 = (iCharAt13 / 32) + (i72 * 2);
                            Object obj3 = objArr3[i88];
                            if (obj3 instanceof Field) {
                                fieldA = (Field) obj3;
                            } else {
                                fieldA = a((Class) cls, (String) obj3);
                                objArr3[i88] = fieldA;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA);
                            i15 = iCharAt13 % 32;
                            i14 = i18;
                        }
                        str = str2;
                        if (i71 >= 18 && i71 <= 49) {
                            iArr[i57] = iObjectFieldOffset;
                            i57++;
                        }
                        i16 = iObjectFieldOffset;
                        i17 = i14;
                        iObjectFieldOffset3 = iObjectFieldOffset2;
                    }
                    i3 = i81;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA4);
                    if ((iCharAt11 & 4096) == 4096) {
                        iObjectFieldOffset2 = 1048575;
                        i15 = 0;
                        str = str2;
                        if (i71 >= 18) {
                            iArr[i57] = iObjectFieldOffset;
                            i57++;
                        }
                        i16 = iObjectFieldOffset;
                        i17 = i14;
                        iObjectFieldOffset3 = iObjectFieldOffset2;
                    }
                }
                int i89 = i60 + 1;
                iArr4[i60] = i67;
                int i90 = i60 + 2;
                iArr4[i89] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i71 << 20) | i16;
                i60 += 3;
                iArr4[i90] = (i15 << 20) | iObjectFieldOffset3;
                str2 = str;
                objArr = objArr3;
                length = i62;
                iCharAt = i72;
                i56 = i17;
                iArr3 = iArr4;
            }
            return new i2(iArr3, objArr2, iCharAt2, iCharAt3, r2Var.a, z, iArr, iCharAt5, i55, k2Var, t1Var, o3Var, j0Var, z1Var);
        }
        r2Var.getClass();
        t54.a();
        return null;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.t2
    public final void a(Object obj, s2 s2Var, h0 h0Var) throws Throwable {
        h0Var.getClass();
        a(this.n, this.o, obj, s2Var, h0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0710 A[Catch: all -> 0x0721, TryCatch #1 {all -> 0x0721, blocks: (B:214:0x070b, B:216:0x0710, B:218:0x0719, B:222:0x0724), top: B:240:0x070b }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0749 A[LOOP:3: B:233:0x0745->B:235:0x0749, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x072a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(o3 o3Var, j0 j0Var, Object obj, s2 s2Var, h0 h0Var) throws Throwable {
        o3 o3Var2;
        Object obj2;
        i2 i2Var;
        int i;
        int iS;
        int i2;
        x0 x0VarA;
        s2 s2Var2;
        h0 h0Var2;
        s2 s2Var3;
        Object objA;
        i2 i2Var2 = this;
        Object obj3 = obj;
        h0 h0Var3 = h0Var;
        Object objB = null;
        n0 n0VarEnsureExtensionsAreMutable = null;
        while (true) {
            try {
                iS = s2Var.s();
            } catch (Throwable th) {
                th = th;
                o3Var2 = o3Var;
            }
            if (iS >= i2Var2.c) {
                try {
                    int iA = iS <= i2Var2.d ? i2Var2.a(iS, 0) : -1;
                    i2 = iA;
                } catch (Throwable th2) {
                    th = th2;
                    o3Var2 = o3Var;
                }
                if (i2 < 0) {
                    if (iS == Integer.MAX_VALUE) {
                        for (int i3 = i2Var2.j; i3 < i2Var2.k; i3++) {
                            objB = i2Var2.b(i2Var2.i[i3], obj3, objB);
                        }
                        if (objB != null) {
                            o3Var.getClass();
                            o3.a(obj3, objB);
                            return;
                        }
                        return;
                    }
                    if (i2Var2.f) {
                        d2 d2Var = i2Var2.e;
                        j0Var.getClass();
                        x0VarA = h0Var3.a(iS, d2Var);
                    } else {
                        x0VarA = null;
                    }
                    if (x0VarA != null) {
                        if (n0VarEnsureExtensionsAreMutable == null) {
                            j0Var.getClass();
                            n0VarEnsureExtensionsAreMutable = ((GeneratedMessageLite$ExtendableMessage) obj3).ensureExtensionsAreMutable();
                        }
                        n0 n0Var = n0VarEnsureExtensionsAreMutable;
                        j0Var.getClass();
                        try {
                            objB = j0.a(s2Var, x0VarA, h0Var3, n0Var, objB, o3Var);
                            n0VarEnsureExtensionsAreMutable = n0Var;
                            obj2 = obj3;
                            h0Var3 = h0Var;
                        } catch (Throwable th3) {
                            th = th3;
                            o3Var2 = o3Var;
                        }
                    } else {
                        o3Var2 = o3Var;
                        Object obj4 = objB;
                        try {
                            o3Var2.getClass();
                            if (obj4 == null) {
                                z0 z0Var = (z0) obj3;
                                n3 n3Var = z0Var.unknownFields;
                                if (n3Var == n3.f) {
                                    n3Var = new n3();
                                    z0Var.unknownFields = n3Var;
                                }
                                objB = n3Var;
                            } else {
                                objB = obj4;
                            }
                            try {
                                if (!o3.a(objB, s2Var)) {
                                    for (int i4 = i2Var2.j; i4 < i2Var2.k; i4++) {
                                        objB = i2Var2.b(i2Var2.i[i4], obj3, objB);
                                    }
                                    if (objB != null) {
                                        o3.a(obj3, objB);
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj2 = obj3;
                            objB = obj4;
                        }
                    }
                    obj2 = obj3;
                    i2Var = i2Var2;
                } else {
                    o3Var2 = o3Var;
                    Object obj5 = objB;
                    try {
                        int i5 = i2Var2.a[i2 + 1];
                        switch ((267386880 & i5) >>> 20) {
                            case 0:
                                s2Var2 = s2Var;
                                h0Var2 = h0Var3;
                                i2Var = i2Var2;
                                try {
                                } catch (m1 unused) {
                                    obj2 = obj;
                                } catch (Throwable th6) {
                                    th = th6;
                                    obj2 = obj;
                                }
                                try {
                                    x3.c.a(obj, d(i5), s2Var2.h());
                                    obj2 = obj;
                                    i2Var.b(i2, obj2);
                                    i2Var2 = i2Var;
                                    objB = obj5;
                                } catch (m1 unused2) {
                                    obj2 = obj;
                                    objB = obj5;
                                    try {
                                        o3Var2.getClass();
                                        if (objB == null) {
                                        }
                                        if (o3.a(objB, s2Var2)) {
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    obj2 = obj;
                                    objB = obj5;
                                    while (i < i2Var.k) {
                                    }
                                    if (objB != null) {
                                    }
                                    throw th;
                                }
                                h0Var3 = h0Var2;
                                break;
                            case 1:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.c.a(obj2, d(i5), s2Var.k());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 2:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.o());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 3:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.f());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 4:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.d());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 5:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.g());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 6:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.q());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 7:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.c.a(obj2, d(i5), s2Var.r());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 8:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                if ((i5 & 536870912) != 0) {
                                    x3.a(i5 & 1048575, obj2, s2Var.p());
                                } else if (i2Var.g) {
                                    x3.a(i5 & 1048575, obj2, s2Var.n());
                                } else {
                                    x3.a(i5 & 1048575, obj2, s2Var.a());
                                }
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 9:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                if (i2Var.a(i2, obj2)) {
                                    x3.a(d(i5), obj2, l1.a(x3.e(obj2, d(i5)), s2Var.b(i2Var.c(i2), h0Var2)));
                                } else {
                                    x3.a(d(i5), obj2, s2Var.b(i2Var.c(i2), h0Var2));
                                    i2Var.b(i2, obj2);
                                }
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 10:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(d(i5), obj2, s2Var.a());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 11:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.c());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 12:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                int iB = s2Var.b();
                                i2Var.a(i2);
                                x3.a(obj2, d(i5), iB);
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 13:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.m());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 14:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.t());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 15:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.j());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 16:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                x3.a(obj2, d(i5), s2Var.l());
                                i2Var.b(i2, obj2);
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 17:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                if (i2Var.a(i2, obj2)) {
                                    x3.a(d(i5), obj2, l1.a(x3.e(obj2, d(i5)), s2Var.a(i2Var.c(i2), h0Var2)));
                                } else {
                                    x3.a(d(i5), obj2, s2Var.a(i2Var.c(i2), h0Var2));
                                    i2Var.b(i2, obj2);
                                }
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 18:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                s2Var.j(i2Var.m.b(obj2, d(i5)));
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 19:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                s2Var.d(i2Var.m.b(obj2, d(i5)));
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 20:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                s2Var.k(i2Var.m.b(obj2, d(i5)));
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 21:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                s2Var.a(i2Var.m.b(obj2, d(i5)));
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 22:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                s2Var.o(i2Var.m.b(obj2, d(i5)));
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 23:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                s2Var.n(i2Var.m.b(obj2, d(i5)));
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 24:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                s2Var.e(i2Var.m.b(obj2, d(i5)));
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 25:
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                s2Var.l(i2Var.m.b(obj2, d(i5)));
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 26:
                                s2Var2 = s2Var;
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                try {
                                    i2Var.a(obj2, i5, s2Var2);
                                    i2Var2 = i2Var;
                                    objB = obj5;
                                } catch (m1 unused3) {
                                    objB = obj5;
                                    o3Var2.getClass();
                                    if (objB == null) {
                                    }
                                    if (o3.a(objB, s2Var2)) {
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    objB = obj5;
                                    while (i < i2Var.k) {
                                    }
                                    if (objB != null) {
                                    }
                                    throw th;
                                }
                                h0Var3 = h0Var2;
                                break;
                            case 27:
                                obj2 = obj3;
                                try {
                                    i2Var2.a(obj2, i5, s2Var, i2Var2.c(i2), h0Var);
                                    i2Var = i2Var2;
                                    h0Var2 = h0Var;
                                    i2Var2 = i2Var;
                                    objB = obj5;
                                } catch (m1 unused4) {
                                    i2Var = i2Var2;
                                    s2Var2 = s2Var;
                                    h0Var2 = h0Var;
                                    objB = obj5;
                                    o3Var2.getClass();
                                    if (objB == null) {
                                    }
                                    if (o3.a(objB, s2Var2)) {
                                    }
                                }
                                h0Var3 = h0Var2;
                                break;
                            case 28:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.h(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 29:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.i(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 30:
                                obj2 = obj3;
                                List listB = i2Var2.m.b(obj2, d(i5));
                                s2Var.p(listB);
                                i2Var2.a(i2);
                                objA = u2.a(iS, listB, obj5, o3Var2);
                                objB = objA;
                                h0Var3 = h0Var;
                                break;
                            case 31:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.f(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 32:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.m(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 33:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.c(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 34:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.g(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 35:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.j(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 36:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.d(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 37:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.k(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 38:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.a(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 39:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.o(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 40:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.n(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 41:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.e(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 42:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.l(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 43:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.i(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 44:
                                obj2 = obj3;
                                List listB2 = i2Var2.m.b(obj2, d(i5));
                                s2Var.p(listB2);
                                i2Var2.a(i2);
                                objA = u2.a(iS, listB2, obj5, o3Var2);
                                objB = objA;
                                h0Var3 = h0Var;
                                break;
                            case 45:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.f(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 46:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.m(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 47:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                s2Var3.c(i2Var2.m.b(obj2, d(i5)));
                                h0Var2 = h0Var;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 48:
                                s2Var3 = s2Var;
                                obj2 = obj3;
                                try {
                                    s2Var3.g(i2Var2.m.b(obj2, d(i5)));
                                    h0Var2 = h0Var;
                                    i2Var = i2Var2;
                                    i2Var2 = i2Var;
                                    objB = obj5;
                                } catch (m1 unused5) {
                                    h0Var2 = h0Var;
                                    i2Var = i2Var2;
                                    s2Var2 = s2Var3;
                                    objB = obj5;
                                    o3Var2.getClass();
                                    if (objB == null) {
                                    }
                                    if (o3.a(objB, s2Var2)) {
                                    }
                                }
                                h0Var3 = h0Var2;
                                break;
                            case 49:
                                try {
                                    obj2 = obj3;
                                } catch (m1 unused6) {
                                    h0Var2 = h0Var;
                                    s2Var2 = s2Var;
                                    obj2 = obj3;
                                    i2Var = i2Var2;
                                    objB = obj5;
                                    o3Var2.getClass();
                                    if (objB == null) {
                                    }
                                    if (o3.a(objB, s2Var2)) {
                                    }
                                }
                                try {
                                    try {
                                        i2Var2.a(obj2, d(i5), s2Var, i2Var2.c(i2), h0Var);
                                        s2Var3 = s2Var;
                                        h0Var2 = h0Var;
                                        i2Var = i2Var2;
                                        i2Var2 = i2Var;
                                        objB = obj5;
                                    } catch (m1 unused7) {
                                        h0Var2 = h0Var;
                                        i2Var = i2Var2;
                                        s2Var2 = s2Var;
                                        objB = obj5;
                                        o3Var2.getClass();
                                        if (objB == null) {
                                        }
                                        if (o3.a(objB, s2Var2)) {
                                        }
                                    }
                                    h0Var3 = h0Var2;
                                    break;
                                } catch (Throwable th10) {
                                    th = th10;
                                    i2Var = i2Var2;
                                    objB = obj5;
                                    while (i < i2Var.k) {
                                    }
                                    if (objB != null) {
                                    }
                                    throw th;
                                }
                            case 50:
                                i2Var2.c(i2, obj3, i2Var2.b(i2));
                                throw null;
                                break;
                            case 51:
                                x3.a(d(i5), obj3, Double.valueOf(s2Var.h()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 52:
                                x3.a(d(i5), obj3, Float.valueOf(s2Var.k()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 53:
                                x3.a(d(i5), obj3, Long.valueOf(s2Var.o()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 54:
                                x3.a(d(i5), obj3, Long.valueOf(s2Var.f()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 55:
                                x3.a(d(i5), obj3, Integer.valueOf(s2Var.d()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 56:
                                x3.a(d(i5), obj3, Long.valueOf(s2Var.g()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 57:
                                x3.a(d(i5), obj3, Integer.valueOf(s2Var.q()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 58:
                                x3.a(d(i5), obj3, Boolean.valueOf(s2Var.r()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 59:
                                if ((i5 & 536870912) != 0) {
                                    x3.a(i5 & 1048575, obj3, s2Var.p());
                                } else if (i2Var2.g) {
                                    x3.a(i5 & 1048575, obj3, s2Var.n());
                                } else {
                                    x3.a(i5 & 1048575, obj3, s2Var.a());
                                }
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 60:
                                if (i2Var2.a(obj3, iS, i2)) {
                                    x3.a(d(i5), obj3, l1.a(x3.e(obj3, d(i5)), s2Var.b(i2Var2.c(i2), h0Var3)));
                                } else {
                                    x3.a(d(i5), obj3, s2Var.b(i2Var2.c(i2), h0Var3));
                                    i2Var2.b(i2, obj3);
                                }
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 61:
                                x3.a(d(i5), obj3, s2Var.a());
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 62:
                                x3.a(d(i5), obj3, Integer.valueOf(s2Var.c()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 63:
                                int iB2 = s2Var.b();
                                i2Var2.a(i2);
                                x3.a(d(i5), obj3, Integer.valueOf(iB2));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 64:
                                x3.a(d(i5), obj3, Integer.valueOf(s2Var.m()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 65:
                                x3.a(d(i5), obj3, Long.valueOf(s2Var.t()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 66:
                                x3.a(d(i5), obj3, Integer.valueOf(s2Var.j()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 67:
                                x3.a(d(i5), obj3, Long.valueOf(s2Var.l()));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            case 68:
                                x3.a(d(i5), obj3, s2Var.a(i2Var2.c(i2), h0Var3));
                                i2Var2.b(obj3, iS, i2);
                                h0Var2 = h0Var3;
                                obj2 = obj3;
                                i2Var = i2Var2;
                                i2Var2 = i2Var;
                                objB = obj5;
                                h0Var3 = h0Var2;
                                break;
                            default:
                                if (obj5 == null) {
                                    try {
                                        o3Var2.getClass();
                                        objB = new n3();
                                    } catch (m1 unused8) {
                                        s2Var2 = s2Var;
                                        h0Var2 = h0Var3;
                                        obj2 = obj3;
                                        i2Var = i2Var2;
                                        objB = obj5;
                                        o3Var2.getClass();
                                        if (objB == null) {
                                            z0 z0Var2 = (z0) obj2;
                                            n3 n3Var2 = z0Var2.unknownFields;
                                            if (n3Var2 == n3.f) {
                                                n3Var2 = new n3();
                                                z0Var2.unknownFields = n3Var2;
                                            }
                                            objB = n3Var2;
                                        }
                                        if (o3.a(objB, s2Var2)) {
                                            for (int i6 = i2Var.j; i6 < i2Var.k; i6++) {
                                                objB = i2Var.b(i2Var.i[i6], obj2, objB);
                                            }
                                            if (objB != null) {
                                                o3.a(obj2, objB);
                                                return;
                                            }
                                            return;
                                        }
                                        i2Var2 = i2Var;
                                        h0Var3 = h0Var2;
                                        obj3 = obj2;
                                    }
                                } else {
                                    objB = obj5;
                                }
                                try {
                                    o3Var2.getClass();
                                } catch (m1 unused9) {
                                    s2Var2 = s2Var;
                                    h0Var2 = h0Var3;
                                    obj2 = obj3;
                                    i2Var = i2Var2;
                                    o3Var2.getClass();
                                    if (objB == null) {
                                    }
                                    if (o3.a(objB, s2Var2)) {
                                    }
                                }
                                if (!o3.a(objB, s2Var)) {
                                    for (int i7 = i2Var2.j; i7 < i2Var2.k; i7++) {
                                        objB = i2Var2.b(i2Var2.i[i7], obj3, objB);
                                    }
                                    if (objB != null) {
                                        o3.a(obj3, objB);
                                        return;
                                    }
                                    return;
                                }
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        obj2 = obj3;
                    }
                }
                obj3 = obj2;
            }
            for (i = i2Var.j; i < i2Var.k; i++) {
                objB = i2Var.b(i2Var.i[i], obj2, objB);
            }
            if (objB != null) {
                o3Var2.getClass();
                o3.a(obj2, objB);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01cb  */
    @Override // com.fyber.inneractive.sdk.protobuf.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(Object obj, Object obj2) {
        int length = this.a.length;
        int i = 0;
        while (true) {
            boolean zA = true;
            if (i < length) {
                int[] iArr = this.a;
                int i2 = iArr[i + 1];
                long j = i2 & 1048575;
                switch ((i2 & 267386880) >>> 20) {
                    case 0:
                        if (a(i, obj, obj2)) {
                            w3 w3Var = x3.c;
                            if (Double.doubleToLongBits(w3Var.c(obj, j)) != Double.doubleToLongBits(w3Var.c(obj2, j))) {
                                zA = false;
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (a(i, obj, obj2)) {
                            w3 w3Var2 = x3.c;
                            if (Float.floatToIntBits(w3Var2.d(obj, j)) != Float.floatToIntBits(w3Var2.d(obj2, j))) {
                            }
                        }
                        break;
                    case 2:
                        if (!a(i, obj, obj2) || x3.d(obj, j) != x3.d(obj2, j)) {
                        }
                        break;
                    case 3:
                        if (!a(i, obj, obj2) || x3.d(obj, j) != x3.d(obj2, j)) {
                        }
                        break;
                    case 4:
                        if (!a(i, obj, obj2) || x3.c(obj, j) != x3.c(obj2, j)) {
                        }
                        break;
                    case 5:
                        if (!a(i, obj, obj2) || x3.d(obj, j) != x3.d(obj2, j)) {
                        }
                        break;
                    case 6:
                        if (!a(i, obj, obj2) || x3.c(obj, j) != x3.c(obj2, j)) {
                        }
                        break;
                    case 7:
                        if (a(i, obj, obj2)) {
                            w3 w3Var3 = x3.c;
                            if (w3Var3.a(obj, j) != w3Var3.a(obj2, j)) {
                            }
                        }
                        break;
                    case 8:
                        if (!a(i, obj, obj2) || !u2.a(x3.e(obj, j), x3.e(obj2, j))) {
                        }
                        break;
                    case 9:
                        if (!a(i, obj, obj2) || !u2.a(x3.e(obj, j), x3.e(obj2, j))) {
                        }
                        break;
                    case 10:
                        if (!a(i, obj, obj2) || !u2.a(x3.e(obj, j), x3.e(obj2, j))) {
                        }
                        break;
                    case 11:
                        if (!a(i, obj, obj2) || x3.c(obj, j) != x3.c(obj2, j)) {
                        }
                        break;
                    case 12:
                        if (!a(i, obj, obj2) || x3.c(obj, j) != x3.c(obj2, j)) {
                        }
                        break;
                    case 13:
                        if (!a(i, obj, obj2) || x3.c(obj, j) != x3.c(obj2, j)) {
                        }
                        break;
                    case 14:
                        if (!a(i, obj, obj2) || x3.d(obj, j) != x3.d(obj2, j)) {
                        }
                        break;
                    case 15:
                        if (!a(i, obj, obj2) || x3.c(obj, j) != x3.c(obj2, j)) {
                        }
                        break;
                    case 16:
                        if (!a(i, obj, obj2) || x3.d(obj, j) != x3.d(obj2, j)) {
                        }
                        break;
                    case 17:
                        if (!a(i, obj, obj2) || !u2.a(x3.e(obj, j), x3.e(obj2, j))) {
                        }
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
                        zA = u2.a(x3.e(obj, j), x3.e(obj2, j));
                        break;
                    case 50:
                        zA = u2.a(x3.e(obj, j), x3.e(obj2, j));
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
                        long j2 = iArr[i + 2] & 1048575;
                        if (x3.c(obj, j2) != x3.c(obj2, j2) || !u2.a(x3.e(obj, j), x3.e(obj2, j))) {
                        }
                        break;
                }
                if (!zA) {
                    return false;
                }
                i += 3;
            } else {
                this.n.getClass();
                n3 n3Var = ((z0) obj).unknownFields;
                this.n.getClass();
                if (!n3Var.equals(((z0) obj2).unknownFields)) {
                    return false;
                }
                if (!this.f) {
                    return true;
                }
                this.o.getClass();
                n0 n0Var = ((GeneratedMessageLite$ExtendableMessage) obj).extensions;
                this.o.getClass();
                return n0Var.equals(((GeneratedMessageLite$ExtendableMessage) obj2).extensions);
            }
        }
    }

    public final int a(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, long j, int i6, long j2, f fVar) throws n1 {
        int iA;
        int iA2;
        int iA3;
        int i7;
        int i8;
        int iC;
        Unsafe unsafe = r;
        k1 k1VarB = (k1) unsafe.getObject(obj, j2);
        if (!((c) k1VarB).a) {
            int size = k1VarB.size();
            k1VarB = k1VarB.b(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, k1VarB);
        }
        k1 k1Var = k1VarB;
        switch (i6) {
            case 18:
            case 35:
                if (i4 == 2) {
                    d0 d0Var = (d0) k1Var;
                    int iD = g.d(bArr, i, fVar);
                    int i9 = fVar.a + iD;
                    while (iD < i9) {
                        d0Var.a(Double.longBitsToDouble(g.b(iD, bArr)));
                        iD += 8;
                    }
                    if (iD == i9) {
                        return iD;
                    }
                    oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return 0;
                }
                if (i4 != 1) {
                    return i;
                }
                d0 d0Var2 = (d0) k1Var;
                d0Var2.a(Double.longBitsToDouble(g.b(i, bArr)));
                int i10 = i + 8;
                while (i10 < i2) {
                    int iA4 = i10 + 1;
                    byte b = bArr[i10];
                    if (b >= 0) {
                        fVar.a = b;
                    } else {
                        iA4 = g.a(b, bArr, iA4, fVar);
                    }
                    if (i3 != fVar.a) {
                        return i10;
                    }
                    d0Var2.a(Double.longBitsToDouble(g.b(iA4, bArr)));
                    i10 = iA4 + 8;
                }
                return i10;
            case 19:
            case 36:
                if (i4 == 2) {
                    q0 q0Var = (q0) k1Var;
                    int iD2 = g.d(bArr, i, fVar);
                    int i11 = fVar.a + iD2;
                    while (iD2 < i11) {
                        q0Var.a(Float.intBitsToFloat(g.a(iD2, bArr)));
                        iD2 += 4;
                    }
                    if (iD2 == i11) {
                        return iD2;
                    }
                    oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return 0;
                }
                if (i4 != 5) {
                    return i;
                }
                q0 q0Var2 = (q0) k1Var;
                q0Var2.a(Float.intBitsToFloat(g.a(i, bArr)));
                for (int i12 = i + 4; i12 < i2; i12 = iA + 4) {
                    iA = i12 + 1;
                    byte b2 = bArr[i12];
                    if (b2 >= 0) {
                        fVar.a = b2;
                    } else {
                        iA = g.a(b2, bArr, iA, fVar);
                    }
                    if (i3 != fVar.a) {
                        return i12;
                    }
                    q0Var2.a(Float.intBitsToFloat(g.a(iA, bArr)));
                }
                return i12;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i4 == 2) {
                    u1 u1Var = (u1) k1Var;
                    int iD3 = g.d(bArr, i, fVar);
                    int i13 = fVar.a + iD3;
                    while (iD3 < i13) {
                        iD3 = g.e(bArr, iD3, fVar);
                        u1Var.a(fVar.b);
                    }
                    if (iD3 == i13) {
                        return iD3;
                    }
                    oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return 0;
                }
                if (i4 != 0) {
                    return i;
                }
                u1 u1Var2 = (u1) k1Var;
                int iE = g.e(bArr, i, fVar);
                u1Var2.a(fVar.b);
                while (iE < i2) {
                    int iA5 = iE + 1;
                    byte b3 = bArr[iE];
                    if (b3 >= 0) {
                        fVar.a = b3;
                    } else {
                        iA5 = g.a(b3, bArr, iA5, fVar);
                    }
                    if (i3 != fVar.a) {
                        return iE;
                    }
                    iE = g.e(bArr, iA5, fVar);
                    u1Var2.a(fVar.b);
                }
                return iE;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i4 == 2) {
                    return g.a(bArr, i, k1Var, fVar);
                }
                return i4 == 0 ? g.c(i3, bArr, i, i2, k1Var, fVar) : i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i4 == 2) {
                    u1 u1Var3 = (u1) k1Var;
                    int iD4 = g.d(bArr, i, fVar);
                    int i14 = fVar.a + iD4;
                    while (iD4 < i14) {
                        u1Var3.a(g.b(iD4, bArr));
                        iD4 += 8;
                    }
                    if (iD4 == i14) {
                        return iD4;
                    }
                    oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return 0;
                }
                if (i4 != 1) {
                    return i;
                }
                u1 u1Var4 = (u1) k1Var;
                u1Var4.a(g.b(i, bArr));
                for (int i15 = i + 8; i15 < i2; i15 = iA2 + 8) {
                    iA2 = i15 + 1;
                    byte b4 = bArr[i15];
                    if (b4 >= 0) {
                        fVar.a = b4;
                    } else {
                        iA2 = g.a(b4, bArr, iA2, fVar);
                    }
                    if (i3 != fVar.a) {
                        return i15;
                    }
                    u1Var4.a(g.b(iA2, bArr));
                }
                return i15;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i4 == 2) {
                    a1 a1Var = (a1) k1Var;
                    int iD5 = g.d(bArr, i, fVar);
                    int i16 = fVar.a + iD5;
                    while (iD5 < i16) {
                        a1Var.c(g.a(iD5, bArr));
                        iD5 += 4;
                    }
                    if (iD5 == i16) {
                        return iD5;
                    }
                    oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return 0;
                }
                if (i4 != 5) {
                    return i;
                }
                a1 a1Var2 = (a1) k1Var;
                a1Var2.c(g.a(i, bArr));
                for (int i17 = i + 4; i17 < i2; i17 = iA3 + 4) {
                    iA3 = i17 + 1;
                    byte b5 = bArr[i17];
                    if (b5 >= 0) {
                        fVar.a = b5;
                    } else {
                        iA3 = g.a(b5, bArr, iA3, fVar);
                    }
                    if (i3 != fVar.a) {
                        return i17;
                    }
                    a1Var2.c(g.a(iA3, bArr));
                }
                return i17;
            case 25:
            case 42:
                if (i4 == 2) {
                    j jVar = (j) k1Var;
                    int iD6 = g.d(bArr, i, fVar);
                    int i18 = fVar.a + iD6;
                    while (iD6 < i18) {
                        iD6 = g.e(bArr, iD6, fVar);
                        jVar.a(fVar.b != 0);
                    }
                    if (iD6 == i18) {
                        return iD6;
                    }
                    oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return 0;
                }
                if (i4 != 0) {
                    return i;
                }
                j jVar2 = (j) k1Var;
                int iE2 = g.e(bArr, i, fVar);
                jVar2.a(fVar.b != 0);
                while (iE2 < i2) {
                    int iA6 = iE2 + 1;
                    byte b6 = bArr[iE2];
                    if (b6 >= 0) {
                        fVar.a = b6;
                    } else {
                        iA6 = g.a(b6, bArr, iA6, fVar);
                    }
                    if (i3 != fVar.a) {
                        return iE2;
                    }
                    iE2 = g.e(bArr, iA6, fVar);
                    jVar2.a(fVar.b != 0);
                }
                return iE2;
            case 26:
                i7 = i;
                if (i4 == 2) {
                    if ((j & 536870912) == 0) {
                        return g.a(i3, bArr, i7, i2, k1Var, fVar);
                    }
                    return g.b(i3, bArr, i7, i2, k1Var, fVar);
                }
                return i7;
            case 27:
                i7 = i;
                if (i4 == 2) {
                    t2 t2VarC = c(i5);
                    int iA7 = g.a(t2VarC, bArr, i7, i2, fVar);
                    k1Var.add(fVar.c);
                    while (iA7 < i2) {
                        int iA8 = iA7 + 1;
                        byte b7 = bArr[iA7];
                        if (b7 >= 0) {
                            fVar.a = b7;
                        } else {
                            iA8 = g.a(b7, bArr, iA8, fVar);
                        }
                        if (i3 != fVar.a) {
                            return iA7;
                        }
                        iA7 = g.a(t2VarC, bArr, iA8, i2, fVar);
                        k1Var.add(fVar.c);
                    }
                    return iA7;
                }
                return i7;
            case 28:
                i7 = i;
                if (i4 == 2) {
                    int iD7 = g.d(bArr, i7, fVar);
                    int i19 = fVar.a;
                    if (i19 >= 0) {
                        if (i19 > bArr.length - iD7) {
                            oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                            return 0;
                        }
                        if (i19 == 0) {
                            k1Var.add(s.b);
                        } else {
                            int i20 = iD7 + i19;
                            s.a(iD7, i20, bArr.length);
                            k1Var.add(new q(s.c.a(bArr, iD7, i19)));
                            iD7 = i20;
                        }
                        while (iD7 < i2) {
                            int iA9 = iD7 + 1;
                            byte b8 = bArr[iD7];
                            if (b8 >= 0) {
                                fVar.a = b8;
                            } else {
                                iA9 = g.a(b8, bArr, iA9, fVar);
                            }
                            if (i3 != fVar.a) {
                                return iD7;
                            }
                            iD7 = iA9 + 1;
                            byte b9 = bArr[iA9];
                            if (b9 >= 0) {
                                fVar.a = b9;
                            } else {
                                iD7 = g.a(b9, bArr, iD7, fVar);
                            }
                            int i21 = fVar.a;
                            if (i21 >= 0) {
                                if (i21 > bArr.length - iD7) {
                                    oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                    return 0;
                                }
                                if (i21 == 0) {
                                    k1Var.add(s.b);
                                } else {
                                    int i22 = iD7 + i21;
                                    s.a(iD7, i22, bArr.length);
                                    k1Var.add(new q(s.c.a(bArr, iD7, i21)));
                                    iD7 = i22;
                                }
                            } else {
                                oo3.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                return 0;
                            }
                        }
                        return iD7;
                    }
                    oo3.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                    return 0;
                }
                return i7;
            case 30:
            case 44:
                i8 = i;
                if (i4 != 2) {
                    if (i4 == 0) {
                        iC = g.c(i3, bArr, i8, i2, k1Var, fVar);
                    }
                    return i8;
                }
                iC = g.a(bArr, i8, k1Var, fVar);
                z0 z0Var = (z0) obj;
                n3 n3Var = z0Var.unknownFields;
                if (n3Var == n3.f) {
                    n3Var = null;
                }
                a(i5);
                Class cls = u2.a;
                if (n3Var != null) {
                    z0Var.unknownFields = n3Var;
                }
                return iC;
            case 33:
            case 47:
                i8 = i;
                if (i4 == 2) {
                    a1 a1Var3 = (a1) k1Var;
                    int iD8 = g.d(bArr, i8, fVar);
                    int i23 = fVar.a + iD8;
                    while (iD8 < i23) {
                        int i24 = iD8 + 1;
                        byte b10 = bArr[iD8];
                        if (b10 >= 0) {
                            fVar.a = b10;
                            iD8 = i24;
                        } else {
                            iD8 = g.a(b10, bArr, i24, fVar);
                        }
                        a1Var3.c(w.b(fVar.a));
                    }
                    if (iD8 == i23) {
                        return iD8;
                    }
                    oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return 0;
                }
                if (i4 == 0) {
                    a1 a1Var4 = (a1) k1Var;
                    int iD9 = g.d(bArr, i8, fVar);
                    a1Var4.c(w.b(fVar.a));
                    while (iD9 < i2) {
                        int iA10 = iD9 + 1;
                        byte b11 = bArr[iD9];
                        if (b11 >= 0) {
                            fVar.a = b11;
                        } else {
                            iA10 = g.a(b11, bArr, iA10, fVar);
                        }
                        if (i3 != fVar.a) {
                            return iD9;
                        }
                        iD9 = iA10 + 1;
                        byte b12 = bArr[iA10];
                        if (b12 >= 0) {
                            fVar.a = b12;
                        } else {
                            iD9 = g.a(b12, bArr, iD9, fVar);
                        }
                        a1Var4.c(w.b(fVar.a));
                    }
                    return iD9;
                }
                return i8;
            case 34:
            case 48:
                i8 = i;
                if (i4 == 2) {
                    u1 u1Var5 = (u1) k1Var;
                    int iD10 = g.d(bArr, i8, fVar);
                    int i25 = fVar.a + iD10;
                    while (iD10 < i25) {
                        iD10 = g.e(bArr, iD10, fVar);
                        u1Var5.a(w.a(fVar.b));
                    }
                    if (iD10 == i25) {
                        return iD10;
                    }
                    oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return 0;
                }
                if (i4 == 0) {
                    u1 u1Var6 = (u1) k1Var;
                    int iE3 = g.e(bArr, i8, fVar);
                    u1Var6.a(w.a(fVar.b));
                    while (iE3 < i2) {
                        int iA11 = iE3 + 1;
                        byte b13 = bArr[iE3];
                        if (b13 >= 0) {
                            fVar.a = b13;
                        } else {
                            iA11 = g.a(b13, bArr, iA11, fVar);
                        }
                        if (i3 != fVar.a) {
                            return iE3;
                        }
                        iE3 = g.e(bArr, iA11, fVar);
                        u1Var6.a(w.a(fVar.b));
                    }
                    return iE3;
                }
                return i8;
            case 49:
                if (i4 == 3) {
                    t2 t2VarC2 = c(i5);
                    int i26 = (i3 & (-8)) | 4;
                    int iA12 = g.a(t2VarC2, bArr, i, i2, i26, fVar);
                    byte[] bArr2 = bArr;
                    int i27 = i2;
                    int i28 = i26;
                    f fVar2 = fVar;
                    k1Var.add(fVar2.c);
                    while (iA12 < i27) {
                        int iD11 = g.d(bArr2, iA12, fVar2);
                        if (i3 != fVar2.a) {
                            return iA12;
                        }
                        byte[] bArr3 = bArr2;
                        int i29 = i28;
                        int i30 = i27;
                        f fVar3 = fVar2;
                        iA12 = g.a(t2VarC2, bArr3, iD11, i30, i29, fVar3);
                        k1Var.add(fVar3.c);
                        i28 = i29;
                        bArr2 = bArr3;
                        i27 = i30;
                        fVar2 = fVar3;
                    }
                    return iA12;
                }
            default:
                return i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0375  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, c0 c0Var) {
        Iterator itD;
        Map.Entry entry;
        if (this.f) {
            this.o.getClass();
            n0 n0Var = ((GeneratedMessageLite$ExtendableMessage) obj).extensions;
            if (n0Var.a.isEmpty()) {
                itD = null;
                entry = null;
            } else {
                itD = n0Var.d();
                entry = (Map.Entry) itD.next();
            }
        }
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int[] iArr = this.a;
            int i2 = iArr[i + 1];
            int i3 = iArr[i];
            while (entry != null) {
                this.o.getClass();
                if (((w0) entry.getKey()).b <= i3) {
                    this.o.getClass();
                    j0.a(c0Var, entry);
                    entry = itD.hasNext() ? (Map.Entry) itD.next() : null;
                } else {
                    switch ((267386880 & i2) >>> 20) {
                        case 0:
                            if (a(i, obj)) {
                                c0Var.a(i3, x3.c.c(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if (a(i, obj)) {
                                c0Var.a(i3, x3.c.d(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if (a(i, obj)) {
                                c0Var.a.b(i3, x3.d(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if (a(i, obj)) {
                                c0Var.a.b(i3, x3.d(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if (a(i, obj)) {
                                c0Var.a.b(i3, x3.c(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if (a(i, obj)) {
                                c0Var.a.a(i3, x3.d(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if (a(i, obj)) {
                                c0Var.a.a(i3, x3.c(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if (a(i, obj)) {
                                c0Var.a.a(i3, x3.c.a(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if (a(i, obj)) {
                                a(i3, x3.e(obj, i2 & 1048575), c0Var);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            if (a(i, obj)) {
                                c0Var.a.a(i3, (d2) x3.e(obj, i2 & 1048575), c(i));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            if (a(i, obj)) {
                                c0Var.a.a(i3, (s) x3.e(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            if (a(i, obj)) {
                                c0Var.a.d(i3, x3.c(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if (a(i, obj)) {
                                c0Var.a.b(i3, x3.c(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if (a(i, obj)) {
                                c0Var.a.a(i3, x3.c(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if (a(i, obj)) {
                                c0Var.a.a(i3, x3.d(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if (a(i, obj)) {
                                c0Var.a(i3, x3.c(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if (a(i, obj)) {
                                c0Var.a(i3, x3.d(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if (a(i, obj)) {
                                c0Var.a(i3, x3.e(obj, i2 & 1048575), c(i));
                                break;
                            } else {
                                break;
                            }
                        case 18:
                            u2.b(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 19:
                            u2.f(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 20:
                            u2.h(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 21:
                            u2.n(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 22:
                            u2.g(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 23:
                            u2.e(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 24:
                            u2.d(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 25:
                            u2.a(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 26:
                            u2.b(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var);
                            break;
                        case 27:
                            u2.b(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, c(i));
                            break;
                        case 28:
                            u2.a(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var);
                            break;
                        case 29:
                            u2.m(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 30:
                            u2.c(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 31:
                            u2.i(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 32:
                            u2.j(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 33:
                            u2.k(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 34:
                            u2.l(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, false);
                            break;
                        case 35:
                            u2.b(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 36:
                            u2.f(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 37:
                            u2.h(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 38:
                            u2.n(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 39:
                            u2.g(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 40:
                            u2.e(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 41:
                            u2.d(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 42:
                            u2.a(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 43:
                            u2.m(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 44:
                            u2.c(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 45:
                            u2.i(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 46:
                            u2.j(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 47:
                            u2.k(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 48:
                            u2.l(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, true);
                            break;
                        case 49:
                            u2.a(this.a[i], (List) x3.e(obj, i2 & 1048575), c0Var, c(i));
                            break;
                        case 50:
                            if (x3.e(obj, i2 & 1048575) != null) {
                                z1 z1Var = this.p;
                                Object objB = b(i);
                                z1Var.getClass();
                                objB.getClass();
                                t54.a();
                                return;
                            }
                            break;
                        case 51:
                            if (a(obj, i3, i)) {
                                c0Var.a(i3, ((Double) x3.e(obj, i2 & 1048575)).doubleValue());
                                break;
                            } else {
                                break;
                            }
                        case 52:
                            if (a(obj, i3, i)) {
                                c0Var.a(i3, ((Float) x3.e(obj, i2 & 1048575)).floatValue());
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            if (a(obj, i3, i)) {
                                c0Var.a.b(i3, ((Long) x3.e(obj, i2 & 1048575)).longValue());
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            if (a(obj, i3, i)) {
                                c0Var.a.b(i3, ((Long) x3.e(obj, i2 & 1048575)).longValue());
                                break;
                            } else {
                                break;
                            }
                        case 55:
                            if (a(obj, i3, i)) {
                                c0Var.a.b(i3, ((Integer) x3.e(obj, i2 & 1048575)).intValue());
                                break;
                            } else {
                                break;
                            }
                        case 56:
                            if (a(obj, i3, i)) {
                                c0Var.a.a(i3, ((Long) x3.e(obj, i2 & 1048575)).longValue());
                                break;
                            } else {
                                break;
                            }
                        case 57:
                            if (a(obj, i3, i)) {
                                c0Var.a.a(i3, ((Integer) x3.e(obj, i2 & 1048575)).intValue());
                                break;
                            } else {
                                break;
                            }
                        case 58:
                            if (a(obj, i3, i)) {
                                c0Var.a.a(i3, ((Boolean) x3.e(obj, i2 & 1048575)).booleanValue());
                                break;
                            } else {
                                break;
                            }
                        case 59:
                            if (a(obj, i3, i)) {
                                a(i3, x3.e(obj, i2 & 1048575), c0Var);
                                break;
                            } else {
                                break;
                            }
                        case 60:
                            if (a(obj, i3, i)) {
                                c0Var.a.a(i3, (d2) x3.e(obj, i2 & 1048575), c(i));
                                break;
                            } else {
                                break;
                            }
                        case 61:
                            if (a(obj, i3, i)) {
                                c0Var.a.a(i3, (s) x3.e(obj, i2 & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 62:
                            if (a(obj, i3, i)) {
                                c0Var.a.d(i3, ((Integer) x3.e(obj, i2 & 1048575)).intValue());
                                break;
                            } else {
                                break;
                            }
                        case 63:
                            if (a(obj, i3, i)) {
                                c0Var.a.b(i3, ((Integer) x3.e(obj, i2 & 1048575)).intValue());
                                break;
                            } else {
                                break;
                            }
                        case 64:
                            if (a(obj, i3, i)) {
                                c0Var.a.a(i3, ((Integer) x3.e(obj, i2 & 1048575)).intValue());
                                break;
                            } else {
                                break;
                            }
                        case 65:
                            if (a(obj, i3, i)) {
                                c0Var.a.a(i3, ((Long) x3.e(obj, i2 & 1048575)).longValue());
                                break;
                            } else {
                                break;
                            }
                        case 66:
                            if (a(obj, i3, i)) {
                                c0Var.a(i3, ((Integer) x3.e(obj, i2 & 1048575)).intValue());
                                break;
                            } else {
                                break;
                            }
                        case 67:
                            if (a(obj, i3, i)) {
                                c0Var.a(i3, ((Long) x3.e(obj, i2 & 1048575)).longValue());
                                break;
                            } else {
                                break;
                            }
                        case 68:
                            if (a(obj, i3, i)) {
                                c0Var.a(i3, x3.e(obj, i2 & 1048575), c(i));
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
            switch ((267386880 & i2) >>> 20) {
            }
        }
        while (entry != null) {
            this.o.getClass();
            j0.a(c0Var, entry);
            entry = itD.hasNext() ? (Map.Entry) itD.next() : null;
        }
        this.n.getClass();
        ((z0) obj).unknownFields.a(c0Var);
    }

    public final int a(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, f fVar) throws n1 {
        Object object;
        Unsafe unsafe = r;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(g.b(i, bArr))));
                int i9 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(g.a(i, bArr))));
                int i10 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iE = g.e(bArr, i, fVar);
                unsafe.putObject(obj, j, Long.valueOf(fVar.b));
                unsafe.putInt(obj, j2, i4);
                return iE;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iD = g.d(bArr, i, fVar);
                unsafe.putObject(obj, j, Integer.valueOf(fVar.a));
                unsafe.putInt(obj, j2, i4);
                return iD;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(g.b(i, bArr)));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(g.a(i, bArr)));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iE2 = g.e(bArr, i, fVar);
                unsafe.putObject(obj, j, Boolean.valueOf(fVar.b != 0));
                unsafe.putInt(obj, j2, i4);
                return iE2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iD2 = g.d(bArr, i, fVar);
                int i13 = fVar.a;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!d4.a.b(bArr, iD2, iD2 + i13)) {
                            oo3.a("Protocol message had invalid UTF-8.");
                            return 0;
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, iD2, i13, l1.a));
                    iD2 += i13;
                }
                unsafe.putInt(obj, j2, i4);
                return iD2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iA = g.a(c(i8), bArr, i, i2, fVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, fVar.c);
                } else {
                    unsafe.putObject(obj, j, l1.a(object, fVar.c));
                }
                unsafe.putInt(obj, j2, i4);
                return iA;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iA2 = g.a(bArr, i, fVar);
                unsafe.putObject(obj, j, fVar.c);
                unsafe.putInt(obj, j2, i4);
                return iA2;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iD3 = g.d(bArr, i, fVar);
                int i14 = fVar.a;
                a(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i14));
                unsafe.putInt(obj, j2, i4);
                return iD3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iD4 = g.d(bArr, i, fVar);
                unsafe.putObject(obj, j, Integer.valueOf(w.b(fVar.a)));
                unsafe.putInt(obj, j2, i4);
                return iD4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iE3 = g.e(bArr, i, fVar);
                unsafe.putObject(obj, j, Long.valueOf(w.a(fVar.b)));
                unsafe.putInt(obj, j2, i4);
                return iE3;
            case 68:
                if (i5 == 3) {
                    int iA3 = g.a(c(i8), bArr, i, i2, (i3 & (-8)) | 4, fVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j, fVar.c);
                    } else {
                        unsafe.putObject(obj, j, l1.a(object, fVar.c));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return iA3;
                }
                break;
        }
        return i;
    }

    public final void a(int i) {
        if (this.b[((i / 3) * 2) + 1] == null) {
            return;
        }
        t54.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x0474, code lost:
    
        r0 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0812, code lost:
    
        if (r0 == 1048575) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0814, code lost:
    
        r18.putInt(r9, r0, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x081a, code lost:
    
        r0 = r8.j;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0820, code lost:
    
        if (r0 >= r8.k) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0822, code lost:
    
        r1 = (com.fyber.inneractive.sdk.protobuf.n3) r8.b(r8.i[r0], r9, r1);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x082f, code lost:
    
        if (r1 == null) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0831, code lost:
    
        r8.n.getClass();
        ((com.fyber.inneractive.sdk.protobuf.z0) r9).unknownFields = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x083d, code lost:
    
        if (r35 != 0) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x083f, code lost:
    
        if (r4 != r3) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0842, code lost:
    
        defpackage.oo3.a("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0845, code lost:
    
        return r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0846, code lost:
    
        if (r4 > r3) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0848, code lost:
    
        if (r13 != r35) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x084a, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x084b, code lost:
    
        defpackage.oo3.a("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x084e, code lost:
    
        return r21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0056 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Object obj, byte[] bArr, int i, int i2, int i3, f fVar) throws n1 {
        int i4;
        Unsafe unsafe;
        int i5;
        i2 i2Var;
        Object obj2;
        int iA;
        int i6;
        boolean z;
        int iE;
        int i7;
        f fVar2;
        int i8;
        n3 n3Var;
        int i9;
        Object objA;
        w0 w0Var;
        int iD;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        int i15;
        Unsafe unsafe2;
        f fVar3;
        int iE2;
        Unsafe unsafe3;
        Unsafe unsafe4;
        int i16;
        int i17;
        int iC;
        int iA2;
        i2 i2Var2;
        int i18;
        int i19;
        int i20;
        int iA3;
        i2 i2Var3 = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i21 = i2;
        f fVar4 = fVar;
        Unsafe unsafe5 = r;
        int iA4 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 1048575;
        int i25 = 0;
        int i26 = 0;
        while (true) {
            Object objValueOf = null;
            if (iA4 < i21) {
                int iA5 = iA4 + 1;
                int i27 = bArr2[iA4];
                if (i27 < 0) {
                    iA5 = g.a(i27, bArr2, iA5, fVar4);
                    i27 = fVar4.a;
                }
                int i28 = iA5;
                int i29 = i27;
                int i30 = i29 >>> 3;
                int i31 = i29 & 7;
                int i32 = i2Var3.c;
                if (i30 > i22) {
                    iA = (i30 < i32 || i30 > i2Var3.d) ? -1 : i2Var3.a(i30, i23 / 3);
                    if (iA != -1) {
                        i22 = i30;
                        i4 = i24;
                        unsafe = unsafe5;
                        i6 = 0;
                        i5 = 0;
                        z = true;
                        i2Var = i2Var3;
                        obj2 = obj3;
                        iE = i28;
                        i7 = i29;
                        fVar2 = fVar;
                    } else {
                        int[] iArr = i2Var3.a;
                        int i33 = iArr[iA + 1];
                        int i34 = (i33 & 267386880) >>> 20;
                        long j = i33 & 1048575;
                        if (i34 <= 17) {
                            int i35 = iArr[iA + 2];
                            int i36 = 1 << (i35 >>> 20);
                            int i37 = i35 & 1048575;
                            if (i37 != i24) {
                                i10 = i30;
                                if (i24 != 1048575) {
                                    unsafe5.putInt(obj3, i24, i25);
                                }
                                i11 = unsafe5.getInt(obj3, i37);
                                i12 = i37;
                            } else {
                                i10 = i30;
                                i11 = i25;
                                i12 = i24;
                            }
                            switch (i34) {
                                case 0:
                                    i13 = i2;
                                    i14 = i12;
                                    z2 = true;
                                    i15 = i28;
                                    i6 = iA;
                                    unsafe2 = unsafe5;
                                    fVar3 = fVar;
                                    if (i31 == 1) {
                                        x3.c.a(obj3, j, Double.longBitsToDouble(g.b(i15, bArr)));
                                        iE2 = i15 + 8;
                                        int i38 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i38;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 1:
                                    i13 = i2;
                                    i14 = i12;
                                    i15 = i28;
                                    i6 = iA;
                                    unsafe2 = unsafe5;
                                    fVar3 = fVar;
                                    if (i31 == 5) {
                                        x3.c.a(obj3, j, Float.intBitsToFloat(g.a(i15, bArr)));
                                        iE2 = i15 + 4;
                                        int i382 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i382;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    z2 = true;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 2:
                                case 3:
                                    i13 = i2;
                                    unsafe3 = unsafe5;
                                    i14 = i12;
                                    fVar3 = fVar;
                                    i15 = i28;
                                    i6 = iA;
                                    if (i31 == 0) {
                                        iE2 = g.e(bArr, i15, fVar3);
                                        unsafe3.putLong(obj3, j, fVar3.b);
                                        unsafe2 = unsafe3;
                                        int i3822 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i3822;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    unsafe2 = unsafe3;
                                    z2 = true;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 4:
                                case 11:
                                    i13 = i2;
                                    unsafe3 = unsafe5;
                                    i14 = i12;
                                    fVar3 = fVar;
                                    i15 = i28;
                                    i6 = iA;
                                    if (i31 == 0) {
                                        int iA6 = i15 + 1;
                                        byte b = bArr[i15];
                                        if (b >= 0) {
                                            fVar3.a = b;
                                        } else {
                                            iA6 = g.a(b, bArr, iA6, fVar3);
                                        }
                                        iE2 = iA6;
                                        unsafe3.putInt(obj3, j, fVar3.a);
                                        unsafe2 = unsafe3;
                                        int i38222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i38222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    unsafe2 = unsafe3;
                                    z2 = true;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 5:
                                case 14:
                                    i13 = i2;
                                    unsafe4 = unsafe5;
                                    i14 = i12;
                                    z2 = true;
                                    fVar3 = fVar;
                                    i6 = iA;
                                    if (i31 != 1) {
                                        i15 = i28;
                                        unsafe2 = unsafe4;
                                        i4 = i14;
                                        i2Var = i2Var3;
                                        z = z2;
                                        unsafe = unsafe2;
                                        i7 = i29;
                                        i22 = i10;
                                        i25 = i11;
                                        i5 = 0;
                                        fVar2 = fVar3;
                                        obj2 = obj3;
                                        iE = i15;
                                        break;
                                    } else {
                                        unsafe3 = unsafe4;
                                        unsafe3.putLong(obj3, j, g.b(i28, bArr));
                                        iE2 = i28 + 8;
                                        unsafe2 = unsafe3;
                                        int i382222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i382222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                case 6:
                                case 13:
                                    i13 = i2;
                                    i16 = i28;
                                    unsafe4 = unsafe5;
                                    i14 = i12;
                                    fVar3 = fVar;
                                    i6 = iA;
                                    if (i31 == 5) {
                                        unsafe4.putInt(obj3, j, g.a(i16, bArr));
                                        iE2 = i16 + 4;
                                        unsafe2 = unsafe4;
                                        int i3822222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i3822222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    i15 = i16;
                                    unsafe2 = unsafe4;
                                    z2 = true;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 7:
                                    i13 = i2;
                                    i16 = i28;
                                    unsafe4 = unsafe5;
                                    fVar3 = fVar;
                                    i6 = iA;
                                    if (i31 != 0) {
                                        i14 = i12;
                                        i15 = i16;
                                        unsafe2 = unsafe4;
                                        z2 = true;
                                        i4 = i14;
                                        i2Var = i2Var3;
                                        z = z2;
                                        unsafe = unsafe2;
                                        i7 = i29;
                                        i22 = i10;
                                        i25 = i11;
                                        i5 = 0;
                                        fVar2 = fVar3;
                                        obj2 = obj3;
                                        iE = i15;
                                        break;
                                    } else {
                                        iE2 = g.e(bArr, i16, fVar3);
                                        i14 = i12;
                                        x3.c.a(obj3, j, fVar3.b != 0);
                                        unsafe2 = unsafe4;
                                        int i38222222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i38222222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                case 8:
                                    i13 = i2;
                                    i17 = i28;
                                    unsafe4 = unsafe5;
                                    fVar3 = fVar;
                                    i6 = iA;
                                    if (i31 == 2) {
                                        if ((i33 & 536870912) == 0) {
                                            iC = g.b(bArr, i17, fVar3);
                                        } else {
                                            iC = g.c(bArr, i17, fVar3);
                                        }
                                        iE2 = iC;
                                        unsafe4.putObject(obj3, j, fVar3.c);
                                        i14 = i12;
                                        unsafe2 = unsafe4;
                                        int i382222222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i382222222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    i15 = i17;
                                    i14 = i12;
                                    z2 = true;
                                    unsafe2 = unsafe4;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 9:
                                    i13 = i2;
                                    i17 = i28;
                                    unsafe4 = unsafe5;
                                    fVar3 = fVar;
                                    i6 = iA;
                                    if (i31 == 2) {
                                        iA2 = g.a(i2Var3.c(i6), bArr, i17, i13, fVar3);
                                        if ((i11 & i36) == 0) {
                                            unsafe4.putObject(obj3, j, fVar3.c);
                                        } else {
                                            unsafe4.putObject(obj3, j, l1.a(unsafe4.getObject(obj3, j), fVar3.c));
                                        }
                                        iE2 = iA2;
                                        i14 = i12;
                                        unsafe2 = unsafe4;
                                        int i3822222222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i3822222222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    i15 = i17;
                                    i14 = i12;
                                    z2 = true;
                                    unsafe2 = unsafe4;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 10:
                                    i13 = i2;
                                    i17 = i28;
                                    unsafe4 = unsafe5;
                                    fVar3 = fVar;
                                    i6 = iA;
                                    if (i31 == 2) {
                                        iE2 = g.a(bArr, i17, fVar3);
                                        unsafe4.putObject(obj3, j, fVar3.c);
                                        i14 = i12;
                                        unsafe2 = unsafe4;
                                        int i38222222222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i38222222222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    i15 = i17;
                                    i14 = i12;
                                    z2 = true;
                                    unsafe2 = unsafe4;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 12:
                                    i13 = i2;
                                    i17 = i28;
                                    unsafe4 = unsafe5;
                                    fVar3 = fVar;
                                    i6 = iA;
                                    if (i31 == 0) {
                                        int iA7 = i17 + 1;
                                        byte b2 = bArr[i17];
                                        if (b2 >= 0) {
                                            fVar3.a = b2;
                                        } else {
                                            iA7 = g.a(b2, bArr, iA7, fVar3);
                                        }
                                        iE2 = iA7;
                                        int i39 = fVar3.a;
                                        i2Var3.a(i6);
                                        unsafe4.putInt(obj3, j, i39);
                                        i14 = i12;
                                        unsafe2 = unsafe4;
                                        int i382222222222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i382222222222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    i15 = i17;
                                    i14 = i12;
                                    z2 = true;
                                    unsafe2 = unsafe4;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 15:
                                    i13 = i2;
                                    i17 = i28;
                                    unsafe4 = unsafe5;
                                    fVar3 = fVar;
                                    i6 = iA;
                                    if (i31 == 0) {
                                        int iA8 = i17 + 1;
                                        byte b3 = bArr[i17];
                                        if (b3 >= 0) {
                                            fVar3.a = b3;
                                        } else {
                                            iA8 = g.a(b3, bArr, iA8, fVar3);
                                        }
                                        iE2 = iA8;
                                        unsafe4.putInt(obj3, j, w.b(fVar3.a));
                                        i14 = i12;
                                        unsafe2 = unsafe4;
                                        int i3822222222222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i3822222222222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                    i15 = i17;
                                    i14 = i12;
                                    z2 = true;
                                    unsafe2 = unsafe4;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                                case 16:
                                    i13 = i2;
                                    i17 = i28;
                                    int i40 = iA;
                                    if (i31 != 0) {
                                        Unsafe unsafe6 = unsafe5;
                                        fVar3 = fVar;
                                        unsafe4 = unsafe6;
                                        i6 = i40;
                                        i15 = i17;
                                        i14 = i12;
                                        z2 = true;
                                        unsafe2 = unsafe4;
                                        i4 = i14;
                                        i2Var = i2Var3;
                                        z = z2;
                                        unsafe = unsafe2;
                                        i7 = i29;
                                        i22 = i10;
                                        i25 = i11;
                                        i5 = 0;
                                        fVar2 = fVar3;
                                        obj2 = obj3;
                                        iE = i15;
                                        break;
                                    } else {
                                        iE2 = g.e(bArr, i17, fVar);
                                        i6 = i40;
                                        unsafe3 = unsafe5;
                                        unsafe3.putLong(obj3, j, w.a(fVar.b));
                                        i14 = i12;
                                        unsafe2 = unsafe3;
                                        int i38222222222222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i38222222222222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                case 17:
                                    if (i31 == 3) {
                                        int i41 = iA;
                                        iA2 = g.a(i2Var3.c(iA), bArr, i28, i2, (i10 << 3) | 4, fVar);
                                        i13 = i2;
                                        if ((i11 & i36) == 0) {
                                            unsafe5.putObject(obj3, j, fVar.c);
                                        } else {
                                            unsafe5.putObject(obj3, j, l1.a(unsafe5.getObject(obj3, j), fVar.c));
                                        }
                                        unsafe4 = unsafe5;
                                        i6 = i41;
                                        iE2 = iA2;
                                        i14 = i12;
                                        unsafe2 = unsafe4;
                                        int i382222222222222 = i11 | i36;
                                        i4 = i14;
                                        obj2 = obj3;
                                        i21 = i13;
                                        i23 = i6;
                                        unsafe = unsafe2;
                                        i8 = i29;
                                        iA4 = iE2;
                                        i22 = i10;
                                        i2Var = i2Var3;
                                        i25 = i382222222222222;
                                        bArr2 = bArr;
                                        i26 = i8;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                        fVar4 = fVar;
                                        break;
                                    }
                                default:
                                    i15 = i28;
                                    i6 = iA;
                                    i14 = i12;
                                    z2 = true;
                                    unsafe2 = unsafe5;
                                    fVar3 = fVar;
                                    i4 = i14;
                                    i2Var = i2Var3;
                                    z = z2;
                                    unsafe = unsafe2;
                                    i7 = i29;
                                    i22 = i10;
                                    i25 = i11;
                                    i5 = 0;
                                    fVar2 = fVar3;
                                    obj2 = obj3;
                                    iE = i15;
                                    break;
                            }
                        } else {
                            int i42 = i29;
                            Unsafe unsafe7 = unsafe5;
                            i6 = iA;
                            int i43 = i25;
                            if (i34 == 27) {
                                if (i31 == 2) {
                                    k1 k1VarB = (k1) unsafe7.getObject(obj3, j);
                                    if (!((c) k1VarB).a) {
                                        int size = k1VarB.size();
                                        k1VarB = k1VarB.b(size == 0 ? 10 : size * 2);
                                        unsafe7.putObject(obj3, j, k1VarB);
                                    }
                                    t2 t2VarC = i2Var3.c(i6);
                                    int iA9 = g.a(t2VarC, bArr, i28, i21, fVar);
                                    k1VarB.add(fVar.c);
                                    while (true) {
                                        if (iA9 < i21) {
                                            int iA10 = iA9 + 1;
                                            byte b4 = bArr[iA9];
                                            if (b4 >= 0) {
                                                fVar.a = b4;
                                            } else {
                                                iA10 = g.a(b4, bArr, iA10, fVar);
                                            }
                                            i20 = i42;
                                            if (i20 == fVar.a) {
                                                iA9 = g.a(t2VarC, bArr, iA10, i21, fVar);
                                                k1VarB.add(fVar.c);
                                                i42 = i20;
                                            }
                                        } else {
                                            i20 = i42;
                                        }
                                    }
                                    obj2 = obj3;
                                    unsafe = unsafe7;
                                    i25 = i43;
                                    i4 = i24;
                                    i23 = i6;
                                    iA4 = iA9;
                                    i8 = i20;
                                    i22 = i30;
                                    i2Var = i2Var3;
                                    bArr2 = bArr;
                                    i26 = i8;
                                    i2Var3 = i2Var;
                                    obj3 = obj2;
                                    unsafe5 = unsafe;
                                    i24 = i4;
                                    fVar4 = fVar;
                                } else {
                                    i2Var2 = i2Var3;
                                    unsafe = unsafe7;
                                    i4 = i24;
                                    i18 = i28;
                                    i5 = 0;
                                    z = true;
                                    i7 = i42;
                                    i19 = i43;
                                }
                            } else if (i34 <= 49) {
                                i4 = i24;
                                unsafe = unsafe7;
                                i19 = i43;
                                i5 = 0;
                                z = true;
                                i7 = i42;
                                Object obj4 = obj3;
                                fVar2 = fVar;
                                int iA11 = a(obj4, bArr, i28, i21, i7, i31, i6, i33, i34, j, fVar2);
                                i6 = i6;
                                i2Var = this;
                                obj2 = obj4;
                                if (iA11 != i28) {
                                    iA4 = iA11;
                                    i22 = i30;
                                    f fVar5 = fVar2;
                                    i26 = i7;
                                    fVar4 = fVar5;
                                    bArr2 = bArr;
                                    i25 = i19;
                                    i21 = i2;
                                    i2Var3 = i2Var;
                                    obj3 = obj2;
                                    i23 = i6;
                                    unsafe5 = unsafe;
                                    i24 = i4;
                                } else {
                                    iA3 = iA11;
                                    i22 = i30;
                                    i25 = i19;
                                    iE = iA3;
                                }
                            } else {
                                unsafe = unsafe7;
                                i19 = i43;
                                i4 = i24;
                                i18 = i28;
                                i5 = 0;
                                z = true;
                                i7 = i42;
                                i2Var2 = this;
                                if (i34 != 50) {
                                    fVar2 = fVar;
                                    Object obj5 = obj3;
                                    i22 = i30;
                                    iA3 = i2Var2.a(obj5, bArr, i18, i2, i7, i22, i31, i33, i34, j, i6, fVar2);
                                    i2Var = i2Var2;
                                    obj2 = obj5;
                                    i6 = i6;
                                    if (iA3 != i18) {
                                        iA4 = iA3;
                                        f fVar52 = fVar2;
                                        i26 = i7;
                                        fVar4 = fVar52;
                                        bArr2 = bArr;
                                        i25 = i19;
                                        i21 = i2;
                                        i2Var3 = i2Var;
                                        obj3 = obj2;
                                        i23 = i6;
                                        unsafe5 = unsafe;
                                        i24 = i4;
                                    } else {
                                        i25 = i19;
                                        iE = iA3;
                                    }
                                } else if (i31 == 2) {
                                    Unsafe unsafe8 = r;
                                    Object objB = i2Var2.b(i6);
                                    Object object = unsafe8.getObject(obj3, j);
                                    i2Var2.p.getClass();
                                    if (!((y1) object).a) {
                                        i2Var2.p.getClass();
                                        y1 y1Var = y1.b;
                                        y1 y1Var2 = y1Var.isEmpty() ? new y1() : new y1(y1Var);
                                        i2Var2.p.getClass();
                                        z1.a(y1Var2, object);
                                        unsafe8.putObject(obj3, j, y1Var2);
                                    }
                                    i2Var2.p.getClass();
                                    objB.getClass();
                                    t54.a();
                                    return 0;
                                }
                            }
                            i25 = i19;
                            fVar2 = fVar;
                            i2Var = i2Var2;
                            obj2 = obj3;
                            iE = i18;
                            i22 = i30;
                        }
                    }
                    if (i7 == i3 || i3 == 0) {
                        if (!i2Var.f && fVar2.d != h0.a()) {
                            d2 d2Var = i2Var.e;
                            o3 o3Var = i2Var.n;
                            x0 x0VarA = fVar2.d.a(i22, d2Var);
                            if (x0VarA == null) {
                                z0 z0Var = (z0) obj2;
                                n3 n3Var2 = z0Var.unknownFields;
                                if (n3Var2 == n3.f) {
                                    n3Var2 = new n3();
                                    z0Var.unknownFields = n3Var2;
                                }
                                i21 = i2;
                                int i44 = i7;
                                i8 = i44;
                                iA4 = g.a(i44, bArr, iE, i21, n3Var2, fVar2);
                                i23 = i6;
                            } else {
                                i21 = i2;
                                int i45 = i7;
                                f fVar6 = fVar2;
                                GeneratedMessageLite$ExtendableMessage generatedMessageLite$ExtendableMessage = (GeneratedMessageLite$ExtendableMessage) obj2;
                                generatedMessageLite$ExtendableMessage.ensureExtensionsAreMutable();
                                n0 n0Var = generatedMessageLite$ExtendableMessage.extensions;
                                w0 w0Var2 = x0VarA.d;
                                int i46 = i6;
                                if (w0Var2.d && w0Var2.e) {
                                    switch (e.a[w0Var2.c.ordinal()]) {
                                        case 1:
                                            i9 = i45;
                                            d0 d0Var = new d0();
                                            iD = g.d(bArr, iE, fVar6);
                                            int i47 = fVar6.a + iD;
                                            while (iD < i47) {
                                                d0Var.a(Double.longBitsToDouble(g.b(iD, bArr)));
                                                iD += 8;
                                            }
                                            if (iD == i47) {
                                                n0Var.c(x0VarA.d, d0Var);
                                                i23 = i46;
                                                iA4 = iD;
                                                break;
                                            } else {
                                                oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return i5;
                                            }
                                        case 2:
                                            i9 = i45;
                                            q0 q0Var = new q0();
                                            iD = g.d(bArr, iE, fVar6);
                                            int i48 = fVar6.a + iD;
                                            while (iD < i48) {
                                                q0Var.a(Float.intBitsToFloat(g.a(iD, bArr)));
                                                iD += 4;
                                            }
                                            if (iD == i48) {
                                                n0Var.c(x0VarA.d, q0Var);
                                                i23 = i46;
                                                iA4 = iD;
                                                break;
                                            } else {
                                                oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return i5;
                                            }
                                        case 3:
                                        case 4:
                                            i9 = i45;
                                            u1 u1Var = new u1();
                                            iD = g.d(bArr, iE, fVar6);
                                            int i49 = fVar6.a + iD;
                                            while (iD < i49) {
                                                iD = g.e(bArr, iD, fVar6);
                                                u1Var.a(fVar6.b);
                                            }
                                            if (iD == i49) {
                                                n0Var.c(x0VarA.d, u1Var);
                                                i23 = i46;
                                                iA4 = iD;
                                                break;
                                            } else {
                                                oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return i5;
                                            }
                                        case 5:
                                        case 6:
                                            i9 = i45;
                                            a1 a1Var = new a1();
                                            iD = g.a(bArr, iE, a1Var, fVar6);
                                            n0Var.c(x0VarA.d, a1Var);
                                            i23 = i46;
                                            iA4 = iD;
                                            break;
                                        case 7:
                                        case 8:
                                            i9 = i45;
                                            u1 u1Var2 = new u1();
                                            iD = g.d(bArr, iE, fVar6);
                                            int i50 = fVar6.a + iD;
                                            while (iD < i50) {
                                                u1Var2.a(g.b(iD, bArr));
                                                iD += 8;
                                            }
                                            if (iD == i50) {
                                                n0Var.c(x0VarA.d, u1Var2);
                                                i23 = i46;
                                                iA4 = iD;
                                                break;
                                            } else {
                                                oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return i5;
                                            }
                                        case 9:
                                        case 10:
                                            i9 = i45;
                                            a1 a1Var2 = new a1();
                                            iD = g.d(bArr, iE, fVar6);
                                            int i51 = fVar6.a + iD;
                                            while (iD < i51) {
                                                a1Var2.c(g.a(iD, bArr));
                                                iD += 4;
                                            }
                                            if (iD == i51) {
                                                n0Var.c(x0VarA.d, a1Var2);
                                                i23 = i46;
                                                iA4 = iD;
                                                break;
                                            } else {
                                                oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return i5;
                                            }
                                        case 11:
                                            i9 = i45;
                                            j jVar = new j();
                                            iD = g.d(bArr, iE, fVar6);
                                            int i52 = fVar6.a + iD;
                                            while (iD < i52) {
                                                iD = g.e(bArr, iD, fVar6);
                                                jVar.a(fVar6.b != 0 ? z : i5);
                                            }
                                            if (iD == i52) {
                                                n0Var.c(x0VarA.d, jVar);
                                                i23 = i46;
                                                iA4 = iD;
                                                break;
                                            } else {
                                                oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return i5;
                                            }
                                        case 12:
                                            i9 = i45;
                                            a1 a1Var3 = new a1();
                                            iD = g.d(bArr, iE, fVar6);
                                            int i53 = fVar6.a + iD;
                                            while (iD < i53) {
                                                int i54 = iD + 1;
                                                byte b5 = bArr[iD];
                                                if (b5 >= 0) {
                                                    fVar6.a = b5;
                                                    iD = i54;
                                                } else {
                                                    iD = g.a(b5, bArr, i54, fVar6);
                                                }
                                                a1Var3.c(w.b(fVar6.a));
                                            }
                                            if (iD == i53) {
                                                n0Var.c(x0VarA.d, a1Var3);
                                                i23 = i46;
                                                iA4 = iD;
                                                break;
                                            } else {
                                                oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return i5;
                                            }
                                        case 13:
                                            u1 u1Var3 = new u1();
                                            iD = g.d(bArr, iE, fVar6);
                                            int i55 = fVar6.a + iD;
                                            while (iD < i55) {
                                                iD = g.e(bArr, iD, fVar6);
                                                u1Var3.a(w.a(fVar6.b));
                                                i45 = i45;
                                            }
                                            i9 = i45;
                                            if (iD == i55) {
                                                n0Var.c(x0VarA.d, u1Var3);
                                                i23 = i46;
                                                iA4 = iD;
                                                break;
                                            } else {
                                                oo3.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return i5;
                                            }
                                        case 14:
                                            a1 a1Var4 = new a1();
                                            int iA12 = g.a(bArr, iE, a1Var4, fVar6);
                                            n3 n3Var3 = generatedMessageLite$ExtendableMessage.unknownFields;
                                            if (n3Var3 == n3.f) {
                                                n3Var3 = null;
                                            }
                                            n3 n3Var4 = (n3) u2.a(i22, a1Var4, x0VarA.d.a, n3Var3, o3Var);
                                            if (n3Var4 != null) {
                                                generatedMessageLite$ExtendableMessage.unknownFields = n3Var4;
                                            }
                                            n0Var.c(x0VarA.d, a1Var4);
                                            i23 = i46;
                                            i8 = i45;
                                            iA4 = iA12;
                                            break;
                                        default:
                                            i42.a("Type cannot be packed: ", x0VarA.d.c);
                                            return i5;
                                    }
                                } else {
                                    i9 = i45;
                                    j4 j4Var = w0Var2.c;
                                    if (j4Var == j4.ENUM) {
                                        iE = g.d(bArr, iE, fVar6);
                                        if (x0VarA.d.a.a(fVar6.a) == null) {
                                            n3 n3Var5 = generatedMessageLite$ExtendableMessage.unknownFields;
                                            if (n3Var5 == n3.f) {
                                                n3Var5 = new n3();
                                                generatedMessageLite$ExtendableMessage.unknownFields = n3Var5;
                                            }
                                            u2.a(i22, fVar6.a, n3Var5, o3Var);
                                            i23 = i46;
                                            iA4 = iE;
                                        } else {
                                            objValueOf = Integer.valueOf(fVar6.a);
                                        }
                                    } else {
                                        switch (e.a[j4Var.ordinal()]) {
                                            case 1:
                                                objValueOf = Double.valueOf(Double.longBitsToDouble(g.b(iE, bArr)));
                                                iE += 8;
                                                objA = objValueOf;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                    n0Var.a(w0Var, objA);
                                                } else {
                                                    int i56 = e.a[w0Var.c.ordinal()];
                                                    if (i56 == 17 || i56 == 18) {
                                                        Object obj6 = n0Var.a.get(x0VarA.d);
                                                        if (obj6 != null) {
                                                            objA = l1.a(obj6, objA);
                                                        }
                                                    }
                                                    n0Var.c(x0VarA.d, objA);
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 2:
                                                objValueOf = Float.valueOf(Float.intBitsToFloat(g.a(iE, bArr)));
                                                iE += 4;
                                                objA = objValueOf;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 3:
                                            case 4:
                                                iE = g.e(bArr, iE, fVar6);
                                                objValueOf = Long.valueOf(fVar6.b);
                                                objA = objValueOf;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 5:
                                            case 6:
                                                iE = g.d(bArr, iE, fVar6);
                                                objValueOf = Integer.valueOf(fVar6.a);
                                                objA = objValueOf;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 7:
                                            case 8:
                                                objValueOf = Long.valueOf(g.b(iE, bArr));
                                                iE += 8;
                                                objA = objValueOf;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 9:
                                            case 10:
                                                objValueOf = Integer.valueOf(g.a(iE, bArr));
                                                iE += 4;
                                                objA = objValueOf;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 11:
                                                iE = g.e(bArr, iE, fVar6);
                                                objValueOf = Boolean.valueOf(fVar6.b != 0 ? z : i5);
                                                objA = objValueOf;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 12:
                                                iE = g.d(bArr, iE, fVar6);
                                                objValueOf = Integer.valueOf(w.b(fVar6.a));
                                                objA = objValueOf;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 13:
                                                iE = g.e(bArr, iE, fVar6);
                                                objValueOf = Long.valueOf(w.a(fVar6.b));
                                                objA = objValueOf;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 14:
                                                t72.a("Shouldn't reach here.");
                                                return i5;
                                            case 15:
                                                iE = g.a(bArr, iE, fVar6);
                                                objA = fVar6.c;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 16:
                                                iE = g.b(bArr, iE, fVar6);
                                                objA = fVar6.c;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 17:
                                                iE = g.a(p2.c.a(x0VarA.c.getClass()), bArr, iE, i21, (i22 << 3) | 4, fVar6);
                                                objA = fVar6.c;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                            case 18:
                                                iE = g.a(p2.c.a(x0VarA.c.getClass()), bArr, iE, i21, fVar6);
                                                objA = fVar6.c;
                                                w0Var = x0VarA.d;
                                                if (!w0Var.d) {
                                                }
                                                i23 = i46;
                                                i21 = i2;
                                                iA4 = iE;
                                                break;
                                        }
                                    }
                                    objA = objValueOf;
                                    w0Var = x0VarA.d;
                                    if (!w0Var.d) {
                                    }
                                    i23 = i46;
                                    i21 = i2;
                                    iA4 = iE;
                                }
                                i8 = i9;
                            }
                        } else {
                            int i57 = i7;
                            int i58 = i6;
                            f fVar7 = fVar2;
                            z0 z0Var2 = (z0) obj2;
                            n3Var = z0Var2.unknownFields;
                            if (n3Var == n3.f) {
                                n3Var = new n3();
                                z0Var2.unknownFields = n3Var;
                            }
                            n3 n3Var6 = n3Var;
                            i21 = i2;
                            int iA13 = g.a(i57, bArr, iE, i21, n3Var6, fVar7);
                            i8 = i57;
                            i23 = i58;
                            iA4 = iA13;
                        }
                        bArr2 = bArr;
                        i26 = i8;
                        i2Var3 = i2Var;
                        obj3 = obj2;
                        unsafe5 = unsafe;
                        i24 = i4;
                        fVar4 = fVar;
                    } else {
                        i21 = i2;
                        iA4 = iE;
                        i26 = i7;
                    }
                } else {
                    if (i30 >= i32 && i30 <= i2Var3.d) {
                        iA = i2Var3.a(i30, 0);
                    }
                    if (iA != -1) {
                    }
                    if (i7 == i3) {
                    }
                    if (!i2Var.f) {
                        int i572 = i7;
                        int i582 = i6;
                        f fVar72 = fVar2;
                        z0 z0Var22 = (z0) obj2;
                        n3Var = z0Var22.unknownFields;
                        if (n3Var == n3.f) {
                        }
                        n3 n3Var62 = n3Var;
                        i21 = i2;
                        int iA132 = g.a(i572, bArr, iE, i21, n3Var62, fVar72);
                        i8 = i572;
                        i23 = i582;
                        iA4 = iA132;
                        bArr2 = bArr;
                        i26 = i8;
                        i2Var3 = i2Var;
                        obj3 = obj2;
                        unsafe5 = unsafe;
                        i24 = i4;
                        fVar4 = fVar;
                    }
                }
            } else {
                i4 = i24;
                unsafe = unsafe5;
                i5 = 0;
                i2Var = i2Var3;
                obj2 = obj3;
            }
        }
    }

    public final Object b(int i) {
        return this.b[(i / 3) * 2];
    }

    public final Object b(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (x3.e(obj, r0[i + 1] & 1048575) == null) {
            return obj2;
        }
        a(i);
        return obj2;
    }

    public final void b(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        x3.a(obj, j, (1 << (i2 >>> 20)) | x3.c(obj, j));
    }

    public final void b(Object obj, int i, int i2) {
        x3.a(obj, this.a[i2 + 2] & 1048575, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x009d. Please report as an issue. */
    @Override // com.fyber.inneractive.sdk.protobuf.t2
    public final void a(Object obj, byte[] bArr, int i, int i2, f fVar) throws n1 {
        int iA;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Unsafe unsafe;
        Object obj2;
        int i9;
        int i10;
        int i11;
        int i12;
        int iE;
        int i13;
        int iC;
        int i14;
        i2 i2Var = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i15 = i2;
        f fVar2 = fVar;
        if (i2Var.h) {
            Unsafe unsafe2 = r;
            int i16 = 0;
            int iA2 = i;
            int i17 = 0;
            int i18 = 0;
            int i19 = 1048575;
            int i20 = -1;
            while (iA2 < i15) {
                int iA3 = iA2 + 1;
                int i21 = bArr2[iA2];
                if (i21 < 0) {
                    iA3 = g.a(i21, bArr2, iA3, fVar2);
                    i21 = fVar2.a;
                }
                int i22 = i21 >>> 3;
                int i23 = i21 & 7;
                int i24 = i2Var.c;
                if (i22 > i20) {
                    int i25 = i18 / 3;
                    if (i22 >= i24 && i22 <= i2Var.d) {
                        iA = i2Var.a(i22, i25);
                        i18 = iA;
                    }
                    i18 = -1;
                } else {
                    if (i22 >= i24 && i22 <= i2Var.d) {
                        iA = i2Var.a(i22, i16);
                        i18 = iA;
                    }
                    i18 = -1;
                }
                if (i18 == -1) {
                    unsafe = unsafe2;
                    obj2 = obj3;
                    i3 = i19;
                    i10 = iA3;
                    i4 = i22;
                    i18 = i16;
                    i8 = i17;
                    i6 = i21;
                } else {
                    int[] iArr = i2Var.a;
                    int i26 = iArr[i18 + 1];
                    int i27 = (i26 & 267386880) >>> 20;
                    long j = i26 & 1048575;
                    if (i27 <= 17) {
                        int i28 = iArr[i18 + 2];
                        int i29 = 1 << (i28 >>> 20);
                        int i30 = i28 & 1048575;
                        int i31 = 1048575;
                        if (i30 != i19) {
                            if (i19 != 1048575) {
                                unsafe2.putInt(obj3, i19, i17);
                                i31 = 1048575;
                            }
                            if (i30 != i31) {
                                i17 = unsafe2.getInt(obj3, i30);
                            }
                            i11 = i30;
                        } else {
                            i11 = i19;
                        }
                        int i32 = i17;
                        switch (i27) {
                            case 0:
                                i12 = i2;
                                unsafe = unsafe2;
                                if (i23 == 1) {
                                    x3.c.a(obj3, j, Double.longBitsToDouble(g.b(iA3, bArr2)));
                                    iE = iA3 + 8;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 1:
                                i12 = i2;
                                unsafe = unsafe2;
                                if (i23 == 5) {
                                    x3.c.a(obj3, j, Float.intBitsToFloat(g.a(iA3, bArr2)));
                                    iE = iA3 + 4;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 2:
                            case 3:
                                i12 = i2;
                                if (i23 == 0) {
                                    iE = g.e(bArr2, iA3, fVar2);
                                    unsafe2.putLong(obj3, j, fVar2.b);
                                    unsafe = unsafe2;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 4:
                            case 11:
                                i12 = i2;
                                if (i23 == 0) {
                                    int iA4 = iA3 + 1;
                                    byte b = bArr2[iA3];
                                    if (b >= 0) {
                                        fVar2.a = b;
                                    } else {
                                        iA4 = g.a(b, bArr2, iA4, fVar2);
                                    }
                                    iE = iA4;
                                    unsafe2.putInt(obj3, j, fVar2.a);
                                    unsafe = unsafe2;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 5:
                            case 14:
                                i12 = i2;
                                if (i23 == 1) {
                                    unsafe2.putLong(obj3, j, g.b(iA3, bArr2));
                                    iE = iA3 + 8;
                                    unsafe = unsafe2;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 6:
                            case 13:
                                i12 = i2;
                                if (i23 == 5) {
                                    unsafe2.putInt(obj3, j, g.a(iA3, bArr2));
                                    iE = iA3 + 4;
                                    unsafe = unsafe2;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 7:
                                i13 = i2;
                                if (i23 == 0) {
                                    iE = g.e(bArr2, iA3, fVar2);
                                    x3.c.a(obj3, j, fVar2.b != 0);
                                    unsafe = unsafe2;
                                    i12 = i13;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 8:
                                i13 = i2;
                                if (i23 == 2) {
                                    if ((536870912 & i26) == 0) {
                                        iC = g.b(bArr2, iA3, fVar2);
                                    } else {
                                        iC = g.c(bArr2, iA3, fVar2);
                                    }
                                    iE = iC;
                                    unsafe2.putObject(obj3, j, fVar2.c);
                                    unsafe = unsafe2;
                                    i12 = i13;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 9:
                                if (i23 == 2) {
                                    i13 = i2;
                                    iE = g.a(i2Var.c(i18), bArr2, iA3, i13, fVar2);
                                    Object object = unsafe2.getObject(obj3, j);
                                    if (object == null) {
                                        unsafe2.putObject(obj3, j, fVar2.c);
                                    } else {
                                        unsafe2.putObject(obj3, j, l1.a(object, fVar2.c));
                                    }
                                    unsafe = unsafe2;
                                    i12 = i13;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 10:
                                if (i23 == 2) {
                                    iE = g.a(bArr2, iA3, fVar2);
                                    unsafe2.putObject(obj3, j, fVar2.c);
                                    i12 = i2;
                                    unsafe = unsafe2;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 12:
                                if (i23 == 0) {
                                    int iA5 = iA3 + 1;
                                    byte b2 = bArr2[iA3];
                                    if (b2 >= 0) {
                                        fVar2.a = b2;
                                    } else {
                                        iA5 = g.a(b2, bArr2, iA5, fVar2);
                                    }
                                    iE = iA5;
                                    unsafe2.putInt(obj3, j, fVar2.a);
                                    i12 = i2;
                                    unsafe = unsafe2;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 15:
                                if (i23 == 0) {
                                    int iA6 = iA3 + 1;
                                    byte b3 = bArr2[iA3];
                                    if (b3 >= 0) {
                                        fVar2.a = b3;
                                    } else {
                                        iA6 = g.a(b3, bArr2, iA6, fVar2);
                                    }
                                    iE = iA6;
                                    unsafe2.putInt(obj3, j, w.b(fVar2.a));
                                    i12 = i2;
                                    unsafe = unsafe2;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            case 16:
                                if (i23 == 0) {
                                    iE = g.e(bArr2, iA3, fVar2);
                                    unsafe2.putLong(obj3, j, w.a(fVar2.b));
                                    i12 = i2;
                                    unsafe = unsafe2;
                                    i17 = i32 | i29;
                                    obj2 = obj3;
                                    i14 = i12;
                                    i3 = i11;
                                    iA2 = iE;
                                    i4 = i22;
                                    break;
                                }
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                            default:
                                unsafe = unsafe2;
                                obj2 = obj3;
                                i6 = i21;
                                i3 = i11;
                                i10 = iA3;
                                i4 = i22;
                                i8 = i32;
                                break;
                        }
                        i2Var = this;
                        bArr2 = bArr;
                        fVar2 = fVar;
                        i15 = i14;
                        obj3 = obj2;
                        unsafe2 = unsafe;
                        i20 = i4;
                        i19 = i3;
                        i16 = 0;
                    } else {
                        i15 = i2;
                        int i33 = i17;
                        i3 = i19;
                        if (i27 != 27) {
                            if (i27 <= 49) {
                                Unsafe unsafe3 = unsafe2;
                                Object obj4 = obj3;
                                byte[] bArr3 = bArr2;
                                int i34 = i18;
                                i4 = i22;
                                i6 = i21;
                                int i35 = iA3;
                                int iA7 = i2Var.a(obj4, bArr3, i35, i2, i6, i23, i34, i26, i27, j, fVar2);
                                i5 = i34;
                                if (iA7 != i35) {
                                    iA2 = iA7;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe3;
                                    obj2 = obj4;
                                    i2Var = this;
                                    bArr2 = bArr;
                                    i15 = i2;
                                    fVar2 = fVar;
                                    obj3 = obj2;
                                    i18 = i5;
                                    unsafe2 = unsafe;
                                    i17 = i8;
                                } else {
                                    i9 = iA7;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe3;
                                    obj2 = obj4;
                                    i10 = i9;
                                    i18 = i5;
                                }
                            } else {
                                i4 = i22;
                                i5 = i18;
                                i6 = i21;
                                i7 = iA3;
                                if (i27 != 50) {
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    Object obj5 = obj3;
                                    int iA8 = i2Var.a(obj5, bArr, i7, i2, i6, i4, i23, i26, i27, j, i5, fVar);
                                    obj2 = obj5;
                                    if (iA8 != i7) {
                                        iA2 = iA8;
                                        i2Var = this;
                                        bArr2 = bArr;
                                        i15 = i2;
                                        fVar2 = fVar;
                                        obj3 = obj2;
                                        i18 = i5;
                                        unsafe2 = unsafe;
                                        i17 = i8;
                                    } else {
                                        i9 = iA8;
                                        i10 = i9;
                                        i18 = i5;
                                    }
                                } else if (i23 == 2) {
                                    Unsafe unsafe4 = r;
                                    Object objB = i2Var.b(i5);
                                    Object object2 = unsafe4.getObject(obj3, j);
                                    i2Var.p.getClass();
                                    if (!((y1) object2).a) {
                                        i2Var.p.getClass();
                                        y1 y1Var = y1.b;
                                        y1 y1Var2 = y1Var.isEmpty() ? new y1() : new y1(y1Var);
                                        i2Var.p.getClass();
                                        z1.a(y1Var2, object2);
                                        unsafe4.putObject(obj3, j, y1Var2);
                                    }
                                    i2Var.p.getClass();
                                    objB.getClass();
                                    t54.a();
                                    return;
                                }
                            }
                            i20 = i4;
                            i19 = i3;
                            i16 = 0;
                        } else if (i23 == 2) {
                            k1 k1VarB = (k1) unsafe2.getObject(obj3, j);
                            if (!((c) k1VarB).a) {
                                int size = k1VarB.size();
                                k1VarB = k1VarB.b(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(obj3, j, k1VarB);
                            }
                            t2 t2VarC = i2Var.c(i18);
                            int iA9 = g.a(t2VarC, bArr2, iA3, i15, fVar2);
                            k1VarB.add(fVar2.c);
                            while (iA9 < i15) {
                                int iA10 = iA9 + 1;
                                byte b4 = bArr2[iA9];
                                if (b4 >= 0) {
                                    fVar2.a = b4;
                                } else {
                                    iA10 = g.a(b4, bArr2, iA10, fVar2);
                                }
                                if (i21 != fVar2.a) {
                                    iA2 = iA9;
                                    i20 = i22;
                                    i17 = i33;
                                    i19 = i3;
                                    i16 = 0;
                                } else {
                                    iA9 = g.a(t2VarC, bArr2, iA10, i15, fVar2);
                                    k1VarB.add(fVar2.c);
                                }
                            }
                            iA2 = iA9;
                            i20 = i22;
                            i17 = i33;
                            i19 = i3;
                            i16 = 0;
                        } else {
                            i6 = i21;
                            i7 = iA3;
                            i4 = i22;
                            i5 = i18;
                        }
                        unsafe = unsafe2;
                        obj2 = obj3;
                        i10 = i7;
                        i18 = i5;
                        i8 = i33;
                    }
                }
                z0 z0Var = (z0) obj2;
                n3 n3Var = z0Var.unknownFields;
                if (n3Var == n3.f) {
                    n3Var = new n3();
                    z0Var.unknownFields = n3Var;
                }
                i14 = i2;
                iA2 = g.a(i6, bArr, i10, i2, n3Var, fVar);
                i17 = i8;
                i2Var = this;
                bArr2 = bArr;
                fVar2 = fVar;
                i15 = i14;
                obj3 = obj2;
                unsafe2 = unsafe;
                i20 = i4;
                i19 = i3;
                i16 = 0;
            }
            Unsafe unsafe5 = unsafe2;
            Object obj6 = obj3;
            int i36 = i19;
            int i37 = i17;
            int i38 = i15;
            if (i36 != 1048575) {
                unsafe5.putInt(obj6, i36, i37);
            }
            if (iA2 == i38) {
                return;
            }
            oo3.a("Failed to parse the message.");
            return;
        }
        a(obj3, bArr, i, i15, 0, fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5  */
    @Override // com.fyber.inneractive.sdk.protobuf.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Object obj) {
        boolean zA;
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean zA2 = true;
            if (i2 < this.j) {
                int i4 = this.i[i2];
                int[] iArr = this.a;
                int i5 = iArr[i4];
                int i6 = iArr[i4 + 1];
                int i7 = iArr[i4 + 2];
                int i8 = i7 & 1048575;
                int i9 = 1 << (i7 >>> 20);
                if (i8 != i) {
                    if (i8 != 1048575) {
                        i3 = r.getInt(obj, i8);
                    }
                    i = i8;
                }
                if ((268435456 & i6) != 0) {
                    if (i == 1048575) {
                        zA = a(i4, obj);
                    } else {
                        zA = (i3 & i9) != 0;
                    }
                    if (!zA) {
                        return false;
                    }
                }
                int i10 = (267386880 & i6) >>> 20;
                if (i10 == 9 || i10 == 17) {
                    if (i == 1048575) {
                        zA2 = a(i4, obj);
                    } else if ((i9 & i3) == 0) {
                        zA2 = false;
                    }
                    if (zA2 && !c(i4).a(x3.e(obj, i6 & 1048575))) {
                        return false;
                    }
                } else if (i10 == 27) {
                    List list = (List) x3.e(obj, i6 & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        t2 t2VarC = c(i4);
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            if (!t2VarC.a(list.get(i11))) {
                                return false;
                            }
                        }
                    }
                } else if (i10 == 60 || i10 == 68) {
                    if (a(obj, i5, i4) && !c(i4).a(x3.e(obj, i6 & 1048575))) {
                        return false;
                    }
                } else if (i10 != 49) {
                    if (i10 != 50) {
                        continue;
                    } else {
                        z1 z1Var = this.p;
                        Object objE = x3.e(obj, i6 & 1048575);
                        z1Var.getClass();
                        if (!((y1) objE).isEmpty()) {
                            Object objB = b(i4);
                            this.p.getClass();
                            objB.getClass();
                            t54.a();
                            return false;
                        }
                    }
                }
                i2++;
            } else {
                if (this.f) {
                    this.o.getClass();
                    if (!((GeneratedMessageLite$ExtendableMessage) obj).extensions.c()) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void a(int i, Object obj, c0 c0Var) {
        if (obj instanceof String) {
            c0Var.a.a((String) obj, i);
        } else {
            c0Var.a.a(i, (s) obj);
        }
    }

    public final void a(Object obj, int i, s2 s2Var) {
        int i2 = 536870912 & i;
        t1 t1Var = this.m;
        if (i2 != 0) {
            s2Var.b(t1Var.b(obj, i & 1048575));
        } else {
            s2Var.q(t1Var.b(obj, i & 1048575));
        }
    }

    public final void a(Object obj, int i, s2 s2Var, t2 t2Var, h0 h0Var) {
        s2Var.b(this.m.b(obj, i & 1048575), t2Var, h0Var);
    }

    public final void a(Object obj, long j, s2 s2Var, t2 t2Var, h0 h0Var) {
        s2Var.a(this.m.b(obj, j), t2Var, h0Var);
    }

    public final boolean a(int i, Object obj) {
        int[] iArr = this.a;
        int i2 = iArr[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return ((1 << (i2 >>> 20)) & x3.c(obj, j)) != 0;
        }
        int i3 = iArr[i + 1];
        long j2 = i3 & 1048575;
        switch ((i3 & 267386880) >>> 20) {
            case 0:
                return x3.c.c(obj, j2) != 0.0d;
            case 1:
                return x3.c.d(obj, j2) != 0.0f;
            case 2:
                return x3.d(obj, j2) != 0;
            case 3:
                return x3.d(obj, j2) != 0;
            case 4:
                return x3.c(obj, j2) != 0;
            case 5:
                return x3.d(obj, j2) != 0;
            case 6:
                return x3.c(obj, j2) != 0;
            case 7:
                return x3.c.a(obj, j2);
            case 8:
                Object objE = x3.e(obj, j2);
                if (objE instanceof String) {
                    return !((String) objE).isEmpty();
                }
                if (objE instanceof s) {
                    return !s.b.equals(objE);
                }
                s72.a();
                return false;
            case 9:
                return x3.e(obj, j2) != null;
            case 10:
                return !s.b.equals(x3.e(obj, j2));
            case 11:
                return x3.c(obj, j2) != 0;
            case 12:
                return x3.c(obj, j2) != 0;
            case 13:
                return x3.c(obj, j2) != 0;
            case 14:
                return x3.d(obj, j2) != 0;
            case 15:
                return x3.c(obj, j2) != 0;
            case 16:
                return x3.d(obj, j2) != 0;
            case 17:
                return x3.e(obj, j2) != null;
            default:
                s72.a();
                return false;
        }
    }

    public final boolean a(Object obj, int i, int i2) {
        return x3.c(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final boolean a(int i, Object obj, Object obj2) {
        return a(i, obj) == a(i, obj2);
    }

    public final int a(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }
}
