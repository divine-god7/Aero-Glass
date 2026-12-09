package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gw5 extends rt5 {
    public final ArrayList q;
    public final ArrayList r;
    public final m40 s;

    public gw5(String str, ArrayList arrayList, List list, m40 m40Var) {
        super(str);
        this.q = new ArrayList();
        this.s = m40Var;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                this.q.add(((iw5) obj).a());
            }
        }
        this.r = new ArrayList(list);
    }

    @Override // defpackage.rt5
    public final iw5 c(m40 m40Var, List list) {
        zw5 zw5Var;
        m40 m = this.s.m();
        lx5 lx5Var = (lx5) m.q;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.q;
            int size = arrayList.size();
            zw5Var = iw5.f;
            if (i2 >= size) {
                break;
            }
            if (i2 < list.size()) {
                m.t((String) arrayList.get(i2), ((lx5) m40Var.q).d(m40Var, (iw5) list.get(i2)));
            } else {
                m.t((String) arrayList.get(i2), zw5Var);
            }
            i2++;
        }
        ArrayList arrayList2 = this.r;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            iw5 iw5Var = (iw5) obj;
            iw5 d = lx5Var.d(m, iw5Var);
            if (d instanceof mw5) {
                d = lx5Var.d(m, iw5Var);
            }
            if (d instanceof hs5) {
                return ((hs5) d).o;
            }
        }
        return zw5Var;
    }

    @Override // defpackage.rt5, defpackage.iw5
    public final iw5 o() {
        return new gw5(this);
    }

    public gw5(gw5 gw5Var) {
        super(gw5Var.o);
        ArrayList arrayList = new ArrayList(gw5Var.q.size());
        this.q = arrayList;
        arrayList.addAll(gw5Var.q);
        ArrayList arrayList2 = new ArrayList(gw5Var.r.size());
        this.r = arrayList2;
        arrayList2.addAll(gw5Var.r);
        this.s = gw5Var.s;
    }
}
