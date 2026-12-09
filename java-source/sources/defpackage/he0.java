package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class he0 {
    public final sj4 a = new sj4();

    public static void b(he0 he0Var, pg1 pg1Var, ab0 ab0Var, zf1 zf1Var, int i) {
        if ((i & 8) != 0) {
            ab0Var = null;
        }
        he0Var.a.add(new ab0(-1789283891, true, new vj(pg1Var, he0Var, ab0Var, zf1Var)));
    }

    public final void a(ge0 ge0Var, ih1 ih1Var, int i) {
        ih1Var.e0(-798501095);
        int i2 = (ih1Var.f(ge0Var) ? 4 : 2) | i | (ih1Var.f(this) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            sj4 sj4Var = this.a;
            int size = sj4Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((qg1) sj4Var.get(i3)).e(ge0Var, ih1Var, Integer.valueOf(i2 & 14));
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kk3(this, ge0Var, i, (byte) 11);
        }
    }
}
