package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class js4 extends f53 implements ss1 {
    public wd2 C;
    public long D;
    public List E;
    public bk F;

    @Override // defpackage.f53
    public final void X0() {
        this.C.a.remove(Long.valueOf(this.D));
    }

    @Override // defpackage.ss1
    public final void x(cb3 cb3Var) {
        wd2 wd2Var = this.C;
        long j = this.D;
        vd2 vd2Var = new vd2(this.E, this.F, cb3Var);
        wd2Var.getClass();
        wd2Var.a.put(Long.valueOf(j), vd2Var);
    }
}
