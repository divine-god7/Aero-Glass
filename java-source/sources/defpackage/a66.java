package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class a66 {
    public static final f44 a;
    public static final f44 b;
    public static final f44 c;
    public static final f44 d;
    public static final f44 e;

    static {
        byte b2 = 15;
        a = new f44(new nk3((byte) 18), new zd3((byte) 23), b2);
        b = new f44(new nk3((byte) 19), new zd3((byte) 24), b2);
        c = new f44(new nk3((byte) 20), new zd3((byte) 25), b2);
        d = new f44(new nk3((byte) 21), new zd3((byte) 26), b2);
        e = new f44(new nk3((byte) 22), new zd3((byte) 27), b2);
    }

    public static final void a(final si1 si1Var, final zf1 zf1Var, g53 g53Var, final yf yfVar, final vy3 vy3Var, final zf1 zf1Var2, final String str, final boolean z, final zf1 zf1Var3, final bg1 bg1Var, final yy0 yy0Var, final bg1 bg1Var2, hm4 hm4Var, ih1 ih1Var, final int i) {
        int i2;
        final g53 g53Var2;
        final hm4 hm4Var2;
        int i3;
        g53 g53Var3;
        hm4 hm4Var3;
        bm4 bm4Var;
        iq3 iq3Var;
        ai0 ai0Var;
        byte b2;
        iq3 T;
        bm4 bm4Var2;
        w83 w83Var;
        String str2;
        boolean z2;
        final bg1 bg1Var3;
        hm4 hm4Var4;
        w83 w83Var2;
        b32 b32Var;
        Object neVar;
        hm4 hm4Var5;
        hm4 hm4Var6;
        w83 w83Var3;
        ih1 ih1Var2 = ih1Var;
        zf1Var.getClass();
        ih1Var2.e0(-1004441245);
        if ((i & 6) == 0) {
            i2 = (ih1Var2.f(si1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var2.h(zf1Var) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            i4 |= (i & 4096) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= ih1Var2.f(vy3Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= ih1Var2.h(zf1Var2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= ih1Var2.f(str) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= ih1Var2.g(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= ih1Var2.h(zf1Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= ih1Var2.h(bg1Var) ? 536870912 : 268435456;
        }
        int i5 = i4;
        int i6 = (ih1Var2.h(bg1Var2) ? ' ' : (char) 16) | 134;
        if (ih1Var2.U(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 147) == 146) ? false : true)) {
            ih1Var2.Z();
            if ((i & 1) == 0 || ih1Var2.B()) {
                i85 a2 = bu2.a(ih1Var2);
                if (a2 == null) {
                    kp.w("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                hm4 hm4Var7 = (hm4) tn4.k(fz3.a(hm4.class), a2, null, x92.Q(wn4.h(a2), ih1Var2), wn4.g(a2), ih1Var2);
                i3 = i6 & (-897);
                g53Var3 = d53.a;
                hm4Var3 = hm4Var7;
            } else {
                ih1Var2.X();
                i3 = i6 & (-897);
                g53Var3 = g53Var;
                hm4Var3 = hm4Var;
            }
            ih1Var2.r();
            w83 l = u42.l(hm4Var3.k, ih1Var2, 0, 7);
            Context context = (Context) ih1Var2.j(e7.b);
            boolean h = ((i5 & 3670016) == 1048576) | ih1Var2.h(hm4Var3);
            Object P = ih1Var2.P();
            Object obj = yb0.a;
            if (h || P == obj) {
                P = new zl4(str, hm4Var3, (ne0) null);
                ih1Var2.m0(P);
            }
            kp0.n((pg1) P, ih1Var2, t45.a);
            w83 l2 = u42.l(hm4Var3.i, ih1Var2, 0, 7);
            Object P2 = ih1Var2.P();
            if (P2 == obj) {
                P2 = ux5.x(str);
                ih1Var2.m0(P2);
            }
            w83 w83Var4 = (w83) P2;
            String str3 = ((bm4) l2.getValue()).a;
            boolean f = ih1Var2.f(l2);
            Object P3 = ih1Var2.P();
            if (f || P3 == obj) {
                P3 = new am4(l2, w83Var4, null, (byte) 0);
                ih1Var2.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var2, str3);
            if (((String) w83Var4.getValue()).length() <= 0 || ((bm4) l2.getValue()).a.length() != 0) {
                bm4Var = (bm4) l2.getValue();
            } else {
                bm4 bm4Var3 = (bm4) l2.getValue();
                String str4 = (String) w83Var4.getValue();
                f94 f94Var = bm4Var3.b;
                s52 s52Var = bm4Var3.c;
                s52 s52Var2 = bm4Var3.d;
                boolean z3 = bm4Var3.e;
                bk bkVar = bm4Var3.f;
                bk bkVar2 = bm4Var3.g;
                str4.getClass();
                f94Var.getClass();
                s52Var.getClass();
                s52Var2.getClass();
                bm4Var = new bm4(str4, f94Var, s52Var, s52Var2, z3, bkVar, bkVar2);
            }
            bm4 bm4Var4 = bm4Var;
            final bg1 U = kp0.U(ih1Var2);
            final b32 b32Var2 = (b32) ih1Var2.j(rj1.a);
            b70 b70Var = (b70) ih1Var2.j(qc0.f);
            Object P4 = ih1Var2.P();
            if (P4 == obj) {
                P4 = kp0.y(ih1Var2);
                ih1Var2.m0(P4);
            }
            ai0 ai0Var2 = (ai0) P4;
            int i7 = i3;
            String d2 = ho4.d(2131756053, ih1Var2);
            String d3 = ho4.d(2131756058, ih1Var2);
            String d4 = ho4.d(2131756073, ih1Var2);
            Object P5 = ih1Var2.P();
            if (P5 == obj) {
                iq3Var = null;
                P5 = ux5.x(null);
                ih1Var2.m0(P5);
            } else {
                iq3Var = null;
            }
            w83 w83Var5 = (w83) P5;
            String d5 = ho4.d(2131756060, ih1Var2);
            final y4 y4Var = (y4) ih1Var2.j(g5.a);
            d3 d3Var = new d3((byte) 4);
            boolean h2 = ih1Var2.h(y4Var) | ih1Var2.h(hm4Var3);
            Object P6 = ih1Var2.P();
            if (h2 || P6 == obj) {
                ai0Var = ai0Var2;
                b2 = 0;
                P6 = new wl4(y4Var, hm4Var3, b2);
                ih1Var2.m0(P6);
            } else {
                ai0Var = ai0Var2;
                b2 = 0;
            }
            k13 b0 = w70.b0(d3Var, (bg1) P6, ih1Var2, b2);
            boolean h3 = ih1Var2.h(hm4Var3);
            Object P7 = ih1Var2.P();
            if (h3 || P7 == obj) {
                P7 = new fa4((Object) hm4Var3, (byte) 4);
                ih1Var2.m0(P7);
            }
            kp0.i(hm4Var3, (bg1) P7, ih1Var2);
            w83 F = ux5.F(bg1Var2, ih1Var2);
            if (yy0Var == null) {
                ih1Var2.d0(-268797404);
                ih1Var2.q(false);
                T = iq3Var;
            } else {
                ih1Var2.d0(-268797403);
                boolean f2 = ih1Var2.f(bm4Var4) | ih1Var2.h(y4Var) | ih1Var2.h(hm4Var3) | ih1Var2.f(F);
                Object P8 = ih1Var2.P();
                if (f2 || P8 == obj) {
                    P8 = new b(bm4Var4, y4Var, hm4Var3, F);
                    ih1Var2.m0(P8);
                }
                T = b33.T(yy0Var, (pg1) P8, ih1Var2, 0);
                ih1Var2.q(false);
            }
            int i8 = i5 & 112;
            boolean f3 = (i8 == 32) | ih1Var2.f(l) | ih1Var2.h(hm4Var3) | ih1Var2.f(bm4Var4);
            Object P9 = ih1Var2.P();
            if (f3 || P9 == obj) {
                P9 = new j5(hm4Var3, bm4Var4, l, zf1Var, (byte) 16);
                bm4Var2 = bm4Var4;
                w83Var = l;
                ih1Var2.m0(P9);
            } else {
                w83Var = l;
                bm4Var2 = bm4Var4;
            }
            w83 w83Var6 = w83Var;
            n63.a(false, (zf1) P9, ih1Var2, 0, 1);
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, g53Var3);
            sb0.d.getClass();
            ih1Var2.g0();
            g53 g53Var4 = g53Var3;
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c2);
            lo4.d(c53.s, ih1Var2, l3);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U2);
            l14 l14Var = hm4Var3.b;
            int i9 = i5 & 234881024;
            boolean h4 = ((i5 & 458752) == 131072) | ih1Var2.h(hm4Var3) | (i9 == 67108864) | ih1Var2.f(b32Var2) | ih1Var2.f(d5);
            Object P10 = ih1Var2.P();
            if (h4 || P10 == obj) {
                P10 = new ol(hm4Var3, zf1Var3, zf1Var2, b32Var2, d5, w83Var4, (byte) 5);
                ih1Var2.m0(P10);
            }
            bg1 bg1Var4 = (bg1) P10;
            boolean h5 = ih1Var2.h(y4Var) | (i9 == 67108864) | ih1Var2.h(hm4Var3) | ih1Var2.f(U) | ih1Var2.f(bm4Var2) | (i8 == 32) | ih1Var2.f(b32Var2) | ih1Var2.f(d2);
            Object P11 = ih1Var2.P();
            if (h5 || P11 == obj) {
                P11 = new uj1((Object) hm4Var3, (Object) U, (Object) y4Var, (Object) bm4Var2, zf1Var3, (Object) b32Var2, (Object) d2, (lg1) zf1Var, (byte) 3);
                str2 = d2;
                ih1Var2.m0(P11);
            } else {
                str2 = d2;
            }
            pg1 pg1Var = (pg1) P11;
            boolean h6 = ih1Var2.h(hm4Var3) | (i8 == 32) | ih1Var2.f(b32Var2) | ih1Var2.f(str2) | ih1Var2.h(y4Var) | (i9 == 67108864) | ih1Var2.f(U);
            Object P12 = ih1Var2.P();
            if (h6 || P12 == obj) {
                final byte b3 = 0;
                final String str5 = str2;
                final hm4 hm4Var8 = hm4Var3;
                P12 = new pg1() { // from class: xl4
                    @Override // defpackage.pg1
                    public final Object f(Object obj2, Object obj3) {
                        byte b4 = b3;
                        t45 t45Var = t45.a;
                        zf1 zf1Var4 = zf1Var;
                        String str6 = str5;
                        b32 b32Var3 = b32Var2;
                        zf1 zf1Var5 = zf1Var3;
                        y4 y4Var2 = y4Var;
                        bg1 bg1Var5 = U;
                        hm4 hm4Var9 = hm4Var8;
                        af1 af1Var = (af1) obj2;
                        vy3 vy3Var2 = (vy3) obj3;
                        switch (b4) {
                            case u42.s /* 0 */:
                                af1Var.getClass();
                                vy3Var2.getClass();
                                me2 h7 = hm4Var9.c.h(new sn(af1Var.a, af1Var.b, af1Var.c), kp0.X(vy3Var2), (Bundle) bg1Var5.k(vy3Var2));
                                a66.b(y4Var2, zf1Var5, e94.q, h7);
                                a66.c(b32Var3, str6, hm4Var9, zf1Var4, h7);
                                break;
                            default:
                                af1Var.getClass();
                                vy3Var2.getClass();
                                me2 h8 = hm4Var9.c.h(new sn(af1Var.a, af1Var.b, af1Var.c), kp0.X(vy3Var2), (Bundle) bg1Var5.k(vy3Var2));
                                if (h8 == me2.o) {
                                    Map singletonMap = Collections.singletonMap("action", "open");
                                    singletonMap.getClass();
                                    y4Var2.a(new c5("shortcut_pin", singletonMap));
                                    zf1Var5.a();
                                }
                                a66.c(b32Var3, str6, hm4Var9, zf1Var4, h8);
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var2.m0(P12);
            }
            pg1 pg1Var2 = (pg1) P12;
            boolean h7 = ih1Var2.h(hm4Var3) | (i8 == 32) | ih1Var2.f(b32Var2) | ih1Var2.f(str2) | ih1Var2.h(y4Var) | (i9 == 67108864);
            Object P13 = ih1Var2.P();
            if (h7 || P13 == obj) {
                final byte b4 = 0;
                final String str6 = str2;
                final hm4 hm4Var9 = hm4Var3;
                P13 = new bg1() { // from class: tl4
                    @Override // defpackage.bg1
                    public final Object k(Object obj2) {
                        Object obj3;
                        byte b5 = b4;
                        me2 me2Var = me2.p;
                        t45 t45Var = t45.a;
                        zf1 zf1Var4 = zf1Var;
                        String str7 = str6;
                        b32 b32Var3 = b32Var2;
                        zf1 zf1Var5 = zf1Var3;
                        y4 y4Var2 = y4Var;
                        hm4 hm4Var10 = hm4Var9;
                        switch (b5) {
                            case u42.s /* 0 */:
                                xd4 xd4Var = (xd4) obj2;
                                xd4Var.getClass();
                                c23 c23Var = hm4Var10.d;
                                c23Var.getClass();
                                ((vb) c23Var.q).getClass();
                                Iterator it = vb.c.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj3 = it.next();
                                        if (x92.j(((ub) obj3).a, xd4Var.a)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                ub ubVar = (ub) obj3;
                                Intent addFlags = ubVar != null ? new Intent(ubVar.b).addFlags(268435456) : null;
                                if (addFlags != null) {
                                    me2Var = pl6.c((Context) c23Var.p, addFlags);
                                }
                                a66.b(y4Var2, zf1Var5, e94.s, me2Var);
                                a66.c(b32Var3, str7, hm4Var10, zf1Var4, me2Var);
                                break;
                            case 1:
                                ze1 ze1Var = (ze1) obj2;
                                ze1Var.getClass();
                                c23 c23Var2 = hm4Var10.d;
                                c23Var2.getClass();
                                me2 c3 = pl6.c((Context) c23Var2.p, new Intent("android.intent.action.VIEW", ContactsContract.Contacts.getLookupUri(ze1Var.a, ze1Var.b)));
                                a66.b(y4Var2, zf1Var5, e94.r, c3);
                                a66.c(b32Var3, str7, hm4Var10, zf1Var4, c3);
                                break;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                String str8 = (String) obj2;
                                str8.getClass();
                                c23 c23Var3 = hm4Var10.d;
                                c23Var3.getClass();
                                Intent putExtra = new Intent("android.intent.action.WEB_SEARCH").putExtra("query", str8);
                                putExtra.getClass();
                                Context context2 = (Context) c23Var3.p;
                                me2 c4 = pl6.c(context2, putExtra);
                                if (c4 == me2Var) {
                                    Uri parse = Uri.parse(nt4.c("https://www.google.com/search?q=", Uri.encode(str8)));
                                    parse.getClass();
                                    c4 = pl6.c(context2, new Intent("android.intent.action.VIEW", parse));
                                }
                                a66.b(y4Var2, zf1Var5, e94.t, c4);
                                a66.c(b32Var3, str7, hm4Var10, zf1Var4, c4);
                                break;
                            default:
                                String str9 = (String) obj2;
                                str9.getClass();
                                c23 c23Var4 = hm4Var10.d;
                                c23Var4.getClass();
                                Uri parse2 = Uri.parse(nt4.c("market://search?q=", Uri.encode(str9)));
                                parse2.getClass();
                                Intent intent = new Intent("android.intent.action.VIEW", parse2);
                                Context context3 = (Context) c23Var4.p;
                                me2 c5 = pl6.c(context3, intent);
                                if (c5 == me2Var) {
                                    Uri parse3 = Uri.parse(nt4.c("https://play.google.com/store/search?q=", Uri.encode(str9)));
                                    parse3.getClass();
                                    c5 = pl6.c(context3, new Intent("android.intent.action.VIEW", parse3));
                                }
                                a66.b(y4Var2, zf1Var5, e94.u, c5);
                                a66.c(b32Var3, str7, hm4Var10, zf1Var4, c5);
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var2.m0(P13);
            }
            bg1 bg1Var5 = (bg1) P13;
            boolean h8 = ih1Var2.h(hm4Var3) | (i8 == 32) | ih1Var2.f(b32Var2) | ih1Var2.f(str2) | ih1Var2.h(y4Var) | (i9 == 67108864);
            Object P14 = ih1Var2.P();
            if (h8 || P14 == obj) {
                final byte b5 = 1;
                final String str7 = str2;
                final hm4 hm4Var10 = hm4Var3;
                P14 = new bg1() { // from class: tl4
                    @Override // defpackage.bg1
                    public final Object k(Object obj2) {
                        Object obj3;
                        byte b52 = b5;
                        me2 me2Var = me2.p;
                        t45 t45Var = t45.a;
                        zf1 zf1Var4 = zf1Var;
                        String str72 = str7;
                        b32 b32Var3 = b32Var2;
                        zf1 zf1Var5 = zf1Var3;
                        y4 y4Var2 = y4Var;
                        hm4 hm4Var102 = hm4Var10;
                        switch (b52) {
                            case u42.s /* 0 */:
                                xd4 xd4Var = (xd4) obj2;
                                xd4Var.getClass();
                                c23 c23Var = hm4Var102.d;
                                c23Var.getClass();
                                ((vb) c23Var.q).getClass();
                                Iterator it = vb.c.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj3 = it.next();
                                        if (x92.j(((ub) obj3).a, xd4Var.a)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                ub ubVar = (ub) obj3;
                                Intent addFlags = ubVar != null ? new Intent(ubVar.b).addFlags(268435456) : null;
                                if (addFlags != null) {
                                    me2Var = pl6.c((Context) c23Var.p, addFlags);
                                }
                                a66.b(y4Var2, zf1Var5, e94.s, me2Var);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, me2Var);
                                break;
                            case 1:
                                ze1 ze1Var = (ze1) obj2;
                                ze1Var.getClass();
                                c23 c23Var2 = hm4Var102.d;
                                c23Var2.getClass();
                                me2 c3 = pl6.c((Context) c23Var2.p, new Intent("android.intent.action.VIEW", ContactsContract.Contacts.getLookupUri(ze1Var.a, ze1Var.b)));
                                a66.b(y4Var2, zf1Var5, e94.r, c3);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, c3);
                                break;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                String str8 = (String) obj2;
                                str8.getClass();
                                c23 c23Var3 = hm4Var102.d;
                                c23Var3.getClass();
                                Intent putExtra = new Intent("android.intent.action.WEB_SEARCH").putExtra("query", str8);
                                putExtra.getClass();
                                Context context2 = (Context) c23Var3.p;
                                me2 c4 = pl6.c(context2, putExtra);
                                if (c4 == me2Var) {
                                    Uri parse = Uri.parse(nt4.c("https://www.google.com/search?q=", Uri.encode(str8)));
                                    parse.getClass();
                                    c4 = pl6.c(context2, new Intent("android.intent.action.VIEW", parse));
                                }
                                a66.b(y4Var2, zf1Var5, e94.t, c4);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, c4);
                                break;
                            default:
                                String str9 = (String) obj2;
                                str9.getClass();
                                c23 c23Var4 = hm4Var102.d;
                                c23Var4.getClass();
                                Uri parse2 = Uri.parse(nt4.c("market://search?q=", Uri.encode(str9)));
                                parse2.getClass();
                                Intent intent = new Intent("android.intent.action.VIEW", parse2);
                                Context context3 = (Context) c23Var4.p;
                                me2 c5 = pl6.c(context3, intent);
                                if (c5 == me2Var) {
                                    Uri parse3 = Uri.parse(nt4.c("https://play.google.com/store/search?q=", Uri.encode(str9)));
                                    parse3.getClass();
                                    c5 = pl6.c(context3, new Intent("android.intent.action.VIEW", parse3));
                                }
                                a66.b(y4Var2, zf1Var5, e94.u, c5);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, c5);
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var2.m0(P14);
            }
            bg1 bg1Var6 = (bg1) P14;
            boolean h9 = ih1Var2.h(hm4Var3) | (i8 == 32) | ih1Var2.f(b32Var2) | ih1Var2.f(str2) | ih1Var2.h(y4Var) | (i9 == 67108864);
            Object P15 = ih1Var2.P();
            if (h9 || P15 == obj) {
                final byte b6 = 2;
                final String str8 = str2;
                final hm4 hm4Var11 = hm4Var3;
                P15 = new bg1() { // from class: tl4
                    @Override // defpackage.bg1
                    public final Object k(Object obj2) {
                        Object obj3;
                        byte b52 = b6;
                        me2 me2Var = me2.p;
                        t45 t45Var = t45.a;
                        zf1 zf1Var4 = zf1Var;
                        String str72 = str8;
                        b32 b32Var3 = b32Var2;
                        zf1 zf1Var5 = zf1Var3;
                        y4 y4Var2 = y4Var;
                        hm4 hm4Var102 = hm4Var11;
                        switch (b52) {
                            case u42.s /* 0 */:
                                xd4 xd4Var = (xd4) obj2;
                                xd4Var.getClass();
                                c23 c23Var = hm4Var102.d;
                                c23Var.getClass();
                                ((vb) c23Var.q).getClass();
                                Iterator it = vb.c.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj3 = it.next();
                                        if (x92.j(((ub) obj3).a, xd4Var.a)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                ub ubVar = (ub) obj3;
                                Intent addFlags = ubVar != null ? new Intent(ubVar.b).addFlags(268435456) : null;
                                if (addFlags != null) {
                                    me2Var = pl6.c((Context) c23Var.p, addFlags);
                                }
                                a66.b(y4Var2, zf1Var5, e94.s, me2Var);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, me2Var);
                                break;
                            case 1:
                                ze1 ze1Var = (ze1) obj2;
                                ze1Var.getClass();
                                c23 c23Var2 = hm4Var102.d;
                                c23Var2.getClass();
                                me2 c3 = pl6.c((Context) c23Var2.p, new Intent("android.intent.action.VIEW", ContactsContract.Contacts.getLookupUri(ze1Var.a, ze1Var.b)));
                                a66.b(y4Var2, zf1Var5, e94.r, c3);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, c3);
                                break;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                String str82 = (String) obj2;
                                str82.getClass();
                                c23 c23Var3 = hm4Var102.d;
                                c23Var3.getClass();
                                Intent putExtra = new Intent("android.intent.action.WEB_SEARCH").putExtra("query", str82);
                                putExtra.getClass();
                                Context context2 = (Context) c23Var3.p;
                                me2 c4 = pl6.c(context2, putExtra);
                                if (c4 == me2Var) {
                                    Uri parse = Uri.parse(nt4.c("https://www.google.com/search?q=", Uri.encode(str82)));
                                    parse.getClass();
                                    c4 = pl6.c(context2, new Intent("android.intent.action.VIEW", parse));
                                }
                                a66.b(y4Var2, zf1Var5, e94.t, c4);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, c4);
                                break;
                            default:
                                String str9 = (String) obj2;
                                str9.getClass();
                                c23 c23Var4 = hm4Var102.d;
                                c23Var4.getClass();
                                Uri parse2 = Uri.parse(nt4.c("market://search?q=", Uri.encode(str9)));
                                parse2.getClass();
                                Intent intent = new Intent("android.intent.action.VIEW", parse2);
                                Context context3 = (Context) c23Var4.p;
                                me2 c5 = pl6.c(context3, intent);
                                if (c5 == me2Var) {
                                    Uri parse3 = Uri.parse(nt4.c("https://play.google.com/store/search?q=", Uri.encode(str9)));
                                    parse3.getClass();
                                    c5 = pl6.c(context3, new Intent("android.intent.action.VIEW", parse3));
                                }
                                a66.b(y4Var2, zf1Var5, e94.u, c5);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, c5);
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var2.m0(P15);
            }
            bg1 bg1Var7 = (bg1) P15;
            boolean h10 = ih1Var2.h(hm4Var3) | (i8 == 32) | ih1Var2.f(b32Var2) | ih1Var2.f(str2) | ih1Var2.h(y4Var) | (i9 == 67108864);
            Object P16 = ih1Var2.P();
            if (h10 || P16 == obj) {
                final byte b7 = 3;
                final String str9 = str2;
                final hm4 hm4Var12 = hm4Var3;
                P16 = new bg1() { // from class: tl4
                    @Override // defpackage.bg1
                    public final Object k(Object obj2) {
                        Object obj3;
                        byte b52 = b7;
                        me2 me2Var = me2.p;
                        t45 t45Var = t45.a;
                        zf1 zf1Var4 = zf1Var;
                        String str72 = str9;
                        b32 b32Var3 = b32Var2;
                        zf1 zf1Var5 = zf1Var3;
                        y4 y4Var2 = y4Var;
                        hm4 hm4Var102 = hm4Var12;
                        switch (b52) {
                            case u42.s /* 0 */:
                                xd4 xd4Var = (xd4) obj2;
                                xd4Var.getClass();
                                c23 c23Var = hm4Var102.d;
                                c23Var.getClass();
                                ((vb) c23Var.q).getClass();
                                Iterator it = vb.c.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj3 = it.next();
                                        if (x92.j(((ub) obj3).a, xd4Var.a)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                ub ubVar = (ub) obj3;
                                Intent addFlags = ubVar != null ? new Intent(ubVar.b).addFlags(268435456) : null;
                                if (addFlags != null) {
                                    me2Var = pl6.c((Context) c23Var.p, addFlags);
                                }
                                a66.b(y4Var2, zf1Var5, e94.s, me2Var);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, me2Var);
                                break;
                            case 1:
                                ze1 ze1Var = (ze1) obj2;
                                ze1Var.getClass();
                                c23 c23Var2 = hm4Var102.d;
                                c23Var2.getClass();
                                me2 c3 = pl6.c((Context) c23Var2.p, new Intent("android.intent.action.VIEW", ContactsContract.Contacts.getLookupUri(ze1Var.a, ze1Var.b)));
                                a66.b(y4Var2, zf1Var5, e94.r, c3);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, c3);
                                break;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                String str82 = (String) obj2;
                                str82.getClass();
                                c23 c23Var3 = hm4Var102.d;
                                c23Var3.getClass();
                                Intent putExtra = new Intent("android.intent.action.WEB_SEARCH").putExtra("query", str82);
                                putExtra.getClass();
                                Context context2 = (Context) c23Var3.p;
                                me2 c4 = pl6.c(context2, putExtra);
                                if (c4 == me2Var) {
                                    Uri parse = Uri.parse(nt4.c("https://www.google.com/search?q=", Uri.encode(str82)));
                                    parse.getClass();
                                    c4 = pl6.c(context2, new Intent("android.intent.action.VIEW", parse));
                                }
                                a66.b(y4Var2, zf1Var5, e94.t, c4);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, c4);
                                break;
                            default:
                                String str92 = (String) obj2;
                                str92.getClass();
                                c23 c23Var4 = hm4Var102.d;
                                c23Var4.getClass();
                                Uri parse2 = Uri.parse(nt4.c("market://search?q=", Uri.encode(str92)));
                                parse2.getClass();
                                Intent intent = new Intent("android.intent.action.VIEW", parse2);
                                Context context3 = (Context) c23Var4.p;
                                me2 c5 = pl6.c(context3, intent);
                                if (c5 == me2Var) {
                                    Uri parse3 = Uri.parse(nt4.c("https://play.google.com/store/search?q=", Uri.encode(str92)));
                                    parse3.getClass();
                                    c5 = pl6.c(context3, new Intent("android.intent.action.VIEW", parse3));
                                }
                                a66.b(y4Var2, zf1Var5, e94.u, c5);
                                a66.c(b32Var3, str72, hm4Var102, zf1Var4, c5);
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var2.m0(P16);
            }
            bg1 bg1Var8 = (bg1) P16;
            ai0 ai0Var3 = ai0Var;
            boolean h11 = ih1Var2.h(ai0Var3) | ih1Var2.h(b70Var) | ih1Var2.f(b32Var2) | ih1Var2.f(d3) | ih1Var2.f(bm4Var2) | ih1Var2.h(y4Var);
            Object P17 = ih1Var2.P();
            if (h11 || P17 == obj) {
                P17 = new ol(ai0Var3, b32Var2, d3, bm4Var2, y4Var, b70Var, (byte) 6);
                ih1Var2.m0(P17);
            }
            bg1 bg1Var9 = (bg1) P17;
            boolean h12 = ih1Var2.h(y4Var) | ih1Var2.h(b0);
            Object P18 = ih1Var2.P();
            if (h12 || P18 == obj) {
                z2 = false;
                P18 = new yl4(y4Var, b0, (byte) 0);
                ih1Var2.m0(P18);
            } else {
                z2 = false;
            }
            zf1 zf1Var4 = (zf1) P18;
            boolean h13 = ih1Var2.h(y4Var) | (i9 == 67108864 ? true : z2) | ih1Var2.h(hm4Var3) | (i8 == 32 ? true : z2) | ((i5 & 1879048192) == 536870912 ? true : z2);
            Object P19 = ih1Var2.P();
            if (h13 || P19 == obj) {
                P19 = new l9((Object) y4Var, (Object) zf1Var3, bg1Var, (Object) hm4Var3, (Object) zf1Var, (byte) 16);
                ih1Var2.m0(P19);
            }
            bg1 bg1Var10 = (bg1) P19;
            boolean h14 = ih1Var2.h(hm4Var3) | ((i7 & 112) == 32 ? true : z2) | ih1Var2.f(T);
            Object P20 = ih1Var2.P();
            byte b8 = 8;
            if (h14 || P20 == obj) {
                P20 = new l74(hm4Var3, bg1Var2, T, b8);
                ih1Var2.m0(P20);
            }
            pg1 pg1Var3 = (pg1) P20;
            boolean h15 = ih1Var2.h(hm4Var3) | ih1Var2.f(U) | ih1Var2.h(y4Var) | (i9 == 67108864 ? true : z2) | (i8 == 32 ? true : z2) | ih1Var2.f(b32Var2) | ih1Var2.f(str2);
            Object P21 = ih1Var2.P();
            if (h15 || P21 == obj) {
                final byte b9 = 1;
                final String str10 = str2;
                final hm4 hm4Var13 = hm4Var3;
                bg1Var3 = U;
                P21 = new pg1() { // from class: xl4
                    @Override // defpackage.pg1
                    public final Object f(Object obj2, Object obj3) {
                        byte b42 = b9;
                        t45 t45Var = t45.a;
                        zf1 zf1Var42 = zf1Var;
                        String str62 = str10;
                        b32 b32Var3 = b32Var2;
                        zf1 zf1Var5 = zf1Var3;
                        y4 y4Var2 = y4Var;
                        bg1 bg1Var52 = bg1Var3;
                        hm4 hm4Var92 = hm4Var13;
                        af1 af1Var = (af1) obj2;
                        vy3 vy3Var2 = (vy3) obj3;
                        switch (b42) {
                            case u42.s /* 0 */:
                                af1Var.getClass();
                                vy3Var2.getClass();
                                me2 h72 = hm4Var92.c.h(new sn(af1Var.a, af1Var.b, af1Var.c), kp0.X(vy3Var2), (Bundle) bg1Var52.k(vy3Var2));
                                a66.b(y4Var2, zf1Var5, e94.q, h72);
                                a66.c(b32Var3, str62, hm4Var92, zf1Var42, h72);
                                break;
                            default:
                                af1Var.getClass();
                                vy3Var2.getClass();
                                me2 h82 = hm4Var92.c.h(new sn(af1Var.a, af1Var.b, af1Var.c), kp0.X(vy3Var2), (Bundle) bg1Var52.k(vy3Var2));
                                if (h82 == me2.o) {
                                    Map singletonMap = Collections.singletonMap("action", "open");
                                    singletonMap.getClass();
                                    y4Var2.a(new c5("shortcut_pin", singletonMap));
                                    zf1Var5.a();
                                }
                                a66.c(b32Var3, str62, hm4Var92, zf1Var42, h82);
                                break;
                        }
                        return t45Var;
                    }
                };
                hm4Var4 = hm4Var13;
                ih1Var2.m0(P21);
            } else {
                bg1Var3 = U;
                hm4Var4 = hm4Var3;
            }
            pg1 pg1Var4 = (pg1) P21;
            Object P22 = ih1Var2.P();
            if (P22 == obj) {
                w83Var2 = w83Var5;
                P22 = new el(w83Var2, (byte) 6);
                ih1Var2.m0(P22);
            } else {
                w83Var2 = w83Var5;
            }
            nu nuVar = new nu(pg1Var, pg1Var2, bg1Var5, bg1Var6, bg1Var7, bg1Var8, bg1Var9, zf1Var4, bg1Var10, pg1Var3, pg1Var4, (pg1) P22);
            int i10 = i5 << 3;
            int i11 = i10 & 112;
            int i12 = i5 << 9;
            String str11 = str2;
            w83 w83Var7 = w83Var2;
            xf6.l(bm4Var2, si1Var, l14Var, bg1Var4, null, nuVar, yfVar, vy3Var, z, false, ih1Var2, i11 | (i12 & 3670016) | (i12 & 29360128) | (i10 & 234881024), 528);
            ol4 ol4Var = (ol4) w83Var6.getValue();
            bg1 bg1Var11 = bg1Var3;
            boolean f4 = ih1Var2.f(w83Var6) | ih1Var2.h(hm4Var4) | (i8 == 32) | ih1Var2.f(b32Var2) | ih1Var2.f(str11) | ih1Var2.h(y4Var) | (i9 == 67108864) | ih1Var2.f(bg1Var11);
            Object P23 = ih1Var2.P();
            if (f4 || P23 == obj) {
                P23 = new ul4(hm4Var4, bg1Var11, w83Var6, y4Var, zf1Var3, b32Var2, str11, zf1Var);
                b32Var = b32Var2;
                ih1Var2.m0(P23);
            } else {
                b32Var = b32Var2;
            }
            bg1 bg1Var12 = (bg1) P23;
            boolean h16 = ih1Var2.h(hm4Var4) | ih1Var2.h(y4Var) | ih1Var2.f(b32Var) | ih1Var2.f(d4);
            Object P24 = ih1Var2.P();
            if (h16 || P24 == obj) {
                hm4Var5 = hm4Var4;
                neVar = new ne((Object) hm4Var5, (Object) y4Var, (Object) b32Var, (Object) d4, (byte) 17);
                ih1Var2.m0(neVar);
            } else {
                neVar = P24;
                hm4Var5 = hm4Var4;
            }
            bg1 bg1Var13 = (bg1) neVar;
            boolean h17 = ih1Var2.h(hm4Var5) | (i8 == 32) | ih1Var2.f(b32Var) | ih1Var2.f(str11) | ih1Var2.f(w83Var6);
            Object P25 = ih1Var2.P();
            if (h17 || P25 == obj) {
                P25 = new l9((Object) hm4Var5, (Object) w83Var6, (Object) b32Var, (Object) str11, (Object) zf1Var, (byte) 15);
                ih1Var2.m0(P25);
            }
            bg1 bg1Var14 = (bg1) P25;
            boolean h18 = ih1Var2.h(context) | ih1Var2.h(hm4Var5);
            Object P26 = ih1Var2.P();
            if (h18 || P26 == obj) {
                P26 = new le4((Object) context, (Object) hm4Var5, (byte) 2);
                ih1Var2.m0(P26);
            }
            bg1 bg1Var15 = (bg1) P26;
            boolean h19 = ih1Var2.h(hm4Var5);
            Object P27 = ih1Var2.P();
            if (h19 || P27 == obj) {
                hm4 hm4Var14 = hm4Var5;
                P27 = new g74(0, hm4Var14, hm4.class, "dismissMenu", "dismissMenu()V", 0, (byte) 1);
                hm4Var6 = hm4Var14;
                ih1Var2.m0(P27);
            } else {
                hm4Var6 = hm4Var5;
            }
            xf6.m(ol4Var, si1Var, bg1Var12, bg1Var13, bg1Var14, bg1Var15, (zf1) ((ah1) P27), ih1Var2, 8 | i11);
            ih1Var2 = ih1Var2;
            dm3 dm3Var = (dm3) w83Var7.getValue();
            boolean h20 = ih1Var2.h(hm4Var6) | ih1Var2.h(y4Var);
            Object P28 = ih1Var2.P();
            if (h20 || P28 == obj) {
                w83Var3 = w83Var7;
                P28 = new cy2(hm4Var6, y4Var, w83Var3, (byte) 11);
                ih1Var2.m0(P28);
            } else {
                w83Var3 = w83Var7;
            }
            bg1 bg1Var16 = (bg1) P28;
            Object P29 = ih1Var2.P();
            if (P29 == obj) {
                P29 = new by1(w83Var3, (byte) 28);
                ih1Var2.m0(P29);
            }
            xf6.o(dm3Var, si1Var, bg1Var16, (zf1) P29, ih1Var2, i11 | 3072);
            ih1Var2.q(true);
            hm4Var2 = hm4Var6;
            g53Var2 = g53Var4;
        } else {
            ih1Var2.X();
            g53Var2 = g53Var;
            hm4Var2 = hm4Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1() { // from class: vl4
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(i | 1);
                    a66.a(si1.this, zf1Var, g53Var2, yfVar, vy3Var, zf1Var2, str, z, zf1Var3, bg1Var, yy0Var, bg1Var2, hm4Var2, (ih1) obj2, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void b(y4 y4Var, zf1 zf1Var, e94 e94Var, me2 me2Var) {
        if (me2Var == me2.o) {
            Map singletonMap = Collections.singletonMap("kind", e94Var.o);
            singletonMap.getClass();
            y4Var.a(new c5("search_result_open", singletonMap));
            zf1Var.a();
        }
    }

    public static final void c(b32 b32Var, String str, hm4 hm4Var, zf1 zf1Var, me2 me2Var) {
        if (me2Var == me2.o || me2Var == me2.r) {
            hm4Var.Z();
            zf1Var.a();
        } else if (b32Var != null) {
            b32Var.a(str, true);
        }
    }
}
