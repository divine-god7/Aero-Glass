package defpackage;

import android.os.Bundle;
import java.util.Iterator;
import java.util.TreeSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qo6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Bundle p;
    public final /* synthetic */ mr6 q;

    public /* synthetic */ qo6(mr6 mr6Var, Bundle bundle, byte b) {
        this.o = b;
        this.p = bundle;
        this.q = mr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        Bundle bundle = this.p;
        mr6 mr6Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                mr6Var.G();
                mr6Var.S();
                String string = bundle.getString("name");
                String string2 = bundle.getString("origin");
                o35.q(string);
                o35.q(string2);
                o35.t(bundle.get("value"));
                ui6 ui6Var = (ui6) mr6Var.o;
                boolean g = ui6Var.g();
                aw5 aw5Var = ui6Var.r;
                if (!g) {
                    gf6 gf6Var = ui6Var.t;
                    ui6.m(gf6Var);
                    gf6Var.B.a("Conditional property not set since app measurement is disabled");
                    break;
                } else {
                    ky6 ky6Var = new ky6(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
                    vy6 vy6Var = ui6Var.w;
                    tc6 tc6Var = xc6.S0;
                    ib6 s0 = aw5Var.b0(null, tc6Var) ? mr6Var.s0() : ib6.n;
                    try {
                        ui6.k(vy6Var);
                        ey5 B0 = vy6Var.B0(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, 0L, true, s0);
                        ey5 B02 = vy6Var.B0(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, 0L, true, s0);
                        ey5 B03 = vy6Var.B0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, 0L, true, s0);
                        if (aw5Var.b0(null, tc6Var)) {
                            mr6Var.s0().t();
                        }
                        ui6Var.o().m0(new at5(bundle.getString("app_id"), string2, ky6Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), B02, bundle.getLong("trigger_timeout"), B0, bundle.getLong("time_to_live"), B03));
                        break;
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
            case 1:
                mr6Var.G();
                mr6Var.S();
                String string3 = bundle.getString("name");
                o35.q(string3);
                ui6 ui6Var2 = (ui6) mr6Var.o;
                if (!ui6Var2.g()) {
                    gf6 gf6Var2 = ui6Var2.t;
                    ui6.m(gf6Var2);
                    gf6Var2.B.a("Conditional property not cleared since app measurement is disabled");
                    break;
                } else {
                    ky6 ky6Var2 = new ky6(0L, null, string3, "");
                    try {
                        vy6 vy6Var2 = ui6Var2.w;
                        ui6.k(vy6Var2);
                        ey5 B04 = vy6Var2.B0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), 0L, true, mr6Var.s0());
                        if (ui6Var2.r.b0(null, xc6.S0)) {
                            mr6Var.s0().t();
                        }
                        ui6Var2.o().m0(new at5(bundle.getString("app_id"), "", ky6Var2, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), B04));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        return;
                    }
                }
            default:
                tz5 tz5Var = mr6Var.H;
                ui6 ui6Var3 = (ui6) mr6Var.o;
                if (!bundle.isEmpty()) {
                    zg6 zg6Var = ui6Var3.s;
                    vy6 vy6Var3 = ui6Var3.w;
                    aw5 aw5Var2 = ui6Var3.r;
                    gf6 gf6Var3 = ui6Var3.t;
                    ui6.k(zg6Var);
                    Bundle bundle2 = new Bundle(zg6Var.K.E());
                    for (String str : bundle.keySet()) {
                        Object obj = bundle.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            ui6.k(vy6Var3);
                            if (vy6.X(obj)) {
                                vy6.l0(tz5Var, null, 27, null, null, 0);
                            }
                            ui6.m(gf6Var3);
                            gf6Var3.y.c("Invalid default event parameter type. Name, value", str, obj);
                        } else if (vy6.y0(str)) {
                            ui6.m(gf6Var3);
                            gf6Var3.y.b(str, "Invalid default event parameter name. Name");
                        } else if (obj == null) {
                            bundle2.remove(str);
                        } else {
                            ui6.k(vy6Var3);
                            aw5Var2.getClass();
                            if (vy6Var3.Y("param", str, 500, obj)) {
                                vy6Var3.k0(bundle2, str, obj);
                            }
                        }
                    }
                    ui6.k(vy6Var3);
                    vy6 vy6Var4 = ((ui6) aw5Var2.o).w;
                    ui6.k(vy6Var4);
                    int i = vy6Var4.E0(201500000) ? 100 : 25;
                    if (bundle2.size() > i) {
                        TreeSet treeSet = new TreeSet(bundle2.keySet());
                        int size = treeSet.size();
                        treeSet.removeAll(vy6.v);
                        int size2 = size - treeSet.size();
                        Iterator it = treeSet.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            size2++;
                            if (size2 > i) {
                                bundle2.remove(str2);
                            }
                        }
                        ui6.k(vy6Var3);
                        vy6.l0(tz5Var, null, 26, null, null, 0);
                        ui6.m(gf6Var3);
                        gf6Var3.y.a("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    bundle = bundle2;
                }
                zg6 zg6Var2 = ui6Var3.s;
                ui6.k(zg6Var2);
                zg6Var2.K.G(bundle);
                ui6Var3.o().W(bundle);
                break;
        }
    }
}
