package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ss6 {
    public static final void a(tu4 tu4Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(2080741862);
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(tu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            rr6.a(tu4Var, ab0Var, ih1Var, i2 & 126);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new l90(tu4Var, ab0Var, i, (byte) 1);
        }
    }
}
