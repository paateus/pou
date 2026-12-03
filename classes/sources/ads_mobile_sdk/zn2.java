package ads_mobile_sdk;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdPosition;
import defpackage.la4;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zn2 extends lt2 implements bn0 {
    public Object a;
    public Object b;
    public PictureInPictureAdPosition c;
    public rr3 d;
    public Closeable e;
    public ViewGroup f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public int k;
    public final /* synthetic */ ao2 l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Activity n;
    public final /* synthetic */ PictureInPictureAdPosition o;
    public final /* synthetic */ boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn2(ao2 ao2Var, int i, Activity activity, PictureInPictureAdPosition pictureInPictureAdPosition, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.l = ao2Var;
        this.m = i;
        this.n = activity;
        this.o = pictureInPictureAdPosition;
        this.p = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new zn2(this.l, this.m, this.n, this.o, this.p, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x030d A[Catch: all -> 0x0319, TryCatch #10 {all -> 0x0319, blocks: (B:118:0x0306, B:120:0x030d, B:122:0x0311, B:124:0x0315, B:127:0x031c, B:129:0x0320, B:131:0x0324, B:133:0x0328, B:134:0x0329, B:135:0x032e, B:136:0x032f, B:137:0x0336, B:138:0x0337, B:139:0x033e, B:140:0x033f), top: B:257:0x0306 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x033f A[Catch: all -> 0x0319, TRY_LEAVE, TryCatch #10 {all -> 0x0319, blocks: (B:118:0x0306, B:120:0x030d, B:122:0x0311, B:124:0x0315, B:127:0x031c, B:129:0x0320, B:131:0x0324, B:133:0x0328, B:134:0x0329, B:135:0x032e, B:136:0x032f, B:137:0x0336, B:138:0x0337, B:139:0x033e, B:140:0x033f), top: B:257:0x0306 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x039c A[Catch: all -> 0x03f4, TryCatch #8 {all -> 0x03f4, blocks: (B:167:0x03d7, B:170:0x03e1, B:172:0x03e9, B:175:0x03f7, B:177:0x03fd, B:156:0x0396, B:158:0x039c, B:161:0x03a6, B:163:0x03ae, B:179:0x040d, B:180:0x0421, B:183:0x048a, B:191:0x049b, B:193:0x04a9, B:195:0x04b2, B:196:0x04b9, B:198:0x04e7, B:184:0x048f, B:186:0x0493, B:192:0x049f), top: B:254:0x03d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03e1 A[Catch: all -> 0x03f4, TryCatch #8 {all -> 0x03f4, blocks: (B:167:0x03d7, B:170:0x03e1, B:172:0x03e9, B:175:0x03f7, B:177:0x03fd, B:156:0x0396, B:158:0x039c, B:161:0x03a6, B:163:0x03ae, B:179:0x040d, B:180:0x0421, B:183:0x048a, B:191:0x049b, B:193:0x04a9, B:195:0x04b2, B:196:0x04b9, B:198:0x04e7, B:184:0x048f, B:186:0x0493, B:192:0x049f), top: B:254:0x03d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0421 A[Catch: all -> 0x03f4, TryCatch #8 {all -> 0x03f4, blocks: (B:167:0x03d7, B:170:0x03e1, B:172:0x03e9, B:175:0x03f7, B:177:0x03fd, B:156:0x0396, B:158:0x039c, B:161:0x03a6, B:163:0x03ae, B:179:0x040d, B:180:0x0421, B:183:0x048a, B:191:0x049b, B:193:0x04a9, B:195:0x04b2, B:196:0x04b9, B:198:0x04e7, B:184:0x048f, B:186:0x0493, B:192:0x049f), top: B:254:0x03d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x054f A[Catch: all -> 0x055b, TryCatch #12 {all -> 0x055b, blocks: (B:214:0x0548, B:216:0x054f, B:218:0x0553, B:220:0x0557, B:223:0x055e, B:225:0x0562, B:227:0x0566, B:229:0x056a, B:230:0x056b, B:231:0x0570, B:232:0x0571, B:233:0x0578, B:234:0x0579, B:235:0x0580, B:236:0x0581), top: B:260:0x0548 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0581 A[Catch: all -> 0x055b, TRY_LEAVE, TryCatch #12 {all -> 0x055b, blocks: (B:214:0x0548, B:216:0x054f, B:218:0x0553, B:220:0x0557, B:223:0x055e, B:225:0x0562, B:227:0x0566, B:229:0x056a, B:230:0x056b, B:231:0x0570, B:232:0x0571, B:233:0x0578, B:234:0x0579, B:235:0x0580, B:236:0x0581), top: B:260:0x0548 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0146 A[Catch: all -> 0x01a2, TryCatch #1 {all -> 0x01a2, blocks: (B:71:0x0198, B:55:0x0140, B:57:0x0146, B:60:0x0150, B:62:0x0158, B:85:0x01c9, B:86:0x01dd, B:89:0x024c, B:97:0x025e, B:99:0x026c, B:101:0x0275, B:102:0x027c, B:104:0x02ac, B:90:0x0251, B:92:0x0255, B:98:0x0262), top: B:243:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0190 A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #5 {all -> 0x01c5, blocks: (B:66:0x0185, B:69:0x0190, B:75:0x01a5), top: B:248:0x0185 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01dd A[Catch: all -> 0x01a2, TryCatch #1 {all -> 0x01a2, blocks: (B:71:0x0198, B:55:0x0140, B:57:0x0146, B:60:0x0150, B:62:0x0158, B:85:0x01c9, B:86:0x01dd, B:89:0x024c, B:97:0x025e, B:99:0x026c, B:101:0x0275, B:102:0x027c, B:104:0x02ac, B:90:0x0251, B:92:0x0255, B:98:0x0262), top: B:243:0x0140 }] */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v4, types: [ads_mobile_sdk.tu2] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v49, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x03d5 -> B:254:0x03d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0180 -> B:248:0x0185). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3VarA;
        ?? r7;
        rr3 rr3Var;
        ao2 ao2Var;
        boolean z;
        int i;
        boolean z2;
        ViewGroup viewGroup;
        int i2;
        PictureInPictureAdPosition pictureInPictureAdPosition;
        do2 do2Var;
        rr3 rr3Var2;
        ?? r1;
        ?? A;
        rr3 rr3Var3;
        do2 do2Var2;
        boolean z3;
        int i3;
        boolean z4;
        PictureInPictureAdPosition pictureInPictureAdPosition2;
        int i4;
        ao2 ao2Var2;
        ViewGroup viewGroup2;
        rr3 rr3Var4;
        Closeable closeable;
        rr3 rr3Var5;
        Closeable closeable2;
        Closeable closeable3;
        rr3 rr3Var6;
        Object objF = xz0.f();
        int i5 = this.k;
        if (i5 == 0) {
            n32.b(obj);
            ao2 ao2Var3 = this.l;
            do2 do2Var3 = ao2Var3.i;
            if (do2Var3 == null) {
                return j03.a;
            }
            if (this.m != ao2Var3.o.get()) {
                return j03.a;
            }
            ViewGroup viewGroup3 = (ViewGroup) this.n.findViewById(R.id.content);
            if (this.l.q.get() && do2Var3.d == this.o && do2Var3.getParent() == viewGroup3) {
                return j03.a;
            }
            ao2 ao2Var4 = this.l;
            g83 g83Var = ao2Var4.e;
            s11 s11Var = s11.CUI_NAME_ADSHOW;
            List listE = sv.e(ao2Var4.g.toString());
            ao2 ao2Var5 = this.l;
            ks3 ks3Var = ao2Var5.f;
            Activity activity = this.n;
            int i6 = this.m;
            PictureInPictureAdPosition pictureInPictureAdPosition3 = this.o;
            boolean z5 = this.p;
            if (hs3.b().a != null) {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    ViewGroup viewGroup4 = (ViewGroup) activity.findViewById(R.id.content);
                    if (viewGroup4 == null) {
                        xs3.a("Could not find root view of the activity.", null, 6);
                        r1 = rr3VarA;
                        j03 j03Var = j03.a;
                        fu.a((Closeable) r1, (Throwable) null);
                        return j03.a;
                    }
                    ao2Var5.a.a(activity, r.e);
                    boolean z6 = ao2Var5.q.get();
                    if (!z6) {
                        do2Var3.setVisibility(4);
                    }
                    if (do2Var3.getParent() != viewGroup4) {
                        ao2Var5.a(do2Var3);
                        viewGroup4.addView(do2Var3);
                        viewGroup4.setClipChildren(false);
                        viewGroup4.setClipToPadding(false);
                        viewGroup4.addOnLayoutChangeListener(ao2Var5.n);
                    }
                    ao2Var = ao2Var5;
                    z = z5;
                    i = 0;
                    z2 = z6;
                    viewGroup = viewGroup4;
                    i2 = i6;
                    pictureInPictureAdPosition = pictureInPictureAdPosition3;
                    do2Var = do2Var3;
                    rr3Var2 = rr3VarA;
                    if (!do2Var.b()) {
                    }
                    j03 j03Var2 = j03.a;
                    fu.a((Closeable) r1, (Throwable) null);
                    return j03.a;
                } catch (Throwable th) {
                    th = th;
                    r7 = rr3VarA;
                    rr3Var = r7;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (th instanceof w01) {
                        throw th;
                    }
                    throw new b01(th);
                }
            }
            A = g83.a(g83Var, s11Var, listE, ks3Var);
            try {
                ViewGroup viewGroup5 = (ViewGroup) activity.findViewById(R.id.content);
                if (viewGroup5 == null) {
                    xs3.a("Could not find root view of the activity.", null, 6);
                    rr3 rr3Var7 = A;
                    rr3Var4 = rr3Var7;
                    closeable2 = rr3Var7;
                    j03 j03Var3 = j03.a;
                    fu.a(closeable2, (Throwable) null);
                    return j03.a;
                }
                ao2Var5.a.a(activity, r.e);
                boolean z7 = ao2Var5.q.get();
                if (!z7) {
                    do2Var3.setVisibility(4);
                }
                if (do2Var3.getParent() != viewGroup5) {
                    ao2Var5.a(do2Var3);
                    viewGroup5.addView(do2Var3);
                    viewGroup5.setClipChildren(false);
                    viewGroup5.setClipToPadding(false);
                    viewGroup5.addOnLayoutChangeListener(ao2Var5.n);
                }
                do2Var2 = do2Var3;
                z3 = z7;
                i3 = i6;
                z4 = z5;
                pictureInPictureAdPosition2 = pictureInPictureAdPosition3;
                i4 = 0;
                ao2Var2 = ao2Var5;
                viewGroup2 = viewGroup5;
                rr3Var4 = A;
                A = A;
                if (do2Var2.b()) {
                }
                j03 j03Var32 = j03.a;
                fu.a(closeable2, (Throwable) null);
                return j03.a;
            } catch (Throwable th2) {
                th = th2;
                rr3Var3 = A;
                rr3Var3.b(th);
                if (th instanceof la4) {
                }
            }
        } else if (i5 == 1) {
            int i7 = this.h;
            z3 = this.j;
            z4 = this.i;
            i3 = this.g;
            viewGroup2 = this.f;
            A = this.e;
            rr3Var3 = this.d;
            pictureInPictureAdPosition2 = this.c;
            ao2Var2 = (ao2) this.b;
            do2Var2 = (do2) this.a;
            try {
                n32.b(obj);
                i4 = i7;
                rr3Var4 = rr3Var3;
                A = A;
                try {
                    if (i3 != ao2Var2.o.get()) {
                        if (!ao2Var2.p.get()) {
                            ao2Var2.a(do2Var2);
                            ao2Var2.q.set(false);
                            rr3Var5 = rr3Var4;
                            rr3Var4 = rr3Var5;
                            closeable3 = A;
                            closeable2 = closeable3;
                            j03 j03Var322 = j03.a;
                            fu.a(closeable2, (Throwable) null);
                        } else if (do2Var2.getParent() == null) {
                            rr3Var5 = rr3Var4;
                            try {
                                xs3.a("PipAdView was detached from its parent during layout.", null, 6);
                                ao2Var2.q.set(false);
                                rr3Var4 = rr3Var5;
                                closeable3 = A;
                                closeable2 = closeable3;
                                j03 j03Var3222 = j03.a;
                                fu.a(closeable2, (Throwable) null);
                            } catch (Throwable th3) {
                                th = th3;
                                rr3Var3 = rr3Var5;
                                rr3Var3.b(th);
                                if (th instanceof la4) {
                                }
                            }
                        } else {
                            A = A;
                            try {
                                if (do2Var2.b()) {
                                    if (i3 != ao2Var2.o.get()) {
                                        closeable3 = A;
                                    } else {
                                        if (i4 < ao2Var2.h.c()) {
                                            i4++;
                                            this.a = do2Var2;
                                            this.b = ao2Var2;
                                            this.c = pictureInPictureAdPosition2;
                                            this.d = rr3Var4;
                                            this.e = A;
                                            this.f = viewGroup2;
                                            this.g = i3;
                                            this.i = z4;
                                            this.j = z3;
                                            this.h = i4;
                                            this.k = 1;
                                            boolean z8 = z3;
                                            boolean z9 = z4;
                                            int i8 = i3;
                                            if (t50.a(16L, this) != objF) {
                                                z3 = z8;
                                                z4 = z9;
                                                i3 = i8;
                                                A = A;
                                                if (i3 != ao2Var2.o.get()) {
                                                    rr3Var5 = rr3Var4;
                                                    rr3Var4 = rr3Var5;
                                                    closeable3 = A;
                                                }
                                            }
                                            return objF;
                                        }
                                        ((as3) ao2Var2.d).a("PipPresenter.Show", (Throwable) new IllegalStateException("PiP Container failed to obtain valid size bounds after multiple retries."));
                                        ao2Var2.q.set(false);
                                        closeable3 = A;
                                    }
                                    closeable2 = closeable3;
                                } else {
                                    boolean z10 = z3;
                                    boolean z11 = z4;
                                    float width = viewGroup2.getWidth();
                                    float height = viewGroup2.getHeight();
                                    float width2 = do2Var2.getWidth();
                                    float height2 = do2Var2.getHeight();
                                    Context context = do2Var2.getContext();
                                    context.getClass();
                                    int iD = ao2Var2.h.d();
                                    context.getClass();
                                    context.getClass();
                                    context.getResources().getDisplayMetrics().getClass();
                                    defpackage.lo1 lo1VarA = ao2.a(viewGroup2, pictureInPictureAdPosition2, width, height, width2, height2, (int) Math.ceil(TypedValue.applyDimension(1, iD, r7)));
                                    float fFloatValue = ((Number) lo1VarA.a()).floatValue();
                                    float fFloatValue2 = ((Number) lo1VarA.b()).floatValue();
                                    if (z11) {
                                        do2Var2.a(z10 ? do2Var2.getTranslationX() : (pictureInPictureAdPosition2 == PictureInPictureAdPosition.d || pictureInPictureAdPosition2 == PictureInPictureAdPosition.c) ? -width2 : width, fFloatValue, fFloatValue2);
                                    } else {
                                        do2Var2.setX(fFloatValue);
                                        do2Var2.setY(fFloatValue2);
                                        do2Var2.setVisibility(0);
                                    }
                                    pictureInPictureAdPosition2.getClass();
                                    do2Var2.d = pictureInPictureAdPosition2;
                                    b21 b21Var = ao2Var2.m;
                                    if (b21Var != null) {
                                        a.a(b21Var, (CancellationException) null, 1, (Object) null);
                                        j03 j03Var4 = j03.a;
                                    }
                                    o20 o20Var = ao2Var2.c;
                                    yn2 yn2Var = new yn2(do2Var2, ao2Var2, null);
                                    sb0 sb0Var = sb0.a;
                                    o20Var.getClass();
                                    sb0Var.getClass();
                                    ao2Var2.m = zn.d(o20Var, sb0Var, (s20) null, new ws3(yn2Var, null), 2, (Object) null);
                                    ao2Var2.q.set(true);
                                    fm0 fm0Var = (fm0) ao2Var2.j.get();
                                    closeable3 = A;
                                    if (fm0Var != null) {
                                        this.a = rr3Var4;
                                        this.b = A;
                                        this.c = null;
                                        this.d = null;
                                        this.e = null;
                                        this.f = null;
                                        this.k = 2;
                                        defpackage.wx3 wx3Var = o21.f;
                                        zn.d(p20.a(rk1.b.plus(getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new zl0(fm0Var, null), 3, (Object) null);
                                        if (j03.a != objF) {
                                            closeable = A;
                                            j03 j03Var5 = j03.a;
                                            closeable3 = closeable;
                                        }
                                        return objF;
                                    }
                                    closeable2 = closeable3;
                                }
                                j03 j03Var32222 = j03.a;
                                fu.a(closeable2, (Throwable) null);
                            } catch (Throwable th4) {
                                th = th4;
                                rr3Var3 = rr3Var4;
                                rr3Var3.b(th);
                                if (th instanceof la4) {
                                    throw th;
                                }
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    rr3Var3.a(th);
                                }
                                if (th instanceof dw2) {
                                    throw new i21((dw2) th);
                                }
                                if (th instanceof CancellationException) {
                                    throw new wz0(th);
                                }
                                if (th instanceof w01) {
                                    throw th;
                                }
                                throw new b01(th);
                            }
                        }
                    }
                    return j03.a;
                } catch (Throwable th5) {
                    th = th5;
                    rr3Var5 = rr3Var4;
                }
            } catch (Throwable th6) {
                th = th6;
                rr3Var3.b(th);
                if (th instanceof la4) {
                }
            }
        } else if (i5 == 2) {
            closeable2 = (Closeable) this.b;
            rr3Var4 = (rr3) this.a;
            try {
                n32.b(obj);
                closeable = closeable2;
                j03 j03Var52 = j03.a;
                closeable3 = closeable;
                closeable2 = closeable3;
                j03 j03Var322222 = j03.a;
                fu.a(closeable2, (Throwable) null);
                return j03.a;
            } catch (Throwable th7) {
                th = th7;
                A = closeable2;
                rr3Var3 = rr3Var4;
                try {
                    rr3Var3.b(th);
                    if (th instanceof la4) {
                    }
                } finally {
                }
            }
        } else if (i5 == 3) {
            int i9 = this.h;
            boolean z12 = this.j;
            boolean z13 = this.i;
            i2 = this.g;
            ViewGroup viewGroup6 = this.f;
            r7 = this.e;
            rr3Var = this.d;
            PictureInPictureAdPosition pictureInPictureAdPosition4 = this.c;
            ao2 ao2Var6 = (ao2) this.b;
            do2 do2Var4 = (do2) this.a;
            try {
                n32.b(obj);
                do2Var = do2Var4;
                z = z13;
                z2 = z12;
                ao2Var = ao2Var6;
                PictureInPictureAdPosition pictureInPictureAdPosition5 = pictureInPictureAdPosition4;
                i = i9;
                rr3VarA = r7;
                viewGroup = viewGroup6;
                rr3Var2 = rr3Var;
                try {
                    if (i2 == ao2Var.o.get()) {
                        if (!ao2Var.p.get()) {
                            ao2Var.a(do2Var);
                            ao2Var.q.set(false);
                        } else {
                            if (do2Var.getParent() != null) {
                                pictureInPictureAdPosition = pictureInPictureAdPosition5;
                                if (!do2Var.b()) {
                                    ViewGroup viewGroup7 = viewGroup;
                                    PictureInPictureAdPosition pictureInPictureAdPosition6 = pictureInPictureAdPosition;
                                    float width3 = viewGroup7.getWidth();
                                    float height3 = viewGroup7.getHeight();
                                    float width4 = do2Var.getWidth();
                                    float height4 = do2Var.getHeight();
                                    Context context2 = do2Var.getContext();
                                    context2.getClass();
                                    int iD2 = ao2Var.h.d();
                                    context2.getClass();
                                    context2.getClass();
                                    context2.getResources().getDisplayMetrics().getClass();
                                    float fCeil = (int) Math.ceil(TypedValue.applyDimension(1, iD2, r5));
                                    ao2 ao2Var7 = ao2Var;
                                    boolean z14 = z;
                                    defpackage.lo1 lo1VarA2 = ao2.a(viewGroup7, pictureInPictureAdPosition6, width3, height3, width4, height4, fCeil);
                                    float fFloatValue3 = ((Number) lo1VarA2.a()).floatValue();
                                    float fFloatValue4 = ((Number) lo1VarA2.b()).floatValue();
                                    if (z14) {
                                        do2Var.a(z2 ? do2Var.getTranslationX() : (pictureInPictureAdPosition6 == PictureInPictureAdPosition.d || pictureInPictureAdPosition6 == PictureInPictureAdPosition.c) ? -width4 : width3, fFloatValue3, fFloatValue4);
                                    } else {
                                        do2Var.setX(fFloatValue3);
                                        do2Var.setY(fFloatValue4);
                                        do2Var.setVisibility(0);
                                    }
                                    pictureInPictureAdPosition6.getClass();
                                    do2Var.d = pictureInPictureAdPosition6;
                                    b21 b21Var2 = ao2Var7.m;
                                    if (b21Var2 != null) {
                                        a.a(b21Var2, (CancellationException) null, 1, (Object) null);
                                        j03 j03Var6 = j03.a;
                                    }
                                    o20 o20Var2 = ao2Var7.c;
                                    yn2 yn2Var2 = new yn2(do2Var, ao2Var7, null);
                                    sb0 sb0Var2 = sb0.a;
                                    o20Var2.getClass();
                                    sb0Var2.getClass();
                                    ao2Var7.m = zn.d(o20Var2, sb0Var2, (s20) null, new ws3(yn2Var2, null), 2, (Object) null);
                                    ao2Var7.q.set(true);
                                    fm0 fm0Var2 = (fm0) ao2Var7.j.get();
                                    if (fm0Var2 != null) {
                                        this.a = rr3Var2;
                                        this.b = rr3VarA;
                                        this.c = null;
                                        this.d = null;
                                        this.e = null;
                                        this.f = null;
                                        this.k = 4;
                                        defpackage.wx3 wx3Var2 = o21.f;
                                        zn.d(p20.a(rk1.b.plus(getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new zl0(fm0Var2, null), 3, (Object) null);
                                        if (j03.a != objF) {
                                            rr3Var6 = rr3VarA;
                                            rr3VarA = rr3Var2;
                                            j03 j03Var7 = j03.a;
                                            rr3Var2 = rr3VarA;
                                            rr3VarA = rr3Var6;
                                        }
                                        return objF;
                                    }
                                } else if (i2 == ao2Var.o.get()) {
                                    if (i < ao2Var.h.c()) {
                                        i++;
                                        this.a = do2Var;
                                        this.b = ao2Var;
                                        this.c = pictureInPictureAdPosition;
                                        this.d = rr3Var2;
                                        this.e = rr3VarA;
                                        this.f = viewGroup;
                                        this.g = i2;
                                        this.i = z;
                                        this.j = z2;
                                        this.h = i;
                                        this.k = 3;
                                        ViewGroup viewGroup8 = viewGroup;
                                        pictureInPictureAdPosition5 = pictureInPictureAdPosition;
                                        if (t50.a(16L, this) == objF) {
                                            return objF;
                                        }
                                        viewGroup = viewGroup8;
                                        if (i2 == ao2Var.o.get()) {
                                        }
                                    } else {
                                        ((as3) ao2Var.d).a("PipPresenter.Show", (Throwable) new IllegalStateException("PiP Container failed to obtain valid size bounds after multiple retries."));
                                        ao2Var.q.set(false);
                                    }
                                }
                                j03 j03Var22 = j03.a;
                                fu.a((Closeable) r1, (Throwable) null);
                                return j03.a;
                            }
                            xs3.a("PipAdView was detached from its parent during layout.", null, 6);
                            ao2Var.q.set(false);
                        }
                    }
                    r1 = rr3VarA;
                    rr3VarA = rr3Var2;
                    j03 j03Var222 = j03.a;
                    fu.a((Closeable) r1, (Throwable) null);
                    return j03.a;
                } catch (Throwable th8) {
                    th = th8;
                    r7 = rr3VarA;
                    rr3Var = rr3Var2;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else {
            if (i5 != 4) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r1 = (Closeable) this.b;
            rr3VarA = (rr3) this.a;
            try {
                n32.b(obj);
                rr3Var6 = r1;
                j03 j03Var72 = j03.a;
                rr3Var2 = rr3VarA;
                rr3VarA = rr3Var6;
                r1 = rr3VarA;
                rr3VarA = rr3Var2;
                j03 j03Var2222 = j03.a;
                fu.a((Closeable) r1, (Throwable) null);
                return j03.a;
            } catch (Throwable th10) {
                th = th10;
                r7 = r1;
                rr3Var = rr3VarA;
                try {
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
    }
}
