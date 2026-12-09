package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m06 implements Runnable {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ long p;
    public final /* synthetic */ u56 q;

    public m06(e36 e36Var, long j) {
        this.p = j;
        Objects.requireNonNull(e36Var);
        this.q = e36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        long j = this.p;
        u56 u56Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((e36) u56Var).X(j);
                break;
            default:
                ld6 ld6Var = (ld6) u56Var;
                e36 e36Var = ((ui6) ld6Var.o).B;
                ui6.j(e36Var);
                e36Var.U(j);
                ld6Var.s = null;
                break;
        }
    }

    public m06(ld6 ld6Var, long j) {
        this.p = j;
        Objects.requireNonNull(ld6Var);
        this.q = ld6Var;
    }
}
