package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class x02 extends i32 {
    public final String d;
    public final long e;
    public final xn f;

    public x02(String str, long j, xn xnVar) {
        xnVar.getClass();
        this.d = str;
        this.e = j;
        this.f = xnVar;
    }

    @Override // defpackage.i32
    public long contentLength() {
        return this.e;
    }

    @Override // defpackage.i32
    public nd1 contentType() {
        String str = this.d;
        if (str == null) {
            return null;
        }
        return nd1.e.b(str);
    }

    @Override // defpackage.i32
    public xn source() {
        return this.f;
    }
}
