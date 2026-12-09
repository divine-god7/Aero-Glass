package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q03 extends m4 {
    public q03(a13 a13Var) {
        super(a13Var);
    }

    @Override // defpackage.m4
    public final long b(cb3 cb3Var, long j) {
        w03 i1 = cb3Var.i1();
        i1.getClass();
        long j2 = i1.J;
        return qc3.f((Float.floatToRawIntBits((int) (j2 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32), j);
    }

    @Override // defpackage.m4
    public final Map c(cb3 cb3Var) {
        w03 i1 = cb3Var.i1();
        i1.getClass();
        return i1.R0().a();
    }

    @Override // defpackage.m4
    public final int d(cb3 cb3Var, i4 i4Var) {
        w03 i1 = cb3Var.i1();
        i1.getClass();
        return i1.l0(i4Var);
    }
}
