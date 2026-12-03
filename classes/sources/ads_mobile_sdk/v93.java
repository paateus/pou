package ads_mobile_sdk;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import defpackage.q94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v93 {
    public static final v93 d;
    public final boolean a;
    public final ImmutableList b;
    public final ImmutableList c;

    static {
        ImmutableList.Builder builderQ = ImmutableList.q();
        ImmutableList.Builder builderQ2 = ImmutableList.q();
        Preconditions.y(true, "A SourcePolicy can only set internal() or external() once.");
        Boolean bool = Boolean.FALSE;
        Preconditions.s(bool, "Must call internal() or external() when building a SourcePolicy.");
        d = new v93(false, builderQ.k(), builderQ2.k());
        ImmutableList.Builder builderQ3 = ImmutableList.q();
        ImmutableList.Builder builderQ4 = ImmutableList.q();
        Preconditions.y(true, "A SourcePolicy can only set internal() or external() once.");
        q94 q94Var = new q94();
        Preconditions.s(bool, "Must call internal() or external() before appending rules.");
        builderQ3.a(q94Var);
        Preconditions.s(bool, "Must call internal() or external() when building a SourcePolicy.");
        builderQ3.k();
        builderQ4.k();
        ImmutableList.Builder builderQ5 = ImmutableList.q();
        ImmutableList.Builder builderQ6 = ImmutableList.q();
        Preconditions.y(true, "A SourcePolicy can only set internal() or external() once.");
        Preconditions.s(Boolean.TRUE, "Must call internal() or external() when building a SourcePolicy.");
        builderQ5.k();
        builderQ6.k();
    }

    public v93(boolean z, ImmutableList immutableList, ImmutableList immutableList2) {
        this.a = z;
        this.b = immutableList;
        this.c = immutableList2;
    }
}
