package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class f31 extends j {
    public final p a;
    public final u92 b;

    public f31(p pVar, v21 v21Var) {
        pVar.getClass();
        v21Var.getClass();
        this.a = pVar;
        this.b = v21Var.a();
    }

    @Override // defpackage.j, defpackage.w40
    public byte A() {
        p pVar = this.a;
        String strS = pVar.s();
        try {
            return a03.a(strS);
        } catch (IllegalArgumentException unused) {
            p.y(pVar, "Failed to parse type 'UByte' for input '" + strS + '\'', 0, null, 6, null);
            jb4.a();
            return (byte) 0;
        }
    }

    @Override // defpackage.j, defpackage.w40
    public short E() {
        p pVar = this.a;
        String strS = pVar.s();
        try {
            return a03.j(strS);
        } catch (IllegalArgumentException unused) {
            p.y(pVar, "Failed to parse type 'UShort' for input '" + strS + '\'', 0, null, 6, null);
            jb4.a();
            return (short) 0;
        }
    }

    @Override // defpackage.w40, defpackage.xx
    public u92 a() {
        return this.b;
    }

    @Override // defpackage.xx
    public int i(y82 y82Var) {
        y82Var.getClass();
        throw new IllegalStateException("unsupported");
    }

    @Override // defpackage.j, defpackage.w40
    public int m() {
        p pVar = this.a;
        String strS = pVar.s();
        try {
            return a03.d(strS);
        } catch (IllegalArgumentException unused) {
            p.y(pVar, "Failed to parse type 'UInt' for input '" + strS + '\'', 0, null, 6, null);
            jb4.a();
            return 0;
        }
    }

    @Override // defpackage.j, defpackage.w40
    public long w() {
        p pVar = this.a;
        String strS = pVar.s();
        try {
            return a03.g(strS);
        } catch (IllegalArgumentException unused) {
            p.y(pVar, "Failed to parse type 'ULong' for input '" + strS + '\'', 0, null, 6, null);
            jb4.a();
            return 0L;
        }
    }
}
