package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class il0 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ j12 q;

    public /* synthetic */ il0(bg1 bg1Var, j12 j12Var) {
        this.p = bg1Var;
        this.q = j12Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        j12 j12Var = this.q;
        d53 d53Var = d53.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    String d = ho4.d(2131755576, ih1Var);
                    String l = rl0.l(j12Var.c, ih1Var);
                    g53 V = kp0.V(d53Var, "homeScreenDock");
                    bg1 bg1Var = this.p;
                    boolean f = ih1Var.f(bg1Var);
                    Object P = ih1Var.P();
                    if (f || P == yb0.a) {
                        P = new hi(bg1Var, (byte) 5);
                        ih1Var.m0(P);
                    }
                    vl1.c(d, V, l, (zf1) P, true, null, 0L, null, null, ih1Var, 24624, 480);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            default:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    d52 d52Var = (d52) uf2.d0.getValue();
                    long j = re4.p;
                    cz1 cz1Var = j12Var.R;
                    String e = ho4.e(2131755456, new Object[]{Integer.valueOf(cz1Var.o), Integer.valueOf(cz1Var.p)}, ih1Var2);
                    wd4 wd4Var = wd4.z;
                    bg1 bg1Var2 = this.p;
                    re4.o(wd4Var, d52Var, j, bg1Var2, null, e, ih1Var2, 6, 16);
                    re4.o(wd4.A, (d52) uf2.B.getValue(), re4.o, bg1Var2, kp0.V(d53Var, "settingsDock"), rl0.l(j12Var.c, ih1Var2), ih1Var2, 24582, 0);
                    d52 m = uf2.m();
                    long j2 = re4.m;
                    for (dm3 dm3Var : re4.e) {
                        if (((t01) dm3Var.o) == j12Var.U) {
                            re4.o(wd4.B, m, j2, bg1Var2, kp0.V(d53Var, "settingsDrawer"), ho4.d(((Number) dm3Var.p).intValue(), ih1Var2), ih1Var2, 24582, 0);
                            re4.o(wd4.C, (d52) uf2.d.getValue(), re4.t, bg1Var2, kp0.V(d53Var, "settingsGestures"), null, ih1Var2, 24582, 32);
                            re4.o(wd4.D, uf2.a(), re4.q, bg1Var2, null, re4.t(j12Var.q, ih1Var2), ih1Var2, 6, 16);
                            re4.o(wd4.E, (d52) uf2.w.getValue(), re4.r, bg1Var2, null, ho4.d(j12Var.g ? 2131755694 : 2131755693, ih1Var2), ih1Var2, 6, 16);
                            break;
                        }
                    }
                    kp.g("Collection contains no element matching the predicate.");
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ il0(j12 j12Var, bg1 bg1Var) {
        this.q = j12Var;
        this.p = bg1Var;
    }
}
