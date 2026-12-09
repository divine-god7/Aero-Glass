package defpackage;

import java.util.HashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yw extends f53 implements xk2, g01, wa4, bt3, i53, vm3, mk2, ss1, bc1, pc1, sc1, xj3, a20 {
    public e53 C;
    public xw D;
    public HashSet E;

    @Override // defpackage.xj3
    public final boolean F() {
        return this.B;
    }

    @Override // defpackage.g01
    public final void G0() {
        o35.P(this);
    }

    @Override // defpackage.bt3
    public final void J0() {
        e53 e53Var = this.C;
        e53Var.getClass();
        ((et3) ((at3) e53Var)).i().getClass();
    }

    @Override // defpackage.xk2
    public final int K(u03 u03Var, d33 d33Var, int i) {
        e53 e53Var = this.C;
        e53Var.getClass();
        return c57.c((uk2) e53Var, u03Var, d33Var, i);
    }

    @Override // defpackage.vm3
    public final Object M(tu0 tu0Var, Object obj) {
        e53 e53Var = this.C;
        e53Var.getClass();
        return ((um3) e53Var).d();
    }

    @Override // defpackage.bt3
    public final void S(qs3 qs3Var, rs3 rs3Var, long j) {
        e53 e53Var = this.C;
        e53Var.getClass();
        ((et3) ((at3) e53Var)).i().e(qs3Var, rs3Var);
    }

    @Override // defpackage.f53
    public final void W0() {
        e1(true);
    }

    @Override // defpackage.f53
    public final void X0() {
        f1();
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        e53 e53Var = this.C;
        e53Var.getClass();
        ((m62) ((f01) e53Var)).h(il2Var);
    }

    @Override // defpackage.fr0
    public final void a() {
        if (this.C instanceof at3) {
            x0();
        }
    }

    @Override // defpackage.a20
    public final tu0 b() {
        return x92.X(this).M;
    }

    @Override // defpackage.a20
    public final long d() {
        return x92.j0(x92.U(this, 128).q);
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        e53 e53Var = this.C;
        e53Var.getClass();
        return ((uk2) e53Var).e(k33Var, d33Var, j);
    }

    @Override // defpackage.xk2
    public final int e0(u03 u03Var, d33 d33Var, int i) {
        e53 e53Var = this.C;
        e53Var.getClass();
        return c57.d((uk2) e53Var, u03Var, d33Var, i);
    }

    public final void e1(boolean z) {
        if (!this.B) {
            h72.b("initializeModifier called on unattached node");
        }
        e53 e53Var = this.C;
        if ((this.q & 32) != 0 && (e53Var instanceof j53)) {
            j53 j53Var = (j53) e53Var;
            xw xwVar = this.D;
            xw3 xw3Var = kz5.a;
            if (xwVar != null) {
                k53 k53Var = (k53) j53Var;
                if (xwVar.a(xw3Var)) {
                    xwVar.d(k53Var);
                    h53 modifierLocalManager = ((n6) x92.Y(this)).getModifierLocalManager();
                    h83 h83Var = modifierLocalManager.b;
                    if (h83Var == null) {
                        h83Var = new h83();
                        modifierLocalManager.b = h83Var;
                    }
                    h83Var.a(this);
                    h83 h83Var2 = modifierLocalManager.c;
                    if (h83Var2 == null) {
                        h83Var2 = new h83();
                        modifierLocalManager.c = h83Var2;
                    }
                    h83Var2.a(xw3Var);
                    modifierLocalManager.a();
                }
            }
            this.D = new xw(j53Var);
            if (l82.a(this)) {
                h53 modifierLocalManager2 = ((n6) x92.Y(this)).getModifierLocalManager();
                h83 h83Var3 = modifierLocalManager2.b;
                if (h83Var3 == null) {
                    h83Var3 = new h83();
                    modifierLocalManager2.b = h83Var3;
                }
                h83Var3.a(this);
                h83 h83Var4 = modifierLocalManager2.c;
                if (h83Var4 == null) {
                    h83Var4 = new h83();
                    modifierLocalManager2.c = h83Var4;
                }
                h83Var4.a(xw3Var);
                modifierLocalManager2.a();
            }
        }
        if ((this.q & 4) != 0 && !z) {
            x92.U(this, 2).s1();
        }
        if ((this.q & 2) != 0) {
            if (l82.a(this)) {
                cb3 cb3Var = this.v;
                cb3Var.getClass();
                ((al2) cb3Var).N1(this);
                uj3 uj3Var = cb3Var.h0;
                if (uj3Var != null) {
                    ((vt1) uj3Var).c();
                }
            }
            if (!z) {
                x92.U(this, 2).s1();
                x92.X(this).E();
            }
        }
        if (e53Var instanceof vz3) {
            ((vz3) e53Var).c(x92.X(this));
        }
        if ((this.q & 16) != 0 && (e53Var instanceof at3)) {
            ((et3) ((at3) e53Var)).i().g(this.v);
        }
        if ((this.q & 8) != 0) {
            ((n6) x92.Y(this)).B();
        }
    }

    public final void f1() {
        if (!this.B) {
            h72.b("unInitializeModifier called on unattached node");
        }
        e53 e53Var = this.C;
        if ((this.q & 32) != 0 && (e53Var instanceof j53)) {
            h53 modifierLocalManager = ((n6) x92.Y(this)).getModifierLocalManager();
            h83 h83Var = modifierLocalManager.d;
            if (h83Var == null) {
                h83Var = new h83();
                modifierLocalManager.d = h83Var;
            }
            h83Var.a(x92.X(this));
            h83 h83Var2 = modifierLocalManager.e;
            if (h83Var2 == null) {
                h83Var2 = new h83();
                modifierLocalManager.e = h83Var2;
            }
            h83Var2.a(kz5.a);
            modifierLocalManager.a();
        }
        if ((this.q & 8) != 0) {
            ((n6) x92.Y(this)).B();
        }
    }

    @Override // defpackage.xk2
    public final int g(u03 u03Var, d33 d33Var, int i) {
        e53 e53Var = this.C;
        e53Var.getClass();
        return c57.b((uk2) e53Var, u03Var, d33Var, i);
    }

    @Override // defpackage.pc1
    public final void g0(nc1 nc1Var) {
        e53 e53Var = this.C;
        h72.b("applyFocusProperties called on wrong node");
        ge.q(e53Var);
        throw null;
    }

    public final void g1() {
        if (this.B) {
            this.E.clear();
            yj3 snapshotObserver = ((n6) x92.Y(this)).getSnapshotObserver();
            snapshotObserver.a.d(this, l82.c, new la(this, (byte) 6));
        }
    }

    @Override // defpackage.a20
    public final pk2 getLayoutDirection() {
        return x92.X(this).N;
    }

    @Override // defpackage.i53
    public final q57 j() {
        xw xwVar = this.D;
        return xwVar != null ? xwVar : u31.b;
    }

    @Override // defpackage.bc1
    public final void l0(uc1 uc1Var) {
        e53 e53Var = this.C;
        h72.b("onFocusEvent called on wrong node");
        ge.q(e53Var);
        throw null;
    }

    @Override // defpackage.xk2
    public final int p(u03 u03Var, d33 d33Var, int i) {
        e53 e53Var = this.C;
        e53Var.getClass();
        return c57.a((uk2) e53Var, u03Var, d33Var, i);
    }

    @Override // defpackage.bt3
    public final boolean r0() {
        e53 e53Var = this.C;
        e53Var.getClass();
        ((et3) ((at3) e53Var)).i().getClass();
        return true;
    }

    public final String toString() {
        return this.C.toString();
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        e53 e53Var = this.C;
        e53Var.getClass();
        ta4 g = ((ua4) e53Var).g();
        hb4Var.getClass();
        ta4 ta4Var = (ta4) hb4Var;
        q83 q83Var = ta4Var.o;
        if (g.q) {
            ta4Var.q = true;
        }
        if (g.r) {
            ta4Var.r = true;
        }
        q83 q83Var2 = g.o;
        Object[] objArr = q83Var2.b;
        Object[] objArr2 = q83Var2.c;
        long[] jArr = q83Var2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        gb4 gb4Var = (gb4) obj;
                        if (!q83Var.b(gb4Var)) {
                            q83Var.m(gb4Var, obj2);
                        } else if (obj2 instanceof r1) {
                            Object g2 = q83Var.g(gb4Var);
                            g2.getClass();
                            r1 r1Var = (r1) g2;
                            String str = r1Var.a;
                            if (str == null) {
                                str = ((r1) obj2).a;
                            }
                            lg1 lg1Var = r1Var.b;
                            if (lg1Var == null) {
                                lg1Var = ((r1) obj2).b;
                            }
                            q83Var.m(gb4Var, new r1(str, lg1Var));
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.ss1
    public final void x(cb3 cb3Var) {
        e53 e53Var = this.C;
        e53Var.getClass();
        ge.q(e53Var);
        throw null;
    }

    @Override // defpackage.bt3
    public final void x0() {
        e53 e53Var = this.C;
        e53Var.getClass();
        ((et3) ((at3) e53Var)).i().c();
    }

    @Override // defpackage.mk2, defpackage.n33
    public final void c(long j) {
    }

    @Override // defpackage.mk2
    public final void q(ok2 ok2Var) {
    }
}
