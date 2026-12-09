package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xl5 {
    public static final void a(int i, bg1 bg1Var, bg1 bg1Var2, ih1 ih1Var, g53 g53Var) {
        g53 g53Var2;
        long floatToRawIntBits;
        boolean z;
        Object obj;
        boolean z2;
        Object obj2;
        bg1Var.getClass();
        bg1Var2.getClass();
        ih1Var.e0(1964484663);
        int i2 = i | (ih1Var.h(bg1Var) ? 4 : 2) | (ih1Var.h(bg1Var2) ? 32 : 16) | 384;
        byte b = 0;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            float D = ((tu0) ih1Var.j(qc0.h)).D(148.0f);
            Object P = ih1Var.P();
            Object obj3 = yb0.a;
            Object obj4 = P;
            if (P == obj3) {
                Object x = ux5.x(new qc3(0L));
                ih1Var.m0(x);
                obj4 = x;
            }
            w83 w83Var = (w83) obj4;
            Object P2 = ih1Var.P();
            Object obj5 = P2;
            if (P2 == obj3) {
                Object x2 = ux5.x(new rh4(0L));
                ih1Var.m0(x2);
                obj5 = x2;
            }
            w83 w83Var2 = (w83) obj5;
            Object P3 = ih1Var.P();
            Object obj6 = P3;
            if (P3 == obj3) {
                Object x3 = ux5.x(null);
                ih1Var.m0(x3);
                obj6 = x3;
            }
            w83 w83Var3 = (w83) obj6;
            qc3 qc3Var = (qc3) w83Var3.getValue();
            if (qc3Var != null) {
                floatToRawIntBits = qc3Var.a;
            } else {
                float intBitsToFloat = Float.intBitsToFloat((int) (((rh4) w83Var2.getValue()).a >> 32)) / 2.0f;
                floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (((rh4) w83Var2.getValue()).a & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
            }
            boolean z3 = (i2 & 14) == 4;
            Object P4 = ih1Var.P();
            Object obj7 = P4;
            if (z3 || P4 == obj3) {
                Object g80Var = new g80(bg1Var, w83Var, b);
                ih1Var.m0(g80Var);
                obj7 = g80Var;
            }
            bg1 bg1Var3 = (bg1) obj7;
            Integer num = (Integer) bg1Var3.k(new qc3(floatToRawIntBits));
            boolean f = ((i2 & 112) == 32) | ih1Var.f(num);
            Object P5 = ih1Var.P();
            Object obj8 = P5;
            if (f || P5 == obj3) {
                Object v5Var = new v5(num, bg1Var2, (byte) 8);
                ih1Var.m0(v5Var);
                obj8 = v5Var;
            }
            w83 F = ux5.F((zf1) obj8, ih1Var);
            String d = ho4.d(2131755397, ih1Var);
            g53 V = kp0.V(th4.c, "colorLoupe");
            Object P6 = ih1Var.P();
            Object obj9 = P6;
            if (P6 == obj3) {
                Object h80Var = new h80(w83Var, w83Var2, (byte) 0);
                ih1Var.m0(h80Var);
                obj9 = h80Var;
            }
            g53 F2 = d7.F(V, (bg1) obj9);
            boolean c = ih1Var.c(D) | ih1Var.f(F);
            Object P7 = ih1Var.P();
            Object obj10 = P7;
            if (c || P7 == obj3) {
                Object l80Var = new l80(D, w83Var3, w83Var2, F);
                ih1Var.m0(l80Var);
                obj10 = l80Var;
            }
            t45 t45Var = t45.a;
            g53 a = tq4.a(F2, t45Var, (PointerInputEventHandler) obj10);
            Object P8 = ih1Var.P();
            if (P8 == obj3) {
                z = false;
                Object m80Var = new m80(w83Var3, w83Var2, false ? 1 : 0);
                ih1Var.m0(m80Var);
                obj = m80Var;
            } else {
                z = false;
                obj = P8;
            }
            g53 a2 = tq4.a(a, t45Var, (PointerInputEventHandler) obj);
            i33 c2 = wz.c(g70.p, z);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, a2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            boolean a3 = rh4.a(((rh4) w83Var2.getValue()).a, 0L);
            d53 d53Var = d53.a;
            if (a3) {
                ih1Var.d0(-1815789691);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1817846231);
                boolean e = ih1Var.e(floatToRawIntBits) | ih1Var.c(D);
                Object P9 = ih1Var.P();
                Object obj11 = P9;
                if (e || P9 == obj3) {
                    Object i80Var = new i80(floatToRawIntBits, D, (byte) 0);
                    ih1Var.m0(i80Var);
                    obj11 = i80Var;
                }
                g53 k = th4.k(ux5.y(d53Var, (bg1) obj11), 148.0f);
                boolean f2 = ih1Var.f(d) | ih1Var.f(F);
                Object P10 = ih1Var.P();
                if (f2 || P10 == obj3) {
                    z2 = false;
                    Object j80Var = new j80(d, F, false ? 1 : 0);
                    ih1Var.m0(j80Var);
                    obj2 = j80Var;
                } else {
                    z2 = false;
                    obj2 = P10;
                }
                g53 b2 = va4.b(k, z2, (bg1) obj2);
                boolean f3 = ih1Var.f(num) | ih1Var.e(floatToRawIntBits) | ih1Var.f(bg1Var3);
                Object P11 = ih1Var.P();
                Object obj12 = P11;
                if (f3 || P11 == obj3) {
                    Object inVar = new in(num, floatToRawIntBits, bg1Var3);
                    ih1Var.m0(inVar);
                    obj12 = inVar;
                }
                n63.b(b2, (bg1) obj12, ih1Var, 0);
                ih1Var.q(false);
            }
            ih1Var.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kl(bg1Var, bg1Var2, g53Var2, false, i, (byte) 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0076 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean b(defpackage.zc1 r7, defpackage.rd r8) {
        /*
            uc1 r0 = r7.j1()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L81
            r1 = 3
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L35
            if (r0 == r3) goto L81
            if (r0 != r1) goto L31
            boolean r0 = e(r7, r8)
            if (r0 != 0) goto L77
            oc1 r0 = r7.g1()
            boolean r0 = r0.a
            if (r0 == 0) goto L2d
            java.lang.Object r7 = r8.k(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L2e
        L2d:
            r7 = r2
        L2e:
            if (r7 == 0) goto L76
            goto L77
        L31:
            defpackage.g24.c()
            return r2
        L35:
            zc1 r0 = defpackage.dy6.e(r7)
            java.lang.String r5 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L7d
            uc1 r6 = r0.j1()
            int r6 = r6.ordinal()
            if (r6 == 0) goto L78
            if (r6 == r4) goto L55
            if (r6 == r3) goto L78
            if (r6 == r1) goto L51
            defpackage.g24.c()
            return r2
        L51:
            defpackage.kp.w(r5)
            return r2
        L55:
            boolean r1 = b(r0, r8)
            if (r1 != 0) goto L77
            boolean r7 = d(r7, r0, r3, r8)
            if (r7 != 0) goto L77
            oc1 r7 = r0.g1()
            boolean r7 = r7.a
            if (r7 == 0) goto L76
            java.lang.Object r7 = r8.k(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L76
            goto L77
        L76:
            return r2
        L77:
            return r4
        L78:
            boolean r7 = d(r7, r0, r3, r8)
            return r7
        L7d:
            defpackage.kp.w(r5)
            return r2
        L81:
            boolean r7 = e(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl5.b(zc1, rd):boolean");
    }

    public static final boolean c(zc1 zc1Var, rd rdVar) {
        int ordinal = zc1Var.j1().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                zc1 e = dy6.e(zc1Var);
                if (e != null) {
                    return c(e, rdVar) || d(zc1Var, e, 1, rdVar);
                }
                kp.w("ActiveParent must have a focusedChild");
                return false;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return zc1Var.g1().a ? ((Boolean) rdVar.k(zc1Var)).booleanValue() : f(zc1Var, rdVar);
                }
                g24.c();
                return false;
            }
        }
        return f(zc1Var, rdVar);
    }

    public static final boolean d(final zc1 zc1Var, final zc1 zc1Var2, final int i, final rd rdVar) {
        if (g(zc1Var, zc1Var2, i, rdVar)) {
            return true;
        }
        final zc1 f = ((mc1) ((n6) x92.Y(zc1Var)).getFocusOwner()).f();
        Boolean bool = (Boolean) wo6.b(zc1Var, i, new bg1() { // from class: ag3
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                dy dyVar = (dy) obj;
                zc1 zc1Var3 = zc1Var;
                if (zc1.this != ((mc1) ((n6) x92.Y(zc1Var3)).getFocusOwner()).f()) {
                    return Boolean.TRUE;
                }
                boolean g = xl5.g(zc1Var3, zc1Var2, i, rdVar);
                Boolean valueOf = Boolean.valueOf(g);
                if (g || !dyVar.a()) {
                    return valueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean e(zc1 zc1Var, rd rdVar) {
        zc1[] zc1VarArr = new zc1[16];
        if (!zc1Var.o.B) {
            h72.b("visitChildren called on an unattached node");
        }
        z83 z83Var = new z83(new f53[16]);
        f53 f53Var = zc1Var.o;
        f53 f53Var2 = f53Var.t;
        if (f53Var2 == null) {
            x92.h(z83Var, f53Var);
        } else {
            z83Var.b(f53Var2);
        }
        int i = 0;
        while (true) {
            int i2 = z83Var.q;
            if (i2 == 0) {
                break;
            }
            f53 f53Var3 = (f53) z83Var.k(i2 - 1);
            if ((f53Var3.r & 1024) == 0) {
                x92.h(z83Var, f53Var3);
            } else {
                while (true) {
                    if (f53Var3 == null) {
                        break;
                    }
                    if ((f53Var3.q & 1024) != 0) {
                        z83 z83Var2 = null;
                        while (f53Var3 != null) {
                            if (f53Var3 instanceof zc1) {
                                zc1 zc1Var2 = (zc1) f53Var3;
                                int i3 = i + 1;
                                if (zc1VarArr.length < i3) {
                                    int length = zc1VarArr.length;
                                    ?? r10 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(zc1VarArr, 0, r10, 0, length);
                                    zc1VarArr = r10;
                                }
                                zc1VarArr[i] = zc1Var2;
                                i = i3;
                            } else if ((f53Var3.q & 1024) != 0 && (f53Var3 instanceof gr0)) {
                                int i4 = 0;
                                for (f53 f53Var4 = ((gr0) f53Var3).D; f53Var4 != null; f53Var4 = f53Var4.t) {
                                    if ((f53Var4.q & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            f53Var3 = f53Var4;
                                        } else {
                                            if (z83Var2 == null) {
                                                z83Var2 = new z83(new f53[16]);
                                            }
                                            if (f53Var3 != null) {
                                                z83Var2.b(f53Var3);
                                                f53Var3 = null;
                                            }
                                            z83Var2.b(f53Var4);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            f53Var3 = x92.O(z83Var2);
                        }
                    } else {
                        f53Var3 = f53Var3.t;
                    }
                }
            }
        }
        Arrays.sort(zc1VarArr, 0, i, cd1.p);
        int i5 = i - 1;
        if (i5 < zc1VarArr.length) {
            while (i5 >= 0) {
                zc1 zc1Var3 = zc1VarArr[i5];
                if (dy6.f(zc1Var3) && b(zc1Var3, rdVar)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean f(zc1 zc1Var, rd rdVar) {
        zc1[] zc1VarArr = new zc1[16];
        if (!zc1Var.o.B) {
            h72.b("visitChildren called on an unattached node");
        }
        z83 z83Var = new z83(new f53[16]);
        f53 f53Var = zc1Var.o;
        f53 f53Var2 = f53Var.t;
        if (f53Var2 == null) {
            x92.h(z83Var, f53Var);
        } else {
            z83Var.b(f53Var2);
        }
        int i = 0;
        while (true) {
            int i2 = z83Var.q;
            if (i2 == 0) {
                break;
            }
            f53 f53Var3 = (f53) z83Var.k(i2 - 1);
            if ((f53Var3.r & 1024) == 0) {
                x92.h(z83Var, f53Var3);
            } else {
                while (true) {
                    if (f53Var3 == null) {
                        break;
                    }
                    if ((f53Var3.q & 1024) != 0) {
                        z83 z83Var2 = null;
                        while (f53Var3 != null) {
                            if (f53Var3 instanceof zc1) {
                                zc1 zc1Var2 = (zc1) f53Var3;
                                int i3 = i + 1;
                                if (zc1VarArr.length < i3) {
                                    int length = zc1VarArr.length;
                                    ?? r10 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(zc1VarArr, 0, r10, 0, length);
                                    zc1VarArr = r10;
                                }
                                zc1VarArr[i] = zc1Var2;
                                i = i3;
                            } else if ((f53Var3.q & 1024) != 0 && (f53Var3 instanceof gr0)) {
                                int i4 = 0;
                                for (f53 f53Var4 = ((gr0) f53Var3).D; f53Var4 != null; f53Var4 = f53Var4.t) {
                                    if ((f53Var4.q & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            f53Var3 = f53Var4;
                                        } else {
                                            if (z83Var2 == null) {
                                                z83Var2 = new z83(new f53[16]);
                                            }
                                            if (f53Var3 != null) {
                                                z83Var2.b(f53Var3);
                                                f53Var3 = null;
                                            }
                                            z83Var2.b(f53Var4);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            f53Var3 = x92.O(z83Var2);
                        }
                    } else {
                        f53Var3 = f53Var3.t;
                    }
                }
            }
        }
        Arrays.sort(zc1VarArr, 0, i, cd1.p);
        for (int i5 = 0; i5 < i; i5++) {
            zc1 zc1Var3 = zc1VarArr[i5];
            if (dy6.f(zc1Var3) && c(zc1Var3, rdVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0197 A[EDGE_INSN: B:151:0x0197->B:132:0x0197 BREAK  A[LOOP:5: B:91:0x012c->B:146:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012e  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean g(defpackage.zc1 r12, defpackage.zc1 r13, int r14, defpackage.rd r15) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl5.g(zc1, zc1, int, rd):boolean");
    }
}
