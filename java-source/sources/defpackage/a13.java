package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class a13 extends ar3 implements d33, n4, a63 {
    public boolean A;
    public od0 B;
    public bg1 D;
    public boolean I;
    public final y03 J;
    public Object L;
    public final y03 N;
    public final y03 O;
    public boolean P;
    public final kl2 t;
    public boolean u;
    public boolean y;
    public boolean z;
    public int v = Integer.MAX_VALUE;
    public int w = Integer.MAX_VALUE;
    public el2 x = el2.q;
    public long C = 0;
    public z03 E = z03.q;
    public final q03 F = new q03(this);
    public final z83 G = new z83(new a13[16]);
    public boolean H = true;
    public boolean K = true;
    public long M = pd0.b(0, 0, 0, 0, 15);

    /* JADX WARN: Type inference failed for: r1v2, types: [y03] */
    /* JADX WARN: Type inference failed for: r4v4, types: [y03] */
    /* JADX WARN: Type inference failed for: r4v5, types: [y03] */
    public a13(kl2 kl2Var) {
        this.t = kl2Var;
        final byte b = 1;
        final byte b2 = 0;
        this.J = new zf1(this) { // from class: y03
            public final /* synthetic */ a13 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                w03 i1;
                byte b3 = b2;
                t45 t45Var = t45.a;
                h83 h83Var = null;
                r2 = null;
                r2 = null;
                zq3 zq3Var = null;
                a13 a13Var = this.p;
                switch (b3) {
                    case u42.s /* 0 */:
                        kl2 kl2Var2 = a13Var.t;
                        kl2Var2.h = 0;
                        gl2 gl2Var = kl2Var2.a;
                        z83 z = gl2Var.z();
                        Object[] objArr = z.o;
                        int i = z.q;
                        for (int i2 = 0; i2 < i; i2++) {
                            a13 a13Var2 = ((gl2) objArr[i2]).U.q;
                            a13Var2.getClass();
                            a13Var2.v = a13Var2.w;
                            a13Var2.w = Integer.MAX_VALUE;
                            if (a13Var2.x == el2.p) {
                                a13Var2.x = el2.q;
                            }
                        }
                        z83 z2 = gl2Var.z();
                        Object[] objArr2 = z2.o;
                        int i3 = z2.q;
                        for (int i4 = 0; i4 < i3; i4++) {
                            a13 a13Var3 = ((gl2) objArr2[i4]).U.q;
                            a13Var3.getClass();
                            a13Var3.F.d = false;
                        }
                        m72 m72Var = a13Var.p().q0;
                        if (m72Var == null) {
                            kp.w("Expected lookahead delegate");
                            break;
                        } else {
                            List n = gl2Var.n();
                            int size = n.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                gl2 gl2Var2 = (gl2) ((y83) n).get(i5);
                                w03 i12 = gl2Var2.T.d.i1();
                                if (i12 != null) {
                                    if (i12.C) {
                                        if (h83Var == null) {
                                            h83Var = new h83();
                                        }
                                        h83Var.a(gl2Var2);
                                    }
                                    i12.C = m72Var.C;
                                }
                            }
                            m72Var.R0().b();
                            List n2 = gl2Var.n();
                            int size2 = n2.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size2) {
                                    z83 z3 = gl2Var.z();
                                    Object[] objArr3 = z3.o;
                                    int i7 = z3.q;
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        a13 a13Var4 = ((gl2) objArr3[i8]).U.q;
                                        a13Var4.getClass();
                                        int i9 = a13Var4.v;
                                        int i10 = a13Var4.w;
                                        if (i9 != i10 && i10 == Integer.MAX_VALUE) {
                                            a13Var4.A0(true);
                                        }
                                    }
                                    z83 z4 = gl2Var.z();
                                    Object[] objArr4 = z4.o;
                                    int i11 = z4.q;
                                    for (int i13 = 0; i13 < i11; i13++) {
                                        a13 a13Var5 = ((gl2) objArr4[i13]).U.q;
                                        a13Var5.getClass();
                                        q03 q03Var = a13Var5.F;
                                        q03Var.e = q03Var.d;
                                    }
                                    break;
                                } else {
                                    gl2 gl2Var3 = (gl2) ((y83) n2).get(i6);
                                    boolean z5 = h83Var != null && h83Var.e(gl2Var3);
                                    w03 i14 = gl2Var3.T.d.i1();
                                    if (i14 != null) {
                                        i14.C = z5;
                                    }
                                    i6++;
                                }
                            }
                        }
                        break;
                    case 1:
                        w03 i15 = a13Var.t.a().i1();
                        i15.getClass();
                        i15.e(a13Var.M);
                        break;
                    default:
                        kl2 kl2Var3 = a13Var.t;
                        if (b33.N(kl2Var3.a) || kl2Var3.c) {
                            cb3 cb3Var = kl2Var3.a().K;
                            if (cb3Var != null) {
                                zq3Var = cb3Var.D;
                            }
                        } else {
                            cb3 cb3Var2 = kl2Var3.a().K;
                            if (cb3Var2 != null && (i1 = cb3Var2.i1()) != null) {
                                zq3Var = i1.D;
                            }
                        }
                        if (zq3Var == null) {
                            zq3Var = ((n6) jl2.a(kl2Var3.a)).getPlacementScope();
                        }
                        w03 i16 = kl2Var3.a().i1();
                        i16.getClass();
                        zq3.j(zq3Var, i16, a13Var.C);
                        break;
                }
                return t45Var;
            }
        };
        this.L = kl2Var.p.F;
        this.N = new zf1(this) { // from class: y03
            public final /* synthetic */ a13 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                w03 i1;
                byte b3 = b;
                t45 t45Var = t45.a;
                h83 h83Var = null;
                zq3Var = null;
                zq3Var = null;
                zq3 zq3Var = null;
                a13 a13Var = this.p;
                switch (b3) {
                    case u42.s /* 0 */:
                        kl2 kl2Var2 = a13Var.t;
                        kl2Var2.h = 0;
                        gl2 gl2Var = kl2Var2.a;
                        z83 z = gl2Var.z();
                        Object[] objArr = z.o;
                        int i = z.q;
                        for (int i2 = 0; i2 < i; i2++) {
                            a13 a13Var2 = ((gl2) objArr[i2]).U.q;
                            a13Var2.getClass();
                            a13Var2.v = a13Var2.w;
                            a13Var2.w = Integer.MAX_VALUE;
                            if (a13Var2.x == el2.p) {
                                a13Var2.x = el2.q;
                            }
                        }
                        z83 z2 = gl2Var.z();
                        Object[] objArr2 = z2.o;
                        int i3 = z2.q;
                        for (int i4 = 0; i4 < i3; i4++) {
                            a13 a13Var3 = ((gl2) objArr2[i4]).U.q;
                            a13Var3.getClass();
                            a13Var3.F.d = false;
                        }
                        m72 m72Var = a13Var.p().q0;
                        if (m72Var == null) {
                            kp.w("Expected lookahead delegate");
                            break;
                        } else {
                            List n = gl2Var.n();
                            int size = n.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                gl2 gl2Var2 = (gl2) ((y83) n).get(i5);
                                w03 i12 = gl2Var2.T.d.i1();
                                if (i12 != null) {
                                    if (i12.C) {
                                        if (h83Var == null) {
                                            h83Var = new h83();
                                        }
                                        h83Var.a(gl2Var2);
                                    }
                                    i12.C = m72Var.C;
                                }
                            }
                            m72Var.R0().b();
                            List n2 = gl2Var.n();
                            int size2 = n2.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size2) {
                                    z83 z3 = gl2Var.z();
                                    Object[] objArr3 = z3.o;
                                    int i7 = z3.q;
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        a13 a13Var4 = ((gl2) objArr3[i8]).U.q;
                                        a13Var4.getClass();
                                        int i9 = a13Var4.v;
                                        int i10 = a13Var4.w;
                                        if (i9 != i10 && i10 == Integer.MAX_VALUE) {
                                            a13Var4.A0(true);
                                        }
                                    }
                                    z83 z4 = gl2Var.z();
                                    Object[] objArr4 = z4.o;
                                    int i11 = z4.q;
                                    for (int i13 = 0; i13 < i11; i13++) {
                                        a13 a13Var5 = ((gl2) objArr4[i13]).U.q;
                                        a13Var5.getClass();
                                        q03 q03Var = a13Var5.F;
                                        q03Var.e = q03Var.d;
                                    }
                                    break;
                                } else {
                                    gl2 gl2Var3 = (gl2) ((y83) n2).get(i6);
                                    boolean z5 = h83Var != null && h83Var.e(gl2Var3);
                                    w03 i14 = gl2Var3.T.d.i1();
                                    if (i14 != null) {
                                        i14.C = z5;
                                    }
                                    i6++;
                                }
                            }
                        }
                        break;
                    case 1:
                        w03 i15 = a13Var.t.a().i1();
                        i15.getClass();
                        i15.e(a13Var.M);
                        break;
                    default:
                        kl2 kl2Var3 = a13Var.t;
                        if (b33.N(kl2Var3.a) || kl2Var3.c) {
                            cb3 cb3Var = kl2Var3.a().K;
                            if (cb3Var != null) {
                                zq3Var = cb3Var.D;
                            }
                        } else {
                            cb3 cb3Var2 = kl2Var3.a().K;
                            if (cb3Var2 != null && (i1 = cb3Var2.i1()) != null) {
                                zq3Var = i1.D;
                            }
                        }
                        if (zq3Var == null) {
                            zq3Var = ((n6) jl2.a(kl2Var3.a)).getPlacementScope();
                        }
                        w03 i16 = kl2Var3.a().i1();
                        i16.getClass();
                        zq3.j(zq3Var, i16, a13Var.C);
                        break;
                }
                return t45Var;
            }
        };
        final byte b3 = 2;
        this.O = new zf1(this) { // from class: y03
            public final /* synthetic */ a13 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                w03 i1;
                byte b32 = b3;
                t45 t45Var = t45.a;
                h83 h83Var = null;
                zq3Var = null;
                zq3Var = null;
                zq3 zq3Var = null;
                a13 a13Var = this.p;
                switch (b32) {
                    case u42.s /* 0 */:
                        kl2 kl2Var2 = a13Var.t;
                        kl2Var2.h = 0;
                        gl2 gl2Var = kl2Var2.a;
                        z83 z = gl2Var.z();
                        Object[] objArr = z.o;
                        int i = z.q;
                        for (int i2 = 0; i2 < i; i2++) {
                            a13 a13Var2 = ((gl2) objArr[i2]).U.q;
                            a13Var2.getClass();
                            a13Var2.v = a13Var2.w;
                            a13Var2.w = Integer.MAX_VALUE;
                            if (a13Var2.x == el2.p) {
                                a13Var2.x = el2.q;
                            }
                        }
                        z83 z2 = gl2Var.z();
                        Object[] objArr2 = z2.o;
                        int i3 = z2.q;
                        for (int i4 = 0; i4 < i3; i4++) {
                            a13 a13Var3 = ((gl2) objArr2[i4]).U.q;
                            a13Var3.getClass();
                            a13Var3.F.d = false;
                        }
                        m72 m72Var = a13Var.p().q0;
                        if (m72Var == null) {
                            kp.w("Expected lookahead delegate");
                            break;
                        } else {
                            List n = gl2Var.n();
                            int size = n.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                gl2 gl2Var2 = (gl2) ((y83) n).get(i5);
                                w03 i12 = gl2Var2.T.d.i1();
                                if (i12 != null) {
                                    if (i12.C) {
                                        if (h83Var == null) {
                                            h83Var = new h83();
                                        }
                                        h83Var.a(gl2Var2);
                                    }
                                    i12.C = m72Var.C;
                                }
                            }
                            m72Var.R0().b();
                            List n2 = gl2Var.n();
                            int size2 = n2.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size2) {
                                    z83 z3 = gl2Var.z();
                                    Object[] objArr3 = z3.o;
                                    int i7 = z3.q;
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        a13 a13Var4 = ((gl2) objArr3[i8]).U.q;
                                        a13Var4.getClass();
                                        int i9 = a13Var4.v;
                                        int i10 = a13Var4.w;
                                        if (i9 != i10 && i10 == Integer.MAX_VALUE) {
                                            a13Var4.A0(true);
                                        }
                                    }
                                    z83 z4 = gl2Var.z();
                                    Object[] objArr4 = z4.o;
                                    int i11 = z4.q;
                                    for (int i13 = 0; i13 < i11; i13++) {
                                        a13 a13Var5 = ((gl2) objArr4[i13]).U.q;
                                        a13Var5.getClass();
                                        q03 q03Var = a13Var5.F;
                                        q03Var.e = q03Var.d;
                                    }
                                    break;
                                } else {
                                    gl2 gl2Var3 = (gl2) ((y83) n2).get(i6);
                                    boolean z5 = h83Var != null && h83Var.e(gl2Var3);
                                    w03 i14 = gl2Var3.T.d.i1();
                                    if (i14 != null) {
                                        i14.C = z5;
                                    }
                                    i6++;
                                }
                            }
                        }
                        break;
                    case 1:
                        w03 i15 = a13Var.t.a().i1();
                        i15.getClass();
                        i15.e(a13Var.M);
                        break;
                    default:
                        kl2 kl2Var3 = a13Var.t;
                        if (b33.N(kl2Var3.a) || kl2Var3.c) {
                            cb3 cb3Var = kl2Var3.a().K;
                            if (cb3Var != null) {
                                zq3Var = cb3Var.D;
                            }
                        } else {
                            cb3 cb3Var2 = kl2Var3.a().K;
                            if (cb3Var2 != null && (i1 = cb3Var2.i1()) != null) {
                                zq3Var = i1.D;
                            }
                        }
                        if (zq3Var == null) {
                            zq3Var = ((n6) jl2.a(kl2Var3.a)).getPlacementScope();
                        }
                        w03 i16 = kl2Var3.a().i1();
                        i16.getClass();
                        zq3.j(zq3Var, i16, a13Var.C);
                        break;
                }
                return t45Var;
            }
        };
    }

    public final void A0(boolean z) {
        if (z && y0()) {
            return;
        }
        if (z || y0()) {
            this.E = z03.q;
            z83 z2 = this.t.a.z();
            Object[] objArr = z2.o;
            int i = z2.q;
            for (int i2 = 0; i2 < i; i2++) {
                a13 a13Var = ((gl2) objArr[i2]).U.q;
                a13Var.getClass();
                a13Var.A0(true);
            }
        }
    }

    public final void F0() {
        z03 z03Var = this.E;
        kl2 kl2Var = this.t;
        boolean z = kl2Var.c;
        gl2 gl2Var = kl2Var.a;
        z03 z03Var2 = z03.o;
        if (z) {
            this.E = z03.p;
        } else {
            this.E = z03Var2;
        }
        if (z03Var != z03Var2 && kl2Var.e) {
            gl2.U(gl2Var, true, 6);
        }
        z83 z2 = gl2Var.z();
        Object[] objArr = z2.o;
        int i = z2.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var2 = (gl2) objArr[i2];
            a13 a13Var = gl2Var2.U.q;
            if (a13Var == null) {
                kp.q("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (a13Var.w != Integer.MAX_VALUE) {
                a13Var.F0();
                gl2.X(gl2Var2);
            }
        }
    }

    public final void G0() {
        kl2 kl2Var = this.t;
        if (kl2Var.o > 0) {
            z83 z = kl2Var.a.z();
            Object[] objArr = z.o;
            int i = z.q;
            for (int i2 = 0; i2 < i; i2++) {
                gl2 gl2Var = (gl2) objArr[i2];
                kl2 kl2Var2 = gl2Var.U;
                if ((kl2Var2.m || kl2Var2.n) && !kl2Var2.f) {
                    gl2Var.T(false);
                }
                a13 a13Var = kl2Var2.q;
                if (a13Var != null) {
                    a13Var.G0();
                }
            }
        }
    }

    public final void J0() {
        kl2 kl2Var = this.t;
        gl2.U(kl2Var.a, false, 7);
        gl2 gl2Var = kl2Var.a;
        gl2 u = gl2Var.u();
        if (u == null || gl2Var.Q != el2.q) {
            return;
        }
        int ordinal = u.U.d.ordinal();
        gl2Var.Q = ordinal != 0 ? ordinal != 2 ? u.Q : el2.p : el2.o;
    }

    public final void K0() {
        cl2 cl2Var;
        this.P = true;
        kl2 kl2Var = this.t;
        gl2 u = kl2Var.a.u();
        z03 z03Var = this.E;
        if ((z03Var != z03.o && !kl2Var.c) || (z03Var != z03.p && kl2Var.c)) {
            F0();
            if (this.u && u != null) {
                u.T(false);
            }
        }
        if (u != null) {
            kl2 kl2Var2 = u.U;
            if (!this.u && ((cl2Var = kl2Var2.d) == cl2.q || cl2Var == cl2.r)) {
                if (this.w != Integer.MAX_VALUE) {
                    h72.b("Place was called on a node which was placed already");
                }
                int i = kl2Var2.h;
                this.w = i;
                kl2Var2.h = i + 1;
            }
        } else {
            this.w = 0;
        }
        r();
    }

    public final void M0(long j, bg1 bg1Var) {
        kl2 kl2Var = this.t;
        gl2 gl2Var = kl2Var.a;
        gl2 gl2Var2 = kl2Var.a;
        try {
            gl2 u = gl2Var.u();
            cl2 cl2Var = u != null ? u.U.d : null;
            cl2 cl2Var2 = cl2.r;
            if (cl2Var == cl2Var2) {
                kl2Var.c = false;
            }
            if (gl2Var2.e0) {
                h72.a("place is called on a deactivated node");
            }
            kl2Var.d = cl2Var2;
            boolean z = true;
            this.z = true;
            this.P = false;
            if (!t82.a(j, this.C)) {
                if (kl2Var.n || kl2Var.m) {
                    kl2Var.f = true;
                }
                G0();
            }
            wj3 a = jl2.a(gl2Var2);
            this.C = j;
            if (!kl2Var.f) {
                if (this.E == z03.q) {
                    z = false;
                }
                if (z) {
                    w03 i1 = kl2Var.a().i1();
                    i1.getClass();
                    i1.e1(j);
                    K0();
                    this.D = bg1Var;
                    kl2Var.d = cl2.s;
                }
            }
            kl2Var.h(false);
            this.F.g = false;
            yj3 snapshotObserver = ((n6) a).getSnapshotObserver();
            snapshotObserver.a.d(gl2Var2, snapshotObserver.g, this.O);
            this.D = bg1Var;
            kl2Var.d = cl2.s;
        } catch (Throwable th) {
            gl2Var.Z(th);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0076, B:33:0x007a, B:34:0x0082, B:37:0x0094, B:39:0x00b1, B:43:0x008f), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[Catch: all -> 0x0010, LOOP:0: B:28:0x0062->B:29:0x0064, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0076, B:33:0x007a, B:34:0x0082, B:37:0x0094, B:39:0x00b1, B:43:0x008f), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0076, B:33:0x007a, B:34:0x0082, B:37:0x0094, B:39:0x00b1, B:43:0x008f), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008f A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0076, B:33:0x007a, B:34:0x0082, B:37:0x0094, B:39:0x00b1, B:43:0x008f), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean N0(long r14) {
        /*
            r13 = this;
            kl2 r0 = r13.t
            gl2 r1 = r0.a
            gl2 r2 = r0.a
            boolean r3 = r1.e0     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L13
            java.lang.String r3 = "measure is called on a deactivated node"
            defpackage.h72.a(r3)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r13 = move-exception
            goto Lbb
        L13:
            gl2 r3 = r2.u()     // Catch: java.lang.Throwable -> L10
            boolean r4 = r2.S     // Catch: java.lang.Throwable -> L10
            r5 = 1
            r6 = 0
            if (r4 != 0) goto L26
            if (r3 == 0) goto L24
            boolean r3 = r3.S     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L24
            goto L26
        L24:
            r3 = r6
            goto L27
        L26:
            r3 = r5
        L27:
            r2.S = r3     // Catch: java.lang.Throwable -> L10
            kl2 r3 = r2.U     // Catch: java.lang.Throwable -> L10
            boolean r3 = r3.e     // Catch: java.lang.Throwable -> L10
            if (r3 != 0) goto L4b
            od0 r3 = r13.B     // Catch: java.lang.Throwable -> L10
            if (r3 != 0) goto L35
            r3 = r6
            goto L3b
        L35:
            long r3 = r3.a     // Catch: java.lang.Throwable -> L10
            boolean r3 = defpackage.od0.b(r3, r14)     // Catch: java.lang.Throwable -> L10
        L3b:
            if (r3 != 0) goto L3e
            goto L4b
        L3e:
            wj3 r13 = r2.B     // Catch: java.lang.Throwable -> L10
            if (r13 == 0) goto L47
            n6 r13 = (defpackage.n6) r13     // Catch: java.lang.Throwable -> L10
            r13.h(r2, r5)     // Catch: java.lang.Throwable -> L10
        L47:
            r2.Y()     // Catch: java.lang.Throwable -> L10
            return r6
        L4b:
            od0 r3 = new od0     // Catch: java.lang.Throwable -> L10
            r3.<init>(r14)     // Catch: java.lang.Throwable -> L10
            r13.B = r3     // Catch: java.lang.Throwable -> L10
            r13.x0(r14)     // Catch: java.lang.Throwable -> L10
            q03 r3 = r13.F     // Catch: java.lang.Throwable -> L10
            r3.f = r6     // Catch: java.lang.Throwable -> L10
            z83 r2 = r2.z()     // Catch: java.lang.Throwable -> L10
            java.lang.Object[] r3 = r2.o     // Catch: java.lang.Throwable -> L10
            int r2 = r2.q     // Catch: java.lang.Throwable -> L10
            r4 = r6
        L62:
            if (r4 >= r2) goto L76
            r7 = r3[r4]     // Catch: java.lang.Throwable -> L10
            gl2 r7 = (defpackage.gl2) r7     // Catch: java.lang.Throwable -> L10
            kl2 r7 = r7.U     // Catch: java.lang.Throwable -> L10
            a13 r7 = r7.q     // Catch: java.lang.Throwable -> L10
            r7.getClass()     // Catch: java.lang.Throwable -> L10
            q03 r7 = r7.F     // Catch: java.lang.Throwable -> L10
            r7.c = r6     // Catch: java.lang.Throwable -> L10
            int r4 = r4 + 1
            goto L62
        L76:
            boolean r2 = r13.A     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto L7d
            long r2 = r13.q     // Catch: java.lang.Throwable -> L10
            goto L82
        L7d:
            r2 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
        L82:
            r13.A = r5     // Catch: java.lang.Throwable -> L10
            cb3 r4 = r0.a()     // Catch: java.lang.Throwable -> L10
            w03 r4 = r4.i1()     // Catch: java.lang.Throwable -> L10
            if (r4 == 0) goto L8f
            goto L94
        L8f:
            java.lang.String r7 = "Lookahead result from lookaheadRemeasure cannot be null"
            defpackage.h72.b(r7)     // Catch: java.lang.Throwable -> L10
        L94:
            r0.c(r14)     // Catch: java.lang.Throwable -> L10
            int r14 = r4.o     // Catch: java.lang.Throwable -> L10
            int r15 = r4.p     // Catch: java.lang.Throwable -> L10
            long r7 = (long) r14     // Catch: java.lang.Throwable -> L10
            r14 = 32
            long r7 = r7 << r14
            long r9 = (long) r15     // Catch: java.lang.Throwable -> L10
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r11
            long r7 = r7 | r9
            r13.w0(r7)     // Catch: java.lang.Throwable -> L10
            long r13 = r2 >> r14
            int r13 = (int) r13     // Catch: java.lang.Throwable -> L10
            int r14 = r4.o     // Catch: java.lang.Throwable -> L10
            if (r13 != r14) goto Lba
            long r13 = r2 & r11
            int r13 = (int) r13     // Catch: java.lang.Throwable -> L10
            int r14 = r4.p     // Catch: java.lang.Throwable -> L10
            if (r13 == r14) goto Lb9
            goto Lba
        Lb9:
            return r6
        Lba:
            return r5
        Lbb:
            r1.Z(r13)
            r13 = 0
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a13.N0(long):boolean");
    }

    @Override // defpackage.d33
    public final int V(int i) {
        J0();
        w03 i1 = this.t.a().i1();
        i1.getClass();
        return i1.V(i);
    }

    @Override // defpackage.n4
    public final int X() {
        return this.w;
    }

    @Override // defpackage.n4
    public final void Y() {
        gl2.U(this.t.a, false, 7);
    }

    @Override // defpackage.n4
    public final m4 a() {
        return this.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if ((r1 != null ? r1.U.d : null) == defpackage.cl2.r) goto L14;
     */
    @Override // defpackage.d33
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ar3 e(long r7) {
        /*
            r6 = this;
            kl2 r0 = r6.t
            gl2 r1 = r0.a
            gl2 r2 = r0.a
            gl2 r1 = r1.u()
            r3 = 0
            if (r1 == 0) goto L12
            kl2 r1 = r1.U
            cl2 r1 = r1.d
            goto L13
        L12:
            r1 = r3
        L13:
            cl2 r4 = defpackage.cl2.p
            if (r1 == r4) goto L27
            gl2 r1 = r2.u()
            if (r1 == 0) goto L22
            kl2 r1 = r1.U
            cl2 r1 = r1.d
            goto L23
        L22:
            r1 = r3
        L23:
            cl2 r4 = defpackage.cl2.r
            if (r1 != r4) goto L2a
        L27:
            r1 = 0
            r0.b = r1
        L2a:
            gl2 r0 = r2.u()
            el2 r1 = defpackage.el2.q
            if (r0 == 0) goto L64
            kl2 r0 = r0.U
            el2 r4 = r6.x
            if (r4 == r1) goto L42
            boolean r4 = r2.S
            if (r4 == 0) goto L3d
            goto L42
        L3d:
            java.lang.String r4 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
            defpackage.h72.b(r4)
        L42:
            cl2 r4 = r0.d
            int r4 = r4.ordinal()
            if (r4 == 0) goto L5f
            r5 = 1
            if (r4 == r5) goto L5f
            r5 = 2
            if (r4 == r5) goto L5c
            r5 = 3
            if (r4 != r5) goto L54
            goto L5c
        L54:
            cl2 r6 = r0.d
            java.lang.String r7 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
            defpackage.kp.s(r6, r7)
            return r3
        L5c:
            el2 r0 = defpackage.el2.p
            goto L61
        L5f:
            el2 r0 = defpackage.el2.o
        L61:
            r6.x = r0
            goto L66
        L64:
            r6.x = r1
        L66:
            el2 r0 = r2.Q
            if (r0 != r1) goto L6d
            r2.e()
        L6d:
            r6.N0(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a13.e(long):ar3");
    }

    @Override // defpackage.d33
    public final int g(int i) {
        J0();
        w03 i1 = this.t.a().i1();
        i1.getClass();
        return i1.g(i);
    }

    @Override // defpackage.d33
    public final int g0(int i) {
        J0();
        w03 i1 = this.t.a().i1();
        i1.getClass();
        return i1.g0(i);
    }

    @Override // defpackage.n4
    public final void i(w wVar) {
        z83 z = this.t.a.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            a13 a13Var = ((gl2) objArr[i2]).U.q;
            a13Var.getClass();
            wVar.k(a13Var);
        }
    }

    @Override // defpackage.d33
    public final int j0(int i) {
        J0();
        w03 i1 = this.t.a().i1();
        i1.getClass();
        return i1.j0(i);
    }

    @Override // defpackage.ar3, defpackage.d33
    public final Object k() {
        return this.L;
    }

    @Override // defpackage.ar3
    public final int l0(i4 i4Var) {
        kl2 kl2Var = this.t;
        gl2 u = kl2Var.a.u();
        cl2 cl2Var = u != null ? u.U.d : null;
        cl2 cl2Var2 = cl2.p;
        q03 q03Var = this.F;
        if (cl2Var == cl2Var2) {
            q03Var.c = true;
        } else {
            gl2 u2 = kl2Var.a.u();
            if ((u2 != null ? u2.U.d : null) == cl2.r) {
                q03Var.d = true;
            }
        }
        this.y = true;
        w03 i1 = kl2Var.a().i1();
        i1.getClass();
        int l0 = i1.l0(i4Var);
        this.y = false;
        return l0;
    }

    @Override // defpackage.ar3
    public final int n0() {
        w03 i1 = this.t.a().i1();
        i1.getClass();
        return i1.n0();
    }

    @Override // defpackage.a63
    public final void o(boolean z) {
        w03 i1;
        kl2 kl2Var = this.t;
        w03 i12 = kl2Var.a().i1();
        if (Boolean.valueOf(z).equals(i12 != null ? Boolean.valueOf(i12.z) : null) || (i1 = kl2Var.a().i1()) == null) {
            return;
        }
        i1.z = z;
    }

    @Override // defpackage.n4
    public final n72 p() {
        return this.t.a.T.c;
    }

    @Override // defpackage.n4
    public final n4 q() {
        kl2 kl2Var;
        gl2 u = this.t.a.u();
        if (u == null || (kl2Var = u.U) == null) {
            return null;
        }
        return kl2Var.q;
    }

    @Override // defpackage.ar3
    public final int q0() {
        w03 i1 = this.t.a().i1();
        i1.getClass();
        return i1.q0();
    }

    @Override // defpackage.n4
    public final void r() {
        this.I = true;
        q03 q03Var = this.F;
        q03Var.i();
        kl2 kl2Var = this.t;
        boolean z = kl2Var.f;
        gl2 gl2Var = kl2Var.a;
        if (z) {
            z83 z2 = gl2Var.z();
            Object[] objArr = z2.o;
            int i = z2.q;
            for (int i2 = 0; i2 < i; i2++) {
                gl2 gl2Var2 = (gl2) objArr[i2];
                kl2 kl2Var2 = gl2Var2.U;
                if (kl2Var2.e && gl2Var2.s() == el2.o) {
                    a13 a13Var = kl2Var2.q;
                    a13Var.getClass();
                    a13 a13Var2 = kl2Var2.q;
                    od0 od0Var = a13Var2 != null ? a13Var2.B : null;
                    od0Var.getClass();
                    if (a13Var.N0(od0Var.a)) {
                        gl2.U(gl2Var, false, 7);
                    }
                }
            }
        }
        m72 m72Var = p().q0;
        m72Var.getClass();
        if (kl2Var.g || (!this.y && !m72Var.C && kl2Var.f)) {
            kl2Var.f = false;
            cl2 cl2Var = kl2Var.d;
            kl2Var.d = cl2.r;
            kl2Var.i(false);
            yj3 snapshotObserver = ((n6) jl2.a(gl2Var)).getSnapshotObserver();
            snapshotObserver.a.d(gl2Var, snapshotObserver.h, this.J);
            kl2Var.d = cl2Var;
            if (kl2Var.m && m72Var.C) {
                requestLayout();
            }
            kl2Var.g = false;
        }
        if (q03Var.d) {
            q03Var.e = true;
        }
        if (q03Var.b && q03Var.f()) {
            q03Var.h();
        }
        this.I = false;
    }

    @Override // defpackage.n4
    public final void requestLayout() {
        this.t.a.T(false);
    }

    @Override // defpackage.ar3
    public final void u0(long j, float f, bg1 bg1Var) {
        M0(j, bg1Var);
    }

    public final boolean y0() {
        kl2 kl2Var = this.t;
        return b33.N(kl2Var.a) || kl2Var.c;
    }
}
