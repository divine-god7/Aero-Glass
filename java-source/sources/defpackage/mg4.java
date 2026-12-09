package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mg4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ og4 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg4(og4 og4Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = og4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        kc4 kc4Var = (kc4) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((mg4) r(ne0Var, kc4Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        og4 og4Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                mg4 mg4Var = new mg4(og4Var, ne0Var, (byte) 0);
                mg4Var.t = obj;
                return mg4Var;
            default:
                mg4 mg4Var2 = new mg4(og4Var, ne0Var, (byte) 1);
                mg4Var2.t = obj;
                return mg4Var2;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z;
        byte b = this.s;
        og4 og4Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                kc4 kc4Var = (kc4) this.t;
                og4Var.d.getClass();
                return kc4.a(kc4Var, null, ny4.a(), null, 5);
            default:
                u42.R(obj);
                kc4 kc4Var2 = (kc4) this.t;
                qv3 qv3Var = og4Var.f;
                boolean d = og4Var.d(kc4Var2);
                Map map = kc4Var2.c;
                if (map != null) {
                    qv3Var.getClass();
                    z = false;
                    if (!qv3Var.f) {
                        ArrayList a = ez5.a(qv3Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = a.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = a.get(i);
                            i++;
                            rv3 rv3Var = (rv3) obj2;
                            ov3 ov3Var = (ov3) map.get(rv3Var.a);
                            dm3 dm3Var = ov3Var != null ? new dm3(rv3Var, ov3Var) : null;
                            if (dm3Var != null) {
                                arrayList.add(dm3Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                dm3 dm3Var2 = (dm3) obj3;
                                rv3 rv3Var2 = (rv3) dm3Var2.o;
                                ov3 ov3Var2 = (ov3) dm3Var2.p;
                                boolean j = x92.j(qv3Var.a(), rv3Var2.a);
                                int i3 = rv3Var2.b;
                                if (j) {
                                    if (i3 == ov3Var2.a && qv3Var.b().equals(ov3Var2.b)) {
                                    }
                                } else if (i3 != ov3Var2.a) {
                                }
                            }
                        }
                        z = true;
                    }
                    if (z) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z = true;
                }
                boolean c = og4Var.c(kc4Var2);
                if (z) {
                    map = qv3Var.c(t31.o);
                } else if (c) {
                    map = qv3Var.c(map);
                }
                pc4 pc4Var = z ? null : kc4Var2.a;
                if (!d && !z) {
                    return c ? kc4.a(kc4Var2, null, null, qv3Var.c(map), 3) : kc4Var2;
                }
                pc4 a2 = og4Var.b.a(pc4Var);
                uc4 uc4Var = og4Var.c;
                kp0.M(n63.c(uc4Var.e), null, new sc4(uc4Var, a2, null), 3);
                qv3Var.f = true;
                return new kc4(a2, null, map);
        }
    }
}
