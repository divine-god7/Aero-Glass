package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class jg0 {
    public static final ig0 a = ig0.v;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v18 */
    public static final void a(si1 si1Var, zf1 zf1Var, g53 g53Var, eg0 eg0Var, pb2 pb2Var, boolean z, qg0 qg0Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        qg0 qg0Var2;
        ?? r10;
        ih1 ih1Var2;
        int i2;
        qg0 qg0Var3;
        g53 g53Var3;
        Context context;
        Object neVar;
        b32 b32Var;
        String str;
        b32 b32Var2;
        ne0 ne0Var;
        String str2;
        qg0 qg0Var4;
        String str3;
        ah1 ah1Var;
        y4 y4Var;
        String str4;
        b32 b32Var3;
        Object l9Var;
        bg1 bg1Var;
        b32 b32Var4;
        final qg0 qg0Var5;
        final y4 y4Var2;
        bg1 bg1Var2;
        zf1Var.getClass();
        ih1Var.e0(402385038);
        int i3 = i | (ih1Var.f(si1Var) ? 4 : 2) | (ih1Var.h(zf1Var) ? 32 : 16) | 3456 | (ih1Var.f(eg0Var) ? 16384 : 8192) | (ih1Var.f(pb2Var) ? 131072 : 65536) | (ih1Var.g(z) ? 1048576 : 524288) | 4194304;
        if (ih1Var.U(i3 & 1, (4793491 & i3) != 4793490)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                i85 a2 = bu2.a(ih1Var);
                if (a2 == null) {
                    kp.w("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                r10 = 0;
                ih1Var2 = ih1Var;
                i2 = i3 & (-29360129);
                qg0Var3 = (qg0) tn4.k(fz3.a(qg0.class), a2, null, x92.Q(wn4.h(a2), ih1Var), wn4.g(a2), ih1Var);
                g53Var3 = d53.a;
            } else {
                ih1Var.X();
                i2 = i3 & (-29360129);
                g53Var3 = g53Var;
                r10 = 0;
                ih1Var2 = ih1Var;
                qg0Var3 = qg0Var;
            }
            int i4 = i2;
            ih1Var2.r();
            w83 l = u42.l(qg0Var3.i, ih1Var2, r10, 7);
            Context context2 = (Context) ih1Var2.j(e7.b);
            y4 y4Var3 = (y4) ih1Var2.j(g5.a);
            b32 b32Var5 = (b32) ih1Var2.j(rj1.a);
            String d = ho4.d(2131755381, ih1Var2);
            boolean h = ih1Var2.h(qg0Var3);
            Object P = ih1Var2.P();
            Object obj = yb0.a;
            if (h || P == obj) {
                P = new w((Object) qg0Var3, (byte) 17);
                ih1Var2.m0(P);
            }
            kp0.i(qg0Var3, (bg1) P, ih1Var2);
            int i5 = i4 & 112;
            n63.a(r10, zf1Var, ih1Var2, i5, 1);
            Object P2 = ih1Var2.P();
            if (P2 == obj) {
                P2 = ux5.x(Boolean.FALSE);
                ih1Var2.m0(P2);
            }
            w83 w83Var = (w83) P2;
            boolean h2 = (i5 == 32 ? true : r10) | ih1Var2.h(context2) | ih1Var2.f(b32Var5) | ih1Var2.f(d);
            Object P3 = ih1Var2.P();
            if (h2 || P3 == obj) {
                context = context2;
                b32Var = b32Var5;
                str = d;
                neVar = new ne((Object) zf1Var, (Object) context, (Object) b32Var, (Object) str, (byte) 4);
                ih1Var2.m0(neVar);
            } else {
                context = context2;
                b32Var = b32Var5;
                str = d;
                neVar = P3;
            }
            bg1 bg1Var3 = (bg1) neVar;
            String d2 = ho4.d(2131755374, ih1Var2);
            dm3 dm3Var = new dm3(null, Boolean.FALSE);
            boolean h3 = ih1Var2.h(context);
            Object P4 = ih1Var2.P();
            if (h3 || P4 == obj) {
                b32Var2 = b32Var;
                ne0Var = null;
                P4 = new p((Object) context, ne0Var, (byte) 4);
                ih1Var2.m0(P4);
            } else {
                b32Var2 = b32Var;
                ne0Var = null;
            }
            w83 P5 = or4.P(dm3Var, context, (pg1) P4, ih1Var2, 6);
            kg0 kg0Var = (kg0) l.getValue();
            Object lg0Var = pb2Var != null ? new lg0(pb2Var.b, pb2Var.c, pb2Var.d, pb2Var.e, (String) ((dm3) P5.getValue()).o, ((Boolean) ((dm3) P5.getValue()).p).booleanValue()) : ne0Var;
            boolean h4 = ih1Var2.h(qg0Var3);
            Object P6 = ih1Var2.P();
            if (h4 || P6 == obj) {
                qg0 qg0Var6 = qg0Var3;
                str2 = str;
                P6 = new w8(1, qg0Var6, qg0.class, "setVolume", "setVolume(F)V", 0, (byte) 6);
                qg0Var4 = qg0Var6;
                ih1Var2.m0(P6);
            } else {
                str2 = str;
                qg0Var4 = qg0Var3;
            }
            ah1 ah1Var2 = (ah1) P6;
            boolean h5 = ih1Var2.h(y4Var3) | ih1Var2.h(context) | (i5 == 32) | ih1Var2.h(qg0Var4) | ih1Var2.f(bg1Var3);
            Object P7 = ih1Var2.P();
            if (h5 || P7 == obj) {
                str3 = str2;
                ah1Var = ah1Var2;
                y4Var = y4Var3;
                str4 = d2;
                b32Var3 = b32Var2;
                l9 l9Var2 = new l9((Object) y4Var, (Object) context, (Object) zf1Var, (Object) qg0Var4, (Object) bg1Var3, (byte) 3);
                ih1Var2.m0(l9Var2);
                P7 = l9Var2;
            } else {
                str3 = str2;
                ah1Var = ah1Var2;
                y4Var = y4Var3;
                str4 = d2;
                b32Var3 = b32Var2;
            }
            bg1 bg1Var4 = (bg1) P7;
            boolean h6 = ih1Var2.h(qg0Var4) | ih1Var2.h(y4Var) | (i5 == 32) | ih1Var2.h(context) | ih1Var2.f(b32Var3) | ih1Var2.f(str3);
            Object P8 = ih1Var2.P();
            if (h6 || P8 == obj) {
                Context context3 = context;
                y4 y4Var4 = y4Var;
                qg0 qg0Var7 = qg0Var4;
                b32 b32Var6 = b32Var3;
                bg1Var = bg1Var3;
                l9Var = new l9(qg0Var7, y4Var4, zf1Var, b32Var6, str3, context3);
                b32Var4 = b32Var6;
                qg0Var4 = qg0Var7;
                y4Var = y4Var4;
                context = context3;
                ih1Var2.m0(l9Var);
            } else {
                l9Var = P8;
                b32Var4 = b32Var3;
                bg1Var = bg1Var3;
            }
            bg1 bg1Var5 = (bg1) l9Var;
            boolean h7 = ih1Var2.h(qg0Var4) | ih1Var2.h(y4Var) | ih1Var2.f(bg1Var) | ih1Var2.h(context);
            Object P9 = ih1Var2.P();
            if (h7 || P9 == obj) {
                y4 y4Var5 = y4Var;
                qg0 qg0Var8 = qg0Var4;
                P9 = new l9((Object) qg0Var8, (Object) y4Var5, bg1Var, (Object) context, (Object) w83Var, (byte) 5);
                qg0Var5 = qg0Var8;
                y4Var2 = y4Var5;
                ih1Var2.m0(P9);
            } else {
                y4Var2 = y4Var;
                qg0Var5 = qg0Var4;
            }
            bg1 bg1Var6 = (bg1) P9;
            bg1 bg1Var7 = (bg1) ah1Var;
            boolean h8 = ih1Var2.h(y4Var2) | ih1Var2.h(qg0Var5);
            Object P10 = ih1Var2.P();
            if (h8 || P10 == obj) {
                final byte b = 0;
                P10 = new zf1() { // from class: fg0
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b2 = b;
                        t45 t45Var = t45.a;
                        qg0 qg0Var9 = qg0Var5;
                        y4 y4Var6 = y4Var2;
                        switch (b2) {
                            case u42.s /* 0 */:
                                Map singletonMap = Collections.singletonMap("control", "play_pause");
                                singletonMap.getClass();
                                y4Var6.a(new c5("control_use", singletonMap));
                                qg0Var9.c.c();
                                break;
                            case 1:
                                Map singletonMap2 = Collections.singletonMap("control", "next");
                                singletonMap2.getClass();
                                y4Var6.a(new c5("control_use", singletonMap2));
                                qg0Var9.c.next();
                                break;
                            default:
                                Map singletonMap3 = Collections.singletonMap("control", "previous");
                                singletonMap3.getClass();
                                y4Var6.a(new c5("control_use", singletonMap3));
                                qg0Var9.c.previous();
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var2.m0(P10);
            }
            zf1 zf1Var2 = (zf1) P10;
            boolean h9 = ih1Var2.h(y4Var2) | ih1Var2.h(qg0Var5);
            Object P11 = ih1Var2.P();
            if (h9 || P11 == obj) {
                final byte b2 = 1;
                P11 = new zf1() { // from class: fg0
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b22 = b2;
                        t45 t45Var = t45.a;
                        qg0 qg0Var9 = qg0Var5;
                        y4 y4Var6 = y4Var2;
                        switch (b22) {
                            case u42.s /* 0 */:
                                Map singletonMap = Collections.singletonMap("control", "play_pause");
                                singletonMap.getClass();
                                y4Var6.a(new c5("control_use", singletonMap));
                                qg0Var9.c.c();
                                break;
                            case 1:
                                Map singletonMap2 = Collections.singletonMap("control", "next");
                                singletonMap2.getClass();
                                y4Var6.a(new c5("control_use", singletonMap2));
                                qg0Var9.c.next();
                                break;
                            default:
                                Map singletonMap3 = Collections.singletonMap("control", "previous");
                                singletonMap3.getClass();
                                y4Var6.a(new c5("control_use", singletonMap3));
                                qg0Var9.c.previous();
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var2.m0(P11);
            }
            zf1 zf1Var3 = (zf1) P11;
            boolean h10 = ih1Var2.h(y4Var2) | ih1Var2.h(qg0Var5);
            Object P12 = ih1Var2.P();
            if (h10 || P12 == obj) {
                final byte b3 = 2;
                P12 = new zf1() { // from class: fg0
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b22 = b3;
                        t45 t45Var = t45.a;
                        qg0 qg0Var9 = qg0Var5;
                        y4 y4Var6 = y4Var2;
                        switch (b22) {
                            case u42.s /* 0 */:
                                Map singletonMap = Collections.singletonMap("control", "play_pause");
                                singletonMap.getClass();
                                y4Var6.a(new c5("control_use", singletonMap));
                                qg0Var9.c.c();
                                break;
                            case 1:
                                Map singletonMap2 = Collections.singletonMap("control", "next");
                                singletonMap2.getClass();
                                y4Var6.a(new c5("control_use", singletonMap2));
                                qg0Var9.c.next();
                                break;
                            default:
                                Map singletonMap3 = Collections.singletonMap("control", "previous");
                                singletonMap3.getClass();
                                y4Var6.a(new c5("control_use", singletonMap3));
                                qg0Var9.c.previous();
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var2.m0(P12);
            }
            zf1 zf1Var4 = (zf1) P12;
            boolean h11 = ih1Var2.h(y4Var2);
            Object P13 = ih1Var2.P();
            if (h11 || P13 == obj) {
                P13 = new la(y4Var2, (byte) 11);
                ih1Var2.m0(P13);
            }
            zf1 zf1Var5 = (zf1) P13;
            boolean h12 = ih1Var2.h(y4Var2) | ih1Var2.f(b32Var4) | ih1Var2.f(str4);
            Object P14 = ih1Var2.P();
            if (h12 || P14 == obj) {
                bg1Var2 = bg1Var7;
                P14 = new c((Object) y4Var2, (Object) b32Var4, (Object) str4, (byte) 13);
                ih1Var2.m0(P14);
            } else {
                bg1Var2 = bg1Var7;
            }
            zf1 zf1Var6 = (zf1) P14;
            boolean h13 = ih1Var2.h(y4Var2);
            Object P15 = ih1Var2.P();
            if (h13 || P15 == obj) {
                P15 = new gg0(y4Var2, (byte) 0);
                ih1Var2.m0(P15);
            }
            bg1 bg1Var8 = (bg1) P15;
            boolean h14 = ih1Var2.h(y4Var2) | ih1Var2.h(qg0Var5);
            Object P16 = ih1Var2.P();
            if (h14 || P16 == obj) {
                P16 = new kk3((Object) y4Var2, (Object) qg0Var5, (byte) 14);
                ih1Var2.m0(P16);
            }
            qg0 qg0Var9 = qg0Var5;
            int i6 = i4 << 3;
            g53 g53Var4 = g53Var3;
            cg0.e(kg0Var, si1Var, g53Var4, new te0(bg1Var4, bg1Var5, bg1Var6, bg1Var2, zf1Var2, zf1Var3, zf1Var4, zf1Var, zf1Var5, zf1Var6, bg1Var8, (pg1) P16), eg0Var, lg0Var, z, null, ih1Var, (i6 & 112) | 24960 | (458752 & i6) | (i6 & 29360128), 256);
            g53Var2 = g53Var4;
            qg0Var2 = qg0Var9;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            qg0Var2 = qg0Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ii(si1Var, zf1Var, g53Var2, eg0Var, pb2Var, z, qg0Var2, i);
        }
    }
}
