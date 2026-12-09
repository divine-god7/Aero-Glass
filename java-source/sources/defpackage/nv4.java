package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class nv4 {
    public static final t11 a = new t11(new ut2((byte) 19), (byte) 0);

    public static final void a(final iw4 iw4Var, final ab0 ab0Var, ih1 ih1Var, final int i) {
        ih1Var.e0(15327438);
        int i2 = (ih1Var.f(iw4Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            ww3 ww3Var = a;
            iw4 iw4Var2 = (iw4) ih1Var.j(ww3Var);
            iw4Var2.getClass();
            if (iw4Var != null && !iw4Var.equals(iw4.d)) {
                iw4Var2 = new iw4(iw4Var2.a.c(iw4Var.a), iw4Var2.b.a(iw4Var.b));
            }
            b33.a(ww3Var.a(iw4Var2), ab0Var, ih1Var, (i2 & 112) | 8);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: lv4
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(i | 1);
                    nv4.a(iw4.this, ab0Var, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00cb  */
    /* JADX WARN: Type inference failed for: r38v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v17, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final java.lang.String r30, defpackage.g53 r31, long r32, long r34, long r36, defpackage.vs4 r38, long r39, int r41, boolean r42, int r43, int r44, defpackage.iw4 r45, defpackage.ih1 r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv4.b(java.lang.String, g53, long, long, long, vs4, long, int, boolean, int, int, iw4, ih1, int, int, int):void");
    }

    public static final void c(final rg rgVar, final g53 g53Var, long j, long j2, long j3, long j4, final int i, boolean z, final int i2, int i3, Map map, bg1 bg1Var, final iw4 iw4Var, ih1 ih1Var, final int i4) {
        final long j5;
        final long j6;
        final long j7;
        final long j8;
        final boolean z2;
        final int i5;
        final Map map2;
        final bg1 bg1Var2;
        bg1 bg1Var3;
        Map map3;
        long j9;
        long j10;
        long j11;
        long j12;
        int i6;
        long j13;
        ih1Var.e0(292247417);
        int i7 = i4 | (ih1Var.f(rgVar) ? 4 : 2) | (ih1Var.f(g53Var) ? 32 : 16) | 920350080;
        boolean z3 = true;
        char c = 1;
        if (ih1Var.U(i7 & 1, (306783379 & i7) != 306783378)) {
            ih1Var.Z();
            int i8 = i4 & 1;
            g70 g70Var = yb0.a;
            if (i8 == 0 || ih1Var.B()) {
                long j14 = b80.l;
                long j15 = lw4.c;
                Object P = ih1Var.P();
                if (P == g70Var) {
                    P = new gv4(c == true ? 1 : 0);
                    ih1Var.m0(P);
                }
                bg1Var3 = (bg1) P;
                map3 = t31.o;
                j9 = j14;
                j10 = j15;
                j11 = j10;
                j12 = j11;
                i6 = 1;
            } else {
                ih1Var.X();
                j9 = j;
                j10 = j2;
                j11 = j3;
                j12 = j4;
                i6 = i3;
                map3 = map;
                bg1Var3 = bg1Var;
                z3 = z;
            }
            ih1Var.r();
            ih1Var.d0(1676919644);
            if (j9 != 16) {
                j13 = j9;
            } else {
                ih1Var.d0(1676920417);
                long b = iw4Var.b();
                if (b == 16) {
                    b = ((b80) ih1Var.j(vd0.a)).a;
                }
                ih1Var.q(false);
                j13 = b;
            }
            ih1Var.q(false);
            boolean z4 = z3;
            long j16 = ((o80) ih1Var.j(p80.a)).a;
            boolean e = ih1Var.e(j16);
            Object P2 = ih1Var.P();
            if (e || P2 == g70Var) {
                P2 = new vv4(new kk4(j16, 0L, (qe1) null, (me1) null, (ne1) null, (pd1) null, (String) null, 0L, (jx) null, (dv4) null, (du2) null, 0L, yt4.c, (mf4) null, 61438));
                ih1Var.m0(P2);
            }
            vv4 vv4Var = (vv4) P2;
            boolean f = ih1Var.f(vv4Var) | ((i7 & 14) == 4);
            Object P3 = ih1Var.P();
            if (f || P3 == g70Var) {
                fa4 fa4Var = new fa4((Object) vv4Var, (byte) 10);
                pg pgVar = new pg(rgVar);
                pgVar.b(fa4Var);
                P3 = pgVar.c();
                ih1Var.m0(P3);
            }
            bg1 bg1Var4 = bg1Var3;
            e44.e((rg) P3, g53Var, iw4.d(iw4Var, j13, j10, j11, 0, j12, 16609104), bg1Var4, i, z4, i2, i6, map3, ih1Var, (i7 & 112) | 115043328, 6);
            bg1Var2 = bg1Var4;
            j6 = j10;
            z2 = z4;
            i5 = i6;
            map2 = map3;
            j7 = j11;
            j8 = j12;
            j5 = j9;
        } else {
            ih1Var.X();
            j5 = j;
            j6 = j2;
            j7 = j3;
            j8 = j4;
            z2 = z;
            i5 = i3;
            map2 = map;
            bg1Var2 = bg1Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(g53Var, j5, j6, j7, j8, i, z2, i2, i5, map2, bg1Var2, iw4Var, i4) { // from class: kv4
                public final /* synthetic */ iw4 A;
                public final /* synthetic */ g53 p;
                public final /* synthetic */ long q;
                public final /* synthetic */ long r;
                public final /* synthetic */ long s;
                public final /* synthetic */ long t;
                public final /* synthetic */ byte u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ int w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ Map y;
                public final /* synthetic */ bg1 z;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    rg rgVar2 = rg.this;
                    g53 g53Var2 = this.p;
                    long j17 = this.q;
                    long j18 = this.r;
                    long j19 = this.s;
                    long j20 = this.t;
                    byte b2 = this.u;
                    boolean z5 = this.v;
                    int i9 = this.w;
                    boolean z6 = this.x;
                    Map map4 = this.y;
                    bg1 bg1Var5 = this.z;
                    iw4 iw4Var2 = this.A;
                    nv4.c(rgVar2, g53Var2, j17, j18, j19, j20, b2, z5, i9, z6 ? 1 : 0, map4, bg1Var5, iw4Var2, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }
}
