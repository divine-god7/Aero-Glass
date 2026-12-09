package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class yz6 {
    public static final void a(ku1 ku1Var, si1 si1Var, zf1 zf1Var, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        cz4 cz4Var;
        d52 m;
        int i2;
        int i3;
        zf1Var.getClass();
        ih1Var.e0(-1135807827);
        int i4 = (ih1Var.d(ku1Var == null ? -1 : ku1Var.ordinal()) ? 4 : 2) | i | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128) | 3072;
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            if (ku1Var != null) {
                int ordinal = ku1Var.ordinal();
                if (ordinal == 0) {
                    m = uf2.m();
                } else if (ordinal == 1) {
                    m = (d52) uf2.c.getValue();
                } else {
                    if (ordinal != 2) {
                        g24.c();
                        return;
                    }
                    m = (d52) uf2.d.getValue();
                }
                int ordinal2 = ku1Var.ordinal();
                if (ordinal2 == 0) {
                    i2 = 2131756105;
                } else if (ordinal2 == 1) {
                    i2 = 2131756101;
                } else {
                    if (ordinal2 != 2) {
                        g24.c();
                        return;
                    }
                    i2 = 2131756103;
                }
                int ordinal3 = ku1Var.ordinal();
                if (ordinal3 == 0) {
                    i3 = 2131756104;
                } else if (ordinal3 == 1) {
                    i3 = 2131756100;
                } else {
                    if (ordinal3 != 2) {
                        g24.c();
                        return;
                    }
                    i3 = 2131756102;
                }
                cz4Var = new cz4(m, i2, i3);
            } else {
                cz4Var = null;
            }
            uy6.c(cz4Var, si1Var, zf1Var, "guideTip", "guideTipClose", ih1Var, (i4 & 896) | (i4 & 112) | 27648 | 196608);
            g53Var2 = d53.a;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new b(ku1Var, si1Var, zf1Var, g53Var2, i, (byte) 14);
        }
    }
}
