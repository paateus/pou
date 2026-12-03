package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new zao();
    public final int f;
    public final HashMap g;
    public final String h;

    public zan(int i, ArrayList arrayList, String str) {
        this.f = i;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zal zalVar = (zal) arrayList.get(i2);
            String str2 = zalVar.g;
            HashMap map2 = new HashMap();
            int size2 = ((ArrayList) Preconditions.i(zalVar.h)).size();
            for (int i3 = 0; i3 < size2; i3++) {
                zam zamVar = (zam) zalVar.h.get(i3);
                map2.put(zamVar.g, zamVar.h);
            }
            map.put(str2, map2);
        }
        this.g = map;
        this.h = (String) Preconditions.i(str);
        h();
    }

    public final String f() {
        return this.h;
    }

    public final Map g(String str) {
        return (Map) this.g.get(str);
    }

    public final void h() {
        Iterator it = this.g.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.g.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it2.next())).m(this);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.g.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map = (Map) this.g.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f);
        ArrayList arrayList = new ArrayList();
        for (String str : this.g.keySet()) {
            arrayList.add(new zal(str, (Map) this.g.get(str)));
        }
        SafeParcelWriter.u(parcel, 2, arrayList, false);
        SafeParcelWriter.q(parcel, 3, this.h, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
