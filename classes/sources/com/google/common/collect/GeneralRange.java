package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class GeneralRange<T> implements Serializable {
    public final Comparator a;
    public final boolean b;
    public final Object c;
    public final BoundType d;
    public final boolean e;
    public final Object f;
    public final BoundType g;

    /* JADX WARN: Multi-variable type inference failed */
    public GeneralRange(Comparator comparator, boolean z, Object obj, BoundType boundType, boolean z2, Object obj2, BoundType boundType2) {
        this.a = (Comparator) Preconditions.r(comparator);
        this.b = z;
        this.e = z2;
        this.c = obj;
        this.d = (BoundType) Preconditions.r(boundType);
        this.f = obj2;
        this.g = (BoundType) Preconditions.r(boundType2);
        if (z) {
            comparator.compare(NullnessCasts.a(obj), NullnessCasts.a(obj));
        }
        if (z2) {
            comparator.compare(NullnessCasts.a(obj2), NullnessCasts.a(obj2));
        }
        if (z && z2) {
            int iCompare = comparator.compare(NullnessCasts.a(obj), NullnessCasts.a(obj2));
            Preconditions.m(iCompare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", obj, obj2);
            if (iCompare == 0) {
                BoundType boundType3 = BoundType.OPEN;
                Preconditions.d((boundType == boundType3 && boundType2 == boundType3) ? false : true);
            }
        }
    }

    public static GeneralRange a(Comparator comparator) {
        BoundType boundType = BoundType.OPEN;
        return new GeneralRange(comparator, false, null, boundType, false, null, boundType);
    }

    public static GeneralRange d(Comparator comparator, Object obj, BoundType boundType) {
        return new GeneralRange(comparator, true, obj, boundType, false, null, BoundType.OPEN);
    }

    public static GeneralRange n(Comparator comparator, Object obj, BoundType boundType) {
        return new GeneralRange(comparator, false, null, BoundType.OPEN, true, obj, boundType);
    }

    public Comparator b() {
        return this.a;
    }

    public boolean c(Object obj) {
        return (m(obj) || l(obj)) ? false : true;
    }

    public BoundType e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GeneralRange) {
            GeneralRange generalRange = (GeneralRange) obj;
            if (this.a.equals(generalRange.a) && this.b == generalRange.b && this.e == generalRange.e && e().equals(generalRange.e()) && g().equals(generalRange.g()) && Objects.a(f(), generalRange.f()) && Objects.a(h(), generalRange.h())) {
                return true;
            }
        }
        return false;
    }

    public Object f() {
        return this.c;
    }

    public BoundType g() {
        return this.g;
    }

    public Object h() {
        return this.f;
    }

    public int hashCode() {
        return Objects.b(this.a, f(), e(), h(), g());
    }

    public boolean i() {
        return this.b;
    }

    public boolean j() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeneralRange k(GeneralRange generalRange) {
        int iCompare;
        int iCompare2;
        Object obj;
        int iCompare3;
        BoundType boundType;
        Preconditions.r(generalRange);
        Preconditions.d(this.a.equals(generalRange.a));
        boolean z = this.b;
        Object objF = f();
        BoundType boundTypeE = e();
        if (!i()) {
            z = generalRange.b;
            objF = generalRange.f();
            boundTypeE = generalRange.e();
        } else if (generalRange.i() && ((iCompare = this.a.compare(f(), generalRange.f())) < 0 || (iCompare == 0 && generalRange.e() == BoundType.OPEN))) {
            objF = generalRange.f();
            boundTypeE = generalRange.e();
        }
        boolean z2 = z;
        boolean z3 = this.e;
        Object objH = h();
        BoundType boundTypeG = g();
        if (!j()) {
            z3 = generalRange.e;
            objH = generalRange.h();
            boundTypeG = generalRange.g();
        } else if (generalRange.j() && ((iCompare2 = this.a.compare(h(), generalRange.h())) > 0 || (iCompare2 == 0 && generalRange.g() == BoundType.OPEN))) {
            objH = generalRange.h();
            boundTypeG = generalRange.g();
        }
        boolean z4 = z3;
        Object obj2 = objH;
        if (z2 && z4 && ((iCompare3 = this.a.compare(objF, obj2)) > 0 || (iCompare3 == 0 && boundTypeE == (boundType = BoundType.OPEN) && boundTypeG == boundType))) {
            boundTypeE = BoundType.OPEN;
            boundTypeG = BoundType.CLOSED;
            obj = obj2;
        } else {
            obj = objF;
        }
        return new GeneralRange(this.a, z2, obj, boundTypeE, z4, obj2, boundTypeG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean l(Object obj) {
        if (!j()) {
            return false;
        }
        int iCompare = this.a.compare(obj, NullnessCasts.a(h()));
        return ((iCompare == 0) & (g() == BoundType.OPEN)) | (iCompare > 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m(Object obj) {
        if (!i()) {
            return false;
        }
        int iCompare = this.a.compare(obj, NullnessCasts.a(f()));
        return ((iCompare == 0) & (e() == BoundType.OPEN)) | (iCompare < 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(":");
        BoundType boundType = this.d;
        BoundType boundType2 = BoundType.CLOSED;
        sb.append(boundType == boundType2 ? '[' : '(');
        sb.append(this.b ? this.c : "-\u221e");
        sb.append(',');
        sb.append(this.e ? this.f : "\u221e");
        sb.append(this.g == boundType2 ? ']' : ')');
        return sb.toString();
    }
}
