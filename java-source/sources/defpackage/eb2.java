package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class eb2 {
    public static final float a = 32.335f;
    public static final int[] b = {5, 7, 6, 8};
    public static final int[] c = {2, 3, 1, 2};
    public static final lm4 d = or4.c0(0.75f, 300.0f, null, 4);

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final int r17, defpackage.g53 r18, long r19, long r21, defpackage.ih1 r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb2.a(int, g53, long, long, ih1, int, int):void");
    }

    public static final void b(final long j, final boolean z, final long j2, final zf1 zf1Var, final g53 g53Var, ih1 ih1Var, final int i) {
        int i2;
        g53 g53Var2;
        String str;
        ih1Var.e0(-615524653);
        if ((i & 6) == 0) {
            i2 = (ih1Var.e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.e(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            g53Var2 = g53Var;
            i2 |= ih1Var.f(g53Var2) ? 16384 : 8192;
        } else {
            g53Var2 = g53Var;
        }
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 >> 9;
            w83 F = ux5.F(zf1Var, ih1Var);
            Object a2 = zf1Var.a();
            Object[] objArr = {Long.valueOf(j)};
            boolean f = ih1Var.f(F);
            Object P = ih1Var.P();
            if (f || P == yb0.a) {
                P = new gy1(F, null, (byte) 5);
                ih1Var.m0(P);
            }
            w83 a3 = zj6.a(a2, objArr, (pg1) P, ih1Var, 0);
            long longValue = (z ? j - ((Number) a3.getValue()).longValue() : ((Number) a3.getValue()).longValue() - j) / 1000;
            if (longValue < 0) {
                longValue = 0;
            }
            long j3 = longValue / 3600;
            long j4 = (longValue % 3600) / 60;
            String E = ko4.E(2, String.valueOf(longValue % 60));
            if (j3 > 0) {
                str = j3 + ":" + ko4.E(2, String.valueOf(j4)) + ":" + E;
            } else {
                str = j4 + ":" + E;
            }
            nv4.b(str, g53Var2, j2, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.i, 0L, 0L, null, null, 0L, null, 0L, null, 0, 16777151), ih1Var, (i3 & 112) | (i2 & 896), 0, 131064);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: va2
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    eb2.b(j, z, j2, zf1Var, g53Var, (ih1) obj, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void c(d52 d52Var, long j, g53 g53Var, ih1 ih1Var, int i) {
        ih1Var.e0(-162947541);
        int i2 = (ih1Var.f(d52Var) ? 4 : 2) | i | (ih1Var.e(j) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            r32.a(d52Var, null, th4.k(g53Var, 20.0f), j, ih1Var, (i2 & 14) | 48 | ((i2 << 6) & 7168), 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new o7((Object) d52Var, j, (Object) g53Var, i, (byte) 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final defpackage.vy3 r36, final defpackage.ra2 r37, defpackage.bg1 r38, final defpackage.zf1 r39, defpackage.g53 r40, defpackage.pb2 r41, java.lang.Boolean r42, boolean r43, defpackage.zf1 r44, boolean r45, defpackage.ey0 r46, defpackage.ih1 r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb2.d(vy3, ra2, bg1, zf1, g53, pb2, java.lang.Boolean, boolean, zf1, boolean, ey0, ih1, int, int):void");
    }

    public static final void e(ra2 ra2Var, ih1 ih1Var, int i) {
        int i2;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(626807463);
        if ((i & 6) == 0) {
            i2 = i | (ih1Var2.f(ra2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (ih1Var2.U(i2 & 1, (i2 & 3) != 2)) {
            g53 G = u42.G(d53.a, 8.0f, 0.0f, 0.0f, 0.0f, 14);
            if (ra2Var instanceof pa2) {
                ih1Var2.d0(-1296514642);
                pa2 pa2Var = (pa2) ra2Var;
                z8 z8Var = pa2Var.b;
                if (z8Var != null) {
                    ih1Var2.d0(-1296454192);
                    o35.e(z8Var, d7.g(th4.k(G, 23.0f), q44.a(6.0f)), ae0.a, 0.0f, null, ih1Var, 24624, 232);
                    ih1Var2 = ih1Var;
                    ih1Var2.q(false);
                } else {
                    ih1Var2.d0(-1296189173);
                    c((d52) uf2.O.getValue(), pa2Var.c, G, ih1Var2, 384);
                    ih1Var2.q(false);
                }
                ih1Var2.q(false);
            } else if (ra2Var instanceof qa2) {
                ih1Var2.d0(1066570144);
                c(uf2.q(), ro.l, G, ih1Var2, 384);
                ih1Var2.q(false);
            } else if (ra2Var instanceof na2) {
                ih1Var2.d0(1066573119);
                c((d52) uf2.q0.getValue(), ro.d, G, ih1Var2, 384);
                ih1Var2.q(false);
            } else {
                if (!(ra2Var instanceof oa2)) {
                    throw ge.e(1066554349, ih1Var2, false);
                }
                ih1Var2.d0(1066576291);
                nv4.b(((oa2) ra2Var).a + "%", G, b80.d, 0L, 0L, null, 0L, 0, false, 0, 0, uo.i, ih1Var, 432, 0, 131064);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            }
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new dg0((Object) ra2Var, i, (byte) 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static final void f(o73 o73Var, long j, boolean z, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        ih1 ih1Var2;
        ?? r1;
        g53 g53Var3;
        ih1Var.e0(487736175);
        int i2 = i | (ih1Var.d(o73Var.ordinal()) ? 4 : 2) | (ih1Var.e(j) ? 32 : 16) | (ih1Var.g(z) ? 256 : 128);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            b72 b72Var = null;
            if (!z || booleanValue) {
                r1 = 0;
                ih1Var2 = ih1Var;
                ih1Var2.d0(274510783);
                ih1Var2.q(false);
            } else {
                ih1Var.d0(274242819);
                r1 = 0;
                b72Var = x07.a(x07.b("music", ih1Var), 0.0f, 1.0f, or4.D(or4.m0(2400, 0, d21.d, 2), null, 6), "musicTurn", ih1Var, 29112);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            }
            b72 b72Var2 = b72Var;
            g53Var2 = g53Var;
            g53 l = th4.l(g53Var2, 22.0f, 16.0f);
            o73Var.getClass();
            g53 V = kp0.V(l, "musicVisual_" + o73Var.name());
            boolean f = ((i2 & 14) == 4 ? true : r1) | ih1Var2.f(b72Var2) | ((i2 & 112) != 32 ? r1 : true);
            Object P = ih1Var2.P();
            if (f || P == yb0.a) {
                g53Var3 = V;
                in inVar = new in((byte) 4, j, b72Var2, o73Var);
                ih1Var2.m0(inVar);
                P = inVar;
            } else {
                g53Var3 = V;
            }
            n63.b(g53Var3, (bg1) P, ih1Var2, r1);
        } else {
            g53Var2 = g53Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pb(o73Var, j, z, g53Var2, i);
        }
    }

    public static final void g(int i, long j, ih1 ih1Var, int i2) {
        ih1Var.e0(-1391630617);
        int i3 = (ih1Var.d(i) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.e(j) ? 32 : 16;
        }
        byte b2 = 18;
        byte b3 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            g53 l = th4.l(d53.a, 18.0f, 12.0f);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new jq1(b2);
                ih1Var.m0(P);
            }
            g53 a2 = va4.a(l, (bg1) P);
            boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object P2 = ih1Var.P();
            if (z || P2 == g70Var) {
                P2 = new a02(i, j, b3);
                ih1Var.m0(P2);
            }
            n63.b(a2, (bg1) P2, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new wa2(i, j, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f0, code lost:
    
        if (java.lang.Math.abs(java.lang.Float.intBitsToFloat((int) (r45.c() >> 32)) - r9) < (0.1f * r7)) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(defpackage.pb2 r44, final defpackage.vy3 r45, final boolean r46, final boolean r47, final defpackage.zf1 r48, defpackage.ih1 r49, final int r50) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb2.h(pb2, vy3, boolean, boolean, zf1, ih1, int):void");
    }

    public static final void i(ra2 ra2Var, zf1 zf1Var, ih1 ih1Var, int i) {
        int i2;
        zf1 zf1Var2;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1398677695);
        if ((i & 6) == 0) {
            i2 = (ih1Var2.f(ra2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var2.h(zf1Var) ? 32 : 16;
        }
        if (ih1Var2.U(i2 & 1, (i2 & 19) != 18)) {
            g53 G = u42.G(d53.a, 0.0f, 0.0f, 8.0f, 0.0f, 11);
            if (ra2Var instanceof pa2) {
                ih1Var2.d0(195504020);
                pa2 pa2Var = (pa2) ra2Var;
                int i3 = pa2Var.e;
                x41 x41Var = o73.p;
                f((o73) x41Var.get(Math.floorMod(i3, x41Var.b())), pa2Var.c, pa2Var.d, G, ih1Var, 3072);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
                zf1Var2 = zf1Var;
            } else if (ra2Var instanceof qa2) {
                ih1Var2.d0(195507853);
                b(((qa2) ra2Var).b, true, ro.l, zf1Var, G, ih1Var2, ((i2 << 6) & 7168) | 24624);
                ih1Var2.q(false);
                zf1Var2 = zf1Var;
            } else if (ra2Var instanceof na2) {
                ih1Var2.d0(1765889795);
                Long l = ((na2) ra2Var).b;
                if (l != null) {
                    ih1Var2.d0(195513989);
                    b(l.longValue(), false, ro.d, zf1Var, G, ih1Var2, ((i2 << 6) & 7168) | 24624);
                    zf1Var2 = zf1Var;
                } else {
                    zf1Var2 = zf1Var;
                    ih1Var2.d0(1766031713);
                }
                ih1Var2.q(false);
                ih1Var2.q(false);
            } else {
                zf1Var2 = zf1Var;
                if (!(ra2Var instanceof oa2)) {
                    throw ge.e(195502762, ih1Var2, false);
                }
                ih1Var2.d0(195517729);
                a(((oa2) ra2Var).a, G, 0L, 0L, ih1Var, 48, 12);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            }
        } else {
            zf1Var2 = zf1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new tg(ra2Var, zf1Var2, i, (byte) 9);
        }
    }

    public static final void j(int i, long j, ih1 ih1Var, int i2) {
        ih1Var.e0(-67103206);
        byte b2 = 2;
        int i3 = (ih1Var.d(i) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.e(j) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            g53 l = th4.l(d53.a, 17.0f, 13.0f);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new jq1((byte) 19);
                ih1Var.m0(P);
            }
            g53 a2 = va4.a(l, (bg1) P);
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object P2 = ih1Var.P();
            if (z || P2 == g70Var) {
                P2 = new a02(i, j, b2);
                ih1Var.m0(P2);
            }
            n63.b(a2, (bg1) P2, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new wa2(i, j, i2, (byte) 1);
        }
    }

    public static final float k(float f, int i) {
        float f2 = f * 2.0f * 3.1415927f;
        float f3 = i * 1.3f;
        return ((((((((float) Math.sin((f3 * 2.0f) + (f2 * c[i]))) * 0.6f) + ((float) Math.sin((b[i] * f2) + f3))) / 1.6f) + 1.0f) * 0.75f) / 2.0f) + 0.25f;
    }

    public static final void l(h01 h01Var, long j, Float f, int i, float f2, boolean z) {
        float f3 = i - 1;
        float intBitsToFloat = (Float.intBitsToFloat((int) (h01Var.d() >> 32)) - (i * f2)) / f3;
        float f4 = f3 / 2.0f;
        for (int i2 = 0; i2 < i; i2++) {
            int abs = z ? (int) Math.abs(i2 - f4) : i2;
            float abs2 = z ? 1.0f - ((Math.abs(i2 - f4) / (f4 + 1.0f)) * 0.55f) : 1.0f;
            float k = (f != null ? k(f.floatValue(), abs % 4) : 0.25f) * abs2;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
            float f5 = abs2 * 0.25f;
            if (k < f5) {
                k = f5;
            }
            float f6 = intBitsToFloat2 * k;
            float f7 = f2 / 2.0f;
            h01.J(h01Var, j, (Float.floatToRawIntBits((f2 + intBitsToFloat) * i2) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - f6) / 2.0f) & 4294967295L), (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L), null, 240);
        }
    }
}
