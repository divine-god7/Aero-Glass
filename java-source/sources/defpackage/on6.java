package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class on6 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    public static final void a(si1 si1Var, cu1 cu1Var, r40 r40Var, bg1 bg1Var, zf1 zf1Var, g53 g53Var, bg1 bg1Var2, yf yfVar, dd5 dd5Var, ih1 ih1Var, int i) {
        int i2;
        bg1 bg1Var3;
        bg1 bg1Var4;
        g53 g53Var2;
        dd5 dd5Var2;
        boolean z;
        ?? r7;
        dd5 dd5Var3;
        int i3;
        g53 g53Var3;
        dd5 dd5Var4;
        ih1 ih1Var2 = ih1Var;
        cu1Var.getClass();
        r40Var.getClass();
        bg1Var.getClass();
        zf1Var.getClass();
        ih1Var2.e0(518464324);
        if ((i & 6) == 0) {
            i2 = (ih1Var2.f(si1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var2.f(cu1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var2.f(r40Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            bg1Var3 = bg1Var;
            i2 |= ih1Var2.h(bg1Var3) ? 2048 : 1024;
        } else {
            bg1Var3 = bg1Var;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var2.h(zf1Var) ? 16384 : 8192;
        }
        int i4 = i2 | 196608;
        if ((1572864 & i) == 0) {
            bg1Var4 = bg1Var2;
            i4 |= ih1Var2.h(bg1Var4) ? 1048576 : 524288;
        } else {
            bg1Var4 = bg1Var2;
        }
        if ((12582912 & i) == 0) {
            i4 |= (16777216 & i) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= 33554432;
        }
        if (ih1Var2.U(i4 & 1, (38347923 & i4) != 38347922)) {
            ih1Var2.Z();
            if ((i & 1) == 0 || ih1Var2.B()) {
                i85 a = bu2.a(ih1Var2);
                if (a == null) {
                    kp.w("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                z = true;
                r7 = 0;
                c85 k = tn4.k(fz3.a(dd5.class), a, null, x92.Q(wn4.h(a), ih1Var2), wn4.g(a), ih1Var2);
                ih1Var2 = ih1Var2;
                dd5Var3 = (dd5) k;
                i3 = i4 & (-234881025);
                g53Var3 = d53.a;
            } else {
                ih1Var2.X();
                i3 = i4 & (-234881025);
                g53Var3 = g53Var;
                dd5Var3 = dd5Var;
                z = true;
                r7 = 0;
            }
            ih1Var2.r();
            w83 l = u42.l(dd5Var3.f, ih1Var2, r7, 7);
            bd5 bd5Var = (bd5) l.getValue();
            ad5 ad5Var = bd5Var instanceof ad5 ? (ad5) bd5Var : null;
            boolean z2 = (ad5Var == null || (ko4.C(ad5Var.a) ^ true) != z) ? r7 : true;
            int i5 = i3;
            boolean g = ((i3 & 57344) == 16384) | ih1Var2.g(z2) | ih1Var2.h(dd5Var3);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (g || P == g70Var) {
                P = new re3(z2, (Object) dd5Var3, (Object) zf1Var, (byte) 5);
                ih1Var2.m0(P);
            }
            n63.a(false, (zf1) P, ih1Var2, 0, 1);
            bd5 bd5Var2 = (bd5) l.getValue();
            l14 l14Var = dd5Var3.b;
            k44 k44Var = dd5Var3.c;
            boolean h = ih1Var2.h(dd5Var3);
            Object P2 = ih1Var2.P();
            if (h || P2 == g70Var) {
                dd5Var4 = dd5Var3;
                P2 = new qt4(1, dd5Var4, dd5.class, "onQueryChange", "onQueryChange(Ljava/lang/String;)V", 0, (byte) 2);
                ih1Var2.m0(P2);
            } else {
                dd5Var4 = dd5Var3;
            }
            int i6 = i5 << 6;
            g53 g53Var4 = g53Var3;
            xc5.g(bd5Var2, si1Var, l14Var, k44Var, (bg1) ((ah1) P2), bg1Var3, zf1Var, g53Var4, bg1Var4, cu1Var, r40Var, yfVar, ih1Var2, ((i5 << 3) & 112) | (458752 & i6) | (3670016 & i6) | (29360128 & i6) | (i6 & 234881024) | ((i5 << 24) & 1879048192), ((i5 >> 6) & 14) | ((i5 >> 12) & 7168));
            g53Var2 = g53Var4;
            dd5Var2 = dd5Var4;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            dd5Var2 = dd5Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new um1(si1Var, cu1Var, r40Var, bg1Var, zf1Var, g53Var2, bg1Var2, yfVar, dd5Var2, i);
        }
    }

    public static final bk b(bk bkVar, hn hnVar) {
        String str = bkVar.b;
        if (hnVar == null) {
            return bkVar;
        }
        String str2 = hnVar.a;
        String str3 = str2 == null ? str : str2;
        if (str2 == null) {
            str = null;
        }
        String str4 = str;
        boolean z = hnVar.b;
        String str5 = hnVar.c;
        uk ukVar = bkVar.a;
        un unVar = bkVar.c;
        float f = bkVar.d;
        long j = bkVar.e;
        ph phVar = bkVar.f;
        long j2 = bkVar.g;
        ukVar.getClass();
        str3.getClass();
        unVar.getClass();
        return new bk(ukVar, str3, unVar, f, j, phVar, j2, str4, z, str5);
    }
}
