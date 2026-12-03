package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.HashAccumulator;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements Api.ApiOptions.Optional, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;
    public static final GoogleSignInOptions q;
    public static final GoogleSignInOptions r;
    public static final Scope s = new Scope("profile");
    public static final Scope t = new Scope("email");
    public static final Scope u = new Scope("openid");
    public static final Scope v;
    public static final Scope w;
    public static final Comparator x;
    public final int f;
    public final ArrayList g;
    public Account h;
    public boolean i;
    public final boolean j;
    public final boolean k;
    public String l;
    public String m;
    public ArrayList n;
    public String o;
    public Map p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public boolean b;
        public boolean c;
        public boolean d;
        public String e;
        public Account f;
        public String g;
        public String i;
        public Set a = new HashSet();
        public Map h = new HashMap();

        public GoogleSignInOptions a() {
            if (this.a.contains(GoogleSignInOptions.w)) {
                Set set = this.a;
                Scope scope = GoogleSignInOptions.v;
                if (set.contains(scope)) {
                    this.a.remove(scope);
                }
            }
            if (this.d && (this.f == null || !this.a.isEmpty())) {
                b();
            }
            return new GoogleSignInOptions(new ArrayList(this.a), this.f, this.d, this.b, this.c, this.e, this.g, this.h, this.i);
        }

        public Builder b() {
            this.a.add(GoogleSignInOptions.u);
            return this;
        }

        public Builder c() {
            this.a.add(GoogleSignInOptions.s);
            return this;
        }

        public Builder d(Scope scope, Scope... scopeArr) {
            this.a.add(scope);
            this.a.addAll(Arrays.asList(scopeArr));
            return this;
        }
    }

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        v = scope;
        w = new Scope("https://www.googleapis.com/auth/games");
        Builder builder = new Builder();
        builder.b();
        builder.c();
        q = builder.a();
        Builder builder2 = new Builder();
        builder2.d(scope, new Scope[0]);
        r = builder2.a();
        CREATOR = new zae();
        x = new zac();
    }

    public GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map map, String str3) {
        this.f = i;
        this.g = arrayList;
        this.h = account;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = str;
        this.m = str2;
        this.n = new ArrayList(map.values());
        this.p = map;
        this.o = str3;
    }

    public static Map n(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.f()), googleSignInOptionsExtensionParcelable);
            }
        }
        return map;
    }

    public Account e() {
        return this.h;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.n.isEmpty() && googleSignInOptions.n.isEmpty() && this.g.size() == googleSignInOptions.h().size() && this.g.containsAll(googleSignInOptions.h())) {
                Account account = this.h;
                if (account == null) {
                    if (googleSignInOptions.e() == null) {
                        if (TextUtils.isEmpty(this.l)) {
                            if (this.l.equals(googleSignInOptions.j())) {
                                if (this.k == googleSignInOptions.k()) {
                                    if (!TextUtils.equals(this.o, googleSignInOptions.g())) {
                                    }
                                }
                            }
                        } else if (TextUtils.isEmpty(googleSignInOptions.j())) {
                            if (this.k == googleSignInOptions.k() && this.i == googleSignInOptions.l() && this.j == googleSignInOptions.m()) {
                                if (!TextUtils.equals(this.o, googleSignInOptions.g())) {
                                    return true;
                                }
                            }
                        }
                    }
                } else if (account.equals(googleSignInOptions.e())) {
                    if (TextUtils.isEmpty(this.l)) {
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public ArrayList f() {
        return this.n;
    }

    public String g() {
        return this.o;
    }

    public ArrayList h() {
        return new ArrayList(this.g);
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.g;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((Scope) arrayList2.get(i)).f());
        }
        Collections.sort(arrayList);
        HashAccumulator hashAccumulator = new HashAccumulator();
        hashAccumulator.a(arrayList);
        hashAccumulator.a(this.h);
        hashAccumulator.a(this.l);
        hashAccumulator.c(this.k);
        hashAccumulator.c(this.i);
        hashAccumulator.c(this.j);
        hashAccumulator.a(this.o);
        return hashAccumulator.b();
    }

    public String j() {
        return this.l;
    }

    public boolean k() {
        return this.k;
    }

    public boolean l() {
        return this.i;
    }

    public boolean m() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, i2);
        SafeParcelWriter.u(parcel, 2, h(), false);
        SafeParcelWriter.o(parcel, 3, e(), i, false);
        SafeParcelWriter.c(parcel, 4, l());
        SafeParcelWriter.c(parcel, 5, m());
        SafeParcelWriter.c(parcel, 6, k());
        SafeParcelWriter.q(parcel, 7, j(), false);
        SafeParcelWriter.q(parcel, 8, this.m, false);
        SafeParcelWriter.u(parcel, 9, f(), false);
        SafeParcelWriter.q(parcel, 10, g(), false);
        SafeParcelWriter.b(parcel, iA);
    }

    public GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, ArrayList arrayList2, String str3) {
        this(i, arrayList, account, z, z2, z3, str, str2, n(arrayList2), str3);
    }
}
