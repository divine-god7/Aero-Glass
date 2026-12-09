package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rb1 {
    public final void a(d33 d33Var, d33 d33Var2, long j) {
        long a = ow5.a(j, vl2.o);
        if (d33Var != null) {
            int V = d33Var.V(od0.g(a));
            new o82(o82.a(V, d33Var.j0(V)));
        }
        if (d33Var2 != null) {
            int V2 = d33Var2.V(od0.g(a));
            new o82(o82.a(V2, d33Var2.j0(V2)));
        }
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof rb1);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ru3.c(0, qb1.o.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + qb1.o + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
