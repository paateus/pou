package defpackage;

import defpackage.k70;
import defpackage.o00;
import defpackage.qb1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class cw {
    public static q23 x = new q23();
    public final vx0 a;
    public final e f;
    public final e g;
    public final l70 b = new l70();
    public final k70.d c = new k70.d();
    public final o70 d = new o70();
    public final q23 e = new q23();
    public final b[] h = {new b(), new b()};
    public final q23 i = new q23();
    public final q23 j = new q23();
    public final q23 k = new q23();
    public final q23 l = new q23();
    public final q23 m = new q23();
    public final q23 n = new q23();
    public final b[] o = {new b(), new b()};
    public final b[] p = {new b(), new b()};
    public final q23 q = new q23();
    public final q23 r = new q23();
    public final o00 s = new o00();
    public final q23 t = new q23();
    public final q23 u = new q23();
    public final q23 v = new q23();
    public final d w = new d();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public final q23 a = new q23();
        public final o00 b = new o00();

        public void a(b bVar) {
            q23 q23Var = bVar.a;
            q23 q23Var2 = this.a;
            q23Var2.a = q23Var.a;
            q23Var2.b = q23Var.b;
            o00 o00Var = bVar.b;
            o00 o00Var2 = this.b;
            o00Var2.a = o00Var.a;
            o00Var2.b = o00Var.b;
            o00Var2.c = o00Var.c;
            o00Var2.d = o00Var.d;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c {
        public a a;
        public int b;
        public float c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public enum a {
            UNKNOWN,
            EDGE_A,
            EDGE_B
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public float n;
        public boolean o;
        public final g a = new g();
        public final dx2 b = new dx2();
        public final q23 c = new q23();
        public q23 d = new q23();
        public q23 e = new q23();
        public q23 f = new q23();
        public q23 g = new q23();
        public final q23 h = new q23();
        public final q23 i = new q23();
        public final q23 j = new q23();
        public final q23 k = new q23();
        public final q23 l = new q23();
        public final q23 m = new q23();
        public final q23 p = new q23();
        public final q23 q = new q23();
        public final q23 r = new q23();
        public final q23 s = new q23();
        public final b[] t = new b[2];
        public final b[] u = new b[2];
        public final b[] v = new b[2];
        public final f w = new f();
        public final c x = new c();
        public final c y = new c();
        public final q23 z = new q23();
        public final q23 A = new q23();

        public d() {
            for (int i = 0; i < 2; i++) {
                this.t[i] = new b();
                this.u[i] = new b();
                this.v[i] = new b();
            }
        }

        public void a(qb1 qb1Var, wa0 wa0Var, dx2 dx2Var, us1 us1Var, dx2 dx2Var2) {
            float fG;
            boolean z;
            float fG2;
            boolean z2;
            g gVar;
            int i;
            dx2.d(dx2Var, dx2Var2, this.b);
            dx2.b(this.b, us1Var.c, this.c);
            this.d = wa0Var.e;
            this.e = wa0Var.c;
            q23 q23Var = wa0Var.d;
            this.f = q23Var;
            this.g = wa0Var.f;
            boolean z3 = wa0Var.g;
            boolean z4 = wa0Var.h;
            this.p.n(q23Var).p(this.e);
            this.p.l();
            q23 q23Var2 = this.i;
            q23 q23Var3 = this.p;
            q23Var2.m(q23Var3.b, -q23Var3.a);
            float fG3 = q23.g(this.i, this.q.n(this.c).p(this.e));
            if (z3) {
                this.r.n(this.e).p(this.d);
                this.r.l();
                q23 q23Var4 = this.h;
                q23 q23Var5 = this.r;
                q23Var4.m(q23Var5.b, -q23Var5.a);
                z = q23.d(this.r, this.p) >= 0.0f;
                fG = q23.g(this.h, this.q.n(this.c).p(this.d));
            } else {
                fG = 0.0f;
                z = false;
            }
            if (z4) {
                this.s.n(this.g).p(this.f);
                this.s.l();
                q23 q23Var6 = this.j;
                q23 q23Var7 = this.s;
                q23Var6.m(q23Var7.b, -q23Var7.a);
                z2 = q23.d(this.p, this.s) > 0.0f;
                fG2 = q23.g(this.j, this.q.n(this.c).p(this.f));
            } else {
                fG2 = 0.0f;
                z2 = false;
            }
            if (z3 && z4) {
                if (z && z2) {
                    boolean z5 = fG >= 0.0f || fG3 >= 0.0f || fG2 >= 0.0f;
                    this.o = z5;
                    q23 q23Var8 = this.k;
                    if (z5) {
                        q23 q23Var9 = this.i;
                        q23Var8.a = q23Var9.a;
                        q23Var8.b = q23Var9.b;
                        q23 q23Var10 = this.l;
                        q23 q23Var11 = this.h;
                        q23Var10.a = q23Var11.a;
                        q23Var10.b = q23Var11.b;
                        q23 q23Var12 = this.m;
                        q23 q23Var13 = this.j;
                        q23Var12.a = q23Var13.a;
                        q23Var12.b = q23Var13.b;
                    } else {
                        q23 q23Var14 = this.i;
                        q23Var8.a = -q23Var14.a;
                        q23Var8.b = -q23Var14.b;
                        q23 q23Var15 = this.l;
                        q23Var15.a = -q23Var14.a;
                        q23Var15.b = -q23Var14.b;
                        q23 q23Var16 = this.m;
                        q23Var16.a = -q23Var14.a;
                        q23Var16.b = -q23Var14.b;
                    }
                } else if (z) {
                    boolean z6 = fG >= 0.0f || (fG3 >= 0.0f && fG2 >= 0.0f);
                    this.o = z6;
                    q23 q23Var17 = this.k;
                    if (z6) {
                        q23 q23Var18 = this.i;
                        q23Var17.a = q23Var18.a;
                        q23Var17.b = q23Var18.b;
                        q23 q23Var19 = this.l;
                        q23 q23Var20 = this.h;
                        q23Var19.a = q23Var20.a;
                        q23Var19.b = q23Var20.b;
                        q23 q23Var21 = this.m;
                        q23Var21.a = q23Var18.a;
                        q23Var21.b = q23Var18.b;
                    } else {
                        q23 q23Var22 = this.i;
                        q23Var17.a = -q23Var22.a;
                        q23Var17.b = -q23Var22.b;
                        q23 q23Var23 = this.l;
                        q23 q23Var24 = this.j;
                        q23Var23.a = -q23Var24.a;
                        q23Var23.b = -q23Var24.b;
                        q23 q23Var25 = this.m;
                        q23Var25.a = -q23Var22.a;
                        q23Var25.b = -q23Var22.b;
                    }
                } else if (z2) {
                    boolean z7 = fG2 >= 0.0f || (fG >= 0.0f && fG3 >= 0.0f);
                    this.o = z7;
                    q23 q23Var26 = this.k;
                    if (z7) {
                        q23 q23Var27 = this.i;
                        q23Var26.a = q23Var27.a;
                        q23Var26.b = q23Var27.b;
                        q23 q23Var28 = this.l;
                        q23Var28.a = q23Var27.a;
                        q23Var28.b = q23Var27.b;
                        q23 q23Var29 = this.m;
                        q23 q23Var30 = this.j;
                        q23Var29.a = q23Var30.a;
                        q23Var29.b = q23Var30.b;
                    } else {
                        q23 q23Var31 = this.i;
                        q23Var26.a = -q23Var31.a;
                        q23Var26.b = -q23Var31.b;
                        q23 q23Var32 = this.l;
                        q23Var32.a = -q23Var31.a;
                        q23Var32.b = -q23Var31.b;
                        q23 q23Var33 = this.m;
                        q23 q23Var34 = this.h;
                        q23Var33.a = -q23Var34.a;
                        q23Var33.b = -q23Var34.b;
                    }
                } else {
                    boolean z8 = fG >= 0.0f && fG3 >= 0.0f && fG2 >= 0.0f;
                    this.o = z8;
                    q23 q23Var35 = this.k;
                    if (z8) {
                        q23 q23Var36 = this.i;
                        q23Var35.a = q23Var36.a;
                        q23Var35.b = q23Var36.b;
                        q23 q23Var37 = this.l;
                        q23Var37.a = q23Var36.a;
                        q23Var37.b = q23Var36.b;
                        q23 q23Var38 = this.m;
                        q23Var38.a = q23Var36.a;
                        q23Var38.b = q23Var36.b;
                    } else {
                        q23 q23Var39 = this.i;
                        q23Var35.a = -q23Var39.a;
                        q23Var35.b = -q23Var39.b;
                        q23 q23Var40 = this.l;
                        q23 q23Var41 = this.j;
                        q23Var40.a = -q23Var41.a;
                        q23Var40.b = -q23Var41.b;
                        q23 q23Var42 = this.m;
                        q23 q23Var43 = this.h;
                        q23Var42.a = -q23Var43.a;
                        q23Var42.b = -q23Var43.b;
                    }
                }
            } else if (z3) {
                if (z) {
                    boolean z9 = fG >= 0.0f || fG3 >= 0.0f;
                    this.o = z9;
                    q23 q23Var44 = this.k;
                    if (z9) {
                        q23 q23Var45 = this.i;
                        q23Var44.a = q23Var45.a;
                        q23Var44.b = q23Var45.b;
                        q23 q23Var46 = this.l;
                        q23 q23Var47 = this.h;
                        q23Var46.a = q23Var47.a;
                        q23Var46.b = q23Var47.b;
                        q23 q23Var48 = this.m;
                        q23Var48.a = -q23Var45.a;
                        q23Var48.b = -q23Var45.b;
                    } else {
                        q23 q23Var49 = this.i;
                        q23Var44.a = -q23Var49.a;
                        q23Var44.b = -q23Var49.b;
                        q23 q23Var50 = this.l;
                        q23Var50.a = q23Var49.a;
                        q23Var50.b = q23Var49.b;
                        q23 q23Var51 = this.m;
                        q23Var51.a = -q23Var49.a;
                        q23Var51.b = -q23Var49.b;
                    }
                } else {
                    boolean z10 = fG >= 0.0f && fG3 >= 0.0f;
                    this.o = z10;
                    q23 q23Var52 = this.k;
                    if (z10) {
                        q23 q23Var53 = this.i;
                        q23Var52.a = q23Var53.a;
                        q23Var52.b = q23Var53.b;
                        q23 q23Var54 = this.l;
                        q23Var54.a = q23Var53.a;
                        q23Var54.b = q23Var53.b;
                        q23 q23Var55 = this.m;
                        q23Var55.a = -q23Var53.a;
                        q23Var55.b = -q23Var53.b;
                    } else {
                        q23 q23Var56 = this.i;
                        q23Var52.a = -q23Var56.a;
                        q23Var52.b = -q23Var56.b;
                        q23 q23Var57 = this.l;
                        q23Var57.a = q23Var56.a;
                        q23Var57.b = q23Var56.b;
                        q23 q23Var58 = this.m;
                        q23 q23Var59 = this.h;
                        q23Var58.a = -q23Var59.a;
                        q23Var58.b = -q23Var59.b;
                    }
                }
            } else if (!z4) {
                boolean z11 = fG3 >= 0.0f;
                this.o = z11;
                q23 q23Var60 = this.k;
                if (z11) {
                    q23 q23Var61 = this.i;
                    q23Var60.a = q23Var61.a;
                    q23Var60.b = q23Var61.b;
                    q23 q23Var62 = this.l;
                    q23Var62.a = -q23Var61.a;
                    q23Var62.b = -q23Var61.b;
                    q23 q23Var63 = this.m;
                    q23Var63.a = -q23Var61.a;
                    q23Var63.b = -q23Var61.b;
                } else {
                    q23 q23Var64 = this.i;
                    q23Var60.a = -q23Var64.a;
                    q23Var60.b = -q23Var64.b;
                    q23 q23Var65 = this.l;
                    q23Var65.a = q23Var64.a;
                    q23Var65.b = q23Var64.b;
                    q23 q23Var66 = this.m;
                    q23Var66.a = q23Var64.a;
                    q23Var66.b = q23Var64.b;
                }
            } else if (z2) {
                boolean z12 = fG3 >= 0.0f || fG2 >= 0.0f;
                this.o = z12;
                q23 q23Var67 = this.k;
                if (z12) {
                    q23 q23Var68 = this.i;
                    q23Var67.a = q23Var68.a;
                    q23Var67.b = q23Var68.b;
                    q23 q23Var69 = this.l;
                    q23Var69.a = -q23Var68.a;
                    q23Var69.b = -q23Var68.b;
                    q23 q23Var70 = this.m;
                    q23 q23Var71 = this.j;
                    q23Var70.a = q23Var71.a;
                    q23Var70.b = q23Var71.b;
                } else {
                    q23 q23Var72 = this.i;
                    q23Var67.a = -q23Var72.a;
                    q23Var67.b = -q23Var72.b;
                    q23 q23Var73 = this.l;
                    q23Var73.a = -q23Var72.a;
                    q23Var73.b = -q23Var72.b;
                    q23 q23Var74 = this.m;
                    q23Var74.a = q23Var72.a;
                    q23Var74.b = q23Var72.b;
                }
            } else {
                boolean z13 = fG3 >= 0.0f && fG2 >= 0.0f;
                this.o = z13;
                q23 q23Var75 = this.k;
                if (z13) {
                    q23 q23Var76 = this.i;
                    q23Var75.a = q23Var76.a;
                    q23Var75.b = q23Var76.b;
                    q23 q23Var77 = this.l;
                    q23Var77.a = -q23Var76.a;
                    q23Var77.b = -q23Var76.b;
                    q23 q23Var78 = this.m;
                    q23Var78.a = q23Var76.a;
                    q23Var78.b = q23Var76.b;
                } else {
                    q23 q23Var79 = this.i;
                    q23Var75.a = -q23Var79.a;
                    q23Var75.b = -q23Var79.b;
                    q23 q23Var80 = this.l;
                    q23 q23Var81 = this.j;
                    q23Var80.a = -q23Var81.a;
                    q23Var80.b = -q23Var81.b;
                    q23 q23Var82 = this.m;
                    q23Var82.a = q23Var79.a;
                    q23Var82.b = q23Var79.b;
                }
            }
            this.a.c = us1Var.f;
            for (int i2 = 0; i2 < us1Var.f; i2++) {
                dx2.b(this.b, us1Var.d[i2], this.a.a[i2]);
                p42.d(this.b.b, us1Var.e[i2], this.a.b[i2]);
            }
            this.n = 0.02f;
            qb1Var.e = 0;
            b(this.x);
            c cVar = this.x;
            c.a aVar = cVar.a;
            c.a aVar2 = c.a.UNKNOWN;
            if (aVar != aVar2 && cVar.c <= this.n) {
                c(this.y);
                c cVar2 = this.y;
                c.a aVar3 = cVar2.a;
                if (aVar3 == aVar2 || cVar2.c <= this.n) {
                    if (aVar3 == aVar2) {
                        cVar2 = this.x;
                    } else {
                        float f = cVar2.c;
                        c cVar3 = this.x;
                        if (f <= (cVar3.c * 0.98f) + 0.001f) {
                            cVar2 = cVar3;
                        }
                    }
                    b[] bVarArr = this.t;
                    b bVar = bVarArr[0];
                    b bVar2 = bVarArr[1];
                    if (cVar2.a == c.a.EDGE_A) {
                        qb1Var.d = qb1.a.FACE_A;
                        float fG4 = q23.g(this.k, this.a.b[0]);
                        int i3 = 1;
                        int i4 = 0;
                        while (true) {
                            gVar = this.a;
                            i = gVar.c;
                            if (i3 >= i) {
                                break;
                            }
                            float fG5 = q23.g(this.k, gVar.b[i3]);
                            if (fG5 < fG4) {
                                i4 = i3;
                                fG4 = fG5;
                            }
                            i3++;
                        }
                        int i5 = i4 + 1;
                        if (i5 >= i) {
                            i5 = 0;
                        }
                        bVar.a.n(gVar.a[i4]);
                        o00 o00Var = bVar.b;
                        o00Var.a = (byte) 0;
                        o00Var.b = (byte) i4;
                        o00.a aVar4 = o00.a.FACE;
                        o00Var.c = (byte) aVar4.ordinal();
                        o00 o00Var2 = bVar.b;
                        o00.a aVar5 = o00.a.VERTEX;
                        o00Var2.d = (byte) aVar5.ordinal();
                        bVar2.a.n(this.a.a[i5]);
                        o00 o00Var3 = bVar2.b;
                        o00Var3.a = (byte) 0;
                        o00Var3.b = (byte) i5;
                        o00Var3.c = (byte) aVar4.ordinal();
                        bVar2.b.d = (byte) aVar5.ordinal();
                        boolean z14 = this.o;
                        f fVar = this.w;
                        if (z14) {
                            fVar.a = 0;
                            fVar.b = 1;
                            fVar.c.n(this.e);
                            this.w.d.n(this.f);
                            this.w.e.n(this.i);
                        } else {
                            fVar.a = 1;
                            fVar.b = 0;
                            fVar.c.n(this.f);
                            this.w.d.n(this.e);
                            this.w.e.n(this.i).k();
                        }
                    } else {
                        qb1Var.d = qb1.a.FACE_B;
                        bVar.a.n(this.e);
                        o00 o00Var4 = bVar.b;
                        o00Var4.a = (byte) 0;
                        o00Var4.b = (byte) cVar2.b;
                        o00.a aVar6 = o00.a.VERTEX;
                        o00Var4.c = (byte) aVar6.ordinal();
                        o00 o00Var5 = bVar.b;
                        o00.a aVar7 = o00.a.FACE;
                        o00Var5.d = (byte) aVar7.ordinal();
                        bVar2.a.n(this.f);
                        o00 o00Var6 = bVar2.b;
                        o00Var6.a = (byte) 0;
                        o00Var6.b = (byte) cVar2.b;
                        o00Var6.c = (byte) aVar6.ordinal();
                        bVar2.b.d = (byte) aVar7.ordinal();
                        f fVar2 = this.w;
                        int i6 = cVar2.b;
                        fVar2.a = i6;
                        int i7 = i6 + 1;
                        g gVar2 = this.a;
                        fVar2.b = i7 < gVar2.c ? i6 + 1 : 0;
                        fVar2.c.n(gVar2.a[i6]);
                        f fVar3 = this.w;
                        fVar3.d.n(this.a.a[fVar3.b]);
                        f fVar4 = this.w;
                        fVar4.e.n(this.a.b[fVar4.a]);
                    }
                    f fVar5 = this.w;
                    q23 q23Var83 = fVar5.f;
                    q23 q23Var84 = fVar5.e;
                    q23Var83.m(q23Var84.b, -q23Var84.a);
                    f fVar6 = this.w;
                    fVar6.h.n(fVar6.f).k();
                    f fVar7 = this.w;
                    fVar7.g = q23.g(fVar7.f, fVar7.c);
                    f fVar8 = this.w;
                    fVar8.i = q23.g(fVar8.h, fVar8.d);
                    b[] bVarArr2 = this.u;
                    b[] bVarArr3 = this.t;
                    f fVar9 = this.w;
                    if (cw.a(bVarArr2, bVarArr3, fVar9.f, fVar9.g, fVar9.a) < 2) {
                        return;
                    }
                    b[] bVarArr4 = this.v;
                    b[] bVarArr5 = this.u;
                    f fVar10 = this.w;
                    if (cw.a(bVarArr4, bVarArr5, fVar10.h, fVar10.i, fVar10.b) < 2) {
                        return;
                    }
                    c.a aVar8 = cVar2.a;
                    c.a aVar9 = c.a.EDGE_A;
                    q23 q23Var85 = qb1Var.b;
                    if (aVar8 == aVar9) {
                        q23Var85.n(this.w.e);
                        qb1Var.c.n(this.w.c);
                    } else {
                        q23Var85.n(us1Var.e[this.w.a]);
                        qb1Var.c.n(us1Var.d[this.w.a]);
                    }
                    int i8 = 0;
                    for (int i9 = 0; i9 < 2; i9++) {
                        if (q23.g(this.w.e, this.q.n(this.v[i9].a).p(this.w.c)) <= this.n) {
                            rb1 rb1Var = qb1Var.a[i8];
                            if (cVar2.a == c.a.EDGE_A) {
                                dx2.e(this.b, this.v[i9].a, rb1Var.a);
                                rb1Var.d.i(this.v[i9].b);
                            } else {
                                rb1Var.a.n(this.v[i9].a);
                                o00 o00Var7 = rb1Var.d;
                                o00 o00Var8 = this.v[i9].b;
                                o00Var7.c = o00Var8.d;
                                o00Var7.d = o00Var8.c;
                                o00Var7.a = o00Var8.b;
                                o00Var7.b = o00Var8.a;
                            }
                            i8++;
                        }
                    }
                    qb1Var.e = i8;
                }
            }
        }

        public void b(c cVar) {
            cVar.a = c.a.EDGE_A;
            cVar.b = !this.o ? 1 : 0;
            cVar.c = Float.MAX_VALUE;
            q23 q23Var = this.k;
            float f = q23Var.a;
            float f2 = q23Var.b;
            int i = 0;
            while (true) {
                g gVar = this.a;
                if (i >= gVar.c) {
                    return;
                }
                q23 q23Var2 = gVar.a[i];
                float f3 = q23Var2.a;
                q23 q23Var3 = this.e;
                float f4 = ((f3 - q23Var3.a) * f) + ((q23Var2.b - q23Var3.b) * f2);
                if (f4 < cVar.c) {
                    cVar.c = f4;
                }
                i++;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x00a6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void c(c cVar) {
            cVar.a = c.a.UNKNOWN;
            cVar.b = -1;
            cVar.c = -3.4028235E38f;
            q23 q23Var = this.z;
            q23 q23Var2 = this.k;
            q23Var.a = -q23Var2.b;
            q23Var.b = q23Var2.a;
            int i = 0;
            while (true) {
                g gVar = this.a;
                if (i >= gVar.c) {
                    return;
                }
                q23 q23Var3 = gVar.b[i];
                q23 q23Var4 = gVar.a[i];
                q23 q23Var5 = this.A;
                float f = -q23Var3.a;
                q23Var5.a = f;
                float f2 = -q23Var3.b;
                q23Var5.b = f2;
                float f3 = q23Var4.a;
                q23 q23Var6 = this.e;
                float f4 = f3 - q23Var6.a;
                float f5 = q23Var4.b;
                float f6 = (f4 * f) + ((f5 - q23Var6.b) * f2);
                q23 q23Var7 = this.f;
                float fK = fd1.k(f6, (f * (f3 - q23Var7.a)) + (f2 * (f5 - q23Var7.b)));
                if (fK > this.n) {
                    cVar.a = c.a.EDGE_B;
                    cVar.b = i;
                    cVar.c = fK;
                    return;
                }
                q23 q23Var8 = this.A;
                float f7 = q23Var8.a;
                q23 q23Var9 = this.z;
                float f8 = (f7 * q23Var9.a) + (q23Var8.b * q23Var9.b);
                q23 q23Var10 = this.q;
                if (f8 >= 0.0f) {
                    if (q23.g(q23Var10.n(q23Var8).p(this.m), this.k) >= -0.03490659f) {
                        if (fK > cVar.c) {
                            cVar.a = c.a.EDGE_B;
                            cVar.b = i;
                            cVar.c = fK;
                        }
                    }
                } else if (q23.g(q23Var10.n(q23Var8).p(this.l), this.k) < -0.03490659f) {
                }
                i++;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class e {
        public float a;
        public int b;

        public e() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class f {
        public int a;
        public int b;
        public float g;
        public float i;
        public final q23 c = new q23();
        public final q23 d = new q23();
        public final q23 e = new q23();
        public final q23 f = new q23();
        public final q23 h = new q23();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class g {
        public final q23[] a = new q23[8];
        public final q23[] b = new q23[8];
        public int c;

        public g() {
            int i = 0;
            while (true) {
                q23[] q23VarArr = this.a;
                if (i >= q23VarArr.length) {
                    return;
                }
                q23VarArr[i] = new q23();
                this.b[i] = new q23();
                i++;
            }
        }
    }

    public cw(vx0 vx0Var) {
        this.f = new e();
        this.g = new e();
        this.a = vx0Var;
    }

    public static final int a(b[] bVarArr, b[] bVarArr2, q23 q23Var, float f2, int i) {
        int i2 = 0;
        b bVar = bVarArr2[0];
        b bVar2 = bVarArr2[1];
        q23 q23Var2 = bVar.a;
        q23 q23Var3 = bVar2.a;
        float fG = q23.g(q23Var, q23Var2) - f2;
        float fG2 = q23.g(q23Var, q23Var3) - f2;
        if (fG <= 0.0f) {
            bVarArr[0].a(bVar);
            i2 = 1;
        }
        if (fG2 <= 0.0f) {
            bVarArr[i2].a(bVar2);
            i2++;
        }
        if (fG * fG2 >= 0.0f) {
            return i2;
        }
        float f3 = fG / (fG - fG2);
        b bVar3 = bVarArr[i2];
        q23 q23Var4 = bVar3.a;
        float f4 = q23Var2.a;
        q23Var4.a = f4 + ((q23Var3.a - f4) * f3);
        float f5 = q23Var2.b;
        q23Var4.b = f5 + (f3 * (q23Var3.b - f5));
        o00 o00Var = bVar3.b;
        o00Var.a = (byte) i;
        o00Var.b = bVar.b.b;
        o00Var.c = (byte) o00.a.VERTEX.ordinal();
        bVar3.b.d = (byte) o00.a.FACE.ordinal();
        return i2 + 1;
    }

    public final void b(qb1 qb1Var, lt ltVar, dx2 dx2Var, lt ltVar2, dx2 dx2Var2) {
        qb1Var.e = 0;
        q23 q23Var = ltVar.c;
        q23 q23Var2 = ltVar2.c;
        p42 p42Var = dx2Var.b;
        float f2 = p42Var.b;
        float f3 = q23Var.a;
        float f4 = p42Var.a;
        float f5 = q23Var.b;
        q23 q23Var3 = dx2Var.a;
        float f6 = ((f2 * f3) - (f4 * f5)) + q23Var3.a;
        float f7 = (f4 * f3) + (f2 * f5) + q23Var3.b;
        p42 p42Var2 = dx2Var2.b;
        float f8 = p42Var2.b;
        float f9 = q23Var2.a;
        float f10 = p42Var2.a;
        float f11 = q23Var2.b;
        q23 q23Var4 = dx2Var2.a;
        float f12 = (((f8 * f9) - (f10 * f11)) + q23Var4.a) - f6;
        float f13 = (((f10 * f9) + (f8 * f11)) + q23Var4.b) - f7;
        float f14 = (f12 * f12) + (f13 * f13);
        float f15 = ltVar.b + ltVar2.b;
        if (f14 > f15 * f15) {
            return;
        }
        qb1Var.d = qb1.a.CIRCLES;
        qb1Var.c.n(q23Var);
        qb1Var.b.o();
        qb1Var.e = 1;
        qb1Var.a[0].a.n(q23Var2);
        qb1Var.a[0].d.j();
    }

    public void c(qb1 qb1Var, wa0 wa0Var, dx2 dx2Var, lt ltVar, dx2 dx2Var2) {
        qb1Var.e = 0;
        dx2.b(dx2Var2, ltVar.c, this.e);
        dx2.e(dx2Var, this.e, this.q);
        q23 q23Var = wa0Var.c;
        q23 q23Var2 = wa0Var.d;
        this.r.n(q23Var2).p(q23Var);
        float fG = q23.g(this.r, this.e.n(q23Var2).p(this.q));
        float fG2 = q23.g(this.r, this.e.n(this.q).p(q23Var));
        float f2 = wa0Var.b + ltVar.b;
        o00 o00Var = this.s;
        o00Var.b = (byte) 0;
        o00.a aVar = o00.a.VERTEX;
        o00Var.d = (byte) aVar.ordinal();
        if (fG2 <= 0.0f) {
            x.n(this.q).p(q23Var);
            q23 q23Var3 = x;
            if (q23.g(q23Var3, q23Var3) > f2 * f2) {
                return;
            }
            if (wa0Var.g) {
                this.t.n(q23Var).p(wa0Var.e);
                if (q23.g(this.t, this.e.n(q23Var).p(this.q)) > 0.0f) {
                    return;
                }
            }
            o00 o00Var2 = this.s;
            o00Var2.a = (byte) 0;
            o00Var2.c = (byte) aVar.ordinal();
            qb1Var.e = 1;
            qb1Var.d = qb1.a.CIRCLES;
            qb1Var.b.o();
            qb1Var.c.n(q23Var);
            qb1Var.a[0].d.i(this.s);
            qb1Var.a[0].a.n(ltVar.c);
            return;
        }
        if (fG <= 0.0f) {
            x.n(this.q).p(q23Var2);
            q23 q23Var4 = x;
            if (q23.g(q23Var4, q23Var4) > f2 * f2) {
                return;
            }
            if (wa0Var.h) {
                q23 q23Var5 = wa0Var.f;
                q23 q23Var6 = this.t;
                q23Var6.n(q23Var5).p(q23Var2);
                if (q23.g(q23Var6, this.e.n(this.q).p(q23Var2)) > 0.0f) {
                    return;
                }
            }
            o00 o00Var3 = this.s;
            o00Var3.a = (byte) 1;
            o00Var3.c = (byte) aVar.ordinal();
            qb1Var.e = 1;
            qb1Var.d = qb1.a.CIRCLES;
            qb1Var.b.o();
            qb1Var.c.n(q23Var2);
            qb1Var.a[0].d.i(this.s);
            qb1Var.a[0].a.n(ltVar.c);
            return;
        }
        q23 q23Var7 = this.r;
        float fG3 = q23.g(q23Var7, q23Var7);
        this.u.n(q23Var).j(fG).b(this.e.n(q23Var2).j(fG2));
        this.u.j(1.0f / fG3);
        x.n(this.q).p(this.u);
        q23 q23Var8 = x;
        if (q23.g(q23Var8, q23Var8) > f2 * f2) {
            return;
        }
        q23 q23Var9 = this.v;
        q23 q23Var10 = this.r;
        q23Var9.a = -q23Var10.b;
        q23Var9.b = q23Var10.a;
        if (q23.g(q23Var9, this.e.n(this.q).p(q23Var)) < 0.0f) {
            q23 q23Var11 = this.v;
            q23Var11.m(-q23Var11.a, -q23Var11.b);
        }
        this.v.l();
        o00 o00Var4 = this.s;
        o00Var4.a = (byte) 0;
        o00Var4.c = (byte) o00.a.FACE.ordinal();
        qb1Var.e = 1;
        qb1Var.d = qb1.a.FACE_A;
        qb1Var.b.n(this.v);
        qb1Var.c.n(q23Var);
        qb1Var.a[0].d.i(this.s);
        qb1Var.a[0].a.n(ltVar.c);
    }

    public void d(qb1 qb1Var, wa0 wa0Var, dx2 dx2Var, us1 us1Var, dx2 dx2Var2) {
        this.w.a(qb1Var, wa0Var, dx2Var, us1Var, dx2Var2);
    }

    public final void e(qb1 qb1Var, us1 us1Var, dx2 dx2Var, lt ltVar, dx2 dx2Var2) {
        qb1Var.e = 0;
        q23 q23Var = ltVar.c;
        p42 p42Var = dx2Var2.b;
        p42 p42Var2 = dx2Var.b;
        float f2 = p42Var.b;
        float f3 = q23Var.a;
        float f4 = p42Var.a;
        float f5 = q23Var.b;
        q23 q23Var2 = dx2Var2.a;
        float f6 = ((f2 * f3) - (f4 * f5)) + q23Var2.a;
        float f7 = (f4 * f3) + (f2 * f5) + q23Var2.b;
        q23 q23Var3 = dx2Var.a;
        float f8 = f6 - q23Var3.a;
        float f9 = f7 - q23Var3.b;
        float f10 = p42Var2.b;
        float f11 = p42Var2.a;
        float f12 = (f10 * f8) + (f11 * f9);
        float f13 = ((-f11) * f8) + (f10 * f9);
        float f14 = us1Var.b + ltVar.b;
        int i = us1Var.f;
        q23[] q23VarArr = us1Var.d;
        q23[] q23VarArr2 = us1Var.e;
        float f15 = -3.4028235E38f;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            q23 q23Var4 = q23VarArr[i3];
            float f16 = f12 - q23Var4.a;
            float f17 = f13 - q23Var4.b;
            q23 q23Var5 = q23VarArr2[i3];
            float f18 = (q23Var5.a * f16) + (q23Var5.b * f17);
            if (f18 > f14) {
                return;
            }
            if (f18 > f15) {
                i2 = i3;
                f15 = f18;
            }
        }
        int i4 = i2 + 1;
        if (i4 >= i) {
            i4 = 0;
        }
        q23 q23Var6 = q23VarArr[i2];
        q23 q23Var7 = q23VarArr[i4];
        if (f15 < 1.1920929E-7f) {
            qb1Var.e = 1;
            qb1Var.d = qb1.a.FACE_A;
            q23 q23Var8 = q23VarArr2[i2];
            q23 q23Var9 = qb1Var.b;
            q23Var9.a = q23Var8.a;
            q23Var9.b = q23Var8.b;
            q23 q23Var10 = qb1Var.c;
            q23Var10.a = (q23Var6.a + q23Var7.a) * 0.5f;
            q23Var10.b = (q23Var6.b + q23Var7.b) * 0.5f;
            rb1 rb1Var = qb1Var.a[0];
            q23 q23Var11 = rb1Var.a;
            q23Var11.a = q23Var.a;
            q23Var11.b = q23Var.b;
            rb1Var.d.j();
            return;
        }
        float f19 = q23Var6.a;
        float f20 = q23Var6.b;
        float f21 = q23Var7.a;
        float f22 = q23Var7.b;
        float f23 = ((f12 - f21) * (f19 - f21)) + ((f13 - f22) * (f20 - f22));
        if (((f12 - f19) * (f21 - f19)) + ((f13 - f20) * (f22 - f20)) <= 0.0f) {
            float f24 = f12 - f19;
            float f25 = f13 - f20;
            if ((f24 * f24) + (f25 * f25) > f14 * f14) {
                return;
            }
            qb1Var.e = 1;
            qb1Var.d = qb1.a.FACE_A;
            q23 q23Var12 = qb1Var.b;
            q23Var12.a = f12 - f19;
            q23Var12.b = f13 - f20;
            q23Var12.l();
            qb1Var.c.n(q23Var6);
            qb1Var.a[0].a.n(q23Var);
            qb1Var.a[0].d.j();
            return;
        }
        if (f23 <= 0.0f) {
            float f26 = f12 - f21;
            float f27 = f13 - f22;
            if ((f26 * f26) + (f27 * f27) > f14 * f14) {
                return;
            }
            qb1Var.e = 1;
            qb1Var.d = qb1.a.FACE_A;
            q23 q23Var13 = qb1Var.b;
            q23Var13.a = f12 - f21;
            q23Var13.b = f13 - f22;
            q23Var13.l();
            qb1Var.c.n(q23Var7);
            qb1Var.a[0].a.n(q23Var);
            qb1Var.a[0].d.j();
            return;
        }
        float f28 = (f19 + f21) * 0.5f;
        float f29 = (f20 + f22) * 0.5f;
        q23 q23Var14 = q23VarArr2[i2];
        if (((f12 - f28) * q23Var14.a) + ((f13 - f29) * q23Var14.b) > f14) {
            return;
        }
        qb1Var.e = 1;
        qb1Var.d = qb1.a.FACE_A;
        qb1Var.b.n(q23Var14);
        q23 q23Var15 = qb1Var.c;
        q23Var15.a = f28;
        q23Var15.b = f29;
        qb1Var.a[0].a.n(q23Var);
        qb1Var.a[0].d.j();
    }

    public final void f(qb1 qb1Var, us1 us1Var, dx2 dx2Var, us1 us1Var2, dx2 dx2Var2) {
        int i;
        us1 us1Var3;
        dx2 dx2Var3;
        us1 us1Var4;
        dx2 dx2Var4;
        boolean z;
        cw cwVar = this;
        qb1Var.e = 0;
        float f2 = us1Var.b + us1Var2.b;
        cwVar.i(cwVar.f, us1Var, dx2Var, us1Var2, dx2Var2);
        if (cwVar.f.a > f2) {
            return;
        }
        cwVar.i(cwVar.g, us1Var2, dx2Var2, us1Var, dx2Var);
        e eVar = cwVar.g;
        float f3 = eVar.a;
        if (f3 > f2) {
            return;
        }
        e eVar2 = cwVar.f;
        if (f3 > (eVar2.a * 0.98f) + 0.001f) {
            i = eVar.b;
            qb1Var.d = qb1.a.FACE_B;
            us1Var4 = us1Var;
            dx2Var4 = dx2Var;
            dx2Var3 = dx2Var2;
            z = true;
            us1Var3 = us1Var2;
        } else {
            i = eVar2.b;
            qb1Var.d = qb1.a.FACE_A;
            us1Var3 = us1Var;
            dx2Var3 = dx2Var;
            us1Var4 = us1Var2;
            dx2Var4 = dx2Var2;
            z = false;
        }
        int i2 = i;
        p42 p42Var = dx2Var3.b;
        cwVar.h(cwVar.h, us1Var3, dx2Var3, i2, us1Var4, dx2Var4);
        int i3 = us1Var3.f;
        q23[] q23VarArr = us1Var3.d;
        int i4 = i2 + 1;
        if (i4 >= i3) {
            i4 = 0;
        }
        cwVar.m.n(q23VarArr[i2]);
        cwVar.n.n(q23VarArr[i4]);
        q23 q23Var = cwVar.i;
        q23 q23Var2 = cwVar.n;
        float f4 = q23Var2.a;
        q23 q23Var3 = cwVar.m;
        q23Var.a = f4 - q23Var3.a;
        q23Var.b = q23Var2.b - q23Var3.b;
        q23Var.l();
        q23 q23Var4 = cwVar.j;
        q23 q23Var5 = cwVar.i;
        q23Var4.a = q23Var5.b * 1.0f;
        q23Var4.b = q23Var5.a * (-1.0f);
        q23 q23Var6 = cwVar.k;
        q23 q23Var7 = cwVar.m;
        float f5 = q23Var7.a;
        q23 q23Var8 = cwVar.n;
        q23Var6.a = (f5 + q23Var8.a) * 0.5f;
        q23Var6.b = (q23Var7.b + q23Var8.b) * 0.5f;
        q23 q23Var9 = cwVar.l;
        float f6 = p42Var.b;
        float f7 = q23Var5.a * f6;
        float f8 = p42Var.a;
        float f9 = q23Var5.b;
        float f10 = f7 - (f8 * f9);
        q23Var9.a = f10;
        float f11 = (f8 * q23Var5.a) + (f6 * f9);
        q23Var9.b = f11;
        float f12 = f11 * 1.0f;
        float f13 = f10 * (-1.0f);
        dx2.a(dx2Var3, q23Var7, q23Var7);
        q23 q23Var10 = cwVar.n;
        dx2.a(dx2Var3, q23Var10, q23Var10);
        q23 q23Var11 = cwVar.m;
        float f14 = q23Var11.a;
        float f15 = q23Var11.b;
        float f16 = (f12 * f14) + (f13 * f15);
        q23 q23Var12 = cwVar.l;
        float f17 = q23Var12.a;
        float f18 = q23Var12.b;
        float f19 = (-((f14 * f17) + (f15 * f18))) + f2;
        q23 q23Var13 = cwVar.n;
        float f20 = (f17 * q23Var13.a) + (f18 * q23Var13.b) + f2;
        q23Var12.k();
        int iA = a(cwVar.o, cwVar.h, cwVar.l, f19, i2);
        cwVar.l.k();
        int i5 = 2;
        if (iA >= 2 && a(cwVar.p, cwVar.o, cwVar.l, f20, i4) >= 2) {
            qb1Var.b.n(cwVar.j);
            qb1Var.c.n(cwVar.k);
            int i6 = 0;
            int i7 = 0;
            while (i7 < i5) {
                b bVar = cwVar.p[i7];
                q23 q23Var14 = bVar.a;
                float f21 = q23Var14.a;
                float f22 = q23Var14.b;
                if (((f12 * f21) + (f13 * f22)) - f16 <= f2) {
                    rb1 rb1Var = qb1Var.a[i6];
                    q23 q23Var15 = rb1Var.a;
                    q23 q23Var16 = dx2Var4.a;
                    float f23 = f21 - q23Var16.a;
                    float f24 = f22 - q23Var16.b;
                    p42 p42Var2 = dx2Var4.b;
                    float f25 = p42Var2.b;
                    float f26 = p42Var2.a;
                    q23Var15.a = (f25 * f23) + (f26 * f24);
                    q23Var15.b = ((-f26) * f23) + (f25 * f24);
                    rb1Var.d.i(bVar.b);
                    if (z) {
                        rb1Var.d.d();
                    }
                    i6++;
                }
                i7++;
                i5 = 2;
                cwVar = this;
            }
            qb1Var.e = i6;
        }
    }

    public final float g(us1 us1Var, dx2 dx2Var, int i, us1 us1Var2, dx2 dx2Var2) {
        int i2 = us1Var.f;
        q23[] q23VarArr = us1Var.d;
        q23[] q23VarArr2 = us1Var.e;
        int i3 = us1Var2.f;
        q23[] q23VarArr3 = us1Var2.d;
        p42 p42Var = dx2Var.b;
        p42 p42Var2 = dx2Var2.b;
        q23 q23Var = q23VarArr2[i];
        float f2 = p42Var.b;
        float f3 = q23Var.a;
        float f4 = p42Var.a;
        float f5 = q23Var.b;
        float f6 = (f2 * f3) - (f4 * f5);
        float f7 = (f4 * f3) + (f2 * f5);
        float f8 = p42Var2.b;
        float f9 = p42Var2.a;
        float f10 = (f8 * f6) + (f9 * f7);
        float f11 = ((-f9) * f6) + (f8 * f7);
        float f12 = Float.MAX_VALUE;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            q23 q23Var2 = q23VarArr3[i5];
            float f13 = (q23Var2.a * f10) + (q23Var2.b * f11);
            if (f13 < f12) {
                i4 = i5;
                f12 = f13;
            }
        }
        q23 q23Var3 = q23VarArr[i];
        float f14 = p42Var.b;
        float f15 = q23Var3.a;
        float f16 = p42Var.a;
        float f17 = q23Var3.b;
        q23 q23Var4 = dx2Var.a;
        float f18 = ((f14 * f15) - (f16 * f17)) + q23Var4.a;
        float f19 = (f16 * f15) + (f14 * f17) + q23Var4.b;
        q23 q23Var5 = q23VarArr3[i4];
        float f20 = p42Var2.b;
        float f21 = q23Var5.a;
        float f22 = p42Var2.a;
        float f23 = q23Var5.b;
        q23 q23Var6 = dx2Var2.a;
        return (((((f20 * f21) - (f22 * f23)) + q23Var6.a) - f18) * f6) + (((((f22 * f21) + (f20 * f23)) + q23Var6.b) - f19) * f7);
    }

    public final void h(b[] bVarArr, us1 us1Var, dx2 dx2Var, int i, us1 us1Var2, dx2 dx2Var2) {
        int i2 = us1Var.f;
        q23[] q23VarArr = us1Var.e;
        int i3 = us1Var2.f;
        q23[] q23VarArr2 = us1Var2.d;
        q23[] q23VarArr3 = us1Var2.e;
        b bVar = bVarArr[0];
        b bVar2 = bVarArr[1];
        p42 p42Var = dx2Var.b;
        p42 p42Var2 = dx2Var2.b;
        q23 q23Var = q23VarArr[i];
        float f2 = p42Var.b;
        float f3 = q23Var.a;
        float f4 = p42Var.a;
        float f5 = q23Var.b;
        float f6 = (f2 * f3) - (f4 * f5);
        float f7 = (f4 * f3) + (f2 * f5);
        float f8 = p42Var2.b;
        float f9 = p42Var2.a;
        float f10 = (f8 * f6) + (f9 * f7);
        float f11 = ((-f9) * f6) + (f8 * f7);
        float f12 = Float.MAX_VALUE;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            q23 q23Var2 = q23VarArr3[i5];
            float f13 = (q23Var2.a * f10) + (q23Var2.b * f11);
            if (f13 < f12) {
                i4 = i5;
                f12 = f13;
            }
        }
        int i6 = i4 + 1;
        int i7 = i6 < i3 ? i6 : 0;
        q23 q23Var3 = q23VarArr2[i4];
        q23 q23Var4 = bVar.a;
        float f14 = p42Var2.b;
        float f15 = q23Var3.a * f14;
        float f16 = p42Var2.a;
        float f17 = q23Var3.b;
        q23 q23Var5 = dx2Var2.a;
        q23Var4.a = (f15 - (f16 * f17)) + q23Var5.a;
        q23Var4.b = (f16 * q23Var3.a) + (f14 * f17) + q23Var5.b;
        o00 o00Var = bVar.b;
        byte b2 = (byte) i;
        o00Var.a = b2;
        o00Var.b = (byte) i4;
        o00.a aVar = o00.a.FACE;
        o00Var.c = (byte) aVar.ordinal();
        o00 o00Var2 = bVar.b;
        o00.a aVar2 = o00.a.VERTEX;
        o00Var2.d = (byte) aVar2.ordinal();
        q23 q23Var6 = q23VarArr2[i7];
        q23 q23Var7 = bVar2.a;
        float f18 = p42Var2.b;
        float f19 = q23Var6.a * f18;
        float f20 = p42Var2.a;
        float f21 = q23Var6.b;
        q23 q23Var8 = dx2Var2.a;
        q23Var7.a = (f19 - (f20 * f21)) + q23Var8.a;
        q23Var7.b = (f20 * q23Var6.a) + (f18 * f21) + q23Var8.b;
        o00 o00Var3 = bVar2.b;
        o00Var3.a = b2;
        o00Var3.b = (byte) i7;
        o00Var3.c = (byte) aVar.ordinal();
        bVar2.b.d = (byte) aVar2.ordinal();
    }

    public final void i(e eVar, us1 us1Var, dx2 dx2Var, us1 us1Var2, dx2 dx2Var2) {
        int i;
        cw cwVar;
        us1 us1Var3;
        dx2 dx2Var3;
        us1 us1Var4;
        dx2 dx2Var4;
        char c2;
        int i2;
        int i3 = us1Var.f;
        q23[] q23VarArr = us1Var.e;
        q23 q23Var = us1Var.c;
        q23 q23Var2 = us1Var2.c;
        p42 p42Var = dx2Var2.b;
        p42 p42Var2 = dx2Var.b;
        float f2 = p42Var.b;
        float f3 = q23Var2.a;
        float f4 = p42Var.a;
        float f5 = q23Var2.b;
        q23 q23Var3 = dx2Var2.a;
        float f6 = ((f2 * f3) - (f4 * f5)) + q23Var3.a;
        float f7 = (f4 * f3) + (f2 * f5) + q23Var3.b;
        float f8 = p42Var2.b;
        float f9 = q23Var.a;
        float f10 = p42Var2.a;
        float f11 = q23Var.b;
        q23 q23Var4 = dx2Var.a;
        float f12 = f6 - (((f8 * f9) - (f10 * f11)) + q23Var4.a);
        float f13 = f7 - (((f9 * f10) + (f11 * f8)) + q23Var4.b);
        float f14 = (f10 * f13) + (f8 * f12);
        float f15 = ((-f10) * f12) + (f8 * f13);
        float f16 = -3.4028235E38f;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            q23 q23Var5 = q23VarArr[i5];
            float f17 = (q23Var5.a * f14) + (q23Var5.b * f15);
            if (f17 > f16) {
                i4 = i5;
                f16 = f17;
            }
        }
        float fG = g(us1Var, dx2Var, i4, us1Var2, dx2Var2);
        int i6 = i4 - 1;
        if (i6 < 0) {
            i6 = i3 - 1;
        }
        int i7 = i6;
        float fG2 = g(us1Var, dx2Var, i7, us1Var2, dx2Var2);
        int i8 = i7;
        int i9 = i4 + 1;
        if (i9 < i3) {
            i = i9;
            us1Var3 = us1Var;
            dx2Var3 = dx2Var;
            us1Var4 = us1Var2;
            dx2Var4 = dx2Var2;
            cwVar = this;
        } else {
            i = 0;
            cwVar = this;
            us1Var3 = us1Var;
            dx2Var3 = dx2Var;
            us1Var4 = us1Var2;
            dx2Var4 = dx2Var2;
        }
        float fG3 = cwVar.g(us1Var3, dx2Var3, i, us1Var4, dx2Var4);
        int i10 = i;
        if (fG2 > fG && fG2 > fG3) {
            c2 = '\uffff';
        } else if (fG3 <= fG) {
            eVar.b = i4;
            eVar.a = fG;
            return;
        } else {
            i8 = i10;
            c2 = 1;
            fG2 = fG3;
        }
        while (true) {
            if (c2 != '\uffff') {
                i2 = i8 + 1;
                if (i2 >= i3) {
                    i2 = 0;
                }
            } else {
                i2 = i8 - 1;
                if (i2 < 0) {
                    i2 = i3 - 1;
                }
            }
            int i11 = i2;
            float fG4 = g(us1Var, dx2Var, i11, us1Var2, dx2Var2);
            if (fG4 <= fG2) {
                eVar.b = i8;
                eVar.a = fG2;
                return;
            } else {
                i8 = i11;
                fG2 = fG4;
            }
        }
    }

    public final boolean j(ck2 ck2Var, int i, ck2 ck2Var2, int i2, dx2 dx2Var, dx2 dx2Var2) {
        this.b.a.c(ck2Var, i);
        this.b.b.c(ck2Var2, i2);
        this.b.c.f(dx2Var);
        this.b.d.f(dx2Var2);
        this.b.e = true;
        this.c.b = 0;
        this.a.n().a(this.d, this.c, this.b);
        return this.d.c < 1.1920929E-6f;
    }
}
