package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class li0 {
    public final tn0 a;
    public final ki0 b;

    public li0(tn0 tn0Var, q71 q71Var) {
        this.a = tn0Var;
        this.b = new ki0(q71Var);
    }

    public final void a(String str) {
        ki0 ki0Var = this.b;
        synchronized (ki0Var) {
            if (!Objects.equals((String) ki0Var.q, str)) {
                ki0.u((q71) ki0Var.p, str, (String) ki0Var.r);
                ki0Var.q = str;
            }
        }
    }
}
