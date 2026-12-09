package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class d66 {
    public static final void a(si1 si1Var, String str, hm4 hm4Var, ih1 ih1Var, int i) {
        int i2;
        hm4 hm4Var2;
        int i3;
        hm4 hm4Var3;
        ih1Var.e0(-451432612);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(si1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 16;
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        byte b3 = 1;
        byte b4 = 0;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                i85 a = bu2.a(ih1Var);
                if (a == null) {
                    kp.w("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i3 = i2 & (-897);
                    hm4Var3 = (hm4) tn4.k(fz3.a(hm4.class), a, "setupSpotlight", x92.Q(wn4.h(a), ih1Var), wn4.g(a), ih1Var);
                }
            } else {
                ih1Var.X();
                i3 = i2 & (-897);
                hm4Var3 = hm4Var;
            }
            ih1Var.r();
            y4 y4Var = (y4) ih1Var.j(g5.a);
            boolean h = ih1Var.h(hm4Var3) | ((i3 & 112) == 32);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (h || P == obj) {
                P = new zl4(hm4Var3, str, (ne0) null);
                ih1Var.m0(P);
            }
            kp0.n((pg1) P, ih1Var, str);
            w83 l = u42.l(hm4Var3.i, ih1Var, 0, 7);
            d3 d3Var = new d3(b);
            boolean h2 = ih1Var.h(y4Var) | ih1Var.h(hm4Var3);
            Object P2 = ih1Var.P();
            if (h2 || P2 == obj) {
                P2 = new wl4(y4Var, hm4Var3, b3);
                ih1Var.m0(P2);
            }
            k13 b0 = w70.b0(d3Var, (bg1) P2, ih1Var, 0);
            bm4 bm4Var = (bm4) l.getValue();
            int i4 = i3;
            l14 l14Var = hm4Var3.b;
            Object P3 = ih1Var.P();
            if (P3 == obj) {
                P3 = new c84(b2);
                ih1Var.m0(P3);
            }
            bg1 bg1Var = (bg1) P3;
            boolean h3 = ih1Var.h(y4Var) | ih1Var.h(b0);
            Object P4 = ih1Var.P();
            if (h3 || P4 == obj) {
                P4 = new yl4(y4Var, b0, (byte) 1);
                ih1Var.m0(P4);
            }
            zf1 zf1Var = (zf1) P4;
            nk3 nk3Var = new nk3((byte) 27);
            sk4 sk4Var = new sk4(b4);
            c84 c84Var = new c84((byte) 8);
            c84 c84Var2 = new c84((byte) 9);
            c84 c84Var3 = new c84((byte) 10);
            hm4 hm4Var4 = hm4Var3;
            c84 c84Var4 = new c84((byte) 11);
            c84 c84Var5 = new c84((byte) 12);
            if ((3967 & 128) != 0) {
                zf1Var = new sr3((byte) 10);
            }
            xf6.l(bm4Var, si1Var, l14Var, bg1Var, null, new nu(nk3Var, sk4Var, c84Var, c84Var2, c84Var3, c84Var4, c84Var5, zf1Var, new c84((byte) 13), null, new nk3((byte) 28), new nk3((byte) 29)), null, null, false, false, ih1Var, ((i4 << 3) & 112) | 805309440, 464);
            hm4Var2 = hm4Var4;
        } else {
            ih1Var.X();
            hm4Var2 = hm4Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kb((byte) 15, i, si1Var, str, hm4Var2);
        }
    }
}
