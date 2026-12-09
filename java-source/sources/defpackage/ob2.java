package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ob2 {
    public final Integer a;
    public final List b;
    public final pa2 c;

    public ob2(Integer num, List list, pa2 pa2Var) {
        list.getClass();
        this.a = num;
        this.b = list;
        this.c = pa2Var;
    }

    public final ArrayList a() {
        ra2 qa2Var;
        pa2 pa2Var = null;
        Integer num = this.a;
        List S = w70.S(num != null ? new oa2(num.intValue()) : null);
        List<mt2> list = this.b;
        ArrayList arrayList = new ArrayList(w70.s(list, 10));
        for (mt2 mt2Var : list) {
            if (mt2Var instanceof kt2) {
                kt2 kt2Var = (kt2) mt2Var;
                qa2Var = new na2(kt2Var.a, kt2Var.b);
            } else {
                if (!(mt2Var instanceof lt2)) {
                    g24.c();
                    return null;
                }
                lt2 lt2Var = (lt2) mt2Var;
                qa2Var = new qa2(lt2Var.a, lt2Var.b);
            }
            arrayList.add(qa2Var);
        }
        ArrayList F0 = v70.F0(S, arrayList);
        pa2 pa2Var2 = this.c;
        if (pa2Var2 != null && pa2Var2.d) {
            pa2Var = pa2Var2;
        }
        return v70.F0(F0, w70.S(pa2Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob2)) {
            return false;
        }
        ob2 ob2Var = (ob2) obj;
        return x92.j(this.a, ob2Var.a) && x92.j(this.b, ob2Var.b) && x92.j(this.c, ob2Var.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int e = yk2.e(this.b, (num == null ? 0 : num.hashCode()) * 31, 31);
        pa2 pa2Var = this.c;
        return e + (pa2Var != null ? pa2Var.hashCode() : 0);
    }

    public final String toString() {
        return "IslandScene(charging=" + this.a + ", live=" + this.b + ", music=" + this.c + ")";
    }
}
