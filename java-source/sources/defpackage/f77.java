package defpackage;

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class f77 implements qy5 {
    public transient ht6 o;
    public transient jx6 p;

    public final Map a() {
        jx6 jx6Var = this.p;
        if (jx6Var != null) {
            return jx6Var;
        }
        t77 t77Var = (t77) this;
        jx6 jx6Var2 = new jx6(t77Var, t77Var.q);
        this.p = jx6Var2;
        return jx6Var2;
    }

    public final Set b() {
        ht6 ht6Var = this.o;
        if (ht6Var != null) {
            return ht6Var;
        }
        t77 t77Var = (t77) this;
        ht6 ht6Var2 = new ht6(t77Var, t77Var.q);
        this.o = ht6Var2;
        return ht6Var2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qy5) {
            return a().equals(((f77) ((qy5) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((jx6) a()).q.hashCode();
    }

    public final String toString() {
        return ((jx6) a()).q.toString();
    }
}
