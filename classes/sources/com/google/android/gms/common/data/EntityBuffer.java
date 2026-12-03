package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import defpackage.mg3;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class EntityBuffer<T> extends AbstractDataBuffer<T> {
    public boolean b;
    public ArrayList c;

    public String c() {
        return null;
    }

    public abstract Object e(int i, int i2);

    public abstract String f();

    public final int g(int i) {
        if (i >= 0 && i < this.c.size()) {
            return ((Integer) this.c.get(i)).intValue();
        }
        mg3.a("Position ", i, " is out of bounds for this buffer");
        return 0;
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public final Object get(int i) {
        int iIntValue;
        int iIntValue2;
        h();
        int iG = g(i);
        int i2 = 0;
        if (i >= 0 && i != this.c.size()) {
            if (i == this.c.size() - 1) {
                iIntValue = ((DataHolder) Preconditions.i(this.a)).getCount();
                iIntValue2 = ((Integer) this.c.get(i)).intValue();
            } else {
                iIntValue = ((Integer) this.c.get(i + 1)).intValue();
                iIntValue2 = ((Integer) this.c.get(i)).intValue();
            }
            int i3 = iIntValue - iIntValue2;
            if (i3 == 1) {
                int iG2 = g(i);
                int iJ = ((DataHolder) Preconditions.i(this.a)).j(iG2);
                String strC = c();
                if (strC == null || this.a.h(strC, iG2, iJ) != null) {
                    i2 = 1;
                }
            } else {
                i2 = i3;
            }
        }
        return e(iG, i2);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public int getCount() {
        h();
        return this.c.size();
    }

    public final void h() {
        synchronized (this) {
            try {
                if (!this.b) {
                    int count = ((DataHolder) Preconditions.i(this.a)).getCount();
                    ArrayList arrayList = new ArrayList();
                    this.c = arrayList;
                    if (count > 0) {
                        arrayList.add(0);
                        String strF = f();
                        String strH = this.a.h(strF, 0, this.a.j(0));
                        for (int i = 1; i < count; i++) {
                            int iJ = this.a.j(i);
                            String strH2 = this.a.h(strF, i, iJ);
                            if (strH2 == null) {
                                throw new NullPointerException("Missing value for markerColumn: " + strF + ", at row: " + i + ", for window: " + iJ);
                            }
                            if (!strH2.equals(strH)) {
                                this.c.add(Integer.valueOf(i));
                                strH = strH2;
                            }
                        }
                    }
                    this.b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
