package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.common.base.Splitter;
import defpackage.vg4;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ls3 extends lt2 implements bn0 {
    public v4 a;
    public Object b;
    public Object c;
    public String d;
    public uj2[] e;
    public uj2 f;
    public ks3 g;
    public ms3 h;
    public h21 i;
    public b21 j;
    public b21 k;
    public h21 l;
    public b21 m;
    public int n;
    public int o;
    public int p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ ms3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls3(ms3 ms3Var, r10 r10Var) {
        super(2, r10Var);
        this.s = ms3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        ls3 ls3Var = new ls3(this.s, r10Var);
        ls3Var.r = obj;
        return ls3Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        ls3 ls3Var = new ls3(this.s, (r10) obj2);
        ls3Var.r = (o20) obj;
        return ls3Var.invokeSuspend(j03.a);
    }

    /* JADX WARN: Path cross not found for [B:56:0x020f, B:58:0x0215], limit reached: 223 */
    /* JADX WARN: Path cross not found for [B:58:0x0215, B:56:0x020f], limit reached: 223 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03dc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0337 -> B:80:0x034f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws ok1, NoSuchAlgorithmException {
        v4 v4VarV;
        o20 o20Var;
        int i;
        v4 v4Var;
        os3 os3Var;
        v4 v4Var2;
        String str;
        uj2[] uj2VarArr;
        int i2;
        int length;
        String str2;
        lv lvVar;
        int i3;
        int i4;
        int i5;
        lv lvVar2;
        String str3;
        uj2 uj2Var;
        int i6;
        o20 o20Var2;
        ks3 ks3Var;
        Object obj2;
        InitializationConfig initializationConfigA;
        j53 j53Var;
        t11 t11Var;
        g30 g30Var;
        Object objI;
        o20 o20Var3;
        v4 v4Var3;
        String str4;
        String str5;
        int i7;
        int i8;
        double dDoubleValue;
        String strZ0;
        gf3 gf3Var;
        q11 q11Var;
        y11 y11Var;
        Object objF = xz0.f();
        int i9 = this.q;
        if (i9 == 0) {
            n32.b(obj);
            o20 o20Var4 = (o20) this.r;
            v4VarV = g21.v();
            rf rfVarV = nx.v();
            rfVarV.getClass();
            rfVarV.getClass();
            lx.GMA_SDK.getClass();
            rfVarV.h();
            vz0 vz0VarB = rfVarV.b();
            vz0VarB.getClass();
            v4VarV.i((nx) vz0VarB);
            o20Var = o20Var4;
            i = 0;
            if (!p20.g(o20Var)) {
            }
            return j03.a;
        }
        if (i9 == 1) {
            int i10 = this.n;
            String str6 = this.d;
            lv lvVar3 = (lv) this.c;
            os3 os3Var2 = (os3) this.b;
            v4Var2 = this.a;
            o20Var = (o20) this.r;
            n32.b(obj);
            str = (String) obj;
            uj2VarArr = os3Var2.b;
            i2 = i10;
            length = uj2VarArr.length;
            str2 = str6;
            lvVar = lvVar3;
            i3 = 0;
            if (i3 >= length) {
            }
        } else {
            if (i9 == 2) {
                length = this.o;
                i7 = this.n;
                uj2Var = this.f;
                uj2VarArr = this.e;
                str5 = this.d;
                str4 = (String) this.c;
                lvVar2 = (lv) this.b;
                v4Var3 = this.a;
                o20Var3 = (o20) this.r;
                n32.b(obj);
                v4Var3.j();
                int i11 = i7;
                i6 = length;
                o20Var2 = o20Var3;
                i5 = i11;
                String str7 = str4;
                str3 = str5;
                v4Var2 = v4Var3;
                str2 = str7;
                i4 = 0;
                ks3Var = uj2Var.b;
                ms3 ms3Var = this.s;
                e5 e5VarV = f21.v();
                e5VarV.getClass();
                e5VarV.getClass();
                h21 h21Var = new h21(e5VarV);
                obj2 = ms3Var.h;
                if (obj2 == null) {
                }
                vz0.a aVarU = ((a21) obj2).u();
                aVarU.getClass();
                sh shVar = (sh) aVarU;
                shVar.getClass();
                Object obj3 = objF;
                b21 b21Var = new b21(shVar);
                int i12 = i6;
                initializationConfigA = ms3Var.k.a();
                if (initializationConfigA != null) {
                }
                String strC = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                shVar.d0(strC);
                String str8 = ks3Var.a.a;
                str8.getClass();
                shVar.U0(str8);
                String str9 = ks3Var.a.b;
                str9.getClass();
                shVar.Z(str9);
                String str10 = ks3Var.a.g;
                str10.getClass();
                shVar.T0(str10);
                String str11 = ks3Var.a.d;
                str11.getClass();
                shVar.h(str11);
                String str12 = ks3Var.b.a;
                str12.getClass();
                shVar.K0(str12);
                x11 x11Var = ks3Var.b.d;
                x11Var.getClass();
                shVar.S(x11Var);
                shVar.A0(ks3Var.b.c);
                String str13 = ks3Var.b.b;
                str13.getClass();
                shVar.J0(str13);
                shVar.f0(ks3Var.b.e);
                String str14 = ks3Var.c.a;
                str14.getClass();
                shVar.R0(str14);
                shVar.n(ks3Var.c.b);
                String str15 = ks3Var.c.c;
                str15.getClass();
                shVar.S0(str15);
                String str16 = ks3Var.c.d;
                str16.getClass();
                shVar.L0(str16);
                String str17 = ks3Var.c.e;
                str17.getClass();
                shVar.M0(str17);
                shVar.m0(ks3Var.a.f);
                String str18 = ks3Var.d.c;
                str18.getClass();
                shVar.p0(str18);
                String str19 = ks3Var.d.b;
                str19.getClass();
                shVar.U(str19);
                String str20 = ks3Var.a.e;
                str20.getClass();
                shVar.P0(str20);
                j53Var = ks3Var.a.c;
                j53Var.getClass();
                switch (j53Var.ordinal()) {
                }
                t11Var.getClass();
                shVar.M(t11Var);
                g30Var = ms3Var.e;
                if (g30Var == null) {
                }
                this.r = o20Var2;
                this.a = v4Var2;
                this.b = lvVar2;
                this.c = str2;
                this.d = str3;
                this.e = uj2VarArr;
                this.f = uj2Var;
                this.g = ks3Var;
                this.h = ms3Var;
                this.i = h21Var;
                this.j = b21Var;
                this.k = b21Var;
                this.l = h21Var;
                this.m = b21Var;
                this.n = i4;
                this.o = i5;
                this.p = i12;
                this.q = 3;
                g30Var.getClass();
                objI = g30.i(g30Var, this);
                objF = obj3;
                if (objI != objF) {
                }
                return objF;
            }
            if (i9 != 3) {
                if (i9 != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4Var = (v4) this.r;
                n32.b(obj);
                v4Var.j();
                return j03.a;
            }
            int i13 = this.p;
            int i14 = this.o;
            int i15 = this.n;
            b21 b21Var2 = this.m;
            h21 h21Var2 = this.l;
            b21 b21Var3 = this.k;
            b21 b21Var4 = this.j;
            h21 h21Var3 = this.i;
            ms3 ms3Var2 = this.h;
            ks3 ks3Var2 = this.g;
            uj2Var = this.f;
            uj2[] uj2VarArr2 = this.e;
            String str21 = this.d;
            String str22 = (String) this.c;
            int i16 = i13;
            lv lvVar4 = (lv) this.b;
            v4 v4Var4 = this.a;
            o20 o20Var5 = (o20) this.r;
            n32.b(obj);
            Object obj4 = obj;
            h21 h21Var4 = h21Var2;
            ks3Var = ks3Var2;
            b21 b21Var5 = b21Var4;
            int i17 = i15;
            String str23 = str22;
            o20 o20Var6 = o20Var5;
            b21 b21Var6 = b21Var3;
            lv lvVar5 = lvVar4;
            uj2[] uj2VarArr3 = uj2VarArr2;
            h21 h21Var5 = h21Var3;
            b21 b21Var7 = b21Var2;
            int i18 = i14;
            String str24 = str21;
            v4 v4Var5 = v4Var4;
            String str25 = (String) obj4;
            if (str25 == null) {
                str25 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            o20 o20Var7 = o20Var6;
            b21Var7.getClass();
            b21Var7.a.X0(str25);
            List listV0 = b21Var6.a.v0();
            listV0.getClass();
            new lo0(listV0);
            List listF0 = es2.F0(ms3Var2.c.s.c(), new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listF0.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                Long lS = zr2.s((String) it.next());
                if (lS != null) {
                    arrayList.add(lS);
                }
                it = it2;
            }
            b21Var6.a.V(arrayList);
            Double d = (Double) ms3Var2.m.get(String.valueOf(uj2Var.c.getNumber()));
            if (d == null) {
                dDoubleValue = d.doubleValue();
                i8 = i17;
            } else {
                i8 = i17;
                dDoubleValue = ms3Var2.l;
            }
            b21Var6.a.o0(dDoubleValue <= 0.0d ? (long) (1.0d / dDoubleValue) : 0L);
            s11 s11Var = uj2Var.c;
            s11Var.getClass();
            b21Var6.a.K(s11Var);
            b21Var6.a.q0(uj2Var.m);
            String string = uj2Var.e.toString();
            string.getClass();
            string.getClass();
            b21Var6.a.V0(string);
            b21Var6.a.H0(uj2Var.a);
            b21Var6.a.k0(uj2Var.f);
            b21Var6.a.F0(uj2Var.g);
            b21Var6.a.g0(s80.y(uj2Var.p));
            b21Var6.a.s0(uj2Var.h);
            b21Var6.a.B0(uj2Var.i);
            b21Var6.a.x0(uj2Var.j);
            b21Var6.a.Y(s80.y(uj2Var.q));
            b21Var6.a.p(s80.y(uj2Var.r));
            w11 w11Var = uj2Var.x;
            w11Var.getClass();
            b21Var6.a.Q(w11Var);
            b21Var6.a.r0(uj2Var.Q);
            b21Var6.a.w0(uj2Var.R);
            if (str24 != null) {
                b21Var6.a.m(str24);
                j03 j03Var = j03.a;
            }
            Integer num = uj2Var.O;
            if (num != null) {
                b21Var6.a.b0(num.intValue());
                j03 j03Var2 = j03.a;
            }
            b21Var6.a.i0(ks3Var.b.g);
            b21Var6.a.a0(ks3Var.c.h);
            u11 u11Var = uj2Var.l;
            if (u11Var != null) {
                b21Var6.a.N(u11Var);
                j03 j03Var3 = j03.a;
            }
            gh3 gh3Var = uj2Var.t;
            if (gh3Var != null && (y11Var = gh3Var.a) != null) {
                b21Var6.a.T(y11Var);
                j03 j03Var4 = j03.a;
            }
            gh3 gh3Var2 = uj2Var.t;
            if (gh3Var2 != null && (q11Var = gh3Var2.b) != null) {
                b21Var6.a.H(q11Var);
                j03 j03Var5 = j03.a;
            }
            gh3 gh3Var3 = uj2Var.t;
            if (gh3Var3 != null && (gf3Var = gh3Var3.c) != null) {
                b21Var6.a.u(gf3Var);
                j03 j03Var6 = j03.a;
            }
            ea3 ea3Var = uj2Var.u;
            if (ea3Var != null) {
                b21Var6.a.s(ea3Var);
                j03 j03Var7 = j03.a;
            }
            k51 k51Var = uj2Var.v;
            if (k51Var != null) {
                b21Var6.a.y(k51Var);
                j03 j03Var8 = j03.a;
            }
            qx1 qx1Var = uj2Var.w;
            if (qx1Var != null) {
                b21Var6.a.I(qx1Var);
                j03 j03Var9 = j03.a;
            }
            String str26 = uj2Var.z;
            if (str26 != null) {
                b21Var6.a.G0(str26);
                j03 j03Var10 = j03.a;
            }
            cs1 cs1Var = uj2Var.y;
            if (cs1Var != null) {
                b21Var6.a.r(cs1Var);
                j03 j03Var11 = j03.a;
            }
            Integer num2 = uj2Var.A;
            if (num2 != null) {
                b21Var6.a.X(num2.intValue());
                j03 j03Var12 = j03.a;
            }
            ar2 ar2Var = uj2Var.C;
            if (ar2Var != null) {
                b21Var6.a.q(ar2Var);
                j03 j03Var13 = j03.a;
            }
            hv hvVar = uj2Var.L;
            if (hvVar != null) {
                b21Var6.a.v(hvVar);
                j03 j03Var14 = j03.a;
            }
            hz3 hz3Var = uj2Var.G;
            if (hz3Var != null) {
                b21Var6.a.w(hz3Var);
                j03 j03Var15 = j03.a;
            }
            ep2 ep2Var = uj2Var.H;
            if (ep2Var != null) {
                b21Var6.a.t(ep2Var);
                j03 j03Var16 = j03.a;
            }
            u61 u61Var = uj2Var.I;
            if (u61Var != null) {
                b21Var6.a.O(u61Var);
                j03 j03Var17 = j03.a;
            }
            kh1 kh1Var = uj2Var.J;
            if (kh1Var != null) {
                b21Var6.a.z(kh1Var);
                j03 j03Var18 = j03.a;
            }
            ie ieVar = uj2Var.K;
            if (ieVar != null) {
                b21Var6.a.x(ieVar);
                j03 j03Var19 = j03.a;
            }
            if (lvVar5 != null) {
                b21Var6.a.B(lvVar5);
                j03 j03Var20 = j03.a;
            }
            if (str23 != null) {
                b21Var6.a.Q0(str23);
                j03 j03Var21 = j03.a;
            }
            Integer num3 = uj2Var.E;
            if (num3 != null) {
                b21Var6.a.j0(num3.intValue());
                j03 j03Var22 = j03.a;
            }
            Integer num4 = uj2Var.F;
            if (num4 != null) {
                b21Var6.a.n0(num4.intValue());
                j03 j03Var23 = j03.a;
            }
            on3 on3Var = uj2Var.M;
            if (on3Var != null) {
                b21Var6.a.G(on3Var);
                j03 j03Var24 = j03.a;
            }
            r11 r11Var = uj2Var.P;
            if (r11Var != null) {
                b21Var6.a.J(r11Var);
                j03 j03Var25 = j03.a;
            }
            nm2 nm2Var = ks3Var.b.f;
            if (nm2Var != null) {
                b21Var6.a.E(nm2Var);
                j03 j03Var26 = j03.a;
            }
            kk2 kk2Var = uj2Var.N;
            if (kk2Var != null) {
                b21Var6.a.A(kk2Var);
                j03 j03Var27 = j03.a;
            }
            wt2 wt2Var = uj2Var.S;
            if (wt2Var != null) {
                b21Var6.a.R(wt2Var);
                j03 j03Var28 = j03.a;
            }
            if (ks3Var.c.g) {
                lo loVarV = vb2.v();
                loVarV.getClass();
                loVarV.getClass();
                Boolean bool = uj2Var.D;
                if (bool != null) {
                    loVarV.h(bool.booleanValue());
                    j03 j03Var29 = j03.a;
                }
                vz0 vz0VarB2 = loVarV.b();
                vz0VarB2.getClass();
                vb2 vb2Var = (vb2) vz0VarB2;
                vb2Var.getClass();
                b21Var6.a.P(vb2Var);
            }
            Throwable th = uj2Var.n;
            Throwable thB = th == null ? defpackage.zg3.b(th) : null;
            Throwable th2 = uj2Var.o;
            Throwable thB2 = th2 == null ? defpackage.zg3.b(th2) : null;
            if (thB2 != null) {
                StringWriter stringWriter = new StringWriter();
                thB2.printStackTrace(new PrintWriter(stringWriter));
                String string2 = stringWriter.toString();
                string2.getClass();
                String str27 = (String) Splitter.g('\n').l(string2).iterator().next();
                String strA = defpackage.zg3.a(string2);
                if (strA == null) {
                    strA = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                }
                str27.getClass();
                str27.getClass();
                b21Var6.a.j(str27);
                b21Var6.a.i(strA);
            } else if (thB != null) {
                StringWriter stringWriter2 = new StringWriter();
                thB.printStackTrace(new PrintWriter(stringWriter2));
                String string3 = stringWriter2.toString();
                string3.getClass();
                String str28 = (String) Splitter.g('\n').l(string3).iterator().next();
                str28.getClass();
                str28.getClass();
                b21Var6.a.j(str28);
            }
            if (uj2Var.s.isEmpty()) {
                strZ0 = bw.c0(uj2Var.s, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null);
            } else {
                strZ0 = b21Var6.a.z0();
                strZ0.getClass();
            }
            strZ0.getClass();
            b21Var6.a.y0(strZ0);
            vz0 vz0VarB3 = b21Var5.a.b();
            vz0VarB3.getClass();
            a21 a21Var = (a21) vz0VarB3;
            h21Var4.getClass();
            a21Var.getClass();
            h21Var4.a.h(a21Var);
            vz0 vz0VarB4 = h21Var5.a.b();
            vz0VarB4.getClass();
            v4Var5.h((f21) vz0VarB4);
            i2 = i8 + 1;
            i3 = i18 + 1;
            v4Var2 = v4Var5;
            str = str24;
            str2 = str23;
            lvVar = lvVar5;
            length = i16;
            uj2VarArr = uj2VarArr3;
            o20Var = o20Var7;
            if (i3 >= length) {
                uj2 uj2Var2 = uj2VarArr[i3];
                ex0 ex0Var = this.s.c;
                if (i2 < ((Number) ex0Var.a("gads:cui_buffer_size", defpackage.hh3.a(ex0Var, "gads:cui_buffer_size", "key", 1000), yr.f)).intValue()) {
                    int i19 = i2;
                    i6 = length;
                    o20Var2 = o20Var;
                    str3 = str;
                    lvVar2 = lvVar;
                    i5 = i3;
                    uj2Var = uj2Var2;
                    i4 = i19;
                    ks3Var = uj2Var.b;
                    ms3 ms3Var3 = this.s;
                    e5 e5VarV2 = f21.v();
                    e5VarV2.getClass();
                    e5VarV2.getClass();
                    h21 h21Var6 = new h21(e5VarV2);
                    obj2 = ms3Var3.h;
                    if (obj2 == null) {
                    }
                    vz0.a aVarU2 = ((a21) obj2).u();
                    aVarU2.getClass();
                    sh shVar2 = (sh) aVarU2;
                    shVar2.getClass();
                    Object obj32 = objF;
                    b21 b21Var8 = new b21(shVar2);
                    int i122 = i6;
                    initializationConfigA = ms3Var3.k.a();
                    if (initializationConfigA != null) {
                    }
                    String strC2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    shVar2.d0(strC2);
                    String str82 = ks3Var.a.a;
                    str82.getClass();
                    shVar2.U0(str82);
                    String str92 = ks3Var.a.b;
                    str92.getClass();
                    shVar2.Z(str92);
                    String str102 = ks3Var.a.g;
                    str102.getClass();
                    shVar2.T0(str102);
                    String str112 = ks3Var.a.d;
                    str112.getClass();
                    shVar2.h(str112);
                    String str122 = ks3Var.b.a;
                    str122.getClass();
                    shVar2.K0(str122);
                    x11 x11Var2 = ks3Var.b.d;
                    x11Var2.getClass();
                    shVar2.S(x11Var2);
                    shVar2.A0(ks3Var.b.c);
                    String str132 = ks3Var.b.b;
                    str132.getClass();
                    shVar2.J0(str132);
                    shVar2.f0(ks3Var.b.e);
                    String str142 = ks3Var.c.a;
                    str142.getClass();
                    shVar2.R0(str142);
                    shVar2.n(ks3Var.c.b);
                    String str152 = ks3Var.c.c;
                    str152.getClass();
                    shVar2.S0(str152);
                    String str162 = ks3Var.c.d;
                    str162.getClass();
                    shVar2.L0(str162);
                    String str172 = ks3Var.c.e;
                    str172.getClass();
                    shVar2.M0(str172);
                    shVar2.m0(ks3Var.a.f);
                    String str182 = ks3Var.d.c;
                    str182.getClass();
                    shVar2.p0(str182);
                    String str192 = ks3Var.d.b;
                    str192.getClass();
                    shVar2.U(str192);
                    String str202 = ks3Var.a.e;
                    str202.getClass();
                    shVar2.P0(str202);
                    j53Var = ks3Var.a.c;
                    j53Var.getClass();
                    switch (j53Var.ordinal()) {
                    }
                    t11Var.getClass();
                    shVar2.M(t11Var);
                    g30Var = ms3Var3.e;
                    if (g30Var == null) {
                    }
                    this.r = o20Var2;
                    this.a = v4Var2;
                    this.b = lvVar2;
                    this.c = str2;
                    this.d = str3;
                    this.e = uj2VarArr;
                    this.f = uj2Var;
                    this.g = ks3Var;
                    this.h = ms3Var3;
                    this.i = h21Var6;
                    this.j = b21Var8;
                    this.k = b21Var8;
                    this.l = h21Var6;
                    this.m = b21Var8;
                    this.n = i4;
                    this.o = i5;
                    this.p = i122;
                    this.q = 3;
                    g30Var.getClass();
                    objI = g30.i(g30Var, this);
                    objF = obj32;
                    if (objI != objF) {
                    }
                    return objF;
                }
                byte[] bArrC = ((g21) v4Var2.b()).c();
                ms3 ms3Var4 = this.s;
                bArrC.getClass();
                this.r = o20Var;
                this.a = v4Var2;
                this.b = lvVar;
                this.c = str2;
                this.d = str;
                this.e = uj2VarArr;
                this.f = uj2Var2;
                this.g = null;
                this.h = null;
                this.i = null;
                this.j = null;
                this.k = null;
                this.l = null;
                this.m = null;
                this.n = i3;
                this.o = length;
                this.q = 2;
                if (ms3Var4.a(bArrC, this) != objF) {
                    String str29 = str2;
                    v4Var3 = v4Var2;
                    str5 = str;
                    lvVar2 = lvVar;
                    o20Var3 = o20Var;
                    str4 = str29;
                    i7 = i3;
                    uj2Var = uj2Var2;
                    v4Var3.j();
                    int i112 = i7;
                    i6 = length;
                    o20Var2 = o20Var3;
                    i5 = i112;
                    String str72 = str4;
                    str3 = str5;
                    v4Var2 = v4Var3;
                    str2 = str72;
                    i4 = 0;
                    ks3Var = uj2Var.b;
                    ms3 ms3Var32 = this.s;
                    e5 e5VarV22 = f21.v();
                    e5VarV22.getClass();
                    e5VarV22.getClass();
                    h21 h21Var62 = new h21(e5VarV22);
                    obj2 = ms3Var32.h;
                    if (obj2 == null) {
                        vz0.l("baseMessage");
                        obj2 = j03.a;
                    }
                    vz0.a aVarU22 = ((a21) obj2).u();
                    aVarU22.getClass();
                    sh shVar22 = (sh) aVarU22;
                    shVar22.getClass();
                    Object obj322 = objF;
                    b21 b21Var82 = new b21(shVar22);
                    int i1222 = i6;
                    initializationConfigA = ms3Var32.k.a();
                    if (initializationConfigA != null || (strC2 = initializationConfigA.c()) == null) {
                        String strC22 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    shVar22.d0(strC22);
                    String str822 = ks3Var.a.a;
                    str822.getClass();
                    shVar22.U0(str822);
                    String str922 = ks3Var.a.b;
                    str922.getClass();
                    shVar22.Z(str922);
                    String str1022 = ks3Var.a.g;
                    str1022.getClass();
                    shVar22.T0(str1022);
                    String str1122 = ks3Var.a.d;
                    str1122.getClass();
                    shVar22.h(str1122);
                    String str1222 = ks3Var.b.a;
                    str1222.getClass();
                    shVar22.K0(str1222);
                    x11 x11Var22 = ks3Var.b.d;
                    x11Var22.getClass();
                    shVar22.S(x11Var22);
                    shVar22.A0(ks3Var.b.c);
                    String str1322 = ks3Var.b.b;
                    str1322.getClass();
                    shVar22.J0(str1322);
                    shVar22.f0(ks3Var.b.e);
                    String str1422 = ks3Var.c.a;
                    str1422.getClass();
                    shVar22.R0(str1422);
                    shVar22.n(ks3Var.c.b);
                    String str1522 = ks3Var.c.c;
                    str1522.getClass();
                    shVar22.S0(str1522);
                    String str1622 = ks3Var.c.d;
                    str1622.getClass();
                    shVar22.L0(str1622);
                    String str1722 = ks3Var.c.e;
                    str1722.getClass();
                    shVar22.M0(str1722);
                    shVar22.m0(ks3Var.a.f);
                    String str1822 = ks3Var.d.c;
                    str1822.getClass();
                    shVar22.p0(str1822);
                    String str1922 = ks3Var.d.b;
                    str1922.getClass();
                    shVar22.U(str1922);
                    String str2022 = ks3Var.a.e;
                    str2022.getClass();
                    shVar22.P0(str2022);
                    j53Var = ks3Var.a.c;
                    j53Var.getClass();
                    switch (j53Var.ordinal()) {
                        case 0:
                            t11Var = t11.FORMAT_UNKNOWN;
                            break;
                        case 1:
                            t11Var = t11.FORMAT_APP_OPEN;
                            break;
                        case 2:
                            t11Var = t11.FORMAT_BANNER;
                            break;
                        case 3:
                            t11Var = t11.FORMAT_ICON;
                            break;
                        case 4:
                            t11Var = t11.FORMAT_INTERSTITIAL;
                            break;
                        case 5:
                            t11Var = t11.FORMAT_NATIVE;
                            break;
                        case 6:
                            t11Var = t11.FORMAT_REWARDED;
                            break;
                        case 7:
                            t11Var = t11.FORMAT_REWARDED_INTERSTITIAL;
                            break;
                        case 8:
                            t11Var = t11.FORMAT_SWIPEABLE_INTERSTITIAL;
                            break;
                        default:
                            defpackage.iq3.a();
                            return null;
                    }
                    t11Var.getClass();
                    shVar22.M(t11Var);
                    g30Var = ms3Var32.e;
                    if (g30Var == null) {
                        vz0.l("consentManager");
                        g30Var = null;
                    }
                    this.r = o20Var2;
                    this.a = v4Var2;
                    this.b = lvVar2;
                    this.c = str2;
                    this.d = str3;
                    this.e = uj2VarArr;
                    this.f = uj2Var;
                    this.g = ks3Var;
                    this.h = ms3Var32;
                    this.i = h21Var62;
                    this.j = b21Var82;
                    this.k = b21Var82;
                    this.l = h21Var62;
                    this.m = b21Var82;
                    this.n = i4;
                    this.o = i5;
                    this.p = i1222;
                    this.q = 3;
                    g30Var.getClass();
                    objI = g30.i(g30Var, this);
                    objF = obj322;
                    if (objI != objF) {
                        String str30 = str3;
                        v4Var5 = v4Var2;
                        ms3Var2 = ms3Var32;
                        i17 = i4;
                        i18 = i5;
                        str23 = str2;
                        str24 = str30;
                        obj4 = objI;
                        uj2VarArr3 = uj2VarArr;
                        h21Var5 = h21Var62;
                        i16 = i1222;
                        b21Var5 = b21Var82;
                        b21Var7 = b21Var5;
                        lvVar5 = lvVar2;
                        o20Var6 = o20Var2;
                        h21Var4 = h21Var5;
                        b21Var6 = b21Var7;
                        String str252 = (String) obj4;
                        if (str252 == null) {
                        }
                        o20 o20Var72 = o20Var6;
                        b21Var7.getClass();
                        b21Var7.a.X0(str252);
                        List listV02 = b21Var6.a.v0();
                        listV02.getClass();
                        new lo0(listV02);
                        List listF02 = es2.F0(ms3Var2.c.s.c(), new String[]{","}, false, 0, 6, (Object) null);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = listF02.iterator();
                        while (it3.hasNext()) {
                        }
                        b21Var6.a.V(arrayList2);
                        Double d2 = (Double) ms3Var2.m.get(String.valueOf(uj2Var.c.getNumber()));
                        if (d2 == null) {
                        }
                        b21Var6.a.o0(dDoubleValue <= 0.0d ? (long) (1.0d / dDoubleValue) : 0L);
                        s11 s11Var2 = uj2Var.c;
                        s11Var2.getClass();
                        b21Var6.a.K(s11Var2);
                        b21Var6.a.q0(uj2Var.m);
                        String string4 = uj2Var.e.toString();
                        string4.getClass();
                        string4.getClass();
                        b21Var6.a.V0(string4);
                        b21Var6.a.H0(uj2Var.a);
                        b21Var6.a.k0(uj2Var.f);
                        b21Var6.a.F0(uj2Var.g);
                        b21Var6.a.g0(s80.y(uj2Var.p));
                        b21Var6.a.s0(uj2Var.h);
                        b21Var6.a.B0(uj2Var.i);
                        b21Var6.a.x0(uj2Var.j);
                        b21Var6.a.Y(s80.y(uj2Var.q));
                        b21Var6.a.p(s80.y(uj2Var.r));
                        w11 w11Var2 = uj2Var.x;
                        w11Var2.getClass();
                        b21Var6.a.Q(w11Var2);
                        b21Var6.a.r0(uj2Var.Q);
                        b21Var6.a.w0(uj2Var.R);
                        if (str24 != null) {
                        }
                        Integer num5 = uj2Var.O;
                        if (num5 != null) {
                        }
                        b21Var6.a.i0(ks3Var.b.g);
                        b21Var6.a.a0(ks3Var.c.h);
                        u11 u11Var2 = uj2Var.l;
                        if (u11Var2 != null) {
                        }
                        gh3 gh3Var4 = uj2Var.t;
                        if (gh3Var4 != null) {
                            b21Var6.a.T(y11Var);
                            j03 j03Var42 = j03.a;
                        }
                        gh3 gh3Var22 = uj2Var.t;
                        if (gh3Var22 != null) {
                            b21Var6.a.H(q11Var);
                            j03 j03Var52 = j03.a;
                        }
                        gh3 gh3Var32 = uj2Var.t;
                        if (gh3Var32 != null) {
                            b21Var6.a.u(gf3Var);
                            j03 j03Var62 = j03.a;
                        }
                        ea3 ea3Var2 = uj2Var.u;
                        if (ea3Var2 != null) {
                        }
                        k51 k51Var2 = uj2Var.v;
                        if (k51Var2 != null) {
                        }
                        qx1 qx1Var2 = uj2Var.w;
                        if (qx1Var2 != null) {
                        }
                        String str262 = uj2Var.z;
                        if (str262 != null) {
                        }
                        cs1 cs1Var2 = uj2Var.y;
                        if (cs1Var2 != null) {
                        }
                        Integer num22 = uj2Var.A;
                        if (num22 != null) {
                        }
                        ar2 ar2Var2 = uj2Var.C;
                        if (ar2Var2 != null) {
                        }
                        hv hvVar2 = uj2Var.L;
                        if (hvVar2 != null) {
                        }
                        hz3 hz3Var2 = uj2Var.G;
                        if (hz3Var2 != null) {
                        }
                        ep2 ep2Var2 = uj2Var.H;
                        if (ep2Var2 != null) {
                        }
                        u61 u61Var2 = uj2Var.I;
                        if (u61Var2 != null) {
                        }
                        kh1 kh1Var2 = uj2Var.J;
                        if (kh1Var2 != null) {
                        }
                        ie ieVar2 = uj2Var.K;
                        if (ieVar2 != null) {
                        }
                        if (lvVar5 != null) {
                        }
                        if (str23 != null) {
                        }
                        Integer num32 = uj2Var.E;
                        if (num32 != null) {
                        }
                        Integer num42 = uj2Var.F;
                        if (num42 != null) {
                        }
                        on3 on3Var2 = uj2Var.M;
                        if (on3Var2 != null) {
                        }
                        r11 r11Var2 = uj2Var.P;
                        if (r11Var2 != null) {
                        }
                        nm2 nm2Var2 = ks3Var.b.f;
                        if (nm2Var2 != null) {
                        }
                        kk2 kk2Var2 = uj2Var.N;
                        if (kk2Var2 != null) {
                        }
                        wt2 wt2Var2 = uj2Var.S;
                        if (wt2Var2 != null) {
                        }
                        if (ks3Var.c.g) {
                        }
                        Throwable th3 = uj2Var.n;
                        if (th3 == null) {
                        }
                        Throwable th22 = uj2Var.o;
                        if (th22 == null) {
                        }
                        if (thB2 != null) {
                        }
                        if (uj2Var.s.isEmpty()) {
                        }
                        strZ0.getClass();
                        b21Var6.a.y0(strZ0);
                        vz0 vz0VarB32 = b21Var5.a.b();
                        vz0VarB32.getClass();
                        a21 a21Var2 = (a21) vz0VarB32;
                        h21Var4.getClass();
                        a21Var2.getClass();
                        h21Var4.a.h(a21Var2);
                        vz0 vz0VarB42 = h21Var5.a.b();
                        vz0VarB42.getClass();
                        v4Var5.h((f21) vz0VarB42);
                        i2 = i8 + 1;
                        i3 = i18 + 1;
                        v4Var2 = v4Var5;
                        str = str24;
                        str2 = str23;
                        lvVar = lvVar5;
                        length = i16;
                        uj2VarArr = uj2VarArr3;
                        o20Var = o20Var72;
                        if (i3 >= length) {
                            i = i2;
                            v4VarV = v4Var2;
                            if (!p20.g(o20Var)) {
                                ms3 ms3Var5 = this.s;
                                synchronized (ms3Var5) {
                                    os3Var = (os3) ms3Var5.j.pollFirst();
                                }
                                if (os3Var != null) {
                                    uv uvVar = this.s.g;
                                    if (uvVar == null) {
                                        vz0.l("chromeVariationsProvider");
                                        uvVar = null;
                                    }
                                    mv mvVar = uvVar.j;
                                    if (mvVar == null) {
                                        zn.d(uvVar.c, (a20) null, (s20) null, new sv(uvVar, null), 3, (Object) null);
                                    }
                                    lv lvVar6 = mvVar != null ? mvVar.b : null;
                                    String str31 = mvVar != null ? mvVar.a : null;
                                    vg4 vg4Var = this.s.d;
                                    this.r = o20Var;
                                    this.a = v4VarV;
                                    this.b = os3Var;
                                    this.c = lvVar6;
                                    this.d = str31;
                                    this.e = null;
                                    this.f = null;
                                    this.g = null;
                                    this.h = null;
                                    this.i = null;
                                    this.j = null;
                                    this.k = null;
                                    this.l = null;
                                    this.m = null;
                                    this.n = i;
                                    this.q = 1;
                                    vg4Var.getClass();
                                    Object objA = vg4.a(vg4Var, this);
                                    if (objA != objF) {
                                        String str32 = str31;
                                        v4Var2 = v4VarV;
                                        str = (String) objA;
                                        uj2VarArr = os3Var.b;
                                        i2 = i;
                                        length = uj2VarArr.length;
                                        str2 = str32;
                                        lvVar = lvVar6;
                                        i3 = 0;
                                        if (i3 >= length) {
                                        }
                                    }
                                } else if (i > 0) {
                                    ms3 ms3Var6 = this.s;
                                    byte[] bArrC2 = ((g21) v4VarV.b()).c();
                                    bArrC2.getClass();
                                    this.r = v4VarV;
                                    this.a = null;
                                    this.b = null;
                                    this.c = null;
                                    this.d = null;
                                    this.e = null;
                                    this.f = null;
                                    this.g = null;
                                    this.h = null;
                                    this.i = null;
                                    this.j = null;
                                    this.k = null;
                                    this.l = null;
                                    this.m = null;
                                    this.q = 4;
                                    if (ms3Var6.a(bArrC2, this) != objF) {
                                        v4Var = v4VarV;
                                        v4Var.j();
                                    }
                                }
                            }
                            return j03.a;
                        }
                    }
                }
                return objF;
            }
        }
    }
}
