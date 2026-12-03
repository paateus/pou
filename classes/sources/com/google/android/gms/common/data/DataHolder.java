package com.google.android.gms.common.data;

import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new zaf();
    public static final Builder p = new zab(new String[0], null);
    public final int f;
    public final String[] g;
    public Bundle h;
    public final CursorWindow[] i;
    public final int j;
    public final Bundle k;
    public int[] l;
    public int m;
    public boolean n = false;
    public boolean o = true;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public final String[] a;
        public final ArrayList b = new ArrayList();
        public final HashMap c = new HashMap();
    }

    public DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.f = i;
        this.g = strArr;
        this.i = cursorWindowArr;
        this.j = i2;
        this.k = bundle;
    }

    public byte[] b(String str, int i, int i2) {
        l(str, i);
        return this.i[i2].getBlob(i, this.h.getInt(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.n) {
                    this.n = true;
                    int i = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.i;
                        if (i >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i].close();
                        i++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bundle f() {
        return this.k;
    }

    public final void finalize() throws Throwable {
        try {
            if (this.o && this.i.length > 0 && !isClosed()) {
                close();
                Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");
            }
        } finally {
            super.finalize();
        }
    }

    public int g() {
        return this.j;
    }

    public int getCount() {
        return this.m;
    }

    public String h(String str, int i, int i2) {
        l(str, i);
        return this.i[i2].getString(i, this.h.getInt(str));
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.n;
        }
        return z;
    }

    public int j(int i) {
        int length;
        int i2 = 0;
        Preconditions.l(i >= 0 && i < this.m);
        while (true) {
            int[] iArr = this.l;
            length = iArr.length;
            if (i2 >= length) {
                break;
            }
            if (i < iArr[i2]) {
                i2--;
                break;
            }
            i2++;
        }
        return i2 == length ? i2 - 1 : i2;
    }

    public final void k() {
        this.h = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.g;
            if (i2 >= strArr.length) {
                break;
            }
            this.h.putInt(strArr[i2], i2);
            i2++;
        }
        this.l = new int[this.i.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.i;
            if (i >= cursorWindowArr.length) {
                this.m = numRows;
                return;
            }
            this.l[i] = numRows;
            numRows += this.i[i].getNumRows() - (numRows - cursorWindowArr[i].getStartPosition());
            i++;
        }
    }

    public final void l(String str, int i) {
        Bundle bundle = this.h;
        if (bundle == null || !bundle.containsKey(str)) {
            kn.a("No such column: ".concat(String.valueOf(str)));
        } else if (isClosed()) {
            kn.a("Buffer is closed.");
        } else if (i < 0 || i >= this.m) {
            throw new CursorIndexOutOfBoundsException(i, this.m);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String[] strArr = this.g;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.r(parcel, 1, strArr, false);
        SafeParcelWriter.t(parcel, 2, this.i, i, false);
        SafeParcelWriter.i(parcel, 3, g());
        SafeParcelWriter.d(parcel, 4, f(), false);
        SafeParcelWriter.i(parcel, 1000, this.f);
        SafeParcelWriter.b(parcel, iA);
        if ((i & 1) != 0) {
            close();
        }
    }
}
