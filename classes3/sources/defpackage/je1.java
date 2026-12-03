package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class je1 extends pq {
    public je1() {
        super(3);
    }

    @Override // defpackage.pq
    public int A() {
        return 10;
    }

    @Override // defpackage.pq
    public float C() {
        return -18.0f;
    }

    @Override // defpackage.pq
    public float D() {
        return -117.0f;
    }

    @Override // defpackage.pq
    public float E() {
        return C() - 70.0f;
    }

    @Override // defpackage.pq
    public float F() {
        return D();
    }

    @Override // defpackage.pq
    public float G(h2 h2Var) {
        return Math.min(h2Var.l.d(), z()) + 0.5f;
    }

    @Override // defpackage.pq
    public float H(h2 h2Var) {
        return (Math.min(h2Var.k.d(), y()) * 30) + 150;
    }

    @Override // defpackage.pq
    public int I(int i) {
        return (i * 20) + 50;
    }

    @Override // defpackage.pq
    public float J(h2 h2Var) {
        return (Math.min(h2Var.m.d(), A()) * 0.5f) + 1.0f;
    }

    @Override // defpackage.pq
    public int K(int i) {
        return (i * 20) + 50;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        return 2499;
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        return 30;
    }

    @Override // defpackage.pq
    public float n() {
        return 32.0f;
    }

    @Override // defpackage.pq
    public float o() {
        return -122.0f;
    }

    @Override // defpackage.pq
    public ArrayList q(float f) {
        ArrayList arrayList = new ArrayList(8);
        float f2 = 0.6f * f;
        arrayList.add(new q23((-2.4f) * f, f2));
        arrayList.add(new q23(2.1f * f, f2));
        float f3 = 1.05f * f;
        arrayList.add(new q23(2.8f * f, f3));
        arrayList.add(new q23(0.7f * f, 2.2f * f));
        arrayList.add(new q23((-2.6f) * f, 1.7f * f));
        arrayList.add(new q23(f * (-2.8f), f3));
        return arrayList;
    }

    @Override // defpackage.pq
    public float r() {
        return 16.0f;
    }

    @Override // defpackage.pq
    public int s() {
        return 18;
    }

    @Override // defpackage.pq
    public int t() {
        return 18;
    }

    @Override // defpackage.pq
    public int v(int i) {
        return (i * 20) + 50;
    }

    @Override // defpackage.pq
    public float w() {
        return 32.0f;
    }

    @Override // defpackage.pq
    public float x() {
        return 112.0f;
    }

    @Override // defpackage.pq
    public int y() {
        return 10;
    }

    @Override // defpackage.pq
    public int z() {
        return 10;
    }
}
