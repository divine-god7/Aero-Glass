package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class o26 {
    public static final void a(final List list, final String str, final List list2, final s32 s32Var, final si1 si1Var, final boolean z, final bg1 bg1Var, final bg1 bg1Var2, final zf1 zf1Var, final zf1 zf1Var2, g53 g53Var, final yf yfVar, ih1 ih1Var, final int i, final int i2) {
        final g53 g53Var2;
        list.getClass();
        s32Var.getClass();
        bg1Var.getClass();
        bg1Var2.getClass();
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(-2049284485);
        int i3 = i | (ih1Var.f(list) ? 4 : 2) | (ih1Var.f(str) ? 32 : 16) | (ih1Var.f(list2) ? 256 : 128) | (ih1Var.f(s32Var) ? 2048 : 1024) | (ih1Var.f(si1Var) ? 16384 : 8192) | (ih1Var.g(z) ? 131072 : 65536) | (ih1Var.h(bg1Var) ? 1048576 : 524288) | (ih1Var.h(bg1Var2) ? 8388608 : 4194304) | (ih1Var.h(zf1Var) ? 67108864 : 33554432) | (ih1Var.h(zf1Var2) ? 536870912 : 268435456);
        int i4 = i2 | 6;
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 32 : 16;
        }
        int i5 = i4;
        if (ih1Var.U(i3 & 1, ((306783379 & i3) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            c81 c81Var = th4.c;
            boolean z2 = (1879048192 & i3) == 536870912;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z2 || P == g70Var) {
                P = new om(zf1Var2, (byte) 9);
                ih1Var.m0(P);
            }
            t45 t45Var = t45.a;
            g53 a = tq4.a(c81Var, t45Var, (PointerInputEventHandler) P);
            i33 c = wz.c(g70.w, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, a);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            b33.d(yfVar, null, ih1Var, (i5 >> 3) & 14);
            d53 d53Var = d53.a;
            g53 V = kp0.V(d53Var, "iconPacks");
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = fj.n;
                ih1Var.m0(P2);
            }
            rm1.d(si1Var, tq4.a(V, t45Var, (PointerInputEventHandler) P2), ho4.d(2131755466, ih1Var), null, zf1Var2, false, null, yfVar, null, d7.I(-904229142, new qg1() { // from class: y32
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((z80) obj).getClass();
                    byte b = 0;
                    if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                        g53 c2 = ef6.c(d53.a, ef6.b(ih1Var2), true);
                        float f = ip1.a;
                        g53 G = u42.G(c2, 0.0f, 5.0f, 0.0f, 0.0f, 13);
                        y80 a2 = w80.a(new np(22.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 0);
                        int hashCode2 = Long.hashCode(ih1Var2.T);
                        to3 l2 = ih1Var2.l();
                        g53 U2 = w70.U(ih1Var2, G);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(gl2.g0);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(c53.t, ih1Var2, a2);
                        lo4.d(c53.s, ih1Var2, l2);
                        lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode2));
                        lo4.c(ih1Var2);
                        lo4.d(c53.r, ih1Var2, U2);
                        String d = ho4.d(2131755465, ih1Var2);
                        bg1 bg1Var3 = bg1Var;
                        List list3 = list2;
                        String str2 = str;
                        s32 s32Var2 = s32Var;
                        vl1.d(null, null, d, 0.0f, d7.I(-394505284, new b(bg1Var3, list3, str2, s32Var2, (byte) 16), ih1Var2), ih1Var2, 24576, 11);
                        ih1Var2.d0(584642797);
                        List list4 = list;
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            vl1.d(null, null, null, 0.0f, d7.I(986565635, new nl((u32) it.next(), bg1Var3, list3, str2, s32Var2), ih1Var2), ih1Var2, 24576, 15);
                        }
                        ih1Var2.q(false);
                        vl1.d(null, null, ho4.d(2131755460, ih1Var2), 0.0f, d7.I(-1706828365, new b42(b, bg1Var2, z), ih1Var2), ih1Var2, 24576, 11);
                        vl1.d(null, null, ho4.d(list4.isEmpty() ? 2131755462 : 2131755461, ih1Var2) + "\n\n" + ho4.d(2131755457, ih1Var2) + "\n\n" + ho4.d(2131755463, ih1Var2), 0.0f, d7.I(-1484916684, new jl0(zf1Var, (byte) 7), ih1Var2), ih1Var2, 24576, 11);
                        ih1Var2.q(true);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i3 >> 12) & 14) | 805306368 | ((i3 >> 15) & 57344) | (29360128 & (i5 << 18)), 360);
            ih1Var.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(list, str, list2, s32Var, si1Var, z, bg1Var, bg1Var2, zf1Var, zf1Var2, g53Var2, yfVar, i, i2) { // from class: a42
                public final /* synthetic */ int A;
                public final /* synthetic */ List o;
                public final /* synthetic */ String p;
                public final /* synthetic */ List q;
                public final /* synthetic */ s32 r;
                public final /* synthetic */ si1 s;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ bg1 u;
                public final /* synthetic */ bg1 v;
                public final /* synthetic */ zf1 w;
                public final /* synthetic */ zf1 x;
                public final /* synthetic */ g53 y;
                public final /* synthetic */ yf z;

                {
                    this.A = i2;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    int Z2 = e44.Z(this.A);
                    o26.a(this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (ih1) obj, Z, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void b(final List list, final ab0 ab0Var, ih1 ih1Var, final int i) {
        ey3 u;
        pg1 pg1Var;
        ih1Var.e0(-258446831);
        int i2 = (ih1Var.f(list) ? 4 : 2) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (!ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            ih1Var.X();
        } else {
            if (list.isEmpty()) {
                u = ih1Var.u();
                if (u != null) {
                    pg1Var = new pg1(list, ab0Var, i, b) { // from class: z32
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ List p;
                        public final /* synthetic */ ab0 q;

                        {
                            this.o = b;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b3 = this.o;
                            t45 t45Var = t45.a;
                            ab0 ab0Var2 = this.q;
                            List list2 = this.p;
                            ih1 ih1Var2 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case u42.s /* 0 */:
                                    o26.b(list2, ab0Var2, ih1Var2, e44.Z(49));
                                    break;
                                default:
                                    o26.b(list2, ab0Var2, ih1Var2, e44.Z(49));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    u.d = pg1Var;
                }
                return;
            }
            g53 D = u42.D(th4.d(d53.a, 1.0f), 16.0f, 10.0f);
            u44 a = t44.a(x92.f, g70.y, ih1Var, 6);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, D);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ih1Var.d0(770447935);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ab0Var.n((bk) it.next(), new ey0(44.0f), ih1Var, 432);
            }
            ih1Var.q(false);
            ih1Var.q(true);
        }
        u = ih1Var.u();
        if (u != null) {
            pg1Var = new pg1(list, ab0Var, i, b2) { // from class: z32
                public final /* synthetic */ byte o;
                public final /* synthetic */ List p;
                public final /* synthetic */ ab0 q;

                {
                    this.o = b2;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b3 = this.o;
                    t45 t45Var = t45.a;
                    ab0 ab0Var2 = this.q;
                    List list2 = this.p;
                    ih1 ih1Var2 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case u42.s /* 0 */:
                            o26.b(list2, ab0Var2, ih1Var2, e44.Z(49));
                            break;
                        default:
                            o26.b(list2, ab0Var2, ih1Var2, e44.Z(49));
                            break;
                    }
                    return t45Var;
                }
            };
            u.d = pg1Var;
        }
    }

    public static final void c(int i, ih1 ih1Var) {
        ih1 ih1Var2;
        ih1Var.e0(-1290132857);
        if (ih1Var.U(i & 1, i != 0)) {
            ih1Var2 = ih1Var;
            r32.a(uf2.e(), ho4.d(2131755458, ih1Var), null, tw4.b(o35.R(ih1Var), ih1Var), ih1Var2, 0, 4);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new se0(i, (byte) 24);
        }
    }

    public static final String d(String str) {
        return ru3.o("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '", str, "')");
    }

    public static final void e(Context context) {
        context.getClass();
        if (pl6.c(context, new Intent("android.intent.action.VIEW", Uri.parse("market://search?q=icon%20pack&c=apps"))) == me2.o) {
            return;
        }
        pl6.c(context, new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/search?q=icon%20pack&c=apps")));
    }
}
