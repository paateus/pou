package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class t41 {
    public final p a;
    public final boolean b;
    public int c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends k32 implements cn0 {
        public int u;
        public /* synthetic */ Object v;

        public a(r10 r10Var) {
            super(3, r10Var);
        }

        @Override // defpackage.cn0
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b50 b50Var, j03 j03Var, r10 r10Var) {
            a aVar = t41.this.new a(r10Var);
            aVar.v = b50Var;
            return aVar.invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.u;
            if (i == 0) {
                n32.b(obj);
                b50 b50Var = (b50) this.v;
                byte bF = t41.this.a.F();
                if (bF == 1) {
                    return t41.this.j(true);
                }
                if (bF == 0) {
                    return t41.this.j(false);
                }
                if (bF != 6) {
                    t41 t41Var = t41.this;
                    if (bF == 8) {
                        return t41Var.f();
                    }
                    p.y(t41Var.a, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    jb4.a();
                    return null;
                }
                t41 t41Var2 = t41.this;
                this.u = 1;
                obj = t41Var2.i(b50Var, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return (i31) obj;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends s10 {
        public Object t;
        public Object u;
        public Object v;
        public Object w;
        public /* synthetic */ Object x;
        public int z;

        public b(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.x = obj;
            this.z |= Integer.MIN_VALUE;
            return t41.this.i(null, this);
        }
    }

    public t41(a31 a31Var, p pVar) {
        a31Var.getClass();
        pVar.getClass();
        this.a = pVar;
        this.b = a31Var.l();
    }

    public final i31 e() {
        byte bF = this.a.F();
        if (bF == 1) {
            return j(true);
        }
        if (bF == 0) {
            return j(false);
        }
        if (bF == 6) {
            int i = this.c + 1;
            this.c = i;
            this.c--;
            return i == 200 ? g() : h();
        }
        if (bF == 8) {
            return f();
        }
        p.y(this.a, "Cannot begin reading element, unexpected token: " + ((int) bF), 0, null, 6, null);
        jb4.a();
        return null;
    }

    public final i31 f() {
        byte bM = this.a.m();
        if (this.a.F() == 4) {
            p.y(this.a, "Unexpected leading comma", 0, null, 6, null);
            jb4.a();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (this.a.f()) {
            arrayList.add(e());
            bM = this.a.m();
            if (bM != 4) {
                p pVar = this.a;
                boolean z = bM == 9;
                int i = pVar.a;
                if (!z) {
                    p.y(pVar, "Expected end of the array or comma", i, null, 4, null);
                    jb4.a();
                    return null;
                }
            }
        }
        if (bM == 8) {
            this.a.n((byte) 9);
        } else if (bM == 4) {
            p.y(this.a, "Unexpected trailing comma", 0, null, 6, null);
            jb4.a();
            return null;
        }
        return new w21(arrayList);
    }

    public final i31 g() {
        return (i31) a50.b(new z40(new a(null)), j03.a);
    }

    public final i31 h() {
        byte bN = this.a.n((byte) 6);
        if (this.a.F() == 4) {
            p.y(this.a, "Unexpected leading comma", 0, null, 6, null);
            jb4.a();
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (true) {
            if (!this.a.f()) {
                break;
            }
            boolean z = this.b;
            p pVar = this.a;
            String strS = z ? pVar.s() : pVar.q();
            this.a.n((byte) 5);
            linkedHashMap.put(strS, e());
            bN = this.a.m();
            if (bN != 4) {
                if (bN != 7) {
                    p.y(this.a, "Expected end of the object or comma", 0, null, 6, null);
                    jb4.a();
                    return null;
                }
            }
        }
        if (bN == 6) {
            this.a.n((byte) 7);
        } else if (bN == 4) {
            p.y(this.a, "Unexpected trailing comma", 0, null, 6, null);
            jb4.a();
            return null;
        }
        return new b41(linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(b50 b50Var, r10 r10Var) throws Throwable {
        b bVar;
        LinkedHashMap linkedHashMap;
        b bVar2;
        byte b2;
        b50 b50Var2;
        t41 t41Var = this;
        if (r10Var instanceof b) {
            bVar = (b) r10Var;
            int i = bVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.z = i - Integer.MIN_VALUE;
            } else {
                bVar = t41Var.new b(r10Var);
            }
        }
        Object obj = bVar.x;
        Object objF = xz0.f();
        int i2 = bVar.z;
        if (i2 == 0) {
            n32.b(obj);
            byte bN = t41Var.a.n((byte) 6);
            if (t41Var.a.F() == 4) {
                p.y(t41Var.a, "Unexpected leading comma", 0, null, 6, null);
                jb4.a();
                return null;
            }
            linkedHashMap = new LinkedHashMap();
            bVar2 = bVar;
            b2 = bN;
            b50Var2 = b50Var;
            if (t41Var.a.f()) {
            }
            if (b2 == 6) {
            }
            return new b41(linkedHashMap);
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str = (String) bVar.w;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) bVar.v;
        t41 t41Var2 = (t41) bVar.u;
        b50 b50Var3 = (b50) bVar.t;
        n32.b(obj);
        bVar2 = bVar;
        LinkedHashMap linkedHashMap3 = linkedHashMap2;
        linkedHashMap3.put(str, (i31) obj);
        byte bM = t41Var2.a.m();
        if (bM == 4) {
            if (bM != 7) {
                p.y(t41Var2.a, "Expected end of the object or comma", 0, null, 6, null);
                jb4.a();
                return null;
            }
            LinkedHashMap linkedHashMap4 = linkedHashMap3;
            b2 = bM;
            t41Var = t41Var2;
            linkedHashMap = linkedHashMap4;
            if (b2 == 6) {
                t41Var.a.n((byte) 7);
            } else if (b2 == 4) {
                p.y(t41Var.a, "Unexpected trailing comma", 0, null, 6, null);
                jb4.a();
                return null;
            }
            return new b41(linkedHashMap);
        }
        LinkedHashMap linkedHashMap5 = linkedHashMap3;
        b2 = bM;
        t41Var = t41Var2;
        linkedHashMap = linkedHashMap5;
        b50Var2 = b50Var3;
        if (t41Var.a.f()) {
            boolean z = t41Var.b;
            p pVar = t41Var.a;
            String strS = z ? pVar.s() : pVar.q();
            t41Var.a.n((byte) 5);
            j03 j03Var = j03.a;
            bVar2.t = b50Var2;
            bVar2.u = t41Var;
            bVar2.v = linkedHashMap;
            bVar2.w = strS;
            bVar2.z = 1;
            Object objA = b50Var2.a(j03Var, bVar2);
            if (objA == objF) {
                return objF;
            }
            LinkedHashMap linkedHashMap6 = linkedHashMap;
            t41Var2 = t41Var;
            str = strS;
            linkedHashMap3 = linkedHashMap6;
            b50Var3 = b50Var2;
            obj = objA;
            linkedHashMap3.put(str, (i31) obj);
            byte bM2 = t41Var2.a.m();
            if (bM2 == 4) {
            }
        }
        if (b2 == 6) {
        }
        return new b41(linkedHashMap);
    }

    public final f41 j(boolean z) {
        String strS = (this.b || !z) ? this.a.s() : this.a.q();
        return (z || !vz0.a(strS, "null")) ? new v31(strS, z) : z31.c;
    }
}
