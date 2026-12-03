package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class en1 extends x implements RandomAccess {
    public static final a d = new a(null);
    public final uo[] b;
    public final int[] c;

    public en1(uo[] uoVarArr, int[] iArr) {
        this.b = uoVarArr;
        this.c = iArr;
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof uo) {
            return e((uo) obj);
        }
        return false;
    }

    public int d() {
        return this.b.length;
    }

    public /* bridge */ boolean e(uo uoVar) {
        return super/*e*/.contains(uoVar);
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public uo get(int i) {
        return this.b[i];
    }

    public final uo[] g() {
        return this.b;
    }

    public final int[] h() {
        return this.c;
    }

    public /* bridge */ int i(uo uoVar) {
        return super.indexOf(uoVar);
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof uo) {
            return i((uo) obj);
        }
        return -1;
    }

    public /* bridge */ int k(uo uoVar) {
        return super.lastIndexOf(uoVar);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof uo) {
            return k((uo) obj);
        }
        return -1;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public static /* synthetic */ void b(a aVar, long j, pn pnVar, int i, List list, int i2, int i3, List list2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                j = 0;
            }
            aVar.a(j, pnVar, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        public final void a(long j, pn pnVar, int i, List list, int i2, int i3, List list2) {
            int i4;
            int i5;
            long j2;
            int i6;
            long j3;
            int i7 = i;
            if (i2 >= i3) {
                kn.a("Failed requirement.");
                return;
            }
            for (int i8 = i2; i8 < i3; i8++) {
                if (((uo) list.get(i8)).B() < i7) {
                    kn.a("Failed requirement.");
                    return;
                }
            }
            uo uoVar = (uo) list.get(i2);
            uo uoVar2 = (uo) list.get(i3 - 1);
            char c = '\uffff';
            if (i7 == uoVar.B()) {
                int iIntValue = ((Number) list2.get(i2)).intValue();
                int i9 = i2 + 1;
                uo uoVar3 = (uo) list.get(i9);
                i4 = i9;
                i5 = iIntValue;
                uoVar = uoVar3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            long j4 = 2;
            if (uoVar.j(i7) == uoVar2.j(i7)) {
                int iMin = Math.min(uoVar.B(), uoVar2.B());
                int i10 = 0;
                int i11 = i7;
                while (true) {
                    char c2 = c;
                    if (i11 >= iMin) {
                        j2 = j4;
                        break;
                    }
                    j2 = j4;
                    if (uoVar.j(i11) != uoVar2.j(i11)) {
                        break;
                    }
                    i10++;
                    i11++;
                    c = c2;
                    j4 = j2;
                }
                long jC = j + c(pnVar) + j2 + i10 + 1;
                pnVar.writeInt(-i10);
                pnVar.writeInt(i5);
                int i12 = i7 + i10;
                while (i7 < i12) {
                    pnVar.writeInt(uoVar.j(i7) & 255);
                    i7++;
                }
                if (i4 + 1 == i3) {
                    if (i12 == ((uo) list.get(i4)).B()) {
                        pnVar.writeInt(((Number) list2.get(i4)).intValue());
                        return;
                    } else {
                        t72.a("Check failed.");
                        return;
                    }
                }
                pn pnVar2 = new pn();
                pnVar.writeInt(((int) (c(pnVar2) + jC)) * (-1));
                a(jC, pnVar2, i12, list, i4, i3, list2);
                pnVar.R(pnVar2);
                return;
            }
            int i13 = 1;
            for (int i14 = i4 + 1; i14 < i3; i14++) {
                if (((uo) list.get(i14 - 1)).j(i7) != ((uo) list.get(i14)).j(i7)) {
                    i13++;
                }
            }
            long jC2 = j + c(pnVar) + 2 + (i13 * 2);
            pnVar.writeInt(i13);
            pnVar.writeInt(i5);
            for (int i15 = i4; i15 < i3; i15++) {
                byte bJ = ((uo) list.get(i15)).j(i7);
                if (i15 == i4 || bJ != ((uo) list.get(i15 - 1)).j(i7)) {
                    pnVar.writeInt(bJ & 255);
                }
            }
            pn pnVar3 = new pn();
            while (i4 < i3) {
                byte bJ2 = ((uo) list.get(i4)).j(i7);
                int i16 = i4 + 1;
                int i17 = i16;
                while (true) {
                    if (i17 >= i3) {
                        i6 = i3;
                        break;
                    } else {
                        if (bJ2 != ((uo) list.get(i17)).j(i7)) {
                            i6 = i17;
                            break;
                        }
                        i17++;
                    }
                }
                if (i16 == i6 && i7 + 1 == ((uo) list.get(i4)).B()) {
                    pnVar.writeInt(((Number) list2.get(i4)).intValue());
                    j3 = jC2;
                } else {
                    pnVar.writeInt(((int) (c(pnVar3) + jC2)) * (-1));
                    j3 = jC2;
                    a(j3, pnVar3, i7 + 1, list, i4, i6, list2);
                }
                jC2 = j3;
                i4 = i6;
            }
            pnVar.R(pnVar3);
        }

        public final long c(pn pnVar) {
            return pnVar.size() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x00c1, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final en1 d(uo... uoVarArr) {
            uoVarArr.getClass();
            d50 d50Var = null;
            int i = 0;
            if (uoVarArr.length == 0) {
                return new en1(new uo[0], new int[]{0, -1}, d50Var);
            }
            List listM0 = oj.m0(uoVarArr);
            xv.z(listM0);
            ArrayList arrayList = new ArrayList(uoVarArr.length);
            for (uo uoVar : uoVarArr) {
                arrayList.add(-1);
            }
            Object[] array = arrayList.toArray(new Integer[0]);
            if (array == null) {
                vo.a("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                return null;
            }
            Integer[] numArr = (Integer[]) array;
            List listR = tv.r(Arrays.copyOf(numArr, numArr.length));
            int length = uoVarArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                listR.set(tv.k(listM0, uoVarArr[i2], 0, 0, 6, (Object) null), Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (((uo) listM0.get(0)).B() <= 0) {
                kn.a("the empty byte string is not a supported option");
                return null;
            }
            int i4 = 0;
            while (i4 < listM0.size()) {
                uo uoVar2 = (uo) listM0.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < listM0.size()) {
                    uo uoVar3 = (uo) listM0.get(i6);
                    if (uoVar3.C(uoVar2)) {
                        if (uoVar3.B() == uoVar2.B()) {
                            dn1.a("duplicate option: ", uoVar3);
                            return null;
                        }
                        if (((Number) listR.get(i6)).intValue() > ((Number) listR.get(i4)).intValue()) {
                            listM0.remove(i6);
                            listR.remove(i6);
                        } else {
                            i6++;
                        }
                    }
                }
                i4 = i5;
            }
            pn pnVar = new pn();
            b(this, 0L, pnVar, 0, listM0, 0, 0, listR, 53, null);
            int[] iArr = new int[(int) c(pnVar)];
            while (!pnVar.K()) {
                iArr[i] = pnVar.readInt();
                i++;
            }
            return new en1((uo[]) Arrays.copyOf(uoVarArr, uoVarArr.length), iArr, d50Var);
        }

        public a() {
        }
    }

    public /* synthetic */ en1(uo[] uoVarArr, int[] iArr, d50 d50Var) {
        this(uoVarArr, iArr);
    }
}
