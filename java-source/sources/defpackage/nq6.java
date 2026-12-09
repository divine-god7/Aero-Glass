package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nq6 extends bw5 {
    public final ki0 p;

    public nq6(ki0 ki0Var) {
        this.p = ki0Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.bw5, defpackage.iw5
    public final iw5 f(String str, m40 m40Var, ArrayList arrayList) {
        int hashCode = str.hashCode();
        ki0 ki0Var = this.p;
        switch (hashCode) {
            case 21624207:
                if (str.equals("getEventName")) {
                    je6.a("getEventName", 0, arrayList);
                    return new ww5(((xn5) ki0Var.q).a);
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    je6.a("getTimestamp", 0, arrayList);
                    return new ys5(Double.valueOf(((xn5) ki0Var.q).b));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    je6.a("getParamValue", 1, arrayList);
                    String a = ((lx5) m40Var.q).d(m40Var, (iw5) arrayList.get(0)).a();
                    HashMap hashMap = ((xn5) ki0Var.q).c;
                    return rr6.b(hashMap.containsKey(a) ? hashMap.get(a) : null);
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    je6.a("getParams", 0, arrayList);
                    HashMap hashMap2 = ((xn5) ki0Var.q).c;
                    bw5 bw5Var = new bw5();
                    for (String str2 : hashMap2.keySet()) {
                        bw5Var.h(str2, rr6.b(hashMap2.get(str2)));
                    }
                    return bw5Var;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    je6.a("setParamValue", 2, arrayList);
                    String a2 = ((lx5) m40Var.q).d(m40Var, (iw5) arrayList.get(0)).a();
                    iw5 d = ((lx5) m40Var.q).d(m40Var, (iw5) arrayList.get(1));
                    xn5 xn5Var = (xn5) ki0Var.q;
                    Object i = je6.i(d);
                    HashMap hashMap3 = xn5Var.c;
                    if (i == null) {
                        hashMap3.remove(a2);
                        return d;
                    }
                    hashMap3.put(a2, xn5.b(a2, hashMap3.get(a2), i));
                    return d;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    je6.a("setEventName", 1, arrayList);
                    iw5 d2 = ((lx5) m40Var.q).d(m40Var, (iw5) arrayList.get(0));
                    if (iw5.f.equals(d2) || iw5.g.equals(d2)) {
                        kp.q("Illegal event name");
                        return null;
                    }
                    ((xn5) ki0Var.q).a = d2.a();
                    return new ww5(d2.a());
                }
                break;
        }
        return super.f(str, m40Var, arrayList);
    }
}
