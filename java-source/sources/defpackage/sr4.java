package defpackage;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sr4 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public sr4(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr4)) {
            return false;
        }
        sr4 sr4Var = (sr4) obj;
        if (!this.a.equals(sr4Var.a) || !this.b.equals(sr4Var.b) || !this.c.equals(sr4Var.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = sr4Var.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(ug6.b(v70.J0(this.b.values(), new cd1((byte) 28))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(ug6.b(this.c));
        sb.append("\n            |    indices = {");
        Set set = this.d;
        sb.append(ug6.b(set != null ? v70.J0(set, new cd1((byte) 29)) : s31.o));
        sb.append("\n            |}\n        ");
        return mo4.i(sb.toString());
    }
}
