package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class cc0 {
    public static final cg3 a = new cg3("provider");
    public static final cg3 b = new cg3("provider");
    public static final cg3 c = new cg3("compositionLocalMap");
    public static final cg3 d = new cg3("providers");
    public static final cg3 e = new cg3("reference");

    public static final void a(String str) {
        throw new lb0(ru3.o("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final Void b(String str) {
        throw new lb0(ru3.o("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [s31] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.util.ArrayList] */
    public static final j63 c(kc0 kc0Var, k63 k63Var, fi4 fi4Var, xo xoVar) {
        k63 k63Var2;
        g70 g70Var;
        ci4 ci4Var;
        ?? r6;
        dh1 dh1Var;
        long[] jArr;
        dh1 dh1Var2;
        g70 g70Var2;
        ci4 ci4Var2;
        long[] jArr2;
        int i;
        long j;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        long[] jArr3;
        int i4;
        long j2;
        long[] jArr4;
        int i5;
        int i6;
        g70 g70Var3 = yb0.a;
        ci4 ci4Var3 = new ci4();
        if (fi4Var.e != null) {
            ci4Var3.d();
        }
        if (fi4Var.f != null) {
            ci4Var3.y = new s73();
        }
        int i7 = fi4Var.t;
        if (xoVar != null && fi4Var.E(i7) > 0) {
            int i8 = fi4Var.v;
            while (i8 > 0 && !fi4Var.x(i8)) {
                i8 = fi4Var.F(fi4Var.b, i8);
            }
            if (i8 >= 0 && fi4Var.x(i8)) {
                Object D = fi4Var.D(i8);
                int i9 = i8 + 1;
                int t = fi4Var.t(i8) + i8;
                int i10 = 0;
                while (i9 < t) {
                    int t2 = fi4Var.t(i9) + i9;
                    if (t2 > i7) {
                        break;
                    }
                    i10 += fi4Var.x(i9) ? 1 : fi4Var.E(i9);
                    i9 = t2;
                }
                int E = fi4Var.x(i7) ? 1 : fi4Var.E(i7);
                xoVar.c(D);
                xoVar.j(i10, E);
                xoVar.m();
            }
        }
        dh1 a2 = k63Var.a();
        if (a2.a()) {
            kc0Var.getClass();
            if (kc0Var.B.e > 0) {
                r6 = new ArrayList();
                q83 q83Var = kc0Var.B;
                long[] jArr5 = q83Var.a;
                int length = jArr5.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j3 = jArr5[i11];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8;
                            int i13 = 8 - ((~(i11 - length)) >>> 31);
                            int i14 = 0;
                            while (i14 < i13) {
                                if ((j3 & 255) < 128) {
                                    int i15 = i12;
                                    int i16 = (i11 << 3) + i14;
                                    dh1Var2 = a2;
                                    Object obj = q83Var.b[i16];
                                    Object obj2 = q83Var.c[i16];
                                    obj.getClass();
                                    jArr2 = jArr5;
                                    if (obj2 instanceof r83) {
                                        r83 r83Var = (r83) obj2;
                                        Object[] objArr = r83Var.b;
                                        long[] jArr6 = r83Var.a;
                                        j = j3;
                                        int length2 = jArr6.length - 2;
                                        g70Var2 = g70Var3;
                                        ci4Var2 = ci4Var3;
                                        if (length2 >= 0) {
                                            int i17 = 0;
                                            while (true) {
                                                long j4 = jArr6[i17];
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                                    int i19 = 0;
                                                    while (i19 < i18) {
                                                        if ((j4 & 255) < 128) {
                                                            i4 = i19;
                                                            int i20 = (i17 << 3) + i4;
                                                            j2 = j4;
                                                            Object obj3 = objArr[i20];
                                                            ey3 ey3Var = (ey3) obj;
                                                            jArr4 = jArr6;
                                                            dh1 dh1Var3 = ey3Var.c;
                                                            if (dh1Var3 != null) {
                                                                dh1 k = x92.k(dh1Var2);
                                                                i6 = i14;
                                                                dh1 k2 = x92.k(dh1Var3);
                                                                int c2 = fi4Var.c(k);
                                                                i5 = length;
                                                                int i21 = fi4Var.b[(c2 * 5) + 3] + c2;
                                                                int i22 = k2.a;
                                                                if (c2 <= i22 && i22 < i21) {
                                                                    r6.add(new dm3(ey3Var, obj3));
                                                                    r83Var.m(i20);
                                                                }
                                                                j4 = j2 >> i15;
                                                                i19 = i4 + 1;
                                                                jArr6 = jArr4;
                                                                length = i5;
                                                                i14 = i6;
                                                            }
                                                        } else {
                                                            i4 = i19;
                                                            j2 = j4;
                                                            jArr4 = jArr6;
                                                        }
                                                        i5 = length;
                                                        i6 = i14;
                                                        j4 = j2 >> i15;
                                                        i19 = i4 + 1;
                                                        jArr6 = jArr4;
                                                        length = i5;
                                                        i14 = i6;
                                                    }
                                                    jArr3 = jArr6;
                                                    i = length;
                                                    i2 = i14;
                                                    if (i18 != i15) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr3 = jArr6;
                                                    i = length;
                                                    i2 = i14;
                                                }
                                                if (i17 == length2) {
                                                    break;
                                                }
                                                i17++;
                                                i15 = 8;
                                                jArr6 = jArr3;
                                                length = i;
                                                i14 = i2;
                                            }
                                        } else {
                                            i = length;
                                            i2 = i14;
                                        }
                                        z2 = r83Var.g();
                                    } else {
                                        g70Var2 = g70Var3;
                                        ci4Var2 = ci4Var3;
                                        i = length;
                                        j = j3;
                                        i2 = i14;
                                        obj2.getClass();
                                        ey3 ey3Var2 = (ey3) obj;
                                        dh1 dh1Var4 = ey3Var2.c;
                                        if (dh1Var4 != null) {
                                            dh1 k3 = x92.k(dh1Var2);
                                            dh1 k4 = x92.k(dh1Var4);
                                            int c3 = fi4Var.c(k3);
                                            int i23 = fi4Var.b[(c3 * 5) + 3] + c3;
                                            int i24 = k4.a;
                                            if (c3 <= i24 && i24 < i23) {
                                                r6.add(new dm3(ey3Var2, obj2));
                                                z = true;
                                                z2 = z;
                                            }
                                        }
                                        z = false;
                                        z2 = z;
                                    }
                                    if (z2) {
                                        q83Var.l(i16);
                                    }
                                    i3 = 8;
                                } else {
                                    dh1Var2 = a2;
                                    g70Var2 = g70Var3;
                                    ci4Var2 = ci4Var3;
                                    jArr2 = jArr5;
                                    i = length;
                                    j = j3;
                                    i2 = i14;
                                    i3 = i12;
                                }
                                j3 = j >> i3;
                                i14 = i2 + 1;
                                i12 = i3;
                                a2 = dh1Var2;
                                jArr5 = jArr2;
                                g70Var3 = g70Var2;
                                ci4Var3 = ci4Var2;
                                length = i;
                            }
                            dh1Var = a2;
                            g70Var = g70Var3;
                            ci4Var = ci4Var3;
                            jArr = jArr5;
                            int i25 = length;
                            if (i13 != i12) {
                                break;
                            }
                            length = i25;
                        } else {
                            dh1Var = a2;
                            g70Var = g70Var3;
                            ci4Var = ci4Var3;
                            jArr = jArr5;
                        }
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                        a2 = dh1Var;
                        jArr5 = jArr;
                        g70Var3 = g70Var;
                        ci4Var3 = ci4Var;
                    }
                } else {
                    g70Var = g70Var3;
                    ci4Var = ci4Var3;
                }
            } else {
                g70Var = g70Var3;
                ci4Var = ci4Var3;
                r6 = s31.o;
            }
            k63Var2 = k63Var;
            k63Var2.h(v70.F0(k63Var.d(), (Iterable) r6));
        } else {
            k63Var2 = k63Var;
            g70Var = g70Var3;
            ci4Var = ci4Var3;
        }
        fi4 i26 = ci4Var.i();
        try {
            i26.d();
            g70 g70Var4 = g70Var;
            i26.R(126665345, k63Var2.c(), g70Var4, false);
            fi4.y(i26);
            i26.T(k63Var2.f());
            List C = fi4Var.C(x92.k(k63Var2.a()), i26);
            i26.M();
            i26.i();
            i26.j();
            i26.e(true);
            ci4 ci4Var4 = ci4Var;
            j63 j63Var = new j63(ci4Var4);
            List list = C;
            if (!list.isEmpty()) {
                int size = list.size();
                for (int i27 = 0; i27 < size; i27++) {
                    dh1 dh1Var5 = (dh1) C.get(i27);
                    if (ci4Var4.j(dh1Var5)) {
                        int b2 = ci4Var4.b(dh1Var5);
                        int d2 = ei4.d(ci4Var4.o, b2);
                        int i28 = b2 + 1;
                        if (((i28 < ci4Var4.p ? ci4Var4.o[(i28 * 5) + 4] : ci4Var4.q.length) - d2 > 0 ? ci4Var4.q[d2] : g70Var4) instanceof ey3) {
                            bc0 bc0Var = new bc0(kc0Var, k63Var2);
                            i26 = ci4Var4.i();
                            try {
                                n63.h(i26, C, bc0Var);
                                i26.e(true);
                                return j63Var;
                            } finally {
                            }
                        }
                    }
                }
            }
            return j63Var;
        } finally {
        }
    }
}
