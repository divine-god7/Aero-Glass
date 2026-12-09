package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v3 extends c85 {
    public final ln0 b;
    public final se1 c;

    public v3(ln0 ln0Var, se1 se1Var) {
        this.b = ln0Var;
        this.c = se1Var;
    }

    @Override // defpackage.c85
    public final void W() {
        q24 q24Var = (q24) ((ln0) ((w3) n63.u(this.b, w3.class))).c.get();
        q24Var.getClass();
        uj6.b();
        Iterator it = q24Var.a.iterator();
        if (it.hasNext()) {
            ge.q(it.next());
            throw null;
        }
    }
}
