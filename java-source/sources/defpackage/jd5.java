package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jd5 {
    public final List a;

    public jd5(List list) {
        this.a = list;
    }

    public final jd5 a(vg4 vg4Var) {
        vg4Var.getClass();
        List list = this.a;
        return (list.contains(vg4Var) || list.size() >= 8) ? this : new jd5(v70.G0(list, vg4Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jd5) && this.a.equals(((jd5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "WidgetShortcuts(entries=" + this.a + ")";
    }
}
