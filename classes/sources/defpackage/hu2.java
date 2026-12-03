package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class hu2 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public final String a;
        public final String b;
        public final int c;
        public final boolean d;
        public final int e;
        public final String f;
        public final int g;

        public a(String str, String str2, boolean z, int i, String str3, int i2) {
            this.a = str;
            this.b = str2;
            this.d = z;
            this.e = i;
            this.c = a(str2);
            this.f = str3;
            this.g = i2;
        }

        public static int a(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                return 2;
            }
            if (upperCase.contains("BLOB")) {
                return 5;
            }
            return (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.e != aVar.e || !this.a.equals(aVar.a) || this.d != aVar.d) {
                    return false;
                }
                if (this.g == 1 && aVar.g == 2 && (str2 = this.f) != null && !str2.equals(aVar.f)) {
                    return false;
                }
                if (this.g == 2 && aVar.g == 1 && (str = aVar.f) != null && !str.equals(this.f)) {
                    return false;
                }
                int i = this.g;
                if (i != 0 && i == aVar.g) {
                    String str3 = this.f;
                    String str4 = aVar.f;
                    if (str3 == null ? str4 != null : !str3.equals(str4)) {
                        return false;
                    }
                }
                if (this.c == aVar.c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.c) * 31) + (this.d ? 1231 : 1237)) * 31) + this.e;
        }

        public String toString() {
            return "Column{name='" + this.a + "', type='" + this.b + "', affinity='" + this.c + "', notNull=" + this.d + ", primaryKeyPosition=" + this.e + ", defaultValue='" + this.f + "'}";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public final String a;
        public final String b;
        public final String c;
        public final List d;
        public final List e;

        public b(String str, String str2, String str3, List list, List list2) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = Collections.unmodifiableList(list);
            this.e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.a.equals(bVar.a) && this.b.equals(bVar.b) && this.c.equals(bVar.c) && this.d.equals(bVar.d)) {
                return this.e.equals(bVar.e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + "', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c implements Comparable {
        public final int a;
        public final int b;
        public final String c;
        public final String d;

        public c(int i, int i2, String str, String str2) {
            this.a = i;
            this.b = i2;
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i = this.a - cVar.a;
            return i == 0 ? this.b - cVar.b : i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public final String a;
        public final boolean b;
        public final List c;

        public d(String str, boolean z, List list) {
            this.a = str;
            this.b = z;
            this.c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.b == dVar.b && this.c.equals(dVar.c)) {
                return this.a.startsWith("index_") ? dVar.a.startsWith("index_") : this.a.equals(dVar.a);
            }
            return false;
        }

        public int hashCode() {
            return ((((this.a.startsWith("index_") ? -1184239155 : this.a.hashCode()) * 31) + (this.b ? 1 : 0)) * 31) + this.c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.a + "', unique=" + this.b + ", columns=" + this.c + '}';
        }
    }

    public hu2(String str, Map map, Set set, Set set2) {
        this.a = str;
        this.b = Collections.unmodifiableMap(map);
        this.c = Collections.unmodifiableSet(set);
        this.d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static hu2 a(gt2 gt2Var, String str) {
        return new hu2(str, b(gt2Var, str), d(gt2Var, str), f(gt2Var, str));
    }

    public static Map b(gt2 gt2Var, String str) {
        Cursor cursorG0 = gt2Var.g0("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorG0.getColumnCount() > 0) {
                int columnIndex = cursorG0.getColumnIndex("name");
                int columnIndex2 = cursorG0.getColumnIndex("type");
                int columnIndex3 = cursorG0.getColumnIndex("notnull");
                int columnIndex4 = cursorG0.getColumnIndex("pk");
                int columnIndex5 = cursorG0.getColumnIndex("dflt_value");
                while (cursorG0.moveToNext()) {
                    String string = cursorG0.getString(columnIndex);
                    map.put(string, new a(string, cursorG0.getString(columnIndex2), cursorG0.getInt(columnIndex3) != 0, cursorG0.getInt(columnIndex4), cursorG0.getString(columnIndex5), 2));
                }
            }
            return map;
        } finally {
            cursorG0.close();
        }
    }

    public static List c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static Set d(gt2 gt2Var, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorG0 = gt2Var.g0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorG0.getColumnIndex("id");
            int columnIndex2 = cursorG0.getColumnIndex("seq");
            int columnIndex3 = cursorG0.getColumnIndex("table");
            int columnIndex4 = cursorG0.getColumnIndex("on_delete");
            int columnIndex5 = cursorG0.getColumnIndex("on_update");
            List<c> listC = c(cursorG0);
            int count = cursorG0.getCount();
            for (int i = 0; i < count; i++) {
                cursorG0.moveToPosition(i);
                if (cursorG0.getInt(columnIndex2) == 0) {
                    int i2 = cursorG0.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : listC) {
                        if (cVar.a == i2) {
                            arrayList.add(cVar.c);
                            arrayList2.add(cVar.d);
                        }
                    }
                    hashSet.add(new b(cursorG0.getString(columnIndex3), cursorG0.getString(columnIndex4), cursorG0.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            cursorG0.close();
            return hashSet;
        } catch (Throwable th) {
            cursorG0.close();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    public static d e(gt2 gt2Var, String str, boolean z) {
        Cursor cursorG0 = gt2Var.g0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorG0.getColumnIndex("seqno");
            int columnIndex2 = cursorG0.getColumnIndex("cid");
            int columnIndex3 = cursorG0.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorG0.moveToNext()) {
                    if (cursorG0.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(cursorG0.getInt(columnIndex)), cursorG0.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                d dVar = new d(str, z, arrayList);
                cursorG0.close();
                return dVar;
            }
            cursorG0.close();
            return null;
        } catch (Throwable th) {
            cursorG0.close();
            throw th;
        }
    }

    public static Set f(gt2 gt2Var, String str) {
        Cursor cursorG0 = gt2Var.g0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorG0.getColumnIndex("name");
            int columnIndex2 = cursorG0.getColumnIndex("origin");
            int columnIndex3 = cursorG0.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (cursorG0.moveToNext()) {
                    if ("c".equals(cursorG0.getString(columnIndex2))) {
                        String string = cursorG0.getString(columnIndex);
                        boolean z = true;
                        if (cursorG0.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        d dVarE = e(gt2Var, string, z);
                        if (dVarE == null) {
                            return null;
                        }
                        hashSet.add(dVarE);
                    }
                }
                return hashSet;
            }
            return null;
        } finally {
            cursorG0.close();
        }
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        hu2 hu2Var = (hu2) obj;
        String str = this.a;
        String str2 = hu2Var.a;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        Map map = this.b;
        Map map2 = hu2Var.b;
        if (map == null ? map2 != null : !map.equals(map2)) {
            return false;
        }
        Set set2 = this.c;
        Set set3 = hu2Var.c;
        if (set2 == null ? set3 != null : !set2.equals(set3)) {
            return false;
        }
        Set set4 = this.d;
        if (set4 == null || (set = hu2Var.d) == null) {
            return true;
        }
        return set4.equals(set);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set set = this.c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
