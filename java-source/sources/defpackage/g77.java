package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g77 {
    public final String a;
    public final boolean b;
    public final bp6 c;
    public final BitSet d;
    public final BitSet e;
    public final xp f;
    public final xp g;
    public final /* synthetic */ eq5 h;

    public g77(eq5 eq5Var, String str, bp6 bp6Var, BitSet bitSet, BitSet bitSet2, xp xpVar, xp xpVar2) {
        this.h = eq5Var;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = xpVar;
        this.g = new xp(0);
        Iterator it = ((up) xpVar2.keySet()).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) xpVar2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = bp6Var;
    }

    public final void a(yn5 yn5Var) {
        int u;
        switch (yn5Var.g) {
            case u42.s /* 0 */:
                u = ((ag6) yn5Var.i).u();
                break;
            default:
                u = ((ah6) yn5Var.i).u();
                break;
        }
        boolean z = true;
        if (yn5Var.c != null) {
            this.e.set(u, true);
        }
        Boolean bool = yn5Var.d;
        if (bool != null) {
            this.d.set(u, bool.booleanValue());
        }
        if (yn5Var.e != null) {
            Integer valueOf = Integer.valueOf(u);
            xp xpVar = this.f;
            Long l = (Long) xpVar.get(valueOf);
            long longValue = yn5Var.e.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                xpVar.put(valueOf, Long.valueOf(longValue));
            }
        }
        if (yn5Var.f != null) {
            Integer valueOf2 = Integer.valueOf(u);
            xp xpVar2 = this.g;
            List list = (List) xpVar2.get(valueOf2);
            if (list == null) {
                list = new ArrayList();
                xpVar2.put(valueOf2, list);
            }
            boolean z2 = false;
            switch (yn5Var.g) {
                case u42.s /* 0 */:
                    z = false;
                    break;
            }
            if (z) {
                list.clear();
            }
            wu5.a();
            ui6 ui6Var = (ui6) this.h.o;
            aw5 aw5Var = ui6Var.r;
            tc6 tc6Var = xc6.C0;
            String str = this.a;
            if (aw5Var.b0(str, tc6Var)) {
                switch (yn5Var.g) {
                    case u42.s /* 0 */:
                        z2 = ((ag6) yn5Var.i).z();
                        break;
                }
                if (z2) {
                    list.clear();
                }
            }
            wu5.a();
            boolean b0 = ui6Var.r.b0(str, tc6Var);
            Long l2 = yn5Var.f;
            if (!b0) {
                list.add(Long.valueOf(l2.longValue() / 1000));
                return;
            }
            Long valueOf3 = Long.valueOf(l2.longValue() / 1000);
            if (list.contains(valueOf3)) {
                return;
            }
            list.add(valueOf3);
        }
    }

    public final rl6 b(int i) {
        List list;
        ol6 A = rl6.A();
        A.c();
        ((rl6) A.p).B(i);
        A.c();
        ((rl6) A.p).E(this.b);
        bp6 bp6Var = this.c;
        if (bp6Var != null) {
            A.c();
            ((rl6) A.p).D(bp6Var);
        }
        yo6 B = bp6.B();
        ArrayList y0 = hy6.y0(this.d);
        B.c();
        ((bp6) B.p).F(y0);
        ArrayList y02 = hy6.y0(this.e);
        B.c();
        ((bp6) B.p).D(y02);
        xp xpVar = this.f;
        ArrayList arrayList = new ArrayList(xpVar.q);
        Iterator it = ((up) xpVar.keySet()).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            Long l = (Long) xpVar.get(num);
            if (l != null) {
                pm6 x = tm6.x();
                x.c();
                ((tm6) x.p).y(intValue);
                long longValue = l.longValue();
                x.c();
                ((tm6) x.p).z(longValue);
                arrayList.add((tm6) x.e());
            }
        }
        B.c();
        ((bp6) B.p).H(arrayList);
        xp xpVar2 = this.g;
        if (xpVar2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList2 = new ArrayList(xpVar2.q);
            Iterator it2 = ((up) xpVar2.keySet()).iterator();
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                ep6 y = hp6.y();
                int intValue2 = num2.intValue();
                y.c();
                ((hp6) y.p).z(intValue2);
                List list2 = (List) xpVar2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    y.c();
                    ((hp6) y.p).A(list2);
                }
                arrayList2.add((hp6) y.e());
            }
            list = arrayList2;
        }
        B.c();
        ((bp6) B.p).J(list);
        A.c();
        ((rl6) A.p).C((bp6) B.e());
        return (rl6) A.e();
    }

    public g77(eq5 eq5Var, String str) {
        this.h = eq5Var;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new xp(0);
        this.g = new xp(0);
    }
}
