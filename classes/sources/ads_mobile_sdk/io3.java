package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;
import defpackage.ja4;
import defpackage.l64;
import defpackage.rb4;
import defpackage.xc4;
import defpackage.y54;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class io3 extends n2 {
    public final y54 l;
    public final y54 m;
    public final Optional n;
    public final l64 o;
    public final hm0 p;
    public final o20 q;
    public final hf r;
    public String s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(y54 y54Var, y54 y54Var2, Optional optional, l64 l64Var, hm0 hm0Var, o20 o20Var, hf hfVar, ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, eo2 eo2Var) {
        super(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, eo2Var);
        y54Var.getClass();
        y54Var2.getClass();
        optional.getClass();
        l64Var.getClass();
        hm0Var.getClass();
        o20Var.getClass();
        hfVar.getClass();
        ks3Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ec3Var.getClass();
        str.getClass();
        eo2Var.getClass();
        this.l = y54Var;
        this.m = y54Var2;
        this.n = optional;
        this.o = l64Var;
        this.p = hm0Var;
        this.q = o20Var;
        this.r = hfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.du3 du3Var, r10 r10Var) throws ok1 {
        go3 go3Var;
        if (r10Var instanceof go3) {
            go3Var = (go3) r10Var;
            int i = go3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                go3Var.e = i - Integer.MIN_VALUE;
            } else {
                go3Var = new go3(this, r10Var);
            }
        }
        Object objA = go3Var.c;
        Object objF = xz0.f();
        int i2 = go3Var.e;
        if (i2 == 0) {
            n32.b(objA);
            go3Var.a = this;
            go3Var.b = du3Var;
            go3Var.e = 1;
            if (!(du3Var instanceof rc2) || this.n.isPresent()) {
                zp zpVar = new zp(wz0.c(go3Var), 1);
                zpVar.G();
                o20 o20Var = this.q;
                fo3 fo3Var = new fo3(du3Var, this, zpVar, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(fo3Var, null), 2, (Object) null);
                objA = zpVar.A();
                if (objA == xz0.f()) {
                    t40.c(go3Var);
                }
            } else {
                objA = new m01("oldAdapterWrapper is empty for OldMediationAdapterProxy", kk1.a);
            }
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            du3Var = go3Var.b;
            this = go3Var.a;
            n32.b(objA);
        }
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            return ja4Var;
        }
        if (!(ja4Var instanceof q01)) {
            defpackage.iq3.a();
            return null;
        }
        this.getClass();
        ja4 ja4VarA = this.a(du3Var);
        if (ja4VarA instanceof i01) {
            return (i01) ja4VarA;
        }
        ja4VarA.getClass();
        boolean z = du3Var instanceof u83;
        xc4 xc4Var = (xc4) this.a((rb4) ((q01) ja4VarA).b, z).a();
        hm0 hm0Var = this.p;
        defpackage.r04 r04VarF = xc4Var.f();
        hm0Var.getClass();
        r04VarF.getClass();
        hm0Var.a.setValue(hm0Var, hm0.b[0], r04VarF);
        if (du3Var instanceof qv1) {
            this.l.a(xc4Var);
        } else if (z) {
            this.m.a(xc4Var);
        } else if ((du3Var instanceof rc2) && this.n.isPresent()) {
            ((y54) this.n.get()).a(xc4Var);
        }
        return new q01(xc4Var.a());
    }

    @Override // defpackage.vt3
    public final boolean b() {
        return !this.f.b.isEmpty();
    }

    /* JADX WARN: Path cross not found for [B:23:0x0078, B:26:0x0096], limit reached: 31 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006d -> B:21:0x0070). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, boolean z, r10 r10Var) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        eo3 eo3Var;
        Iterator it;
        boolean z2;
        defpackage.du3 du3VarA;
        if (r10Var instanceof eo3) {
            eo3Var = (eo3) r10Var;
            int i = eo3Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                eo3Var.h = i - Integer.MIN_VALUE;
            } else {
                eo3Var = new eo3(this, r10Var);
            }
        }
        Object obj = eo3Var.f;
        Object objF = xz0.f();
        int i2 = eo3Var.h;
        ja4 m01Var = null;
        if (i2 == 0) {
            n32.b(obj);
            it = list.iterator();
            z2 = z;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = eo3Var.e;
            String str = eo3Var.d;
            it = eo3Var.c;
            ja4 ja4Var = eo3Var.b;
            io3 io3Var = eo3Var.a;
            n32.b(obj);
            boolean z4 = z3;
            String str2 = str;
            this = io3Var;
            m01Var = ja4Var;
            if (((Boolean) obj).booleanValue() && m01Var == null) {
                m01Var = new m01("The adapter requested for this mediation element (" + str2 + ") is not eligible because it was excluded by AdRequest.skipUninitializedAdapters and has not yet successfully initialized.", kk1.h);
            } else {
                this.s = str2;
                du3VarA = l64.a(this.o, str2, z4, false, this.e(), 4);
                if (du3VarA != null) {
                    return new q01(du3VarA);
                }
            }
            z2 = z4;
            if (it.hasNext()) {
                String str3 = (String) it.next();
                hf hfVar = this.r;
                BaseRequest baseRequestD = this.d();
                eo3Var.a = this;
                eo3Var.b = m01Var;
                eo3Var.c = it;
                eo3Var.d = str3;
                eo3Var.e = z2;
                eo3Var.h = 1;
                Object objA = hfVar.a(baseRequestD, str3, eo3Var);
                if (objA == objF) {
                    return objF;
                }
                z4 = z2;
                str2 = str3;
                obj = objA;
                if (((Boolean) obj).booleanValue()) {
                }
                this.s = str2;
                du3VarA = l64.a(this.o, str2, z4, false, this.e(), 4);
                if (du3VarA != null) {
                }
                z2 = z4;
                if (it.hasNext()) {
                    return m01Var;
                }
            }
        }
    }

    public final String a(int i) {
        String str = this.s;
        if (str == null) {
            vz0.l("renderedAdapterClassName");
            str = null;
        }
        return "Error from: " + str + ", code: " + i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r8 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.n2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) throws IllegalAccessException, ok1, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ho3 ho3Var;
        if (r10Var instanceof ho3) {
            ho3Var = (ho3) r10Var;
            int i = ho3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ho3Var.d = i - Integer.MIN_VALUE;
            } else {
                ho3Var = new ho3(this, r10Var);
            }
        }
        Object objA = ho3Var.b;
        Object objF = xz0.f();
        int i2 = ho3Var.d;
        if (i2 == 0) {
            n32.b(objA);
            List list = c().b;
            ho3Var.a = this;
            ho3Var.d = 1;
            objA = a(list, z, (r10) ho3Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
            ja4 ja4Var = (ja4) objA;
            if (ja4Var instanceof i01) {
                return ja4Var;
            }
            if (ja4Var instanceof q01) {
                return new q01(rh0.w(ja4Var));
            }
            defpackage.iq3.a();
            return null;
        }
        this = ho3Var.a;
        n32.b(objA);
        ja4 ja4Var2 = (ja4) objA;
        if (ja4Var2 != null) {
            if (ja4Var2 instanceof i01) {
                return (i01) ja4Var2;
            }
            defpackage.du3 du3Var = (defpackage.du3) ((q01) ja4Var2).a();
            if (du3Var != null) {
                ho3Var.a = null;
                ho3Var.d = 2;
                objA = this.a(du3Var, (r10) ho3Var);
            }
        }
        return new l01(new MediationAdError(LoadAdError.ErrorCode.h.d(), "Unable to instantiate any mediation adapter class: " + this.c().b + ".", AdError.UNDEFINED_DOMAIN));
    }

    public final ja4 a(defpackage.du3 du3Var) throws ok1 {
        if (du3Var instanceof qv1) {
            return new q01(this.l.a(f(), c(), du3Var));
        }
        if (du3Var instanceof u83) {
            return new q01(this.m.a(f(), c(), du3Var));
        }
        if (du3Var instanceof rc2) {
            if (this.n.isPresent()) {
                return new q01(((y54) this.n.get()).a(f(), c(), du3Var));
            }
            return new m01("OldAdapterWrapper is empty, unable to wrap " + du3Var + ".");
        }
        defpackage.iq3.a();
        return null;
    }
}
