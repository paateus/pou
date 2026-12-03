package ads_mobile_sdk;

import defpackage.e34;
import defpackage.g74;
import defpackage.i84;
import defpackage.n54;
import defpackage.vf3;
import defpackage.yd4;
import defpackage.zc4;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final /* synthetic */ class i34 implements defpackage.ek3 {
    public static final /* synthetic */ i34 b;
    public static final /* synthetic */ i34 c;
    public static final /* synthetic */ i34 d;
    public static final /* synthetic */ i34 e;
    public static final /* synthetic */ i34 f;
    public static final /* synthetic */ i34 g;
    public static final /* synthetic */ i34 h;
    public static final /* synthetic */ i34 i;
    public static final /* synthetic */ i34 j;
    public static final /* synthetic */ i34 k;
    public static final /* synthetic */ i34 l;
    public static final /* synthetic */ i34 m;
    public static final /* synthetic */ i34 n;
    public static final /* synthetic */ i34 o;
    public static final /* synthetic */ i34 p;
    public static final /* synthetic */ i34 q;
    public static final /* synthetic */ i34 r;
    public static final /* synthetic */ i34 s;
    public static final /* synthetic */ i34 t;
    public static final /* synthetic */ i34 u;
    public static final /* synthetic */ i34 v;
    public final /* synthetic */ int a;

    static {
        int iA = e34.a(((~1424268980) & 433259076) | 136627722, (1424268980 & 299303110) | 33824130, 606102243, 157354814) ^ (1129566413 % 184803526);
        v = new i34(20);
        u = new i34(19);
        t = new i34(18);
        s = new i34(17);
        r = new i34(16);
        q = new i34(15);
        p = new i34(14);
        o = new i34(13);
        n = new i34(12);
        m = new i34(11);
        l = new i34(10);
        k = new i34(9);
        j = new i34(8);
        i = new i34(7);
        h = new i34(6);
        g = new i34(5);
        f = new i34(4);
        e = new i34(3);
        d = new i34(iA);
        c = new i34(1);
        b = new i34(0);
    }

    public /* synthetic */ i34(int i2) {
        this.a = i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f1 A[Catch: vf3 -> 0x0198, ClassNotFoundException -> 0x0209, wr3 -> 0x0210, ld3 -> 0x0213, TryCatch #30 {ClassNotFoundException -> 0x0209, ld3 -> 0x0213, vf3 -> 0x0198, wr3 -> 0x0210, blocks: (B:72:0x0167, B:77:0x0195, B:112:0x01f5, B:83:0x01a3, B:87:0x01ae, B:94:0x01c2, B:98:0x01cd, B:102:0x01d8, B:106:0x01e3, B:110:0x01ee, B:111:0x01f1), top: B:442:0x0167 }] */
    @Override // java.util.function.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) throws defpackage.wr3, ClassNotFoundException {
        wu2 wu2Var;
        wu2 wu2Var2;
        wu2 wu2Var3;
        wu2 wu2Var4;
        wu2 wu2Var5;
        wu2 wu2Var6;
        wu2 wu2Var7;
        wu2 wu2Var8;
        wu2 wu2Var9;
        wu2 wu2Var10;
        Object obj2;
        long j2;
        c44 c44Var;
        l44 l44VarA;
        wu2 wu2Var11;
        byte[] bArr;
        wu2 wu2Var12;
        wu2 wu2Var13;
        wu2 wu2Var14;
        wu2 wu2Var15;
        long jC;
        wu2 wu2Var16;
        long jD;
        wu2 wu2Var17;
        wu2 wu2Var18;
        wu2 wu2Var19;
        wu2 wu2Var20;
        wu2 wu2Var21;
        l44 l44VarA2;
        int i2 = this.a;
        long j3 = 1;
        Class<?> cls = Void.TYPE;
        long j4 = 0;
        switch (i2) {
            case 0:
                try {
                    c44 c44Var2 = ((g44) obj).a;
                    c44Var2.a(l44.a(c44Var2.a().c() + c44Var2.a().c()));
                    return Optional.empty();
                } catch (defpackage.ld3 unused) {
                    wu2Var = wu2.y;
                    return Optional.of(wu2Var);
                } catch (vf3 e2) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e2);
                    return null;
                } catch (defpackage.wr3 unused2) {
                    wu2Var = wu2.z;
                    return Optional.of(wu2Var);
                }
            case 1:
                try {
                    c44 c44Var3 = ((g44) obj).a;
                    c44Var3.a(l44.a(c44Var3.a().g() + c44Var3.a().g()));
                    return Optional.empty();
                } catch (defpackage.ld3 unused3) {
                    wu2Var2 = wu2.y;
                    return Optional.of(wu2Var2);
                } catch (vf3 e3) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e3);
                    return null;
                } catch (defpackage.wr3 unused4) {
                    wu2Var2 = wu2.z;
                    return Optional.of(wu2Var2);
                }
            case 2:
                try {
                    c44 c44Var4 = ((g44) obj).a;
                    c44Var4.a(l44.a(c44Var4.a().d().a(c44Var4.a().d())));
                    return Optional.empty();
                } catch (defpackage.ld3 unused5) {
                    wu2Var3 = wu2.y;
                    return Optional.of(wu2Var3);
                } catch (vf3 e4) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e4);
                    return null;
                } catch (defpackage.wr3 unused6) {
                    wu2Var3 = wu2.z;
                    return Optional.of(wu2Var3);
                }
            case 3:
                g44 g44Var = (g44) obj;
                try {
                    long jD2 = g44Var.c.d();
                    for (long j5 = 0; j5 < jD2; j5++) {
                        g44Var.a.a(l44.a((Object) null));
                    }
                    return Optional.empty();
                } catch (i84 | n54 unused7) {
                    wu2Var4 = wu2.z;
                    return Optional.of(wu2Var4);
                } catch (vf3 unused8) {
                    wu2Var4 = wu2.b;
                    return Optional.of(wu2Var4);
                }
            case 4:
                try {
                    c44 c44Var5 = ((g44) obj).a;
                    c44Var5.a(l44.a(c44Var5.a().c() & c44Var5.a().c()));
                    return Optional.empty();
                } catch (defpackage.ld3 unused9) {
                    wu2Var5 = wu2.y;
                    return Optional.of(wu2Var5);
                } catch (vf3 e5) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e5);
                    return null;
                } catch (defpackage.wr3 unused10) {
                    wu2Var5 = wu2.z;
                    return Optional.of(wu2Var5);
                }
            case 5:
                try {
                    c44 c44Var6 = ((g44) obj).a;
                    c44Var6.a(l44.a(~c44Var6.a().c()));
                    return Optional.empty();
                } catch (defpackage.ld3 unused11) {
                    wu2Var6 = wu2.y;
                    return Optional.of(wu2Var6);
                } catch (vf3 e6) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e6);
                    return null;
                } catch (defpackage.wr3 unused12) {
                    wu2Var6 = wu2.z;
                    return Optional.of(wu2Var6);
                }
            case 6:
                try {
                    c44 c44Var7 = ((g44) obj).a;
                    c44Var7.a(l44.a(c44Var7.a().c() | c44Var7.a().c()));
                    return Optional.empty();
                } catch (defpackage.ld3 unused13) {
                    wu2Var7 = wu2.y;
                    return Optional.of(wu2Var7);
                } catch (vf3 e7) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e7);
                    return null;
                } catch (defpackage.wr3 unused14) {
                    wu2Var7 = wu2.z;
                    return Optional.of(wu2Var7);
                }
            case 7:
                try {
                    c44 c44Var8 = ((g44) obj).a;
                    c44Var8.a(l44.a(c44Var8.a().c() ^ c44Var8.a().c()));
                    return Optional.empty();
                } catch (defpackage.ld3 unused15) {
                    wu2Var8 = wu2.y;
                    return Optional.of(wu2Var8);
                } catch (vf3 e8) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e8);
                    return null;
                } catch (defpackage.wr3 unused16) {
                    wu2Var8 = wu2.z;
                    return Optional.of(wu2Var8);
                }
            case 8:
                g44 g44Var2 = (g44) obj;
                try {
                    long jC2 = g44Var2.a.a().c();
                    g44Var2.b.a(g44Var2.c.a(), 0L, r1.b);
                    g44Var2.c.a(jC2);
                    return Optional.empty();
                } catch (g74 | i84 unused17) {
                    wu2Var9 = wu2.s;
                    return Optional.of(wu2Var9);
                } catch (defpackage.ld3 unused18) {
                    wu2Var9 = wu2.y;
                    return Optional.of(wu2Var9);
                } catch (defpackage.wr3 unused19) {
                    wu2Var9 = wu2.z;
                    return Optional.of(wu2Var9);
                } catch (zc4 unused20) {
                    wu2Var9 = wu2.C;
                    return Optional.of(wu2Var9);
                }
            case 9:
                g44 g44Var3 = (g44) obj;
                try {
                    c44 c44Var9 = g44Var3.a;
                    long jC3 = c44Var9.a().c();
                    List listE = c44Var9.a().e();
                    int size = listE.size();
                    Object objA = c44Var9.a().a();
                    Object objB = c44Var9.a().b();
                    if (objB instanceof Method) {
                        Method method = (Method) objB;
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length == size) {
                            Object[] objArr = new Object[size];
                            if (objA instanceof Constructor) {
                                Class<?>[] parameterTypes2 = ((Constructor) objA).getParameterTypes();
                                int length = parameterTypes2.length;
                                Object[] objArr2 = new Object[length];
                                List listE2 = ((l44) listE.get(0)).e();
                                obj2 = null;
                                if (listE2.size() == length) {
                                    int i3 = 0;
                                    while (i3 < listE2.size()) {
                                        objArr2[i3] = ((l44) listE2.get(i3)).a((Class) parameterTypes2[i3]);
                                        i3++;
                                        j4 = j4;
                                    }
                                    j2 = j4;
                                    objArr[0] = objArr2;
                                }
                            } else {
                                obj2 = null;
                                j2 = 0;
                                for (int i4 = 0; i4 < size; i4++) {
                                    objArr[i4] = ((l44) listE.get(i4)).a((Class) parameterTypes[i4]);
                                }
                            }
                            try {
                                Object objInvoke = method.invoke(objA, objArr);
                                try {
                                    if (method.getReturnType() == Void.class || method.getReturnType() == cls) {
                                        c44Var = g44Var3.a;
                                        l44VarA = l44.a(obj2);
                                    } else {
                                        c44Var = g44Var3.a;
                                        l44VarA = jC3 != j2 ? l44.b(objInvoke) : l44.a(objInvoke);
                                    }
                                    c44Var.a(l44VarA);
                                    return Optional.empty();
                                } catch (vf3 e9) {
                                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e9);
                                    return obj2;
                                }
                            } catch (Throwable unused21) {
                                wu2Var10 = wu2.r;
                                return Optional.of(wu2Var10);
                            }
                        }
                    }
                    return Optional.of(wu2.q);
                } catch (defpackage.ld3 unused22) {
                    wu2Var10 = wu2.y;
                } catch (defpackage.wr3 unused23) {
                    wu2Var10 = wu2.q;
                }
                break;
            case 10:
                g44 g44Var4 = (g44) obj;
                try {
                    c44 c44Var10 = g44Var4.a;
                    int intExact = Math.toIntExact(c44Var10.a().c());
                    p34 p34VarD = c44Var10.a().d();
                    p34 p34VarD2 = c44Var10.a().d();
                    if (p34VarD.a.length != 16) {
                        return Optional.of(wu2.I);
                    }
                    int[] iArr = new int[4];
                    ByteBuffer.wrap(p34VarD.a()).asIntBuffer().get(iArr);
                    h34 h34Var = new h34(iArr, intExact);
                    byte[] bArrA = p34VarD2.a();
                    byte[] bArr2 = new byte[8];
                    int i5 = 0;
                    while (i5 < bArrA.length) {
                        if (i5 % 8 == 0) {
                            h34Var.a(bArr2, i5 >>> 3);
                        } else if (i5 == 0) {
                            i5 = 0;
                            h34Var.a(bArr2, i5 >>> 3);
                        }
                        bArrA[i5] = (byte) (((bArrA[i5] ^ bArr2[i5 % 8]) << 24) >> 24);
                        i5++;
                    }
                    int length2 = bArrA.length;
                    if (length2 == 0) {
                        bArr = new byte[0];
                    } else {
                        byte[] bArr3 = new byte[length2];
                        System.arraycopy(bArrA, 0, bArr3, 0, length2);
                        bArr = bArr3;
                    }
                    try {
                        g44Var4.a.a(l44.a(new p34(bArr)));
                        return Optional.empty();
                    } catch (vf3 e10) {
                        defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e10);
                        return null;
                    }
                } catch (defpackage.ld3 unused24) {
                    wu2Var11 = wu2.y;
                    return Optional.of(wu2Var11);
                } catch (defpackage.wr3 unused25) {
                    wu2Var11 = wu2.z;
                    return Optional.of(wu2Var11);
                }
            case 11:
                try {
                    c44 c44Var11 = ((g44) obj).a;
                    double dG = c44Var11.a().g();
                    double dG2 = c44Var11.a().g();
                    if (dG == 0.0d) {
                        return Optional.of(wu2.G);
                    }
                    c44Var11.a(l44.a(dG2 / dG));
                    return Optional.empty();
                } catch (defpackage.ld3 unused26) {
                    wu2Var12 = wu2.y;
                    return Optional.of(wu2Var12);
                } catch (vf3 e11) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e11);
                    return null;
                } catch (defpackage.wr3 unused27) {
                    wu2Var12 = wu2.z;
                    return Optional.of(wu2Var12);
                }
            case 12:
                try {
                    c44 c44Var12 = ((g44) obj).a;
                    long jC4 = c44Var12.a().c();
                    long jC5 = c44Var12.a().c();
                    if (jC4 == 0) {
                        return Optional.of(wu2.G);
                    }
                    c44Var12.a(l44.a(jC5 / jC4));
                    return Optional.empty();
                } catch (defpackage.ld3 unused28) {
                    wu2Var13 = wu2.y;
                    return Optional.of(wu2Var13);
                } catch (vf3 e12) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e12);
                    return null;
                } catch (defpackage.wr3 unused29) {
                    wu2Var13 = wu2.z;
                    return Optional.of(wu2Var13);
                }
            case 13:
                try {
                    ((g44) obj).a.a();
                    return Optional.empty();
                } catch (defpackage.ld3 unused30) {
                    return Optional.of(wu2.B);
                }
            case 14:
                g44 g44Var5 = (g44) obj;
                try {
                    long jC6 = g44Var5.a.a().c();
                    try {
                        c44 c44Var13 = g44Var5.a;
                        c44Var13.a(l44.a((l44) c44Var13.a.get(c44Var13.a(jC6))));
                        return Optional.empty();
                    } catch (defpackage.ld3 unused31) {
                        wu2Var14 = wu2.g;
                        return Optional.of(wu2Var14);
                    } catch (vf3 e13) {
                        defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e13);
                        return null;
                    }
                } catch (defpackage.ld3 unused32) {
                    wu2Var14 = wu2.y;
                } catch (defpackage.wr3 unused33) {
                    wu2Var14 = wu2.z;
                }
            case 15:
                g44 g44Var6 = (g44) obj;
                try {
                    jC = g44Var6.b.a().b + g44Var6.a.a().c();
                } catch (defpackage.ld3 | yd4 unused34) {
                    wu2Var15 = wu2.y;
                } catch (defpackage.wr3 unused35) {
                    wu2Var15 = wu2.z;
                }
                try {
                    c44 c44Var14 = g44Var6.a;
                    c44Var14.a(l44.a((l44) c44Var14.a.get(c44Var14.a(-jC))));
                    return Optional.empty();
                } catch (defpackage.ld3 unused36) {
                    wu2Var15 = wu2.g;
                    return Optional.of(wu2Var15);
                } catch (vf3 e14) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e14);
                    return null;
                }
            case 16:
                g44 g44Var7 = (g44) obj;
                try {
                    jD = g44Var7.b.a().b + g44Var7.c.d();
                } catch (i84 | n54 unused37) {
                    wu2Var16 = wu2.z;
                } catch (yd4 unused38) {
                    wu2Var16 = wu2.y;
                }
                try {
                    c44 c44Var15 = g44Var7.a;
                    c44Var15.a(l44.a((l44) c44Var15.a.get(c44Var15.a(-jD))));
                    return Optional.empty();
                } catch (defpackage.ld3 unused39) {
                    wu2Var16 = wu2.g;
                    return Optional.of(wu2Var16);
                } catch (vf3 e15) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e15);
                    return null;
                }
            case 17:
                try {
                    c44 c44Var16 = ((g44) obj).a;
                    if (new h44(true).compare(c44Var16.a(), c44Var16.a()) != 0) {
                        j3 = 0;
                    }
                    c44Var16.a(l44.a(j3));
                    return Optional.empty();
                } catch (IllegalArgumentException unused40) {
                    wu2Var17 = wu2.e;
                    return Optional.of(wu2Var17);
                } catch (defpackage.ld3 unused41) {
                    wu2Var17 = wu2.y;
                    return Optional.of(wu2Var17);
                } catch (vf3 e16) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e16);
                    return null;
                }
            case 18:
                try {
                    c44 c44Var17 = ((g44) obj).a;
                    p34 p34VarD3 = c44Var17.a().d();
                    p34VarD3.getClass();
                    Charset charsetForName = Charset.forName(n34.a("Hn2H4l0="));
                    byte[] bArr4 = p34VarD3.a;
                    String str = new String(bArr4, 0, bArr4.length, charsetForName);
                    switch (str.hashCode()) {
                        case -1325958191:
                            if (str.equals("double")) {
                                cls = Double.TYPE;
                                break;
                            } else {
                                cls = Class.forName(str);
                                break;
                            }
                        case 104431:
                            if (str.equals("int")) {
                                cls = Integer.TYPE;
                                break;
                            }
                            break;
                        case 3039496:
                            if (str.equals("byte")) {
                                cls = Byte.TYPE;
                                break;
                            }
                            break;
                        case 3052374:
                            if (str.equals("char")) {
                                cls = Character.TYPE;
                                break;
                            }
                            break;
                        case 3327612:
                            if (str.equals("long")) {
                                cls = Long.TYPE;
                                break;
                            }
                            break;
                        case 3625364:
                            if (!str.equals("void")) {
                            }
                            break;
                        case 64711720:
                            if (str.equals("boolean")) {
                                cls = Boolean.TYPE;
                                break;
                            }
                            break;
                        case 97526364:
                            if (str.equals("float")) {
                                cls = Float.TYPE;
                                break;
                            }
                            break;
                        case 109413500:
                            if (str.equals("short")) {
                                cls = Short.TYPE;
                                break;
                            }
                            break;
                    }
                    c44Var17.a(l44.a((Object) cls));
                    return Optional.empty();
                } catch (ClassNotFoundException unused42) {
                    wu2Var18 = wu2.n;
                    return Optional.of(wu2Var18);
                } catch (defpackage.ld3 unused43) {
                    wu2Var18 = wu2.y;
                    return Optional.of(wu2Var18);
                } catch (vf3 e17) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e17);
                    return null;
                } catch (defpackage.wr3 unused44) {
                    wu2Var18 = wu2.m;
                    return Optional.of(wu2Var18);
                }
            case 19:
                try {
                    c44 c44Var18 = ((g44) obj).a;
                    List listE3 = c44Var18.a().e();
                    Class<?>[] clsArr = new Class[listE3.size()];
                    int i6 = 0;
                    while (true) {
                        if (i6 < listE3.size()) {
                            Object objB2 = ((l44) listE3.get(i6)).b();
                            if (objB2 instanceof Class) {
                                clsArr[i6] = (Class) objB2;
                                i6++;
                            } else {
                                wu2Var20 = wu2.o;
                            }
                        } else {
                            p34 p34VarD4 = c44Var18.a().d();
                            p34VarD4.getClass();
                            Charset charsetForName2 = Charset.forName(n34.a("Hn2H4l0="));
                            byte[] bArr5 = p34VarD4.a;
                            String str2 = new String(bArr5, 0, bArr5.length, charsetForName2);
                            Object objB3 = c44Var18.a().b();
                            if (objB3 instanceof Class) {
                                c44Var18.a(l44.a(((Class) objB3).getMethod(str2, clsArr)));
                                return Optional.empty();
                            }
                            wu2Var20 = wu2.o;
                        }
                    }
                    return Optional.of(wu2Var20);
                } catch (NoSuchMethodException unused45) {
                    wu2Var19 = wu2.p;
                    return Optional.of(wu2Var19);
                } catch (SecurityException unused46) {
                    wu2Var19 = wu2.D;
                    return Optional.of(wu2Var19);
                } catch (defpackage.ld3 unused47) {
                    wu2Var19 = wu2.y;
                    return Optional.of(wu2Var19);
                } catch (vf3 e18) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e18);
                    return null;
                } catch (defpackage.wr3 unused48) {
                    wu2Var19 = wu2.o;
                    return Optional.of(wu2Var19);
                }
            default:
                try {
                    c44 c44Var19 = ((g44) obj).a;
                    long jC7 = c44Var19.a().c();
                    l44 l44VarA3 = c44Var19.a();
                    l44 l44VarA4 = c44Var19.a();
                    int i7 = l44VarA4.g;
                    int i8 = i7 - 1;
                    if (i7 == 0) {
                        throw null;
                    }
                    if (i8 == 3) {
                        p34 p34VarD5 = l44VarA4.d();
                        if (jC7 < 0) {
                            jC7 += p34VarD5.a.length;
                        }
                        if (l44VarA3.g != 4) {
                            throw new defpackage.wr3();
                        }
                        if (jC7 >= 0 && jC7 < p34VarD5.a.length) {
                            Charset charsetForName3 = Charset.forName(n34.a("Hn2H4l0="));
                            byte[] bArr6 = p34VarD5.a;
                            char cCharAt = new String(bArr6, 0, bArr6.length, charsetForName3).charAt((int) jC7);
                            StringBuilder sb = new StringBuilder(String.valueOf(cCharAt).length());
                            sb.append(cCharAt);
                            l44VarA2 = l44.a(p34.a(sb.toString()));
                            l44VarA3 = l44VarA2;
                        }
                    } else {
                        if (i8 != 4) {
                            throw new defpackage.wr3();
                        }
                        List listE4 = l44VarA4.e();
                        if (jC7 < 0) {
                            jC7 += listE4.size();
                        }
                        if (jC7 >= 0 && jC7 < listE4.size()) {
                            l44VarA2 = (l44) listE4.get((int) jC7);
                            l44VarA3 = l44VarA2;
                        }
                    }
                    c44Var19.a(l44VarA3);
                    return Optional.empty();
                } catch (defpackage.ld3 unused49) {
                    wu2Var21 = wu2.y;
                    return Optional.of(wu2Var21);
                } catch (vf3 e19) {
                    defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e19);
                    return null;
                } catch (defpackage.wr3 unused50) {
                    wu2Var21 = wu2.z;
                    return Optional.of(wu2Var21);
                }
        }
    }
}
