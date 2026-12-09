package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class g26 {
    public static final void a(zf1 zf1Var, g53 g53Var, ih1 ih1Var, int i) {
        ih1Var.e0(-1810229445);
        int i2 = (ih1Var.h(zf1Var) ? 4 : 2) | i | (ih1Var.f(g53Var) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            String d = ho4.d(2131755141, ih1Var);
            g53 k = th4.k(g53Var, 44.0f);
            p44 p44Var = q44.a;
            g53 p = e44.p(d7.g(k, p44Var), false, null, new t34(0), zf1Var, 11);
            boolean f = ih1Var.f(d);
            Object P = ih1Var.P();
            if (f || P == yb0.a) {
                P = new ti(d, (byte) 25);
                ih1Var.m0(P);
            }
            g53 V = kp0.V(va4.b(p, false, (bg1) P), "volumePanelClose");
            hy hyVar = g70.t;
            i33 c = wz.c(hyVar, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, V);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z = ih1Var.S;
            zf1 zf1Var2 = gl2.g0;
            if (z) {
                ih1Var.k(zf1Var2);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var, c);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var, U);
            d53 d53Var = d53.a;
            g53 p2 = b33.p(th4.k(d53Var, 25.0f), ro.s, p44Var);
            i33 c2 = wz.c(hyVar, false);
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, p2);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(zf1Var2);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, c2);
            lo4.d(eb0Var2, ih1Var, l2);
            ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U2);
            r32.a(uf2.f(), null, th4.k(d53Var, 11.0f), b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), ih1Var, 432, 0);
            ih1Var.q(true);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kk3(zf1Var, g53Var, i, (byte) 20);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final boolean r16, final java.util.List r17, final defpackage.bg1 r18, final defpackage.pg1 r19, final defpackage.bg1 r20, final defpackage.si1 r21, defpackage.g53 r22, final defpackage.pg1 r23, boolean r24, defpackage.ih1 r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g26.b(boolean, java.util.List, bg1, pg1, bg1, si1, g53, pg1, boolean, ih1, int, int):void");
    }

    public static final void c(final b95 b95Var, final float f, final float f2, final float f3, final bg1 bg1Var, final bg1 bg1Var2, ih1 ih1Var, final int i) {
        int i2;
        Object next;
        iw4 iw4Var;
        Object obj;
        rj3 rj3Var;
        String str;
        int i3;
        g70 g70Var;
        w83 w83Var;
        int i4;
        g53 g53Var;
        d52 o;
        float f4 = f;
        float f5 = f2;
        float f6 = f3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1655497323);
        byte b = 2;
        bg1 bg1Var3 = bg1Var2;
        int i5 = i | (ih1Var2.d(b95Var.ordinal()) ? 4 : 2) | (ih1Var2.c(f4) ? 32 : 16) | (ih1Var2.c(f5) ? 256 : 128) | (ih1Var2.c(f6) ? 2048 : 1024) | (ih1Var2.h(bg1Var) ? 16384 : 8192) | (ih1Var2.h(bg1Var3) ? 131072 : 65536);
        if (ih1Var2.U(i5 & 1, (74899 & i5) != 74898)) {
            int ordinal = b95Var.ordinal();
            if (ordinal == 0) {
                i2 = 2131755149;
            } else if (ordinal == 1) {
                i2 = 2131755152;
            } else if (ordinal == 2) {
                i2 = 2131755150;
            } else {
                if (ordinal != 3) {
                    g24.c();
                    return;
                }
                i2 = 2131755147;
            }
            String d = ho4.d(i2, ih1Var2);
            int i6 = i5 >> 6;
            wv4 a = zi6.a(ih1Var2);
            tu0 tu0Var = (tu0) ih1Var2.j(qc0.h);
            iw4 a2 = iw4.a(uo.l, 0L, 0L, null, null, 0L, null, 0L, null, tr2.c, 10485759);
            boolean f7 = ih1Var2.f(d) | ((((i6 & 112) ^ 48) > 32 && ih1Var2.c(f6)) || (i6 & 48) == 32) | ih1Var2.f(tu0Var) | ih1Var2.f(a2);
            Object P = ih1Var2.P();
            g70 g70Var2 = yb0.a;
            ne0 ne0Var = null;
            if (f7 || P == g70Var2) {
                int d0 = tu0Var.d0(f6);
                Iterator it = ko4.K(d, new char[]{' '}, 6).iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int length = ((String) next).length();
                        while (true) {
                            Object next2 = it.next();
                            int length2 = ((String) next2).length();
                            if (length < length2) {
                                length = length2;
                                next = next2;
                            }
                            if (!it.hasNext()) {
                                break;
                            }
                            f4 = f;
                            f5 = f2;
                            f6 = f3;
                            bg1Var3 = bg1Var2;
                            b = b;
                            g70Var2 = g70Var2;
                            i5 = i5;
                        }
                    }
                } else {
                    next = null;
                }
                String str2 = (String) next;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = str2;
                f81 f81Var = new f81(new ox0(tb4.e0(Float.valueOf(lw4.c(a2.a.b)), new b71((byte) 28)), new b71((byte) 29), b));
                while (true) {
                    if (!f81Var.hasNext()) {
                        iw4Var = a2;
                        obj = null;
                        break;
                    } else {
                        obj = f81Var.next();
                        iw4Var = a2;
                        if (((int) (wv4.a(a, str3, iw4.a(iw4Var, 0L, wn4.j(((Number) obj).floatValue(), 4294967296L), null, null, 0L, null, 0L, null, 0, 16777213), 0L, null, 1004).c >> 32)) <= d0) {
                            break;
                        } else {
                            a2 = iw4Var;
                        }
                    }
                }
                Float f8 = (Float) obj;
                float floatValue = f8 != null ? f8.floatValue() : 8.5f;
                P = iw4.a(iw4Var, 0L, wn4.j(floatValue, 4294967296L), null, null, 0L, null, wn4.j(floatValue + 2.0f, 4294967296L), null, 0, 16646141);
                ih1Var2.m0(P);
            }
            iw4 iw4Var2 = (iw4) P;
            a32 a32Var = dq1.a;
            rj3 b2 = tj3.b(0, 0, ih1Var2);
            Object P2 = ih1Var2.P();
            if (P2 == g70Var2) {
                P2 = u42.a(b33.x(f4, 0.0f, 1.0f));
                ih1Var2.m0(P2);
            }
            re reVar = (re) P2;
            Object P3 = ih1Var2.P();
            if (P3 == g70Var2) {
                P3 = ux5.x(Boolean.FALSE);
                ih1Var2.m0(P3);
            }
            w83 w83Var2 = (w83) P3;
            Float valueOf = Float.valueOf(f4);
            Boolean bool = (Boolean) w83Var2.getValue();
            bool.getClass();
            int i7 = i5 & 112;
            boolean h = (i7 == 32) | ih1Var2.h(reVar);
            Object P4 = ih1Var2.P();
            if (h || P4 == g70Var2) {
                rj3Var = b2;
                str = d;
                i3 = i5;
                g70Var = g70Var2;
                w83Var = w83Var2;
                i4 = i7;
                xp1 xp1Var = new xp1(reVar, f4, w83Var, ne0Var, (byte) 1);
                ih1Var2.m0(xp1Var);
                P4 = xp1Var;
            } else {
                rj3Var = b2;
                str = d;
                i3 = i5;
                g70Var = g70Var2;
                w83Var = w83Var2;
                i4 = i7;
            }
            int i8 = i3 >> 3;
            kp0.o(valueOf, bool, (pg1) P4, ih1Var2);
            d53 d53Var = d53.a;
            g53 m = th4.m(d53Var, f6);
            y80 a3 = w80.a(x92.b, g70.C, ih1Var2, 48);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, m);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a3);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf2 = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf2);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            g53 l2 = th4.l(d53Var, 48.0f, f5);
            Object P5 = ih1Var2.P();
            if (P5 == g70Var) {
                g53Var = l2;
                P5 = new uc(w83Var, (byte) 20);
                ih1Var2.m0(P5);
            } else {
                g53Var = l2;
            }
            rj3 rj3Var2 = rj3Var;
            g53 l3 = dq1.l(g53Var, f, false, bg1Var, bg1Var3, rj3Var2, (bg1) P5, ih1Var2, (i8 & 57344) | i4 | 1573248 | (i8 & 7168));
            boolean f9 = ih1Var2.f(str);
            Object P6 = ih1Var2.P();
            if (f9 || P6 == g70Var) {
                P6 = new ti(str, (byte) 27);
                ih1Var2.m0(P6);
            }
            g53 V = kp0.V(va4.b(l3, false, (bg1) P6), "volumePanelSlider_" + b95Var.name());
            i33 c = wz.c(g70.p, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l4 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, V);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, c);
            lo4.d(eb0Var2, ih1Var2, l4);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            g53 a4 = tj3.a(th4.c, rj3Var2, true, 235.0f);
            Object P7 = ih1Var2.P();
            if (P7 == g70Var) {
                P7 = new b71((byte) 26);
                ih1Var2.m0(P7);
            }
            g53 p = d7.p(a4, (bg1) P7);
            p44 p44Var = q44.a;
            qo3 qo3Var = new qo3(50.0f);
            g53 g = d7.g(p, new p44(qo3Var, qo3Var, qo3Var, qo3Var));
            boolean h2 = ih1Var2.h(reVar);
            Object P8 = ih1Var2.P();
            if (h2 || P8 == g70Var) {
                P8 = new jo(reVar, (byte) 2);
                ih1Var2.m0(P8);
            }
            g53 p2 = d7.p(g, (bg1) P8);
            Object P9 = ih1Var2.P();
            if (P9 == g70Var) {
                P9 = new b71((byte) 27);
                ih1Var2.m0(P9);
            }
            wz.a(d7.r(p2, (bg1) P9), ih1Var2, 0);
            ih1Var2.q(true);
            ik4.a(ih1Var2, th4.e(d53Var, 10.0f));
            int ordinal2 = b95Var.ordinal();
            if (ordinal2 == 0) {
                o = uf2.o();
            } else if (ordinal2 == 1) {
                o = uf2.b();
            } else if (ordinal2 == 2) {
                o = (d52) uf2.w.getValue();
            } else {
                if (ordinal2 != 3) {
                    g24.c();
                    return;
                }
                o = (d52) uf2.y0.getValue();
            }
            r32.a(o, null, th4.k(d53Var, 20.0f), 0L, ih1Var, 432, 8);
            ih1Var2 = ih1Var;
            ik4.a(ih1Var2, th4.e(d53Var, 6.0f));
            nv4.b(str, null, b80.b(0.6f, ((b80) ih1Var2.j(vd0.a)).a), 0L, 0L, new vs4(3), 0L, 2, false, 2, 0, iw4Var2, ih1Var2, 0, 24960, 109562);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1(f, f2, f3, bg1Var, bg1Var2, i) { // from class: iq1
                public final /* synthetic */ float p;
                public final /* synthetic */ float q;
                public final /* synthetic */ float r;
                public final /* synthetic */ bg1 s;
                public final /* synthetic */ bg1 t;

                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(1);
                    g26.c(b95.this, this.p, this.q, this.r, this.s, this.t, (ih1) obj2, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final Object d(c23 c23Var, Activity activity, z24 z24Var, as3 as3Var) {
        t67 t67Var;
        c23Var.getClass();
        if (((pn5) z24Var).p) {
            t67Var = dh6.h(null);
        } else {
            Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
            intent.putExtra("confirmation_intent", ((pn5) z24Var).o);
            intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
            ms4 ms4Var = new ms4();
            intent.putExtra("result_receiver", new c06((Handler) c23Var.q, ms4Var));
            activity.startActivity(intent);
            t67Var = ms4Var.a;
        }
        t67Var.getClass();
        Object f = f(t67Var, as3Var);
        return f == bi0.o ? f : t45.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(defpackage.c23 r9, defpackage.pe0 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.a34
            if (r0 == 0) goto L13
            r0 = r10
            a34 r0 = (defpackage.a34) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            a34 r0 = new a34
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.r
            int r1 = r0.s
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L2d
            if (r1 != r2) goto L27
            defpackage.u42.R(r10)
            goto Lda
        L27:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            return r3
        L2d:
            defpackage.u42.R(r10)
            java.lang.Object r9 = r9.p
            wh6 r9 = (defpackage.wh6) r9
            java.lang.String r10 = r9.b
            r91 r1 = defpackage.wh6.c
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r4 = "requestInAppReview (%s)"
            r1.a(r4, r10)
            o57 r10 = r9.a
            if (r10 != 0) goto Lb4
            r9 = 0
            java.lang.Object[] r9 = new java.lang.Object[r9]
            r10 = 6
            java.lang.String r4 = "PlayCore"
            boolean r10 = android.util.Log.isLoggable(r4, r10)
            if (r10 == 0) goto L5c
            java.lang.String r10 = r1.o
            java.lang.String r1 = "Play Store app is either not installed or not the official version"
            java.lang.String r9 = defpackage.r91.c(r10, r1, r9)
            android.util.Log.e(r4, r9)
        L5c:
            y24 r9 = new y24
            com.google.android.gms.common.api.Status r10 = new com.google.android.gms.common.api.Status
            java.util.Locale r1 = java.util.Locale.getDefault()
            r4 = -1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.util.HashMap r6 = defpackage.qn5.a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            boolean r8 = r6.containsKey(r7)
            if (r8 != 0) goto L78
            java.lang.String r6 = ""
            goto L9f
        L78:
            java.lang.Object r6 = r6.get(r7)
            java.lang.String r6 = (java.lang.String) r6
            java.util.HashMap r8 = defpackage.qn5.b
            java.lang.Object r7 = r8.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r6)
            java.lang.String r6 = " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#"
            r8.append(r6)
            r8.append(r7)
            java.lang.String r6 = ")"
            r8.append(r6)
            java.lang.String r6 = r8.toString()
        L9f:
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            java.lang.String r6 = "Review Error(%d): %s"
            java.lang.String r1 = java.lang.String.format(r1, r6, r5)
            r10.<init>(r4, r1, r3, r3)
            r9.<init>(r10)
            t67 r9 = defpackage.dh6.g(r9)
            goto Lcc
        Lb4:
            ms4 r1 = new ms4
            r1.<init>()
            g86 r3 = new g86
            r3.<init>(r9, r1, r1)
            jt6 r9 = new jt6
            r9.<init>(r10, r1, r1, r3)
            android.os.Handler r10 = r10.a()
            r10.post(r9)
            t67 r9 = r1.a
        Lcc:
            r9.getClass()
            r0.s = r2
            java.lang.Object r10 = f(r9, r0)
            bi0 r9 = defpackage.bi0.o
            if (r10 != r9) goto Lda
            return r9
        Lda:
            r10.getClass()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g26.e(c23, pe0):java.lang.Object");
    }

    public static Object f(t67 t67Var, pe0 pe0Var) {
        x30 x30Var = new x30(1, n63.E(pe0Var));
        x30Var.u();
        x30Var.w(new ue(1, (byte) 9));
        if (!t67Var.i()) {
            t67Var.d(ns4.a, new tz5(new ye(x30Var, (byte) 5), (byte) 11));
            t67Var.b(new b34(x30Var));
        } else if (t67Var.j()) {
            x30Var.h(t67Var.h());
        } else {
            Exception g = t67Var.g();
            g.getClass();
            x30Var.h(new k24(g));
        }
        return x30Var.t();
    }
}
