package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h33 extends ar3 implements d33, n4, a63 {
    public boolean A;
    public bg1 C;
    public float D;
    public Object F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean O;
    public final g33 Q;
    public final g33 R;
    public float S;
    public boolean T;
    public bg1 U;
    public float W;
    public final g33 X;
    public boolean Y;
    public final kl2 t;
    public boolean u;
    public boolean x;
    public boolean y;
    public int v = Integer.MAX_VALUE;
    public int w = Integer.MAX_VALUE;
    public el2 z = el2.q;
    public long B = 0;
    public boolean E = true;
    public final hl2 L = new hl2(this);
    public final z83 M = new z83(new h33[16]);
    public boolean N = true;
    public long P = pd0.b(0, 0, 0, 0, 15);
    public long V = 0;

    /* JADX WARN: Type inference failed for: r2v3, types: [g33] */
    /* JADX WARN: Type inference failed for: r2v4, types: [g33] */
    /* JADX WARN: Type inference failed for: r7v4, types: [g33] */
    public h33(kl2 kl2Var) {
        this.t = kl2Var;
        final byte b = 1;
        final byte b2 = 0;
        this.Q = new zf1(this) { // from class: g33
            public final /* synthetic */ h33 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                boolean z;
                byte b3 = b2;
                h83 h83Var = null;
                t45 t45Var = t45.a;
                h33 h33Var = this.p;
                switch (b3) {
                    case u42.s /* 0 */:
                        h33Var.t.a().e(h33Var.P);
                        break;
                    case 1:
                        kl2 kl2Var2 = h33Var.t;
                        kl2Var2.i = 0;
                        gl2 gl2Var = kl2Var2.a;
                        z83 z2 = gl2Var.z();
                        Object[] objArr = z2.o;
                        int i = z2.q;
                        for (int i2 = 0; i2 < i; i2++) {
                            h33 h33Var2 = ((gl2) objArr[i2]).U.p;
                            h33Var2.v = h33Var2.w;
                            h33Var2.w = Integer.MAX_VALUE;
                            h33Var2.H = false;
                            if (h33Var2.z == el2.p) {
                                h33Var2.z = el2.q;
                            }
                        }
                        z83 z3 = gl2Var.z();
                        Object[] objArr2 = z3.o;
                        int i3 = z3.q;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((gl2) objArr2[i4]).U.p.L.d = false;
                        }
                        List n = gl2Var.n();
                        int size = n.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            gl2 gl2Var2 = (gl2) ((y83) n).get(i5);
                            if (gl2Var2.T.d.C) {
                                if (h83Var == null) {
                                    h83Var = new h83();
                                }
                                h83Var.a(gl2Var2);
                            }
                            gl2Var2.T.d.C = h33Var.p().C;
                        }
                        h33Var.p().R0().b();
                        List n2 = gl2Var.n();
                        int size2 = n2.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            gl2 gl2Var3 = (gl2) ((y83) n2).get(i6);
                            if (h83Var != null) {
                                z = true;
                                if (h83Var.e(gl2Var3)) {
                                    gl2Var3.T.d.C = z;
                                }
                            }
                            z = false;
                            gl2Var3.T.d.C = z;
                        }
                        z83 z4 = gl2Var.z();
                        Object[] objArr3 = z4.o;
                        int i7 = z4.q;
                        for (int i8 = 0; i8 < i7; i8++) {
                            gl2 gl2Var4 = (gl2) objArr3[i8];
                            kl2 kl2Var3 = gl2Var4.U;
                            if (kl2Var3.p.v != gl2Var4.v()) {
                                gl2Var.P();
                                gl2Var.C();
                                if (gl2Var4.v() == Integer.MAX_VALUE) {
                                    if (kl2Var3.c || b33.N(gl2Var4)) {
                                        a13 a13Var = kl2Var3.q;
                                        a13Var.getClass();
                                        a13Var.A0(false);
                                    }
                                    kl2Var3.p.F0();
                                }
                            }
                        }
                        z83 z5 = gl2Var.z();
                        Object[] objArr4 = z5.o;
                        int i9 = z5.q;
                        for (int i10 = 0; i10 < i9; i10++) {
                            hl2 hl2Var = ((gl2) objArr4[i10]).U.p.L;
                            hl2Var.e = hl2Var.d;
                        }
                        break;
                    default:
                        kl2 kl2Var4 = h33Var.t;
                        cb3 cb3Var = kl2Var4.a().K;
                        zq3 placementScope = cb3Var != null ? cb3Var.D : ((n6) jl2.a(kl2Var4.a)).getPlacementScope();
                        bg1 bg1Var = h33Var.U;
                        if (bg1Var == null) {
                            cb3 a = kl2Var4.a();
                            long j = h33Var.V;
                            float f = h33Var.W;
                            placementScope.h(a);
                            a.u0(t82.c(j, a.s), f, null);
                            break;
                        } else {
                            cb3 a2 = kl2Var4.a();
                            long j2 = h33Var.V;
                            float f2 = h33Var.W;
                            placementScope.h(a2);
                            a2.u0(t82.c(j2, a2.s), f2, bg1Var);
                            break;
                        }
                }
                return t45Var;
            }
        };
        this.R = new zf1(this) { // from class: g33
            public final /* synthetic */ h33 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                boolean z;
                byte b3 = b;
                h83 h83Var = null;
                t45 t45Var = t45.a;
                h33 h33Var = this.p;
                switch (b3) {
                    case u42.s /* 0 */:
                        h33Var.t.a().e(h33Var.P);
                        break;
                    case 1:
                        kl2 kl2Var2 = h33Var.t;
                        kl2Var2.i = 0;
                        gl2 gl2Var = kl2Var2.a;
                        z83 z2 = gl2Var.z();
                        Object[] objArr = z2.o;
                        int i = z2.q;
                        for (int i2 = 0; i2 < i; i2++) {
                            h33 h33Var2 = ((gl2) objArr[i2]).U.p;
                            h33Var2.v = h33Var2.w;
                            h33Var2.w = Integer.MAX_VALUE;
                            h33Var2.H = false;
                            if (h33Var2.z == el2.p) {
                                h33Var2.z = el2.q;
                            }
                        }
                        z83 z3 = gl2Var.z();
                        Object[] objArr2 = z3.o;
                        int i3 = z3.q;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((gl2) objArr2[i4]).U.p.L.d = false;
                        }
                        List n = gl2Var.n();
                        int size = n.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            gl2 gl2Var2 = (gl2) ((y83) n).get(i5);
                            if (gl2Var2.T.d.C) {
                                if (h83Var == null) {
                                    h83Var = new h83();
                                }
                                h83Var.a(gl2Var2);
                            }
                            gl2Var2.T.d.C = h33Var.p().C;
                        }
                        h33Var.p().R0().b();
                        List n2 = gl2Var.n();
                        int size2 = n2.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            gl2 gl2Var3 = (gl2) ((y83) n2).get(i6);
                            if (h83Var != null) {
                                z = true;
                                if (h83Var.e(gl2Var3)) {
                                    gl2Var3.T.d.C = z;
                                }
                            }
                            z = false;
                            gl2Var3.T.d.C = z;
                        }
                        z83 z4 = gl2Var.z();
                        Object[] objArr3 = z4.o;
                        int i7 = z4.q;
                        for (int i8 = 0; i8 < i7; i8++) {
                            gl2 gl2Var4 = (gl2) objArr3[i8];
                            kl2 kl2Var3 = gl2Var4.U;
                            if (kl2Var3.p.v != gl2Var4.v()) {
                                gl2Var.P();
                                gl2Var.C();
                                if (gl2Var4.v() == Integer.MAX_VALUE) {
                                    if (kl2Var3.c || b33.N(gl2Var4)) {
                                        a13 a13Var = kl2Var3.q;
                                        a13Var.getClass();
                                        a13Var.A0(false);
                                    }
                                    kl2Var3.p.F0();
                                }
                            }
                        }
                        z83 z5 = gl2Var.z();
                        Object[] objArr4 = z5.o;
                        int i9 = z5.q;
                        for (int i10 = 0; i10 < i9; i10++) {
                            hl2 hl2Var = ((gl2) objArr4[i10]).U.p.L;
                            hl2Var.e = hl2Var.d;
                        }
                        break;
                    default:
                        kl2 kl2Var4 = h33Var.t;
                        cb3 cb3Var = kl2Var4.a().K;
                        zq3 placementScope = cb3Var != null ? cb3Var.D : ((n6) jl2.a(kl2Var4.a)).getPlacementScope();
                        bg1 bg1Var = h33Var.U;
                        if (bg1Var == null) {
                            cb3 a = kl2Var4.a();
                            long j = h33Var.V;
                            float f = h33Var.W;
                            placementScope.h(a);
                            a.u0(t82.c(j, a.s), f, null);
                            break;
                        } else {
                            cb3 a2 = kl2Var4.a();
                            long j2 = h33Var.V;
                            float f2 = h33Var.W;
                            placementScope.h(a2);
                            a2.u0(t82.c(j2, a2.s), f2, bg1Var);
                            break;
                        }
                }
                return t45Var;
            }
        };
        final byte b3 = 2;
        this.X = new zf1(this) { // from class: g33
            public final /* synthetic */ h33 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                boolean z;
                byte b32 = b3;
                h83 h83Var = null;
                t45 t45Var = t45.a;
                h33 h33Var = this.p;
                switch (b32) {
                    case u42.s /* 0 */:
                        h33Var.t.a().e(h33Var.P);
                        break;
                    case 1:
                        kl2 kl2Var2 = h33Var.t;
                        kl2Var2.i = 0;
                        gl2 gl2Var = kl2Var2.a;
                        z83 z2 = gl2Var.z();
                        Object[] objArr = z2.o;
                        int i = z2.q;
                        for (int i2 = 0; i2 < i; i2++) {
                            h33 h33Var2 = ((gl2) objArr[i2]).U.p;
                            h33Var2.v = h33Var2.w;
                            h33Var2.w = Integer.MAX_VALUE;
                            h33Var2.H = false;
                            if (h33Var2.z == el2.p) {
                                h33Var2.z = el2.q;
                            }
                        }
                        z83 z3 = gl2Var.z();
                        Object[] objArr2 = z3.o;
                        int i3 = z3.q;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((gl2) objArr2[i4]).U.p.L.d = false;
                        }
                        List n = gl2Var.n();
                        int size = n.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            gl2 gl2Var2 = (gl2) ((y83) n).get(i5);
                            if (gl2Var2.T.d.C) {
                                if (h83Var == null) {
                                    h83Var = new h83();
                                }
                                h83Var.a(gl2Var2);
                            }
                            gl2Var2.T.d.C = h33Var.p().C;
                        }
                        h33Var.p().R0().b();
                        List n2 = gl2Var.n();
                        int size2 = n2.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            gl2 gl2Var3 = (gl2) ((y83) n2).get(i6);
                            if (h83Var != null) {
                                z = true;
                                if (h83Var.e(gl2Var3)) {
                                    gl2Var3.T.d.C = z;
                                }
                            }
                            z = false;
                            gl2Var3.T.d.C = z;
                        }
                        z83 z4 = gl2Var.z();
                        Object[] objArr3 = z4.o;
                        int i7 = z4.q;
                        for (int i8 = 0; i8 < i7; i8++) {
                            gl2 gl2Var4 = (gl2) objArr3[i8];
                            kl2 kl2Var3 = gl2Var4.U;
                            if (kl2Var3.p.v != gl2Var4.v()) {
                                gl2Var.P();
                                gl2Var.C();
                                if (gl2Var4.v() == Integer.MAX_VALUE) {
                                    if (kl2Var3.c || b33.N(gl2Var4)) {
                                        a13 a13Var = kl2Var3.q;
                                        a13Var.getClass();
                                        a13Var.A0(false);
                                    }
                                    kl2Var3.p.F0();
                                }
                            }
                        }
                        z83 z5 = gl2Var.z();
                        Object[] objArr4 = z5.o;
                        int i9 = z5.q;
                        for (int i10 = 0; i10 < i9; i10++) {
                            hl2 hl2Var = ((gl2) objArr4[i10]).U.p.L;
                            hl2Var.e = hl2Var.d;
                        }
                        break;
                    default:
                        kl2 kl2Var4 = h33Var.t;
                        cb3 cb3Var = kl2Var4.a().K;
                        zq3 placementScope = cb3Var != null ? cb3Var.D : ((n6) jl2.a(kl2Var4.a)).getPlacementScope();
                        bg1 bg1Var = h33Var.U;
                        if (bg1Var == null) {
                            cb3 a = kl2Var4.a();
                            long j = h33Var.V;
                            float f = h33Var.W;
                            placementScope.h(a);
                            a.u0(t82.c(j, a.s), f, null);
                            break;
                        } else {
                            cb3 a2 = kl2Var4.a();
                            long j2 = h33Var.V;
                            float f2 = h33Var.W;
                            placementScope.h(a2);
                            a2.u0(t82.c(j2, a2.s), f2, bg1Var);
                            break;
                        }
                }
                return t45Var;
            }
        };
    }

    public final void A0() {
        boolean z = this.G;
        this.G = true;
        kl2 kl2Var = this.t;
        gl2 gl2Var = kl2Var.a;
        wa3 wa3Var = gl2Var.T;
        if (!z) {
            wa3Var.c.w1();
            ((n6) jl2.a(gl2Var)).getRectManager().g(kl2Var.a);
            if (gl2Var.q()) {
                gl2.W(gl2Var, true, 6);
            } else if (gl2Var.U.e) {
                gl2.U(gl2Var, true, 6);
            }
        }
        cb3 cb3Var = wa3Var.c.J;
        for (cb3 cb3Var2 = wa3Var.d; !x92.j(cb3Var2, cb3Var) && cb3Var2 != null; cb3Var2 = cb3Var2.J) {
            if (cb3Var2.g0) {
                cb3Var2.s1();
            }
        }
        z83 z2 = gl2Var.z();
        Object[] objArr = z2.o;
        int i = z2.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var2 = (gl2) objArr[i2];
            if (gl2Var2.v() != Integer.MAX_VALUE) {
                gl2Var2.U.p.A0();
                gl2.X(gl2Var2);
            }
        }
    }

    public final void F0() {
        if (this.G) {
            this.G = false;
            kl2 kl2Var = this.t;
            gl2 gl2Var = kl2Var.a;
            gl2 gl2Var2 = kl2Var.a;
            ((n6) jl2.a(gl2Var)).getRectManager().h(gl2Var2);
            wa3 wa3Var = gl2Var2.T;
            cb3 cb3Var = wa3Var.c.J;
            for (cb3 cb3Var2 = wa3Var.d; !x92.j(cb3Var2, cb3Var) && cb3Var2 != null; cb3Var2 = cb3Var2.J) {
                cb3Var2.y1();
                cb3Var2.D1();
            }
            z83 z = gl2Var2.z();
            Object[] objArr = z.o;
            int i = z.q;
            for (int i2 = 0; i2 < i; i2++) {
                ((gl2) objArr[i2]).U.p.F0();
            }
        }
    }

    public final void G0() {
        kl2 kl2Var = this.t;
        gl2.W(kl2Var.a, false, 7);
        gl2 gl2Var = kl2Var.a;
        gl2 u = gl2Var.u();
        if (u == null || gl2Var.Q != el2.q) {
            return;
        }
        int ordinal = u.U.d.ordinal();
        gl2Var.Q = ordinal != 0 ? ordinal != 2 ? u.Q : el2.p : el2.o;
    }

    public final void J0() {
        this.T = true;
        kl2 kl2Var = this.t;
        gl2 u = kl2Var.a.u();
        float f = p().U;
        gl2 gl2Var = kl2Var.a;
        wa3 wa3Var = gl2Var.T;
        cb3 cb3Var = wa3Var.d;
        n72 n72Var = wa3Var.c;
        while (cb3Var != n72Var) {
            cb3Var.getClass();
            al2 al2Var = (al2) cb3Var;
            f += al2Var.U;
            cb3Var = al2Var.J;
        }
        if (f != this.S) {
            this.S = f;
            if (u != null) {
                u.P();
            }
            if (u != null) {
                u.C();
            }
        }
        if (!p().C) {
            boolean z = this.G;
            if (!z || this.L.e()) {
                A0();
            }
            if (z) {
                gl2Var.T.c.w1();
            } else {
                if (u != null) {
                    u.C();
                }
                if (this.u && u != null) {
                    u.V(false);
                }
            }
        }
        if (u != null) {
            kl2 kl2Var2 = u.U;
            if (!this.u && kl2Var2.d == cl2.q) {
                if (this.w != Integer.MAX_VALUE) {
                    h72.b("Place was called on a node which was placed already");
                }
                int i = kl2Var2.i;
                this.w = i;
                kl2Var2.i = i + 1;
            }
        } else {
            this.w = 0;
        }
        r();
    }

    public final void K0(long j, float f, bg1 bg1Var) {
        kl2 kl2Var = this.t;
        gl2 gl2Var = kl2Var.a;
        gl2 gl2Var2 = kl2Var.a;
        if (gl2Var.e0) {
            h72.a("place is called on a deactivated node");
        }
        kl2Var.d = cl2.q;
        this.B = j;
        this.D = f;
        this.C = bg1Var;
        this.T = false;
        wj3 a = jl2.a(gl2Var2);
        if (this.J || !this.G) {
            this.L.g = false;
            kl2Var.f(false);
            this.U = bg1Var;
            this.V = j;
            this.W = f;
            yj3 snapshotObserver = ((n6) a).getSnapshotObserver();
            snapshotObserver.a.d(gl2Var2, snapshotObserver.f, this.X);
        } else {
            cb3 a2 = kl2Var.a();
            a2.B1(t82.c(j, a2.s), f, bg1Var);
            J0();
        }
        kl2Var.d = cl2.s;
        if (kl2Var.a().C && (kl2Var.k || kl2Var.j)) {
            requestLayout();
        }
        this.y = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054 A[Catch: all -> 0x0010, LOOP:0: B:22:0x0052->B:23:0x0054, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x0023, B:13:0x002b, B:15:0x0033, B:18:0x003c, B:21:0x0045, B:23:0x0054, B:25:0x0063, B:28:0x007a, B:30:0x0099, B:31:0x009f, B:33:0x00ab, B:35:0x00b5, B:39:0x00c1, B:41:0x0075), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x0023, B:13:0x002b, B:15:0x0033, B:18:0x003c, B:21:0x0045, B:23:0x0054, B:25:0x0063, B:28:0x007a, B:30:0x0099, B:31:0x009f, B:33:0x00ab, B:35:0x00b5, B:39:0x00c1, B:41:0x0075), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x0023, B:13:0x002b, B:15:0x0033, B:18:0x003c, B:21:0x0045, B:23:0x0054, B:25:0x0063, B:28:0x007a, B:30:0x0099, B:31:0x009f, B:33:0x00ab, B:35:0x00b5, B:39:0x00c1, B:41:0x0075), top: B:2:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean M0(long r11) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h33.M0(long):boolean");
    }

    public final void N0() {
        kl2 kl2Var = this.t;
        gl2 gl2Var = kl2Var.a;
        gl2 gl2Var2 = kl2Var.a;
        if (!gl2Var.J() || kl2Var.l <= 0) {
            return;
        }
        kl2 kl2Var2 = gl2Var2.U;
        if ((kl2Var2.j || kl2Var2.k) && !kl2Var2.p.J) {
            gl2Var2.V(false);
        }
        z83 z = gl2Var2.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            ((gl2) objArr[i2]).U.p.N0();
        }
    }

    @Override // defpackage.d33
    public final int V(int i) {
        kl2 kl2Var = this.t;
        if (!b33.N(kl2Var.a)) {
            G0();
            return kl2Var.a().V(i);
        }
        a13 a13Var = kl2Var.q;
        a13Var.getClass();
        return a13Var.V(i);
    }

    @Override // defpackage.n4
    public final int X() {
        return this.w;
    }

    @Override // defpackage.n4
    public final void Y() {
        gl2.W(this.t.a, false, 7);
    }

    @Override // defpackage.n4
    public final m4 a() {
        return this.L;
    }

    @Override // defpackage.d33
    public final ar3 e(long j) {
        el2 el2Var;
        kl2 kl2Var = this.t;
        gl2 gl2Var = kl2Var.a;
        gl2 gl2Var2 = kl2Var.a;
        el2 el2Var2 = gl2Var.Q;
        el2 el2Var3 = el2.q;
        if (el2Var2 == el2Var3) {
            gl2Var.e();
        }
        if (b33.N(gl2Var2)) {
            a13 a13Var = kl2Var.q;
            a13Var.getClass();
            a13Var.x = el2Var3;
            a13Var.e(j);
        }
        gl2 u = gl2Var2.u();
        if (u != null) {
            kl2 kl2Var2 = u.U;
            if (this.z != el2Var3 && !gl2Var2.S) {
                h72.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int ordinal = kl2Var2.d.ordinal();
            if (ordinal == 0) {
                el2Var = el2.o;
            } else {
                if (ordinal != 2) {
                    kp.s(kl2Var2.d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                el2Var = el2.p;
            }
            this.z = el2Var;
        } else {
            this.z = el2Var3;
        }
        M0(j);
        return this;
    }

    @Override // defpackage.d33
    public final int g(int i) {
        kl2 kl2Var = this.t;
        if (!b33.N(kl2Var.a)) {
            G0();
            return kl2Var.a().g(i);
        }
        a13 a13Var = kl2Var.q;
        a13Var.getClass();
        return a13Var.g(i);
    }

    @Override // defpackage.d33
    public final int g0(int i) {
        kl2 kl2Var = this.t;
        if (!b33.N(kl2Var.a)) {
            G0();
            return kl2Var.a().g0(i);
        }
        a13 a13Var = kl2Var.q;
        a13Var.getClass();
        return a13Var.g0(i);
    }

    @Override // defpackage.n4
    public final void i(w wVar) {
        z83 z = this.t.a.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            wVar.k(((gl2) objArr[i2]).U.p);
        }
    }

    @Override // defpackage.d33
    public final int j0(int i) {
        kl2 kl2Var = this.t;
        if (!b33.N(kl2Var.a)) {
            G0();
            return kl2Var.a().j0(i);
        }
        a13 a13Var = kl2Var.q;
        a13Var.getClass();
        return a13Var.j0(i);
    }

    @Override // defpackage.ar3, defpackage.d33
    public final Object k() {
        return this.F;
    }

    @Override // defpackage.ar3
    public final int l0(i4 i4Var) {
        kl2 kl2Var = this.t;
        gl2 u = kl2Var.a.u();
        cl2 cl2Var = u != null ? u.U.d : null;
        cl2 cl2Var2 = cl2.o;
        hl2 hl2Var = this.L;
        if (cl2Var == cl2Var2) {
            hl2Var.c = true;
        } else {
            gl2 u2 = kl2Var.a.u();
            if ((u2 != null ? u2.U.d : null) == cl2.q) {
                hl2Var.d = true;
            }
        }
        this.A = true;
        int l0 = kl2Var.a().l0(i4Var);
        this.A = false;
        return l0;
    }

    @Override // defpackage.ar3
    public final int n0() {
        return this.t.a().n0();
    }

    @Override // defpackage.a63
    public final void o(boolean z) {
        kl2 kl2Var = this.t;
        if (z != kl2Var.a().z) {
            kl2Var.a().z = z;
            this.Y = true;
        }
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
        return kl2Var.p;
    }

    @Override // defpackage.ar3
    public final int q0() {
        return this.t.a().q0();
    }

    @Override // defpackage.n4
    public final void r() {
        boolean z;
        this.O = true;
        hl2 hl2Var = this.L;
        hl2Var.i();
        boolean z2 = this.J;
        kl2 kl2Var = this.t;
        if (z2) {
            z83 z3 = kl2Var.a.z();
            Object[] objArr = z3.o;
            int i = z3.q;
            for (int i2 = 0; i2 < i; i2++) {
                gl2 gl2Var = (gl2) objArr[i2];
                boolean q = gl2Var.q();
                kl2 kl2Var2 = gl2Var.U;
                if (q && gl2Var.r() == el2.o) {
                    h33 h33Var = kl2Var2.p;
                    od0 od0Var = h33Var.x ? new od0(h33Var.r) : null;
                    if (od0Var != null) {
                        if (gl2Var.Q == el2.q) {
                            gl2Var.e();
                        }
                        z = kl2Var2.p.M0(od0Var.a);
                    } else {
                        z = false;
                    }
                    if (z) {
                        gl2.W(kl2Var.a, false, 7);
                    }
                }
            }
        }
        if (this.K || (!this.A && !p().C && this.J)) {
            this.J = false;
            cl2 cl2Var = kl2Var.d;
            kl2Var.d = cl2.q;
            kl2Var.g(false);
            gl2 gl2Var2 = kl2Var.a;
            yj3 snapshotObserver = ((n6) jl2.a(gl2Var2)).getSnapshotObserver();
            snapshotObserver.a.d(gl2Var2, snapshotObserver.e, this.R);
            kl2Var.d = cl2Var;
            this.K = false;
        }
        if (hl2Var.d) {
            hl2Var.e = true;
        }
        if (hl2Var.b && hl2Var.f()) {
            hl2Var.h();
        }
        this.O = false;
    }

    @Override // defpackage.n4
    public final void requestLayout() {
        this.t.a.V(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x0016, B:10:0x002e, B:12:0x0032, B:14:0x003a, B:17:0x0043, B:18:0x0045, B:20:0x0049, B:22:0x004f, B:24:0x0057, B:25:0x0064, B:27:0x006f, B:28:0x0073, B:29:0x005a, B:30:0x0087, B:32:0x008b, B:34:0x008f, B:35:0x0094, B:39:0x001e, B:41:0x0022, B:43:0x0026, B:45:0x002a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x0016, B:10:0x002e, B:12:0x0032, B:14:0x003a, B:17:0x0043, B:18:0x0045, B:20:0x0049, B:22:0x004f, B:24:0x0057, B:25:0x0064, B:27:0x006f, B:28:0x0073, B:29:0x005a, B:30:0x0087, B:32:0x008b, B:34:0x008f, B:35:0x0094, B:39:0x001e, B:41:0x0022, B:43:0x0026, B:45:0x002a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x0016, B:10:0x002e, B:12:0x0032, B:14:0x003a, B:17:0x0043, B:18:0x0045, B:20:0x0049, B:22:0x004f, B:24:0x0057, B:25:0x0064, B:27:0x006f, B:28:0x0073, B:29:0x005a, B:30:0x0087, B:32:0x008b, B:34:0x008f, B:35:0x0094, B:39:0x001e, B:41:0x0022, B:43:0x0026, B:45:0x002a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x0016, B:10:0x002e, B:12:0x0032, B:14:0x003a, B:17:0x0043, B:18:0x0045, B:20:0x0049, B:22:0x004f, B:24:0x0057, B:25:0x0064, B:27:0x006f, B:28:0x0073, B:29:0x005a, B:30:0x0087, B:32:0x008b, B:34:0x008f, B:35:0x0094, B:39:0x001e, B:41:0x0022, B:43:0x0026, B:45:0x002a), top: B:2:0x0007 }] */
    @Override // defpackage.ar3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0(long r9, float r11, defpackage.bg1 r12) {
        /*
            r8 = this;
            kl2 r0 = r8.t
            gl2 r1 = r0.a
            gl2 r2 = r0.a
            r3 = 1
            r8.H = r3     // Catch: java.lang.Throwable -> L1b
            long r4 = r8.B     // Catch: java.lang.Throwable -> L1b
            boolean r4 = defpackage.t82.a(r9, r4)     // Catch: java.lang.Throwable -> L1b
            r5 = 0
            if (r4 == 0) goto L1e
            bg1 r4 = r8.C     // Catch: java.lang.Throwable -> L1b
            if (r12 != r4) goto L1e
            boolean r4 = r8.Y     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L2e
            goto L1e
        L1b:
            r8 = move-exception
            goto L98
        L1e:
            boolean r4 = r0.k     // Catch: java.lang.Throwable -> L1b
            if (r4 != 0) goto L2a
            boolean r4 = r0.j     // Catch: java.lang.Throwable -> L1b
            if (r4 != 0) goto L2a
            boolean r4 = r8.Y     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L2e
        L2a:
            r8.J = r3     // Catch: java.lang.Throwable -> L1b
            r8.Y = r5     // Catch: java.lang.Throwable -> L1b
        L2e:
            a13 r4 = r0.q     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L45
            kl2 r6 = r4.t     // Catch: java.lang.Throwable -> L1b
            z03 r4 = r4.E     // Catch: java.lang.Throwable -> L1b
            z03 r7 = defpackage.z03.q     // Catch: java.lang.Throwable -> L1b
            if (r4 != r7) goto L45
            gl2 r4 = r6.a     // Catch: java.lang.Throwable -> L1b
            boolean r4 = defpackage.b33.N(r4)     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L43
            goto L45
        L43:
            r6.c = r3     // Catch: java.lang.Throwable -> L1b
        L45:
            a13 r4 = r0.q     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L87
            boolean r4 = r4.y0()     // Catch: java.lang.Throwable -> L1b
            if (r4 != r3) goto L87
            cb3 r3 = r0.a()     // Catch: java.lang.Throwable -> L1b
            cb3 r3 = r3.K     // Catch: java.lang.Throwable -> L1b
            if (r3 == 0) goto L5a
            v03 r3 = r3.D     // Catch: java.lang.Throwable -> L1b
            goto L64
        L5a:
            wj3 r3 = defpackage.jl2.a(r2)     // Catch: java.lang.Throwable -> L1b
            n6 r3 = (defpackage.n6) r3     // Catch: java.lang.Throwable -> L1b
            zq3 r3 = r3.getPlacementScope()     // Catch: java.lang.Throwable -> L1b
        L64:
            a13 r4 = r0.q     // Catch: java.lang.Throwable -> L1b
            r4.getClass()     // Catch: java.lang.Throwable -> L1b
            gl2 r2 = r2.u()     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L73
            kl2 r2 = r2.U     // Catch: java.lang.Throwable -> L1b
            r2.h = r5     // Catch: java.lang.Throwable -> L1b
        L73:
            r2 = 2147483647(0x7fffffff, float:NaN)
            r4.w = r2     // Catch: java.lang.Throwable -> L1b
            r2 = 32
            long r5 = r9 >> r2
            int r2 = (int) r5     // Catch: java.lang.Throwable -> L1b
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r9
            int r5 = (int) r5     // Catch: java.lang.Throwable -> L1b
            defpackage.zq3.i(r3, r4, r2, r5)     // Catch: java.lang.Throwable -> L1b
        L87:
            a13 r0 = r0.q     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L94
            boolean r0 = r0.z     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L94
            java.lang.String r0 = "Error: Placement happened before lookahead."
            defpackage.h72.b(r0)     // Catch: java.lang.Throwable -> L1b
        L94:
            r8.K0(r9, r11, r12)     // Catch: java.lang.Throwable -> L1b
            return
        L98:
            r1.Z(r8)
            r8 = 0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h33.u0(long, float, bg1):void");
    }

    public final List y0() {
        kl2 kl2Var = this.t;
        kl2Var.a.g0();
        boolean z = this.N;
        z83 z83Var = this.M;
        if (!z) {
            return z83Var.f();
        }
        gl2 gl2Var = kl2Var.a;
        z83 z2 = gl2Var.z();
        Object[] objArr = z2.o;
        int i = z2.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var2 = (gl2) objArr[i2];
            if (z83Var.q <= i2) {
                z83Var.b(gl2Var2.U.p);
            } else {
                h33 h33Var = gl2Var2.U.p;
                Object[] objArr2 = z83Var.o;
                Object obj = objArr2[i2];
                objArr2[i2] = h33Var;
            }
        }
        z83Var.l(((y83) gl2Var.n()).o.q, z83Var.q);
        this.N = false;
        return z83Var.f();
    }
}
