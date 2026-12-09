package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z74 implements xj3 {
    public final int o;
    public final List p;
    public Float q = null;
    public Float r = null;
    public p74 s = null;
    public p74 t = null;

    public z74(int i, ArrayList arrayList) {
        this.o = i;
        this.p = arrayList;
    }

    @Override // defpackage.xj3
    public final boolean F() {
        return this.p.contains(this);
    }

    public final int a() {
        return this.o;
    }

    public final void b(p74 p74Var) {
        this.s = p74Var;
    }

    public final void c(p74 p74Var) {
        this.t = p74Var;
    }
}
