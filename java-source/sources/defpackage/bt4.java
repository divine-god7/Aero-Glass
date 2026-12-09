package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bt4 extends f53 implements xk2, g01, wa4 {
    public rg C;
    public iw4 D;
    public od1 E;
    public bg1 F;
    public int G;
    public boolean H;
    public int I;
    public int J;
    public List K;
    public bg1 L;
    public ps M;
    public bg1 N;
    public Map O;
    public u63 P;
    public zs4 Q;
    public at4 R;

    @Override // defpackage.xk2
    public final int K(u03 u03Var, d33 d33Var, int i) {
        return f1(u03Var).a(i, u03Var.getLayoutDirection());
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        List list;
        if (!this.B) {
            return;
        }
        b40 i = il2Var.o.p.i();
        u63 f1 = f1(il2Var);
        qv4 qv4Var = f1.o;
        if (qv4Var == null) {
            kp.e(f1, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ");
            return;
        }
        r63 r63Var = qv4Var.b;
        boolean z = qv4Var.d() && this.G != 3;
        if (z) {
            long j = qv4Var.c;
            vy3 i2 = o35.i(0L, (Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L));
            i.o();
            b40.n(i, i2);
        }
        try {
            kk4 kk4Var = this.D.a;
            yt4 yt4Var = kk4Var.m;
            if (yt4Var == null) {
                yt4Var = yt4.b;
            }
            yt4 yt4Var2 = yt4Var;
            mf4 mf4Var = kk4Var.n;
            if (mf4Var == null) {
                mf4Var = mf4.d;
            }
            mf4 mf4Var2 = mf4Var;
            ux5 ux5Var = kk4Var.o;
            if (ux5Var == null) {
                ux5Var = b81.k;
            }
            ux5 ux5Var2 = ux5Var;
            w00 j2 = kk4Var.a.j();
            if (j2 != null) {
                r63.j(r63Var, i, j2, this.D.a.a.l(), mf4Var2, yt4Var2, ux5Var2);
            } else {
                long j3 = b80.l;
                if (j3 == 16) {
                    j3 = this.D.b() != 16 ? this.D.b() : b80.b;
                }
                r63Var.i(i, j3, mf4Var2, yt4Var2, ux5Var2);
            }
            if (z) {
                i.l();
            }
            at4 at4Var = this.R;
            if (((at4Var == null || !at4Var.c) ? jh6.a(this.C) : false) || !((list = this.K) == null || list.isEmpty())) {
                il2Var.a();
            }
        } finally {
        }
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            u63 f1 = f1(k33Var);
            boolean c = f1.c(j, k33Var.getLayoutDirection());
            qv4 qv4Var = f1.o;
            if (qv4Var == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + f1);
            }
            long j2 = qv4Var.c;
            qv4Var.b.a.b();
            if (c) {
                x92.U(this, 2).s1();
                bg1 bg1Var = this.F;
                if (bg1Var != null) {
                    bg1Var.k(qv4Var);
                }
                Map map = this.O;
                if (map == null) {
                    map = new LinkedHashMap(2);
                }
                map.put(l4.a, Integer.valueOf(Math.round(qv4Var.d)));
                map.put(l4.b, Integer.valueOf(Math.round(qv4Var.e)));
                this.O = map;
            }
            bg1 bg1Var2 = this.L;
            if (bg1Var2 != null) {
                bg1Var2.k(qv4Var.f);
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            ar3 e = d33Var.e(e44.E(i, i, i2, i2));
            Map map2 = this.O;
            map2.getClass();
            return k33Var.z0(i, i2, map2, new eq(e, (byte) 7));
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.xk2
    public final int e0(u03 u03Var, d33 d33Var, int i) {
        return ok4.c(f1(u03Var).e(u03Var.getLayoutDirection()).a());
    }

    public final u63 e1() {
        u63 u63Var = this.P;
        if (u63Var != null) {
            return u63Var;
        }
        u63 u63Var2 = new u63(this.C, this.D, this.E, this.G, this.H, this.I, this.J, this.K, this.M);
        this.P = u63Var2;
        return u63Var2;
    }

    public final u63 f1(tu0 tu0Var) {
        u63 u63Var;
        at4 at4Var = this.R;
        if (at4Var != null && at4Var.c && (u63Var = at4Var.d) != null) {
            u63Var.d(tu0Var);
            return u63Var;
        }
        u63 e1 = e1();
        e1.d(tu0Var);
        return e1;
    }

    @Override // defpackage.xk2
    public final int g(u03 u03Var, d33 d33Var, int i) {
        return ok4.c(f1(u03Var).e(u03Var.getLayoutDirection()).c());
    }

    @Override // defpackage.xk2
    public final int p(u03 u03Var, d33 d33Var, int i) {
        return f1(u03Var).a(i, u03Var.getLayoutDirection());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [zs4] */
    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        zs4 zs4Var = this.Q;
        zs4 zs4Var2 = zs4Var;
        if (zs4Var == null) {
            final byte b = 0;
            ?? r0 = new bg1(this) { // from class: zs4
                public final /* synthetic */ bt4 p;

                {
                    this.p = this;
                }

                @Override // defpackage.bg1
                public final Object k(Object obj) {
                    boolean z;
                    byte b2 = b;
                    qv4 qv4Var = null;
                    bt4 bt4Var = this.p;
                    switch (b2) {
                        case u42.s /* 0 */:
                            List list = (List) obj;
                            qv4 qv4Var2 = bt4Var.e1().o;
                            if (qv4Var2 != null) {
                                pv4 pv4Var = qv4Var2.a;
                                qv4 qv4Var3 = new qv4(new pv4(pv4Var.a, iw4.d(bt4Var.D, b80.l, 0L, 0L, 0, 0L, 16777214), pv4Var.c, pv4Var.d, pv4Var.e, pv4Var.f, pv4Var.g, pv4Var.h, pv4Var.i, pv4Var.j), qv4Var2.b, qv4Var2.c);
                                list.add(qv4Var3);
                                qv4Var = qv4Var3;
                            }
                            return Boolean.valueOf(qv4Var != null);
                        case 1:
                            rg rgVar = (rg) obj;
                            at4 at4Var = bt4Var.R;
                            s31 s31Var = s31.o;
                            if (at4Var == null) {
                                at4 at4Var2 = new at4(bt4Var.C, rgVar);
                                u63 u63Var = new u63(rgVar, bt4Var.D, bt4Var.E, bt4Var.G, bt4Var.H, bt4Var.I, bt4Var.J, s31Var, bt4Var.M);
                                u63Var.d(bt4Var.e1().k);
                                at4Var2.d = u63Var;
                                bt4Var.R = at4Var2;
                            } else if (!x92.j(rgVar, at4Var.b)) {
                                at4Var.b = rgVar;
                                u63 u63Var2 = at4Var.d;
                                if (u63Var2 != null) {
                                    iw4 iw4Var = bt4Var.D;
                                    od1 od1Var = bt4Var.E;
                                    int i = bt4Var.G;
                                    boolean z2 = bt4Var.H;
                                    int i2 = bt4Var.I;
                                    int i3 = bt4Var.J;
                                    ps psVar = bt4Var.M;
                                    u63Var2.a = rgVar;
                                    u63Var2.f(iw4Var);
                                    u63Var2.b = od1Var;
                                    u63Var2.c = i;
                                    u63Var2.d = z2;
                                    u63Var2.e = i2;
                                    u63Var2.f = i3;
                                    u63Var2.g = s31Var;
                                    u63Var2.h = psVar;
                                    u63Var2.s = (u63Var2.s << 2) | 2;
                                    u63Var2.m = null;
                                    u63Var2.o = null;
                                    u63Var2.q = -1;
                                    u63Var2.p = -1;
                                    u63Var2.r = null;
                                }
                            }
                            b33.M(bt4Var);
                            x92.E(bt4Var);
                            o35.P(bt4Var);
                            return Boolean.TRUE;
                        default:
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            at4 at4Var3 = bt4Var.R;
                            if (at4Var3 == null) {
                                z = false;
                            } else {
                                bg1 bg1Var = bt4Var.N;
                                if (bg1Var != null) {
                                    bg1Var.k(at4Var3);
                                }
                                at4 at4Var4 = bt4Var.R;
                                if (at4Var4 != null) {
                                    at4Var4.c = booleanValue;
                                }
                                b33.M(bt4Var);
                                x92.E(bt4Var);
                                o35.P(bt4Var);
                                z = true;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.Q = r0;
            zs4Var2 = r0;
        }
        rg rgVar = this.C;
        ad2[] ad2VarArr = eb4.a;
        hb4Var.b(db4.A, w70.Q(rgVar));
        at4 at4Var = this.R;
        if (at4Var != null) {
            rg rgVar2 = at4Var.b;
            gb4 gb4Var = db4.B;
            ad2[] ad2VarArr2 = eb4.a;
            ad2 ad2Var = ad2VarArr2[16];
            gb4Var.getClass();
            hb4Var.b(gb4Var, rgVar2);
            boolean z = at4Var.c;
            gb4 gb4Var2 = db4.C;
            ad2 ad2Var2 = ad2VarArr2[17];
            Boolean valueOf = Boolean.valueOf(z);
            gb4Var2.getClass();
            hb4Var.b(gb4Var2, valueOf);
        }
        final byte b2 = 1;
        hb4Var.b(sa4.l, new r1(null, new bg1(this) { // from class: zs4
            public final /* synthetic */ bt4 p;

            {
                this.p = this;
            }

            @Override // defpackage.bg1
            public final Object k(Object obj) {
                boolean z2;
                byte b22 = b2;
                qv4 qv4Var = null;
                bt4 bt4Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        List list = (List) obj;
                        qv4 qv4Var2 = bt4Var.e1().o;
                        if (qv4Var2 != null) {
                            pv4 pv4Var = qv4Var2.a;
                            qv4 qv4Var3 = new qv4(new pv4(pv4Var.a, iw4.d(bt4Var.D, b80.l, 0L, 0L, 0, 0L, 16777214), pv4Var.c, pv4Var.d, pv4Var.e, pv4Var.f, pv4Var.g, pv4Var.h, pv4Var.i, pv4Var.j), qv4Var2.b, qv4Var2.c);
                            list.add(qv4Var3);
                            qv4Var = qv4Var3;
                        }
                        return Boolean.valueOf(qv4Var != null);
                    case 1:
                        rg rgVar3 = (rg) obj;
                        at4 at4Var2 = bt4Var.R;
                        s31 s31Var = s31.o;
                        if (at4Var2 == null) {
                            at4 at4Var22 = new at4(bt4Var.C, rgVar3);
                            u63 u63Var = new u63(rgVar3, bt4Var.D, bt4Var.E, bt4Var.G, bt4Var.H, bt4Var.I, bt4Var.J, s31Var, bt4Var.M);
                            u63Var.d(bt4Var.e1().k);
                            at4Var22.d = u63Var;
                            bt4Var.R = at4Var22;
                        } else if (!x92.j(rgVar3, at4Var2.b)) {
                            at4Var2.b = rgVar3;
                            u63 u63Var2 = at4Var2.d;
                            if (u63Var2 != null) {
                                iw4 iw4Var = bt4Var.D;
                                od1 od1Var = bt4Var.E;
                                int i = bt4Var.G;
                                boolean z22 = bt4Var.H;
                                int i2 = bt4Var.I;
                                int i3 = bt4Var.J;
                                ps psVar = bt4Var.M;
                                u63Var2.a = rgVar3;
                                u63Var2.f(iw4Var);
                                u63Var2.b = od1Var;
                                u63Var2.c = i;
                                u63Var2.d = z22;
                                u63Var2.e = i2;
                                u63Var2.f = i3;
                                u63Var2.g = s31Var;
                                u63Var2.h = psVar;
                                u63Var2.s = (u63Var2.s << 2) | 2;
                                u63Var2.m = null;
                                u63Var2.o = null;
                                u63Var2.q = -1;
                                u63Var2.p = -1;
                                u63Var2.r = null;
                            }
                        }
                        b33.M(bt4Var);
                        x92.E(bt4Var);
                        o35.P(bt4Var);
                        return Boolean.TRUE;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        at4 at4Var3 = bt4Var.R;
                        if (at4Var3 == null) {
                            z2 = false;
                        } else {
                            bg1 bg1Var = bt4Var.N;
                            if (bg1Var != null) {
                                bg1Var.k(at4Var3);
                            }
                            at4 at4Var4 = bt4Var.R;
                            if (at4Var4 != null) {
                                at4Var4.c = booleanValue;
                            }
                            b33.M(bt4Var);
                            x92.E(bt4Var);
                            o35.P(bt4Var);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final byte b3 = 2;
        hb4Var.b(sa4.m, new r1(null, new bg1(this) { // from class: zs4
            public final /* synthetic */ bt4 p;

            {
                this.p = this;
            }

            @Override // defpackage.bg1
            public final Object k(Object obj) {
                boolean z2;
                byte b22 = b3;
                qv4 qv4Var = null;
                bt4 bt4Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        List list = (List) obj;
                        qv4 qv4Var2 = bt4Var.e1().o;
                        if (qv4Var2 != null) {
                            pv4 pv4Var = qv4Var2.a;
                            qv4 qv4Var3 = new qv4(new pv4(pv4Var.a, iw4.d(bt4Var.D, b80.l, 0L, 0L, 0, 0L, 16777214), pv4Var.c, pv4Var.d, pv4Var.e, pv4Var.f, pv4Var.g, pv4Var.h, pv4Var.i, pv4Var.j), qv4Var2.b, qv4Var2.c);
                            list.add(qv4Var3);
                            qv4Var = qv4Var3;
                        }
                        return Boolean.valueOf(qv4Var != null);
                    case 1:
                        rg rgVar3 = (rg) obj;
                        at4 at4Var2 = bt4Var.R;
                        s31 s31Var = s31.o;
                        if (at4Var2 == null) {
                            at4 at4Var22 = new at4(bt4Var.C, rgVar3);
                            u63 u63Var = new u63(rgVar3, bt4Var.D, bt4Var.E, bt4Var.G, bt4Var.H, bt4Var.I, bt4Var.J, s31Var, bt4Var.M);
                            u63Var.d(bt4Var.e1().k);
                            at4Var22.d = u63Var;
                            bt4Var.R = at4Var22;
                        } else if (!x92.j(rgVar3, at4Var2.b)) {
                            at4Var2.b = rgVar3;
                            u63 u63Var2 = at4Var2.d;
                            if (u63Var2 != null) {
                                iw4 iw4Var = bt4Var.D;
                                od1 od1Var = bt4Var.E;
                                int i = bt4Var.G;
                                boolean z22 = bt4Var.H;
                                int i2 = bt4Var.I;
                                int i3 = bt4Var.J;
                                ps psVar = bt4Var.M;
                                u63Var2.a = rgVar3;
                                u63Var2.f(iw4Var);
                                u63Var2.b = od1Var;
                                u63Var2.c = i;
                                u63Var2.d = z22;
                                u63Var2.e = i2;
                                u63Var2.f = i3;
                                u63Var2.g = s31Var;
                                u63Var2.h = psVar;
                                u63Var2.s = (u63Var2.s << 2) | 2;
                                u63Var2.m = null;
                                u63Var2.o = null;
                                u63Var2.q = -1;
                                u63Var2.p = -1;
                                u63Var2.r = null;
                            }
                        }
                        b33.M(bt4Var);
                        x92.E(bt4Var);
                        o35.P(bt4Var);
                        return Boolean.TRUE;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        at4 at4Var3 = bt4Var.R;
                        if (at4Var3 == null) {
                            z2 = false;
                        } else {
                            bg1 bg1Var = bt4Var.N;
                            if (bg1Var != null) {
                                bg1Var.k(at4Var3);
                            }
                            at4 at4Var4 = bt4Var.R;
                            if (at4Var4 != null) {
                                at4Var4.c = booleanValue;
                            }
                            b33.M(bt4Var);
                            x92.E(bt4Var);
                            o35.P(bt4Var);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        hb4Var.b(sa4.n, new r1(null, new vf3(this, (byte) 12)));
        eb4.a(hb4Var, zs4Var2);
    }
}
