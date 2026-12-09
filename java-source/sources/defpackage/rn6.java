package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rn6 extends rt5 {
    public final /* synthetic */ byte q = 0;
    public final Object r;

    public rn6(qh6 qh6Var) {
        super("internal.logger");
        this.r = qh6Var;
        this.p.put("log", new w37(this, false, true));
        this.p.put("silent", new lv6("silent", (byte) 1));
        ((rt5) this.p.get("silent")).h("log", new w37(this, true, true));
        this.p.put("unmonitored", new lv6("unmonitored", (byte) 2));
        ((rt5) this.p.get("unmonitored")).h("log", new w37(this, false, false));
    }

    @Override // defpackage.rt5
    public final iw5 c(m40 m40Var, List list) {
        TreeMap treeMap;
        byte b = this.q;
        String str = this.o;
        zw5 zw5Var = iw5.f;
        Object obj = this.r;
        String str2 = null;
        switch (b) {
            case u42.s /* 0 */:
                je6.a(str, 3, list);
                String a = ((lx5) m40Var.q).d(m40Var, (iw5) list.get(0)).a();
                iw5 iw5Var = (iw5) list.get(1);
                lx5 lx5Var = (lx5) m40Var.q;
                long h = (long) je6.h(lx5Var.d(m40Var, iw5Var).i().doubleValue());
                iw5 d = lx5Var.d(m40Var, (iw5) list.get(2));
                HashMap j = d instanceof bw5 ? je6.j((bw5) d) : new HashMap();
                ki0 ki0Var = (ki0) obj;
                ki0Var.getClass();
                HashMap hashMap = new HashMap();
                for (String str3 : j.keySet()) {
                    HashMap hashMap2 = ((xn5) ki0Var.p).c;
                    hashMap.put(str3, xn5.b(str3, hashMap2.containsKey(str3) ? hashMap2.get(str3) : null, j.get(str3)));
                }
                ((ArrayList) ki0Var.r).add(new xn5(a, h, hashMap));
                return zw5Var;
            case 1:
                je6.a("getValue", 2, list);
                iw5 d2 = ((lx5) m40Var.q).d(m40Var, (iw5) list.get(0));
                iw5 d3 = ((lx5) m40Var.q).d(m40Var, (iw5) list.get(1));
                String a2 = d2.a();
                c23 c23Var = (c23) obj;
                Map map = (Map) ((ki6) c23Var.q).r.get((String) c23Var.p);
                if (map != null && map.containsKey(a2)) {
                    str2 = (String) map.get(a2);
                }
                return str2 != null ? new ww5(str2) : d3;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return zw5Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                try {
                    return rr6.b(((zh6) obj).call());
                } catch (Exception unused) {
                    return zw5Var;
                }
            default:
                je6.a(str, 3, list);
                ((lx5) m40Var.q).d(m40Var, (iw5) list.get(0)).a();
                iw5 iw5Var2 = (iw5) list.get(1);
                lx5 lx5Var2 = (lx5) m40Var.q;
                iw5 d4 = lx5Var2.d(m40Var, iw5Var2);
                if (d4 instanceof gw5) {
                    iw5 d5 = lx5Var2.d(m40Var, (iw5) list.get(2));
                    if (d5 instanceof bw5) {
                        bw5 bw5Var = (bw5) d5;
                        HashMap hashMap3 = bw5Var.o;
                        if (hashMap3.containsKey("type")) {
                            String a3 = bw5Var.j("type").a();
                            int g = hashMap3.containsKey("priority") ? je6.g(bw5Var.j("priority").i().doubleValue()) : 1000;
                            mz6 mz6Var = (mz6) obj;
                            gw5 gw5Var = (gw5) d4;
                            mz6Var.getClass();
                            if ("create".equals(a3)) {
                                treeMap = (TreeMap) mz6Var.q;
                            } else if ("edit".equals(a3)) {
                                treeMap = (TreeMap) mz6Var.p;
                            } else {
                                kp.w("Unknown callback type: ".concat(String.valueOf(a3)));
                            }
                            if (treeMap.containsKey(Integer.valueOf(g))) {
                                g = ((Integer) treeMap.lastKey()).intValue() + 1;
                            }
                            treeMap.put(Integer.valueOf(g), gw5Var);
                            return zw5Var;
                        }
                        kp.q("Undefined rule type");
                    } else {
                        kp.q("Invalid callback params");
                    }
                } else {
                    kp.q("Invalid callback type");
                }
                return null;
        }
    }

    public rn6(ki0 ki0Var) {
        super("internal.eventLogger");
        this.r = ki0Var;
    }

    public rn6(zh6 zh6Var) {
        super("internal.appMetadata");
        this.r = zh6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn6(lv6 lv6Var, c23 c23Var) {
        super("getValue");
        this.r = c23Var;
    }

    public rn6(mz6 mz6Var) {
        super("internal.registerCallback");
        this.r = mz6Var;
    }
}
