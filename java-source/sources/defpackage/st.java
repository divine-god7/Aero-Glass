package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class st extends oj0 {
    public final List a;
    public final kj0 b;
    public final aj0 c;
    public final fj0 d;
    public final vt e;
    public final List f;

    public st(List list, kj0 kj0Var, aj0 aj0Var, fj0 fj0Var, vt vtVar, List list2) {
        this.a = list;
        this.b = kj0Var;
        this.c = aj0Var;
        this.d = fj0Var;
        this.e = vtVar;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oj0)) {
            return false;
        }
        oj0 oj0Var = (oj0) obj;
        List list = this.a;
        if (list == null) {
            if (((st) oj0Var).a != null) {
                return false;
            }
        } else if (!list.equals(((st) oj0Var).a)) {
            return false;
        }
        kj0 kj0Var = this.b;
        if (kj0Var == null) {
            if (((st) oj0Var).b != null) {
                return false;
            }
        } else if (!kj0Var.equals(((st) oj0Var).b)) {
            return false;
        }
        aj0 aj0Var = this.c;
        if (aj0Var == null) {
            if (((st) oj0Var).c != null) {
                return false;
            }
        } else if (!aj0Var.equals(((st) oj0Var).c)) {
            return false;
        }
        fj0 fj0Var = this.d;
        if (fj0Var == null) {
            if (((st) oj0Var).d != null) {
                return false;
            }
        } else if (!fj0Var.equals(((st) oj0Var).d)) {
            return false;
        }
        st stVar = (st) oj0Var;
        return this.e.equals(stVar.e) && this.f.equals(stVar.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        kj0 kj0Var = this.b;
        int hashCode2 = (hashCode ^ (kj0Var == null ? 0 : kj0Var.hashCode())) * 1000003;
        aj0 aj0Var = this.c;
        int hashCode3 = (hashCode2 ^ (aj0Var == null ? 0 : aj0Var.hashCode())) * 1000003;
        fj0 fj0Var = this.d;
        return this.f.hashCode() ^ (((((fj0Var != null ? fj0Var.hashCode() : 0) ^ hashCode3) * 1000003) ^ this.e.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
