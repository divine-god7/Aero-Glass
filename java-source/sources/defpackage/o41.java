package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class o41 {
    public static final n35 a = new n35(sf.r, sf.s);
    public static final lm4 b = or4.c0(0.0f, 400.0f, null, 5);
    public static final lm4 c = or4.c0(0.0f, 400.0f, null, 5);
    public static final lm4 d;
    public static final lm4 e;

    static {
        Map map = m85.a;
        d = or4.c0(0.0f, 400.0f, new t82(4294967297L), 1);
        e = or4.c0(0.0f, 400.0f, new b92(4294967297L), 1);
    }

    public static final void a(a25 a25Var, zf1 zf1Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(-1186853286);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(a25Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 32 : 16;
        }
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            tm3 tm3Var = a25Var.e;
            tm3 tm3Var2 = a25Var.d;
            boolean z = tm3Var.getValue() != null;
            if (x92.j(a25Var.c(), tm3Var2.getValue()) && !z) {
                zf1Var.a();
            }
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            Object obj = P;
            if (P == g70Var) {
                boolean[] zArr = {z};
                ih1Var.m0(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new Object[1];
                ih1Var.m0(P2);
            }
            Object[] objArr = (Object[]) P2;
            if (!x92.j(objArr[0], tm3Var2.getValue())) {
                if (!z && !zArr2[0]) {
                    zf1Var.a();
                }
                objArr[0] = tm3Var2.getValue();
            }
            zArr2[0] = z;
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new g41(a25Var, zf1Var, i);
        }
    }

    public static final g53 b(a25 a25Var, t41 t41Var, u51 u51Var, dg4 dg4Var, String str, ih1 ih1Var, int i, int i2) {
        t41 t41Var2;
        u51 u51Var2;
        n35 n35Var;
        boolean z;
        z15 z15Var;
        v15 v15Var;
        v15 v15Var2;
        v15 v15Var3;
        boolean z2;
        d53 d53Var;
        dg4 dg4Var2;
        u51 u51Var3;
        t41 t41Var3;
        ih1 ih1Var2;
        g53 g53Var;
        g53 g53Var2;
        n35 n35Var2;
        ih1 ih1Var3;
        dg4 dg4Var3;
        v15 v15Var4;
        v15 v15Var5;
        v15 v15Var6;
        a25 a25Var2;
        v15 v15Var7;
        ih1 ih1Var4;
        v15 v15Var8;
        ih1 ih1Var5;
        dg4 dg4Var4;
        t41 t41Var4;
        u51 u51Var4;
        n35 n35Var3 = w70.l;
        byte b2 = 0;
        byte b3 = 1;
        boolean z3 = (i2 & 4) != 0;
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = k41.p;
            ih1Var.m0(P);
        }
        zf1 zf1Var = (zf1) P;
        dg4 dg4Var5 = (i2 & 16) != 0 ? null : dg4Var;
        if (z3) {
            ih1Var.d0(-1491184033);
            t41Var2 = g(a25Var, t41Var, ih1Var, 0);
        } else {
            t41Var2 = t41Var;
            ih1Var.d0(-1491182875);
        }
        ih1Var.q(false);
        t41 t41Var5 = t41Var2;
        if (z3) {
            ih1Var.d0(-1491181156);
            u51Var2 = h(a25Var, u51Var, ih1Var, 0);
        } else {
            u51Var2 = u51Var;
            ih1Var.d0(-1491180092);
        }
        ih1Var.q(false);
        u51 u51Var5 = u51Var2;
        if (dg4Var5 == null) {
            ih1Var.d0(-968938819);
            boolean f = ih1Var.f(a25Var);
            Object P2 = ih1Var.P();
            if (f || P2 == g70Var) {
                P2 = new dg4();
                ih1Var.m0(P2);
            }
            dg4Var5 = (dg4) P2;
        } else {
            ih1Var.d0(-31257052);
        }
        ih1Var.q(false);
        dg4 dg4Var6 = dg4Var5;
        dg4Var6.g(a25Var.e.getValue() != null);
        boolean h = ih1Var.h(dg4Var6);
        Object P3 = ih1Var.P();
        if (h || P3 == g70Var) {
            P3 = new l41(dg4Var6, b3);
            ih1Var.m0(P3);
        }
        a(a25Var, (zf1) P3, ih1Var, 0);
        z15 z15Var2 = t41Var5.a;
        z15 z15Var3 = u51Var5.a;
        boolean d2 = dg4Var6.d();
        z15 z15Var4 = t41Var5.a;
        boolean z4 = (z15Var4.b == null && u51Var5.a.b == null && !dg4Var6.c()) ? false : true;
        boolean z5 = (z15Var4.c == null && u51Var5.a.c == null) ? false : true;
        if (z4) {
            ih1Var.d0(1018653691);
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = str.concat(" slide");
                ih1Var.m0(P4);
            }
            z = true;
            z15Var = z15Var4;
            v15 b4 = pk4.b(a25Var, n35Var3, (String) P4, ih1Var, 384, 0);
            n35Var = n35Var3;
            ih1Var.q(false);
            v15Var = b4;
        } else {
            n35Var = n35Var3;
            z = true;
            z15Var = z15Var4;
            ih1Var.d0(1018759494);
            ih1Var.q(false);
            v15Var = null;
        }
        if (z5) {
            ih1Var.d0(1018851285);
            n35 n35Var4 = w70.m;
            Object P5 = ih1Var.P();
            if (P5 == g70Var) {
                P5 = str.concat(" shrink/expand");
                ih1Var.m0(P5);
            }
            v15 b5 = pk4.b(a25Var, n35Var4, (String) P5, ih1Var, 384, 0);
            ih1Var.q(false);
            v15Var2 = b5;
        } else {
            ih1Var.d0(1018962109);
            ih1Var.q(false);
            v15Var2 = null;
        }
        if (z5) {
            ih1Var.d0(1019035735);
            Object P6 = ih1Var.P();
            if (P6 == g70Var) {
                P6 = str.concat(" InterruptionHandlingOffset");
                ih1Var.m0(P6);
            }
            v15 b6 = pk4.b(a25Var, n35Var, (String) P6, ih1Var, 384, 0);
            ih1Var.q(false);
            v15Var3 = b6;
        } else {
            ih1Var.d0(1019206141);
            ih1Var.q(false);
            v15Var3 = null;
        }
        z15 z15Var5 = u51Var5.a;
        boolean z6 = !z5;
        g34 g34Var = s80.e;
        d53 d53Var2 = d53.a;
        if (d2) {
            ih1Var.d0(1019733235);
            int i3 = b80.m;
            n35 n35Var5 = (n35) ue.u.k(g34Var);
            Object P7 = ih1Var.P();
            if (P7 == g70Var) {
                P7 = str.concat(" veil");
                ih1Var.m0(P7);
            }
            d53Var = d53Var2;
            z2 = z6;
            ih1Var2 = ih1Var;
            g53Var = new w65(a25Var, pk4.b(a25Var, n35Var5, (String) P7, ih1Var, 384, 0), t41Var5, u51Var5, dg4Var6);
            t41Var3 = t41Var5;
            u51Var3 = u51Var5;
            dg4Var2 = dg4Var6;
            ih1Var2.q(false);
        } else {
            z2 = z6;
            d53Var = d53Var2;
            dg4Var2 = dg4Var6;
            u51Var3 = u51Var5;
            t41Var3 = t41Var5;
            ih1Var2 = ih1Var;
            ih1Var2.d0(1020031362);
            ih1Var2.q(false);
            g53Var = d53Var;
        }
        z15 z15Var6 = u51Var3.a;
        n35 n35Var6 = w70.f;
        boolean z7 = (z15Var.a == null && z15Var6.a == null && !dg4Var2.a()) ? false : z;
        boolean z8 = (z15Var.d == null && z15Var6.d == null && !dg4Var2.b()) ? false : z;
        if (z7) {
            ih1Var2.d0(-1511865571);
            Object P8 = ih1Var2.P();
            if (P8 == g70Var) {
                P8 = str.concat(" alpha");
                ih1Var2.m0(P8);
            }
            String str2 = (String) P8;
            n35Var2 = n35Var6;
            ih1Var3 = ih1Var2;
            dg4Var3 = dg4Var2;
            g53Var2 = g53Var;
            v15Var4 = pk4.b(a25Var, n35Var2, str2, ih1Var3, 384, 0);
            ih1Var3.q(false);
        } else {
            g53Var2 = g53Var;
            n35Var2 = n35Var6;
            ih1Var3 = ih1Var2;
            dg4Var3 = dg4Var2;
            ih1Var3.d0(-1511696126);
            ih1Var3.q(false);
            v15Var4 = null;
        }
        if (z8) {
            ih1Var3.d0(-1511628483);
            Object P9 = ih1Var3.P();
            if (P9 == g70Var) {
                P9 = str.concat(" scale");
                ih1Var3.m0(P9);
            }
            v15Var5 = v15Var4;
            v15Var6 = pk4.b(a25Var, n35Var2, (String) P9, ih1Var3, 384, 0);
            ih1Var3.q(false);
        } else {
            v15Var5 = v15Var4;
            ih1Var3.d0(-1511459038);
            ih1Var3.q(false);
            v15Var6 = null;
        }
        if (z8) {
            ih1Var3.d0(-1511381382);
            v15Var7 = v15Var6;
            a25Var2 = a25Var;
            v15Var8 = pk4.b(a25Var2, a, "TransformOriginInterruptionHandling", ih1Var3, 384, 0);
            ih1Var4 = ih1Var3;
            ih1Var4.q(false);
        } else {
            a25Var2 = a25Var;
            v15Var7 = v15Var6;
            ih1Var4 = ih1Var3;
            ih1Var4.d0(-1511209054);
            ih1Var4.q(false);
            v15Var8 = null;
        }
        boolean h2 = ih1Var4.h(v15Var5) | ih1Var4.f(t41Var3) | ih1Var4.f(u51Var3) | ih1Var4.h(dg4Var3) | ih1Var4.h(v15Var7) | ih1Var4.f(a25Var2) | ih1Var4.h(v15Var8);
        Object P10 = ih1Var4.P();
        if (h2 || P10 == g70Var) {
            dg4 dg4Var7 = dg4Var3;
            ih1Var5 = ih1Var4;
            dg4Var4 = dg4Var7;
            v15 v15Var9 = v15Var7;
            t41Var4 = t41Var3;
            v15 v15Var10 = v15Var8;
            v15 v15Var11 = v15Var5;
            u51Var4 = u51Var3;
            f41 f41Var = new f41(v15Var11, dg4Var4, v15Var9, a25Var, t41Var4, u51Var4, v15Var10);
            ih1Var5.m0(f41Var);
            P10 = f41Var;
        } else {
            dg4 dg4Var8 = dg4Var3;
            ih1Var5 = ih1Var4;
            dg4Var4 = dg4Var8;
            t41Var4 = t41Var3;
            u51Var4 = u51Var3;
        }
        f41 f41Var2 = (f41) P10;
        boolean h3 = ih1Var5.h(dg4Var4);
        Object P11 = ih1Var5.P();
        if (h3 || P11 == g70Var) {
            P11 = new l41(dg4Var4, b2);
            ih1Var5.m0(P11);
        }
        g53 f2 = x57.a((zf1) P11).f(d53Var);
        boolean g = ih1Var5.g(z2) | ih1Var5.f(zf1Var);
        Object P12 = ih1Var5.P();
        if (g || P12 == g70Var) {
            P12 = new m41(z2, zf1Var);
            ih1Var5.m0(P12);
        }
        return f2.f(n63.C(d53Var, (bg1) P12)).f(new e41(a25Var, v15Var2, v15Var3, v15Var, t41Var4, u51Var4, dg4Var4, zf1Var, f41Var2)).f(g53Var2);
    }

    public static t41 c(j81 j81Var, int i) {
        if ((i & 1) != 0) {
            j81Var = or4.c0(0.0f, 400.0f, null, 5);
        }
        return new t41(new z15(new d61(0.0f, j81Var), (yh4) null, (t40) null, (s64) null, (LinkedHashMap) null, 126));
    }

    public static u51 d(j81 j81Var, int i) {
        if ((i & 1) != 0) {
            j81Var = or4.c0(0.0f, 400.0f, null, 5);
        }
        return new u51(new z15(new d61(0.0f, j81Var), (yh4) null, (t40) null, (s64) null, (LinkedHashMap) null, 126));
    }

    public static t41 e(float f, j81 j81Var) {
        return new t41(new z15((d61) null, (yh4) null, (t40) null, new s64(f, o15.b, j81Var, 0), (LinkedHashMap) null, 119));
    }

    public static t41 f(bg1 bg1Var) {
        Map map = m85.a;
        return new t41(new z15((d61) null, new yh4(new n41(bg1Var, (byte) 1), or4.c0(0.0f, 400.0f, new t82(4294967297L), 1)), (t40) null, (s64) null, (LinkedHashMap) null, 125));
    }

    public static final t41 g(a25 a25Var, t41 t41Var, ih1 ih1Var, int i) {
        boolean z = (((i & 14) ^ 6) > 4 && ih1Var.f(a25Var)) || (i & 6) == 4;
        Object P = ih1Var.P();
        if (z || P == yb0.a) {
            P = ux5.x(t41Var);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        Object c2 = a25Var.c();
        tm3 tm3Var = a25Var.d;
        if (c2 == tm3Var.getValue() && a25Var.c() == d41.p) {
            if (a25Var.g()) {
                w83Var.setValue(t41Var);
            } else {
                w83Var.setValue(t41.b);
            }
        } else if (tm3Var.getValue() != d41.q) {
            w83Var.setValue(((t41) w83Var.getValue()).a(t41Var));
        }
        return (t41) w83Var.getValue();
    }

    public static final u51 h(a25 a25Var, u51 u51Var, ih1 ih1Var, int i) {
        yh4 yh4Var;
        boolean z = (((i & 14) ^ 6) > 4 && ih1Var.f(a25Var)) || (i & 6) == 4;
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (z || P == g70Var) {
            P = ux5.x(u51Var);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        Object c2 = a25Var.c();
        tm3 tm3Var = a25Var.d;
        Object value = tm3Var.getValue();
        d41 d41Var = d41.p;
        if (c2 == value && a25Var.c() == d41Var) {
            ih1Var.d0(-505142498);
            ih1Var.q(false);
            if (a25Var.g()) {
                w83Var.setValue(u51Var);
            } else {
                w83Var.setValue(u51.b);
            }
        } else if (tm3Var.getValue() != d41Var) {
            ih1Var.d0(-504838512);
            d61 d61Var = ((u51) w83Var.getValue()).a.a;
            t40 t40Var = null;
            d61 a2 = d61Var != null ? d61.a(d61Var) : null;
            s64 s64Var = ((u51) w83Var.getValue()).a.d;
            s64 a3 = s64Var != null ? s64.a(s64Var) : null;
            yh4 yh4Var2 = ((u51) w83Var.getValue()).a.b;
            if (yh4Var2 == null) {
                ih1Var.d0(-504119809);
                ih1Var.q(false);
                yh4Var = null;
            } else {
                ih1Var.d0(-708998590);
                Object P2 = ih1Var.P();
                if (P2 == g70Var) {
                    P2 = ue.w;
                    ih1Var.m0(P2);
                }
                yh4 a4 = yh4.a(yh4Var2, (bg1) P2);
                ih1Var.q(false);
                yh4Var = a4;
            }
            t40 t40Var2 = ((u51) w83Var.getValue()).a.c;
            if (t40Var2 == null) {
                ih1Var.d0(-504024174);
            } else {
                ih1Var.d0(-708995505);
                Object P3 = ih1Var.P();
                if (P3 == g70Var) {
                    P3 = ue.x;
                    ih1Var.m0(P3);
                }
                t40Var = t40.a(t40Var2, (bg1) P3);
            }
            ih1Var.q(false);
            t40 t40Var3 = t40Var;
            z15 z15Var = ((u51) w83Var.getValue()).a;
            w83Var.setValue(new u51(new z15(a2, yh4Var, t40Var3, a3, (LinkedHashMap) null, 96)).a(u51Var));
            ih1Var.q(false);
        } else {
            ih1Var.d0(-503833306);
            ih1Var.q(false);
        }
        return (u51) w83Var.getValue();
    }
}
