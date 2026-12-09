package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yc6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ld6 p;

    public yc6(ld6 ld6Var, byte b) {
        this.o = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(ld6Var);
                this.p = ld6Var;
                break;
            default:
                Objects.requireNonNull(ld6Var);
                this.p = ld6Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        ld6 ld6Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ld6Var.s = ld6Var.x;
                break;
            default:
                ld6Var.x = null;
                break;
        }
    }
}
