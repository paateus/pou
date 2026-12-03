package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oa1 implements na1 {
    public final LocaleList a;

    public oa1(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // defpackage.na1
    public String a() {
        return this.a.toLanguageTags();
    }

    public boolean equals(Object obj) {
        return this.a.equals(((na1) obj).getLocaleList());
    }

    @Override // defpackage.na1
    public Locale get(int i) {
        return this.a.get(i);
    }

    @Override // defpackage.na1
    public Object getLocaleList() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.na1
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // defpackage.na1
    public int size() {
        return this.a.size();
    }

    public String toString() {
        return this.a.toString();
    }
}
