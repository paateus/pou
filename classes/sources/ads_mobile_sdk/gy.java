package ads_mobile_sdk;

import com.google.common.collect.ImmutableList;
import defpackage.no3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gy {
    public static final no3 b;
    public static final gy c;
    public static final gy d;
    public static final gy e;
    public static final gy f;
    public static final gy g;
    public static final gy h;
    public static final gy i;
    public static final /* synthetic */ gy[] j;
    public final ImmutableList a;

    static {
        ImmutableList immutableListD = ImmutableList.D(10, 9);
        immutableListD.getClass();
        gy gyVar = new gy("TOP_LEFT", 0, immutableListD);
        c = gyVar;
        ImmutableList immutableListD2 = ImmutableList.D(10, 14);
        immutableListD2.getClass();
        gy gyVar2 = new gy("TOP_CENTER", 1, immutableListD2);
        d = gyVar2;
        ImmutableList immutableListD3 = ImmutableList.D(10, 11);
        immutableListD3.getClass();
        gy gyVar3 = new gy("TOP_RIGHT", 2, immutableListD3);
        e = gyVar3;
        ImmutableList immutableListC = ImmutableList.C(13);
        immutableListC.getClass();
        gy gyVar4 = new gy("CENTER", 3, immutableListC);
        f = gyVar4;
        ImmutableList immutableListD4 = ImmutableList.D(12, 9);
        immutableListD4.getClass();
        gy gyVar5 = new gy("BOTTOM_LEFT", 4, immutableListD4);
        g = gyVar5;
        ImmutableList immutableListD5 = ImmutableList.D(12, 14);
        immutableListD5.getClass();
        gy gyVar6 = new gy("BOTTOM_CENTER", 5, immutableListD5);
        h = gyVar6;
        ImmutableList immutableListD6 = ImmutableList.D(12, 11);
        immutableListD6.getClass();
        gy gyVar7 = new gy("BOTTOM_RIGHT", 6, immutableListD6);
        i = gyVar7;
        gy[] gyVarArr = {gyVar, gyVar2, gyVar3, gyVar4, gyVar5, gyVar6, gyVar7};
        j = gyVarArr;
        jc0.a(gyVarArr);
        b = new no3();
    }

    public gy(String str, int i2, ImmutableList immutableList) {
        this.a = immutableList;
    }

    public static gy[] values() {
        return (gy[]) j.clone();
    }
}
