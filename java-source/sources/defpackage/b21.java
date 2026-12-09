package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b21 extends f53 implements xk2 {
    public re C;

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        d33Var.getClass();
        ar3 e = d33Var.e(j);
        re reVar = this.C;
        ne0 ne0Var = null;
        if (reVar == null) {
            reVar = new re(Integer.valueOf(e.p), w70.g, null, 12);
            this.C = reVar;
        }
        if (((Number) reVar.e.getValue()).intValue() != e.p) {
            kp0.M(S0(), null, new n((Object) reVar, (Object) e, ne0Var, (byte) 21), 3);
        }
        return k33Var.z0(e.o, ((Number) reVar.d()).intValue(), t31.o, new eq(e, (byte) 1));
    }
}
