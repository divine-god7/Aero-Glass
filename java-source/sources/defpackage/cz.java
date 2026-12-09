package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cz extends f53 implements xk2, bt3 {
    public final kz C;

    public cz(kz kzVar) {
        this.C = kzVar;
    }

    @Override // defpackage.bt3
    public final void S(qs3 qs3Var, rs3 rs3Var, long j) {
        qs3Var.getClass();
        if (rs3Var == rs3.q) {
            List list = qs3Var.a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((xs3) it.next()).d) {
                        return;
                    }
                }
            }
            this.C.e(S0());
        }
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        d33Var.getClass();
        ar3 e = d33Var.e(j);
        int i = e.o;
        int i2 = e.p;
        kz kzVar = this.C;
        kzVar.d = i;
        kzVar.e = i2;
        return k33Var.z0(i, i2, t31.o, new m(e, this, (byte) 13));
    }

    @Override // defpackage.bt3
    public final void x0() {
        this.C.e(S0());
    }
}
