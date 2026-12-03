package ads_mobile_sdk;

import android.view.View;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import defpackage.ng1;
import defpackage.rk3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class je2 extends es implements rk3 {
    public final o20 c;
    public final i2 d;
    public final kd2 e;
    public final h41 f;
    public final ze2 g;
    public final ng1 h;
    public defpackage.lv3 i;
    public final List j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je2(a20 a20Var, o20 o20Var, i2 i2Var, kd2 kd2Var, h41 h41Var, ze2 ze2Var, ex0 ex0Var) {
        super(ex0Var, a20Var);
        a20Var.getClass();
        o20Var.getClass();
        i2Var.getClass();
        kd2Var.getClass();
        h41Var.getClass();
        ze2Var.getClass();
        ex0Var.getClass();
        this.c = o20Var;
        this.d = i2Var;
        this.e = kd2Var;
        this.f = h41Var;
        this.g = ze2Var;
        this.h = tg1.b(false, 1, (Object) null);
        this.j = Collections.synchronizedList(new ArrayList());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(je2 je2Var, View view, r10 r10Var) throws Throwable {
        he2 he2Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        je2 je2Var2;
        if (r10Var instanceof he2) {
            he2Var = (he2) r10Var;
            int i = he2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                he2Var.f = i - Integer.MIN_VALUE;
            } else {
                he2Var = new he2(je2Var, r10Var);
            }
        }
        Object obj = he2Var.d;
        Object objF = xz0.f();
        int i2 = he2Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = je2Var.h;
                he2Var.a = je2Var;
                he2Var.b = view;
                he2Var.c = ng1Var;
                he2Var.f = 1;
                if (ng1Var.c(null, he2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = he2Var.c;
                view = he2Var.b;
                je2Var2 = he2Var.a;
                try {
                    n32.b(obj);
                    je2Var2.j.add(view);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = he2Var.c;
            view = he2Var.b;
            je2 je2Var3 = he2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            je2Var = je2Var3;
            defpackage.lv3 lv3Var = je2Var.i;
            if (lv3Var == null) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            ie2 ie2Var = new ie2(je2Var, lv3Var, view, null);
            he2Var.a = je2Var;
            he2Var.b = view;
            he2Var.c = ng1Var;
            he2Var.f = 2;
            if (je2Var.a(ie2Var, he2Var) != objF) {
                je2Var2 = je2Var;
                ng1Var2 = ng1Var;
                je2Var2.j.add(view);
                j03 j03Var22 = j03.a;
                ng1Var2.b(null);
                return j03Var22;
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(je2 je2Var, r10 r10Var) throws Throwable {
        ce2 ce2Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        if (r10Var instanceof ce2) {
            ce2Var = (ce2) r10Var;
            int i = ce2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ce2Var.e = i - Integer.MIN_VALUE;
            } else {
                ce2Var = new ce2(je2Var, r10Var);
            }
        }
        Object obj = ce2Var.c;
        Object objF = xz0.f();
        int i2 = ce2Var.e;
        boolean z = true;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = je2Var.h;
                ce2Var.a = je2Var;
                ce2Var.b = ng1Var;
                ce2Var.e = 1;
                if (ng1Var.c(null, ce2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) ce2Var.a;
                try {
                    n32.b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        z = false;
                        Boolean boolA = fn.a(z);
                        ng1Var2.b(null);
                        return boolA;
                    }
                    ng1Var = ng1Var2;
                    ng1Var2 = ng1Var;
                    Boolean boolA2 = fn.a(z);
                    ng1Var2.b(null);
                    return boolA2;
                } catch (Throwable th) {
                    ng1Var = ng1Var2;
                    th = th;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = ce2Var.b;
            je2 je2Var2 = (je2) ce2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            je2Var = je2Var2;
            if (je2Var.i == null) {
                ze2 ze2Var = je2Var.g;
                ce2Var.a = ng1Var;
                ce2Var.b = null;
                ce2Var.e = 2;
                ze2Var.getClass();
                Object objA = ze2.a(ze2Var, (r10) ce2Var);
                if (objA != objF) {
                    ng1 ng1Var4 = ng1Var;
                    obj = objA;
                    ng1Var2 = ng1Var4;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return objF;
            }
            ng1Var2 = ng1Var;
            Boolean boolA22 = fn.a(z);
            ng1Var2.b(null);
            return boolA22;
        } catch (Throwable th2) {
            th = th2;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (r8.a(r6, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object c(je2 je2Var, r10 r10Var) throws Throwable {
        de2 de2Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        if (r10Var instanceof de2) {
            de2Var = (de2) r10Var;
            int i = de2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                de2Var.e = i - Integer.MIN_VALUE;
            } else {
                de2Var = new de2(je2Var, r10Var);
            }
        }
        Object obj = de2Var.c;
        Object objF = xz0.f();
        int i2 = de2Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = je2Var.h;
                de2Var.a = je2Var;
                de2Var.b = ng1Var;
                de2Var.e = 1;
                if (ng1Var.c(null, de2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) de2Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    ng1Var = ng1Var2;
                    th = th;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = de2Var.b;
            je2 je2Var2 = (je2) de2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            je2Var = je2Var2;
            defpackage.lv3 lv3Var = je2Var.i;
            if (lv3Var != null) {
                List list = je2Var.j;
                list.getClass();
                yv.L(list);
                List list2 = je2Var.j;
                list2.getClass();
                View view = (View) bw.f0(list2);
                if (view == null) {
                    view = je2Var.f;
                }
                ee2 ee2Var = new ee2(je2Var, lv3Var, view, null);
                de2Var.a = ng1Var;
                de2Var.b = null;
                de2Var.e = 2;
            }
            ng1Var2 = ng1Var;
            j03 j03Var2 = j03.a;
            ng1Var2.b(null);
            return j03Var2;
        } catch (Throwable th2) {
            th = th2;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b0, code lost:
    
        if (r9.a(r4, "onSdkImpression", r0) == r1) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:45:0x00b3, B:36:0x0090, B:38:0x0098, B:42:0x009f), top: B:51:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object d(je2 je2Var, r10 r10Var) throws Throwable {
        fe2 fe2Var;
        ng1 ng1Var;
        r31 r31Var;
        ng1 ng1Var2;
        Object obj;
        if (r10Var instanceof fe2) {
            fe2Var = (fe2) r10Var;
            int i = fe2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fe2Var.e = i - Integer.MIN_VALUE;
            } else {
                fe2Var = new fe2(je2Var, r10Var);
            }
        }
        Object obj2 = fe2Var.c;
        Object objF = xz0.f();
        ng1 ng1VarBooleanValue = fe2Var.e;
        try {
            try {
                if (ng1VarBooleanValue == 0) {
                    n32.b(obj2);
                    ng1 ng1Var3 = je2Var.h;
                    fe2Var.a = je2Var;
                    fe2Var.b = ng1Var3;
                    fe2Var.e = 1;
                    if (ng1Var3.c(null, fe2Var) != objF) {
                        ng1Var = ng1Var3;
                    }
                    return objF;
                }
                if (ng1VarBooleanValue == 1) {
                    ng1 ng1Var4 = (ng1) fe2Var.b;
                    je2 je2Var2 = (je2) fe2Var.a;
                    n32.b(obj2);
                    ng1Var = ng1Var4;
                    je2Var = je2Var2;
                } else {
                    if (ng1VarBooleanValue != 2) {
                        if (ng1VarBooleanValue != 3) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ng1Var2 = (ng1) fe2Var.a;
                        n32.b(obj2);
                        j03 j03Var = j03.a;
                        ng1Var2.b(null);
                        return j03Var;
                    }
                    r31 r31Var2 = (r31) fe2Var.b;
                    ng1 ng1Var5 = (ng1) fe2Var.a;
                    n32.b(obj2);
                    r31Var = r31Var2;
                    ng1Var2 = ng1Var5;
                    obj = obj2;
                    ng1VarBooleanValue = ((Boolean) obj).booleanValue();
                    if (ng1VarBooleanValue == 0) {
                        j03 j03Var2 = j03.a;
                        ng1Var2.b(null);
                        return j03Var2;
                    }
                    JsonObject jsonObject = new JsonObject();
                    fe2Var.a = ng1Var2;
                    fe2Var.b = null;
                    fe2Var.e = 3;
                }
                r31Var = je2Var.f.a;
                if (je2Var.i == null) {
                    ze2 ze2Var = je2Var.g;
                    fe2Var.a = ng1Var;
                    fe2Var.b = r31Var;
                    fe2Var.e = 2;
                    ze2Var.getClass();
                    Object objA = ze2.a(ze2Var, (r10) fe2Var);
                    if (objA != objF) {
                        ng1 ng1Var6 = ng1Var;
                        obj = objA;
                        ng1Var2 = ng1Var6;
                        ng1VarBooleanValue = ((Boolean) obj).booleanValue();
                        if (ng1VarBooleanValue == 0) {
                        }
                        JsonObject jsonObject2 = new JsonObject();
                        fe2Var.a = ng1Var2;
                        fe2Var.b = null;
                        fe2Var.e = 3;
                    }
                    return objF;
                }
                ng1Var2 = ng1Var;
                JsonObject jsonObject22 = new JsonObject();
                fe2Var.a = ng1Var2;
                fe2Var.b = null;
                fe2Var.e = 3;
            } catch (Throwable th) {
                ng1VarBooleanValue = je2Var;
                th = th;
                ng1VarBooleanValue.b(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            ng1VarBooleanValue.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if (ads_mobile_sdk.ze2.a(r8, r7, (r10) r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
    
        if (r7.a(r8, (r10) r0) == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object e(je2 je2Var, r10 r10Var) {
        ge2 ge2Var;
        if (r10Var instanceof ge2) {
            ge2Var = (ge2) r10Var;
            int i = ge2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ge2Var.d = i - Integer.MIN_VALUE;
            } else {
                ge2Var = new ge2(je2Var, r10Var);
            }
        }
        Object objA = ge2Var.b;
        Object objF = xz0.f();
        int i2 = ge2Var.d;
        if (i2 == 0) {
            n32.b(objA);
            if (!je2Var.d.P) {
                return j03.a;
            }
            ze2 ze2Var = je2Var.g;
            ge2Var.a = je2Var;
            ge2Var.d = 1;
            ze2Var.getClass();
            objA = ze2.a(ze2Var, (r10) ge2Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return j03.a;
            }
            if (i2 == 3) {
                n32.b(objA);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        je2Var = ge2Var.a;
        n32.b(objA);
        if (((Boolean) objA).booleanValue()) {
            ze2 ze2Var2 = je2Var.g;
            h41 h41Var = je2Var.f;
            ge2Var.a = null;
            ge2Var.d = 2;
            ze2Var2.getClass();
        } else {
            h41 h41Var2 = je2Var.f;
            ge2Var.a = null;
            ge2Var.d = 3;
        }
        return objF;
    }

    @Override // defpackage.wd3
    public final Object j(r10 r10Var) {
        return e(this, r10Var);
    }

    @Override // defpackage.rk3
    public final Object m(r10 r10Var) {
        return b(this, r10Var);
    }

    @Override // defpackage.rk3
    public final Object n(r10 r10Var) {
        return c(this, r10Var);
    }

    @Override // defpackage.wd3
    public final Object r(r10 r10Var) {
        return d(this, r10Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(je2 je2Var, ViewGroup viewGroup, tx0 tx0Var, String str, r10 r10Var) {
        vd2 vd2Var;
        je2 je2Var2;
        ViewGroup viewGroup2;
        tx0 tx0Var2;
        String str2;
        if (r10Var instanceof vd2) {
            vd2Var = (vd2) r10Var;
            int i = vd2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                vd2Var.g = i - Integer.MIN_VALUE;
            } else {
                vd2Var = new vd2(je2Var, r10Var);
            }
        }
        Object objA = vd2Var.e;
        Object objF = xz0.f();
        int i2 = vd2Var.g;
        if (i2 == 0) {
            n32.b(objA);
            ze2 ze2Var = je2Var.g;
            vd2Var.a = je2Var;
            vd2Var.b = viewGroup;
            vd2Var.c = tx0Var;
            vd2Var.d = str;
            vd2Var.g = 1;
            ze2Var.getClass();
            objA = ze2.a(ze2Var, (r10) vd2Var);
            if (objA != objF) {
                je2Var2 = je2Var;
                viewGroup2 = viewGroup;
                tx0Var2 = tx0Var;
                str2 = str;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return objA;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str3 = vd2Var.d;
        tx0 tx0Var3 = vd2Var.c;
        ?? r3 = vd2Var.b;
        je2 je2Var3 = vd2Var.a;
        n32.b(objA);
        str2 = str3;
        tx0Var2 = tx0Var3;
        viewGroup2 = r3;
        je2Var2 = je2Var3;
        if (((Boolean) objA).booleanValue()) {
            wd2 wd2Var = new wd2(je2Var2, viewGroup2, tx0Var2, str2, null);
            vd2Var.a = null;
            vd2Var.b = null;
            vd2Var.c = null;
            vd2Var.d = null;
            vd2Var.g = 2;
            Object objA2 = je2Var2.a(wd2Var, vd2Var);
            return objA2 == objF ? objF : objA2;
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(h41 h41Var, r10 r10Var) throws Throwable {
        xd2 xd2Var;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        if (r10Var instanceof xd2) {
            xd2Var = (xd2) r10Var;
            int i = xd2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                xd2Var.f = i - Integer.MIN_VALUE;
            } else {
                xd2Var = new xd2(this, r10Var);
            }
        }
        Object obj = xd2Var.d;
        Object objF = xz0.f();
        int i2 = xd2Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.h;
                xd2Var.a = this;
                xd2Var.b = h41Var;
                xd2Var.c = ng1Var;
                xd2Var.f = 1;
                if (ng1Var.c(null, xd2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) xd2Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = xd2Var.c;
            h41Var = xd2Var.b;
            je2 je2Var = (je2) xd2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = je2Var;
            a20 a20Var = this.b;
            yd2 yd2Var = new yd2(this, h41Var, null);
            xd2Var.a = ng1Var;
            xd2Var.b = null;
            xd2Var.c = null;
            xd2Var.f = 2;
            if (zn.g(a20Var, yd2Var, xd2Var) != objF) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        } catch (Throwable th3) {
            th = th3;
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.rk3
    public final Object a(c04 c04Var) {
        return a(this, (r10) c04Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(je2 je2Var, r10 r10Var) throws Throwable {
        zd2 zd2Var;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        if (r10Var instanceof zd2) {
            zd2Var = (zd2) r10Var;
            int i = zd2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                zd2Var.e = i - Integer.MIN_VALUE;
            } else {
                zd2Var = new zd2(je2Var, r10Var);
            }
        }
        Object obj = zd2Var.c;
        Object objF = xz0.f();
        int i2 = zd2Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = je2Var.h;
                zd2Var.a = je2Var;
                zd2Var.b = ng1Var;
                zd2Var.e = 1;
                if (ng1Var.c(null, zd2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) zd2Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = zd2Var.b;
            je2 je2Var2 = (je2) zd2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            je2Var = je2Var2;
            a20 a20Var = je2Var.b;
            be2 be2Var = new be2(je2Var, null);
            zd2Var.a = ng1Var;
            zd2Var.b = null;
            zd2Var.e = 2;
            if (zn.g(a20Var, be2Var, zd2Var) != objF) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        } catch (Throwable th3) {
            ng1 ng1Var4 = ng1Var;
            th = th3;
            ng1Var2 = ng1Var4;
            ng1Var2.b(null);
            throw th;
        }
    }

    @Override // defpackage.rk3
    public final Object a(View view, r10 r10Var) {
        return a(this, view, r10Var);
    }

    @Override // defpackage.rk3
    public final Object a(View view, tx0 tx0Var, String str, r10 r10Var) {
        return a(this, (ViewGroup) view, tx0Var, str, r10Var);
    }
}
