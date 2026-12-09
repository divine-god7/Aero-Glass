package defpackage;

import android.graphics.Paint;
import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class cb3 extends u03 implements d33, ok2 {
    public static final tf2 i0 = new tf2((byte) 4);
    public static final tf2 j0 = new tf2((byte) 5);
    public static final t24 k0 = new t24();
    public static final lk2 l0 = new lk2();
    public static final float[] m0 = c33.a();
    public static final ab3 n0 = new ab3();
    public static final g70 o0 = new g70(18);
    public final gl2 I;
    public cb3 J;
    public cb3 K;
    public boolean L;
    public boolean M;
    public bg1 N;
    public tu0 O;
    public pk2 P;
    public j33 R;
    public d83 S;
    public float U;
    public p83 V;
    public lk2 W;
    public vy3 Y;
    public vy3 Z;
    public boolean a0;
    public boolean b0;
    public tt1 c0;
    public b40 d0;
    public c00 e0;
    public final xa3 f0;
    public boolean g0;
    public uj3 h0;
    public float Q = 0.8f;
    public long T = 0;
    public pf4 X = e44.c;

    public cb3(gl2 gl2Var) {
        this.I = gl2Var;
        this.O = gl2Var.M;
        this.P = gl2Var.N;
        vy3 vy3Var = vy3.e;
        this.Y = vy3Var;
        this.Z = vy3Var;
        this.f0 = new xa3(this, (byte) 1);
    }

    public static cb3 G1(ok2 ok2Var) {
        cb3 a1;
        x03 x03Var = ok2Var instanceof x03 ? (x03) ok2Var : null;
        if (x03Var != null && (a1 = x03Var.o.a1()) != null) {
            return a1;
        }
        ok2Var.getClass();
        return (cb3) ok2Var;
    }

    public void A1(b40 b40Var, tt1 tt1Var) {
        gl2 gl2Var = this.I;
        wj3 a = jl2.a(gl2Var);
        z83 y = gl2Var.y();
        Object[] objArr = y.o;
        int i = y.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var2 = (gl2) objArr[i2];
            if (gl2Var2.J()) {
                gl2Var2.i(b40Var, tt1Var);
            }
        }
        if (((n6) a).getShowLayoutBounds()) {
            aa aaVar = n72.r0;
            long j = this.q;
            b40Var.s(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, aaVar);
        }
    }

    public final void B1(long j, float f, bg1 bg1Var) {
        K1(bg1Var, false);
        boolean a = t82.a(this.T, j);
        gl2 gl2Var = this.I;
        if (!a) {
            ((n6) jl2.a(gl2Var)).O(-4.0f);
            this.T = j;
            uj3 uj3Var = this.h0;
            if (uj3Var != null) {
                ((vt1) uj3Var).d(j);
            } else {
                cb3 cb3Var = this.K;
                if (cb3Var != null) {
                    cb3Var.s1();
                }
            }
            gl2Var.O(this);
            u03.V0(this);
            wj3 wj3Var = gl2Var.B;
            if (wj3Var != null) {
                ((n6) wj3Var).y(gl2Var);
            }
        }
        this.U = f;
        if (this == gl2Var.T.d && !this.C) {
            ((n6) jl2.a(gl2Var)).getRectManager().g(gl2Var);
        }
        if (this.C) {
            return;
        }
        G0(R0());
    }

    public final void C1(p83 p83Var, boolean z, boolean z2) {
        long j;
        uj3 uj3Var = this.h0;
        if (uj3Var != null) {
            if (this.M) {
                if (z2) {
                    long j1 = j1();
                    float f = p83Var.a;
                    float f2 = p83Var.b;
                    if (p83Var.c >= 0.0f) {
                        long j2 = this.q;
                        if (f <= ((int) (j2 >> 32)) && p83Var.d >= 0.0f && f2 <= ((int) (j2 & 4294967295L))) {
                            float intBitsToFloat = Float.intBitsToFloat((int) (j1 >> 32));
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (j1 & 4294967295L));
                            float f3 = (intBitsToFloat - (p83Var.c - p83Var.a)) / 2.0f;
                            if (f3 > 0.0f) {
                                f -= f3;
                            } else {
                                float f4 = (-intBitsToFloat) / 2.0f;
                                if (f < f4) {
                                    f = f4;
                                }
                            }
                            float f5 = (intBitsToFloat2 - (p83Var.d - p83Var.b)) / 2.0f;
                            if (f5 > 0.0f) {
                                f2 -= f5;
                            } else {
                                float f6 = (-intBitsToFloat2) / 2.0f;
                                if (f2 < f6) {
                                    f2 = f6;
                                }
                            }
                            j = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
                            float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
                            float intBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
                            long j3 = this.q;
                            float f7 = (int) (j3 >> 32);
                            int i = (int) (j1 >> 32);
                            float f8 = (int) (j3 & 4294967295L);
                            int i2 = (int) (j1 & 4294967295L);
                            p83Var.a(intBitsToFloat3, intBitsToFloat4, Math.min(Float.intBitsToFloat(i) + f7, Math.max(f7, Float.intBitsToFloat(i) + intBitsToFloat3)), Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + intBitsToFloat4)));
                        }
                    }
                    j = 0;
                    float intBitsToFloat32 = Float.intBitsToFloat((int) (j >> 32));
                    float intBitsToFloat42 = Float.intBitsToFloat((int) (j & 4294967295L));
                    long j32 = this.q;
                    float f72 = (int) (j32 >> 32);
                    int i3 = (int) (j1 >> 32);
                    float f82 = (int) (j32 & 4294967295L);
                    int i22 = (int) (j1 & 4294967295L);
                    p83Var.a(intBitsToFloat32, intBitsToFloat42, Math.min(Float.intBitsToFloat(i3) + f72, Math.max(f72, Float.intBitsToFloat(i3) + intBitsToFloat32)), Math.min(Float.intBitsToFloat(i22) + f82, Math.max(f82, Float.intBitsToFloat(i22) + intBitsToFloat42)));
                } else if (z) {
                    long j4 = this.q;
                    p83Var.a(0.0f, 0.0f, (int) (j4 >> 32), (int) (j4 & 4294967295L));
                }
                if (p83Var.b()) {
                    return;
                }
            }
            vt1 vt1Var = (vt1) uj3Var;
            float[] b = vt1Var.b();
            if (!vt1Var.G) {
                if (b == null) {
                    p83Var.a = 0.0f;
                    p83Var.b = 0.0f;
                    p83Var.c = 0.0f;
                    p83Var.d = 0.0f;
                } else {
                    c33.c(b, p83Var);
                }
            }
        }
        long j5 = this.T;
        float f9 = (int) (j5 >> 32);
        p83Var.a += f9;
        p83Var.c += f9;
        float f10 = (int) (j5 & 4294967295L);
        p83Var.b += f10;
        p83Var.d += f10;
    }

    public final void D1() {
        if (this.h0 != null) {
            K1(null, false);
            this.I.V(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [f53] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [z83] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [z83] */
    public final void E1(j33 j33Var) {
        cb3 cb3Var;
        j33 j33Var2 = this.R;
        if (j33Var != j33Var2) {
            this.R = j33Var;
            gl2 gl2Var = this.I;
            int i = 0;
            if (j33Var2 == null || j33Var.g() != j33Var2.g() || j33Var.d() != j33Var2.d()) {
                int g = j33Var.g();
                int d = j33Var.d();
                uj3 uj3Var = this.h0;
                if (uj3Var != null) {
                    ((vt1) uj3Var).e((g << 32) | (d & 4294967295L));
                } else if (gl2Var.J() && (cb3Var = this.K) != null) {
                    cb3Var.s1();
                }
                w0((d & 4294967295L) | (g << 32));
                if (this.N != null) {
                    L1(false);
                }
                boolean g2 = db3.g(4);
                f53 k1 = k1();
                if (g2 || (k1 = k1.s) != null) {
                    for (f53 n1 = n1(g2); n1 != null && (n1.r & 4) != 0; n1 = n1.t) {
                        if ((n1.q & 4) != 0) {
                            gr0 gr0Var = n1;
                            ?? r9 = 0;
                            while (gr0Var != 0) {
                                if (gr0Var instanceof g01) {
                                    ((g01) gr0Var).G0();
                                } else if ((gr0Var.q & 4) != 0 && (gr0Var instanceof gr0)) {
                                    f53 f53Var = gr0Var.D;
                                    int i2 = 0;
                                    gr0Var = gr0Var;
                                    r9 = r9;
                                    while (f53Var != null) {
                                        if ((f53Var.q & 4) != 0) {
                                            i2++;
                                            r9 = r9;
                                            if (i2 == 1) {
                                                gr0Var = f53Var;
                                            } else {
                                                if (r9 == 0) {
                                                    r9 = new z83(new f53[16]);
                                                }
                                                if (gr0Var != 0) {
                                                    r9.b(gr0Var);
                                                    gr0Var = 0;
                                                }
                                                r9.b(f53Var);
                                            }
                                        }
                                        f53Var = f53Var.t;
                                        gr0Var = gr0Var;
                                        r9 = r9;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                gr0Var = x92.O(r9);
                            }
                        }
                        if (n1 == k1) {
                            break;
                        }
                    }
                }
                wj3 wj3Var = gl2Var.B;
                if (wj3Var != null) {
                    ((n6) wj3Var).y(gl2Var);
                }
                gl2Var.O(this);
            }
            d83 d83Var = this.S;
            if ((d83Var == null || d83Var.e == 0) && j33Var.a().isEmpty()) {
                return;
            }
            d83 d83Var2 = this.S;
            Map a = j33Var.a();
            if (d83Var2 != null && d83Var2.e == a.size()) {
                Object[] objArr = d83Var2.b;
                int[] iArr = d83Var2.c;
                long[] jArr = d83Var2.a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) a.get((i4) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            gl2Var.U.p.L.g();
            d83 d83Var3 = this.S;
            if (d83Var3 == null) {
                d83 d83Var4 = gc3.a;
                d83Var3 = new d83();
                this.S = d83Var3;
            }
            d83Var3.a();
            for (Map.Entry entry : j33Var.a().entrySet()) {
                d83Var3.h(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    @Override // defpackage.u03, defpackage.xj3
    public final boolean F() {
        return (this.h0 == null || this.L || !this.I.I()) ? false : true;
    }

    public final void F1(final f53 f53Var, final bb3 bb3Var, final long j, final tv1 tv1Var, final int i, final boolean z, final float f) {
        long a;
        long a2;
        int i2;
        h83 h83Var = tv1Var.o;
        if (f53Var == null) {
            r1(bb3Var, j, tv1Var, i, z);
            return;
        }
        if (!bb3Var.g(f53Var)) {
            F1(o35.T(f53Var, bb3Var.f()), bb3Var, j, tv1Var, i, z, f);
            return;
        }
        if (!bb3Var.d(f53Var)) {
            z1(o35.T(f53Var, bb3Var.f()), bb3Var, j, tv1Var, i, z, f, false);
            return;
        }
        zf1 zf1Var = new zf1() { // from class: za3
            @Override // defpackage.zf1
            public final Object a() {
                bb3 bb3Var2 = bb3Var;
                cb3.this.z1(o35.T(f53Var, bb3Var2.f()), bb3Var2, j, tv1Var, i, z, f, false);
                return t45.a;
            }
        };
        x73 x73Var = tv1Var.p;
        int i3 = tv1Var.q;
        int i4 = h83Var.b;
        if (i3 != i4 - 1) {
            long b = tv1Var.b();
            int i5 = tv1Var.q;
            int i6 = h83Var.b;
            int i7 = i6 - 1;
            tv1Var.q = i7;
            tv1Var.d(i6, h83Var.b);
            tv1Var.q++;
            h83Var.a(f53Var);
            a = i07.a(f, z, false);
            x73Var.a(a);
            zf1Var.a();
            tv1Var.q = i7;
            long b2 = tv1Var.b();
            if (tv1Var.q + 1 >= h83Var.b - 1 || fu6.a(b, b2) <= 0) {
                tv1Var.d(tv1Var.q + 1, h83Var.b);
            } else {
                int i8 = i5 + 1;
                boolean c = fu6.c(b2);
                int i9 = tv1Var.q;
                tv1Var.d(i8, c ? i9 + 2 : i9 + 1);
            }
            tv1Var.q = i5;
            return;
        }
        int i10 = i3 + 1;
        tv1Var.d(i10, i4);
        tv1Var.q++;
        h83Var.a(f53Var);
        a2 = i07.a(f, z, false);
        x73Var.a(a2);
        zf1Var.a();
        tv1Var.q = i3;
        if (i10 == h83Var.b - 1 || fu6.c(tv1Var.b())) {
            int i11 = tv1Var.q;
            int i12 = i11 + 1;
            h83Var.l(i12);
            if (i12 < 0 || i12 >= (i2 = x73Var.b)) {
                u26.e("Index must be between 0 and size");
                throw null;
            }
            long[] jArr = x73Var.a;
            long j2 = jArr[i12];
            if (i12 != i2 - 1) {
                aq.o0(jArr, jArr, i12, i11 + 2, i2);
            }
            x73Var.b--;
        }
    }

    public final vy3 H1() {
        if (k1().B) {
            ok2 B = w70.B(this);
            p83 p83Var = this.V;
            if (p83Var == null) {
                p83Var = new p83();
                this.V = p83Var;
            }
            long b1 = b1(j1());
            float f = l1() ? this.Y.a : 0.0f;
            float f2 = l1() ? this.Y.b : 0.0f;
            float q0 = l1() ? this.Y.c : q0();
            float n02 = l1() ? this.Y.d : n0();
            int i = (int) (b1 >> 32);
            p83Var.a = f - Float.intBitsToFloat(i);
            int i2 = (int) (b1 & 4294967295L);
            p83Var.b = f2 - Float.intBitsToFloat(i2);
            p83Var.c = Float.intBitsToFloat(i) + q0;
            p83Var.d = Float.intBitsToFloat(i2) + n02;
            while (this != B) {
                this.C1(p83Var, false, true);
                if (!p83Var.b()) {
                    this = this.K;
                    this.getClass();
                }
            }
            return new vy3(p83Var.a, p83Var.b, p83Var.c, p83Var.d);
        }
        return vy3.e;
    }

    @Override // defpackage.ok2
    public final void I(float[] fArr) {
        wj3 a = jl2.a(this.I);
        cb3 G1 = G1(w70.B(this));
        J1(G1, fArr);
        if (a instanceof n6) {
            ((n6) a).s(fArr);
            return;
        }
        long c = G1.c(0L);
        if ((9223372034707292159L & c) != 9205357640488583168L) {
            c33.f(fArr, Float.intBitsToFloat((int) (c >> 32)), Float.intBitsToFloat((int) (c & 4294967295L)));
        }
    }

    public final void I1(cb3 cb3Var, float[] fArr) {
        float[] a;
        if (x92.j(cb3Var, this)) {
            return;
        }
        cb3 cb3Var2 = this.K;
        cb3Var2.getClass();
        cb3Var2.I1(cb3Var, fArr);
        if (!t82.a(this.T, 0L)) {
            float[] fArr2 = m0;
            c33.d(fArr2);
            long j = this.T;
            c33.f(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            c33.e(fArr, fArr2);
        }
        uj3 uj3Var = this.h0;
        if (uj3Var == null || (a = ((vt1) uj3Var).a()) == null) {
            return;
        }
        c33.e(fArr, a);
    }

    @Override // defpackage.u03
    public final u03 J0() {
        return this.J;
    }

    public final void J1(cb3 cb3Var, float[] fArr) {
        while (!this.equals(cb3Var)) {
            uj3 uj3Var = this.h0;
            if (uj3Var != null) {
                c33.e(fArr, ((vt1) uj3Var).b());
            }
            if (!t82.a(this.T, 0L)) {
                float[] fArr2 = m0;
                c33.d(fArr2);
                c33.f(fArr2, (int) (r0 >> 32), (int) (r0 & 4294967295L));
                c33.e(fArr, fArr2);
            }
            this = this.K;
            this.getClass();
        }
    }

    @Override // defpackage.ok2
    public final long K(ok2 ok2Var, long j) {
        if (ok2Var instanceof x03) {
            x03 x03Var = (x03) ok2Var;
            x03Var.o.a1().u1();
            return x03Var.K(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        cb3 G1 = G1(ok2Var);
        G1.u1();
        cb3 g1 = g1(G1);
        while (G1 != g1) {
            uj3 uj3Var = G1.h0;
            if (uj3Var != null) {
                vt1 vt1Var = (vt1) uj3Var;
                float[] b = vt1Var.b();
                if (!vt1Var.G) {
                    j = c33.b(j, b);
                }
            }
            j = u42.H(j, G1.T);
            G1 = G1.K;
            G1.getClass();
        }
        return a1(g1, j);
    }

    public final void K1(bg1 bg1Var, boolean z) {
        wj3 wj3Var;
        z83 z83Var;
        Reference poll;
        c00 c00Var;
        z83 z83Var2;
        Reference poll2;
        Object obj;
        byte b = 0;
        gl2 gl2Var = this.I;
        boolean z2 = (!z && this.N == bg1Var && x92.j(this.O, gl2Var.M) && this.P == gl2Var.N) ? false : true;
        this.O = gl2Var.M;
        this.P = gl2Var.N;
        boolean I = gl2Var.I();
        xa3 xa3Var = this.f0;
        if (!I || bg1Var == null) {
            this.N = null;
            uj3 uj3Var = this.h0;
            if (uj3Var != null) {
                vt1 vt1Var = (vt1) uj3Var;
                if (!w70.N(vt1Var.b())) {
                    gl2Var.O(this);
                }
                vt1Var.r = null;
                vt1Var.s = null;
                vt1Var.u = true;
                vt1Var.f(false);
                rt1 rt1Var = vt1Var.p;
                if (rt1Var != null) {
                    rt1Var.a(vt1Var.o);
                    n6 n6Var = vt1Var.q;
                    f44 f44Var = n6Var.D0;
                    do {
                        ReferenceQueue referenceQueue = (ReferenceQueue) f44Var.q;
                        z83Var = (z83) f44Var.p;
                        poll = referenceQueue.poll();
                        if (poll != null) {
                            z83Var.j(poll);
                        }
                    } while (poll != null);
                    z83Var.b(new WeakReference(vt1Var, (ReferenceQueue) f44Var.q));
                    n6Var.O.k(vt1Var);
                }
                this.h0 = null;
                gl2Var.X = true;
                xa3Var.a();
                if (k1().B && gl2Var.J() && (wj3Var = gl2Var.B) != null) {
                    ((n6) wj3Var).y(gl2Var);
                }
            }
            this.g0 = false;
            return;
        }
        this.N = bg1Var;
        if (this.h0 != null) {
            if (z2) {
                L1(true);
                return;
            }
            return;
        }
        wj3 a = jl2.a(gl2Var);
        c00 c00Var2 = this.e0;
        if (c00Var2 == null) {
            c00 c00Var3 = new c00((Object) this, (Object) new xa3(this, b), (byte) 8);
            this.e0 = c00Var3;
            c00Var = c00Var3;
        } else {
            c00Var = c00Var2;
        }
        n6 n6Var2 = (n6) a;
        f44 f44Var2 = n6Var2.D0;
        do {
            ReferenceQueue referenceQueue2 = (ReferenceQueue) f44Var2.q;
            z83Var2 = (z83) f44Var2.p;
            poll2 = referenceQueue2.poll();
            if (poll2 != null) {
                z83Var2.j(poll2);
            }
        } while (poll2 != null);
        while (true) {
            int i = z83Var2.q;
            if (i == 0) {
                obj = null;
                break;
            } else {
                obj = ((Reference) z83Var2.k(i - 1)).get();
                if (obj != null) {
                    break;
                }
            }
        }
        uj3 uj3Var2 = (uj3) obj;
        if (uj3Var2 != null) {
            vt1 vt1Var2 = (vt1) uj3Var2;
            rt1 rt1Var2 = vt1Var2.p;
            if (rt1Var2 == null) {
                throw ru3.d("currently reuse is only supported when we manage the layer lifecycle");
            }
            if (!vt1Var2.o.s) {
                h72.a("layer should have been released before reuse");
            }
            vt1Var2.o = rt1Var2.b();
            vt1Var2.u = false;
            vt1Var2.r = c00Var;
            vt1Var2.s = xa3Var;
            vt1Var2.E = false;
            vt1Var2.F = false;
            vt1Var2.G = true;
            c33.d(vt1Var2.v);
            float[] fArr = vt1Var2.w;
            if (fArr != null) {
                c33.d(fArr);
            }
            vt1Var2.C = o15.b;
            vt1Var2.H = false;
            vt1Var2.t = 9223372034707292159L;
            vt1Var2.D = null;
            vt1Var2.B = 0;
        } else {
            uj3Var2 = new vt1(n6Var2.getGraphicsContext().b(), n6Var2.getGraphicsContext(), n6Var2, c00Var, xa3Var);
        }
        vt1 vt1Var3 = (vt1) uj3Var2;
        vt1Var3.e(this.q);
        vt1Var3.d(this.T);
        this.h0 = uj3Var2;
        L1(true);
        gl2Var.X = true;
        xa3Var.a();
    }

    public final void L1(boolean z) {
        gl2 gl2Var;
        float f;
        long j;
        int i;
        boolean z2;
        gl2 gl2Var2;
        zf1 zf1Var;
        int i2;
        zf1 zf1Var2;
        uj3 uj3Var = this.h0;
        bg1 bg1Var = this.N;
        if (uj3Var == null) {
            if (bg1Var == null) {
                return;
            }
            h72.b("null layer with a non-null layerBlock");
            return;
        }
        if (bg1Var == null) {
            throw ru3.d("updateLayerParameters requires a non-null layerBlock");
        }
        t24 t24Var = k0;
        t24Var.a();
        gl2 gl2Var3 = this.I;
        t24Var.H = gl2Var3.M;
        t24Var.I = gl2Var3.N;
        t24Var.F = x92.j0(this.q);
        az3 az3Var = new az3();
        ((n6) jl2.a(gl2Var3)).getSnapshotObserver().a.d(this, i0, new f9(bg1Var, this, az3Var, (byte) 2));
        lk2 lk2Var = this.W;
        if (lk2Var == null) {
            lk2Var = new lk2();
            this.W = lk2Var;
        }
        lk2 lk2Var2 = l0;
        lk2Var2.getClass();
        lk2Var2.a = lk2Var.a;
        lk2Var2.b = lk2Var.b;
        lk2Var2.c = lk2Var.c;
        lk2Var2.d = lk2Var.d;
        lk2Var2.e = lk2Var.e;
        lk2Var2.f = lk2Var.f;
        lk2Var2.g = lk2Var.g;
        lk2Var2.h = lk2Var.h;
        lk2Var2.i = lk2Var.i;
        lk2Var.a = t24Var.p;
        lk2Var.b = t24Var.q;
        lk2Var.c = t24Var.s;
        lk2Var.d = t24Var.t;
        lk2Var.e = t24Var.x;
        lk2Var.f = t24Var.y;
        lk2Var.g = t24Var.z;
        lk2Var.h = t24Var.A;
        lk2Var.i = t24Var.B;
        vt1 vt1Var = (vt1) uj3Var;
        n6 n6Var = vt1Var.q;
        int i3 = t24Var.o | vt1Var.B;
        vt1Var.z = t24Var.I;
        tu0 tu0Var = t24Var.H;
        vt1Var.y = tu0Var;
        if ((1048576 & i3) != 0) {
            tt1 tt1Var = vt1Var.o;
            t24Var.G.getClass();
            int d0 = tu0Var.d0(0.0f);
            t24Var.G.getClass();
            int d02 = tu0Var.d0(0.0f);
            t24Var.G.getClass();
            int d03 = tu0Var.d0(0.0f);
            t24Var.G.getClass();
            int d04 = tu0Var.d0(0.0f);
            tt1Var.v = d0;
            tt1Var.w = d02;
            tt1Var.x = d03;
            tt1Var.y = d04;
            xt1 xt1Var = tt1Var.a;
            if (d0 < 0 || d02 < 0 || d03 < 0 || d04 < 0) {
                f = 0.0f;
                gl2Var = gl2Var3;
                StringBuilder s = ru3.s("Outsets cannot be negative! Left: ", d0, ", Top: ", d02, ", Right: ");
                s.append(d03);
                s.append(", Bottom: ");
                s.append(d04);
                g72.a(s.toString());
            } else {
                gl2Var = gl2Var3;
                f = 0.0f;
            }
            int i4 = xt1Var.w;
            if (d0 != i4 || d02 != xt1Var.x || d03 != xt1Var.y || d04 != xt1Var.z) {
                boolean z3 = (d0 == i4 && d02 == xt1Var.x) ? false : true;
                xt1Var.w = d0;
                xt1Var.x = d02;
                xt1Var.y = d03;
                xt1Var.z = d04;
                xt1Var.e();
                if (z3) {
                    xt1Var.d();
                }
            }
            vt1Var.c();
        } else {
            gl2Var = gl2Var3;
            f = 0.0f;
        }
        int i5 = i3 & 4096;
        if (i5 != 0) {
            vt1Var.C = t24Var.B;
        }
        if ((i3 & 1) != 0) {
            tt1 tt1Var2 = vt1Var.o;
            float f2 = t24Var.p;
            xt1 xt1Var2 = tt1Var2.a;
            if (xt1Var2.k != f2) {
                xt1Var2.k = f2;
                xt1Var2.c.setScaleX(f2);
            }
        }
        if ((i3 & 2) != 0) {
            tt1 tt1Var3 = vt1Var.o;
            float f3 = t24Var.q;
            xt1 xt1Var3 = tt1Var3.a;
            if (xt1Var3.l != f3) {
                xt1Var3.l = f3;
                xt1Var3.c.setScaleY(f3);
            }
        }
        if ((i3 & 4) != 0) {
            tt1 tt1Var4 = vt1Var.o;
            float f4 = t24Var.r;
            xt1 xt1Var4 = tt1Var4.a;
            if (xt1Var4.h != f4) {
                xt1Var4.h = f4;
                xt1Var4.c.setAlpha(f4);
            }
        }
        if ((i3 & 8) != 0) {
            tt1 tt1Var5 = vt1Var.o;
            float f5 = t24Var.s;
            xt1 xt1Var5 = tt1Var5.a;
            if (xt1Var5.m != f5) {
                xt1Var5.m = f5;
                xt1Var5.c.setTranslationX(f5);
            }
        }
        if ((i3 & 16) != 0) {
            tt1 tt1Var6 = vt1Var.o;
            float f6 = t24Var.t;
            xt1 xt1Var6 = tt1Var6.a;
            if (xt1Var6.n != f6) {
                xt1Var6.n = f6;
                xt1Var6.c.setTranslationY(f6);
            }
        }
        if ((i3 & 32) != 0) {
            tt1 tt1Var7 = vt1Var.o;
            float f7 = t24Var.u;
            xt1 xt1Var7 = tt1Var7.a;
            if (xt1Var7.o != f7) {
                xt1Var7.o = f7;
                xt1Var7.c.setElevation(f7);
                tt1Var7.g = true;
                tt1Var7.a();
            }
            if (t24Var.u > f && !vt1Var.H && (zf1Var2 = vt1Var.s) != null) {
                zf1Var2.a();
            }
        }
        if ((i3 & 64) != 0) {
            tt1 tt1Var8 = vt1Var.o;
            long j2 = t24Var.v;
            xt1 xt1Var8 = tt1Var8.a;
            long j3 = xt1Var8.p;
            int i6 = b80.m;
            if (!g45.a(j2, j3)) {
                xt1Var8.p = j2;
                xt1Var8.c.setAmbientShadowColor(x92.h0(j2));
            }
        }
        if ((i3 & 128) != 0) {
            tt1 tt1Var9 = vt1Var.o;
            long j4 = t24Var.w;
            xt1 xt1Var9 = tt1Var9.a;
            long j5 = xt1Var9.q;
            int i7 = b80.m;
            if (!g45.a(j4, j5)) {
                xt1Var9.q = j4;
                xt1Var9.c.setSpotShadowColor(x92.h0(j4));
            }
        }
        if ((i3 & 1024) != 0) {
            tt1 tt1Var10 = vt1Var.o;
            float f8 = t24Var.z;
            xt1 xt1Var10 = tt1Var10.a;
            if (xt1Var10.t != f8) {
                xt1Var10.t = f8;
                xt1Var10.c.setRotationZ(f8);
            }
        }
        if ((i3 & 256) != 0) {
            tt1 tt1Var11 = vt1Var.o;
            float f9 = t24Var.x;
            xt1 xt1Var11 = tt1Var11.a;
            if (xt1Var11.r != f9) {
                xt1Var11.r = f9;
                xt1Var11.c.setRotationX(f9);
            }
        }
        if ((i3 & 512) != 0) {
            tt1 tt1Var12 = vt1Var.o;
            float f10 = t24Var.y;
            xt1 xt1Var12 = tt1Var12.a;
            if (xt1Var12.s != f10) {
                xt1Var12.s = f10;
                xt1Var12.c.setRotationY(f10);
            }
        }
        if ((i3 & 2048) != 0) {
            tt1 tt1Var13 = vt1Var.o;
            float f11 = t24Var.A;
            xt1 xt1Var13 = tt1Var13.a;
            if (xt1Var13.u != f11) {
                xt1Var13.u = f11;
                xt1Var13.c.setCameraDistance(f11);
            }
        }
        if (i5 != 0) {
            j = 4294967295L;
            boolean a = o15.a(vt1Var.C, o15.b);
            tt1 tt1Var14 = vt1Var.o;
            if (a) {
                tt1Var14.g(9205357640488583168L);
            } else {
                tt1Var14.g((Float.floatToRawIntBits(Float.intBitsToFloat((int) (vt1Var.C & 4294967295L)) * ((int) (vt1Var.t & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (vt1Var.C >> 32)) * ((int) (vt1Var.t >> 32))) << 32));
            }
        } else {
            j = 4294967295L;
        }
        if ((i3 & 16384) != 0) {
            tt1 tt1Var15 = vt1Var.o;
            boolean z4 = t24Var.D;
            if (tt1Var15.A != z4) {
                tt1Var15.A = z4;
                tt1Var15.g = true;
                tt1Var15.a();
            }
        }
        if ((131072 & i3) != 0) {
            vt1Var.o.i(t24Var.J);
        }
        if ((262144 & i3) != 0) {
            xt1 xt1Var14 = vt1Var.o.a;
        }
        if ((524288 & i3) != 0) {
            tt1 tt1Var16 = vt1Var.o;
            byte b = t24Var.K;
            xt1 xt1Var15 = tt1Var16.a;
            if (xt1Var15.i != b) {
                xt1Var15.i = b;
                Paint paint = xt1Var15.e;
                if (paint == null) {
                    paint = new Paint();
                    xt1Var15.e = paint;
                }
                paint.setBlendMode(e44.X(b));
                xt1Var15.c();
            }
        }
        if ((32768 & i3) != 0) {
            tt1 tt1Var17 = vt1Var.o;
            int i8 = t24Var.E;
            if (i8 == 0) {
                i2 = 0;
            } else if (i8 == 1) {
                i2 = 1;
            } else {
                i2 = 2;
                if (i8 != 2) {
                    kp.w("Not supported composition strategy");
                    return;
                }
            }
            xt1 xt1Var16 = tt1Var17.a;
            if (xt1Var16.F != i2) {
                xt1Var16.F = i2;
                xt1Var16.c();
            }
        }
        if ((i3 & 7963) != 0) {
            vt1Var.E = true;
            vt1Var.F = true;
        }
        if (x92.j(vt1Var.D, t24Var.L)) {
            i = i3;
            z2 = false;
        } else {
            n63 n63Var = t24Var.L;
            vt1Var.D = n63Var;
            if (n63Var == null) {
                i = i3;
            } else {
                tt1 tt1Var18 = vt1Var.o;
                if (n63Var instanceof oi3) {
                    vy3 vy3Var = ((oi3) n63Var).h;
                    float f12 = vy3Var.a;
                    float f13 = vy3Var.b;
                    i = i3;
                    tt1Var18.j((Float.floatToRawIntBits(f12) << 32) | (Float.floatToRawIntBits(f13) & j), (Float.floatToRawIntBits(vy3Var.c - f12) << 32) | (Float.floatToRawIntBits(vy3Var.d - f13) & j), 0.0f);
                } else {
                    i = i3;
                    if (n63Var instanceof ni3) {
                        ha haVar = ((ni3) n63Var).h;
                        tt1Var18.k = null;
                        tt1Var18.i = 9205357640488583168L;
                        tt1Var18.h = 0L;
                        tt1Var18.j = f;
                        tt1Var18.g = true;
                        tt1Var18.n = false;
                        tt1Var18.l = haVar;
                        tt1Var18.a();
                    } else {
                        if (!(n63Var instanceof pi3)) {
                            kp.r();
                            return;
                        }
                        pi3 pi3Var = (pi3) n63Var;
                        ha haVar2 = pi3Var.i;
                        if (haVar2 != null) {
                            tt1Var18.k = null;
                            tt1Var18.i = 9205357640488583168L;
                            tt1Var18.h = 0L;
                            tt1Var18.j = 0.0f;
                            tt1Var18.g = true;
                            tt1Var18.n = false;
                            tt1Var18.l = haVar2;
                            tt1Var18.a();
                        } else {
                            m44 m44Var = pi3Var.h;
                            float f14 = m44Var.b;
                            float f15 = m44Var.a;
                            tt1Var18.j((Float.floatToRawIntBits(f15) << 32) | (Float.floatToRawIntBits(f14) & j), (Float.floatToRawIntBits(m44Var.c - f15) << 32) | (Float.floatToRawIntBits(m44Var.d - f14) & j), Float.intBitsToFloat((int) (m44Var.h >> 32)));
                        }
                    }
                }
                if (Build.VERSION.SDK_INT < 33 && (((n63Var instanceof ni3) || ((n63Var instanceof pi3) && !b33.O(((pi3) n63Var).h))) && (zf1Var = vt1Var.s) != null)) {
                    zf1Var.a();
                }
            }
            z2 = true;
        }
        vt1Var.B = t24Var.o;
        if (i != 0 || z2) {
            ViewParent parent = n6Var.getParent();
            if (parent != null) {
                parent.onDescendantInvalidated(n6Var, n6Var);
            }
            if (n6.o()) {
                n6Var.O(0.0f);
            }
        }
        boolean z5 = this.M;
        this.M = t24Var.D;
        this.Q = t24Var.r;
        boolean z6 = lk2Var2.a == lk2Var.a && lk2Var2.b == lk2Var.b && lk2Var2.c == lk2Var.c && lk2Var2.d == lk2Var.d && lk2Var2.e == lk2Var.e && lk2Var2.f == lk2Var.f && lk2Var2.g == lk2Var.g && lk2Var2.h == lk2Var.h && o15.a(lk2Var2.i, lk2Var.i);
        if (!z || (z6 && z5 == this.M && !az3Var.o)) {
            gl2Var2 = gl2Var;
        } else {
            gl2Var2 = gl2Var;
            wj3 wj3Var = gl2Var2.B;
            if (wj3Var != null) {
                ((n6) wj3Var).y(gl2Var2);
            }
        }
        if (z6) {
            return;
        }
        gl2Var2.O(this);
        if (gl2Var2.d0 > 0) {
            n6 n6Var2 = (n6) jl2.a(gl2Var2);
            f44 f44Var = (f44) n6Var2.h0.e;
            if (gl2Var2.d0 > 0) {
                ((z83) f44Var.p).b(gl2Var2);
                gl2Var2.c0 = true;
            }
            n6Var2.H(null);
        }
    }

    @Override // defpackage.ok2
    public final void M(ok2 ok2Var, float[] fArr) {
        cb3 G1 = G1(ok2Var);
        G1.u1();
        cb3 g1 = g1(G1);
        c33.d(fArr);
        G1.J1(g1, fArr);
        I1(g1, fArr);
    }

    @Override // defpackage.u03
    public final boolean M0() {
        return this.R != null;
    }

    public final boolean M1(long j) {
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        uj3 uj3Var = this.h0;
        if (uj3Var != null && this.M) {
            float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            tt1 tt1Var = ((vt1) uj3Var).o;
            if (!(tt1Var.A ? t46.a(tt1Var.d(), intBitsToFloat, intBitsToFloat2) : true)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.ok2
    public final vy3 N(ok2 ok2Var, boolean z) {
        if (!k1().B) {
            h72.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!ok2Var.e0()) {
            h72.b("LayoutCoordinates " + ok2Var + " is not attached!");
        }
        cb3 G1 = G1(ok2Var);
        G1.u1();
        cb3 g1 = g1(G1);
        p83 p83Var = this.V;
        if (p83Var == null) {
            p83Var = new p83();
            this.V = p83Var;
        }
        p83Var.a = 0.0f;
        p83Var.b = 0.0f;
        p83Var.c = (int) (ok2Var.S() >> 32);
        p83Var.d = (int) (ok2Var.S() & 4294967295L);
        while (G1 != g1) {
            G1.C1(p83Var, z, false);
            if (p83Var.b()) {
                return vy3.e;
            }
            G1 = G1.K;
            G1.getClass();
        }
        Z0(g1, p83Var, z);
        return new vy3(p83Var.a, p83Var.b, p83Var.c, p83Var.d);
    }

    @Override // defpackage.u03
    public final gl2 N0() {
        return this.I;
    }

    @Override // defpackage.u03
    public final j33 R0() {
        j33 j33Var = this.R;
        if (j33Var != null) {
            return j33Var;
        }
        kp.w("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    @Override // defpackage.ok2
    public final long S() {
        return this.q;
    }

    @Override // defpackage.u03
    public final u03 S0() {
        return this.K;
    }

    @Override // defpackage.u03
    public final long T0() {
        return this.T;
    }

    @Override // defpackage.ok2
    public final long U(long j) {
        if (!k1().B) {
            h72.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        u1();
        while (this != null) {
            gl2 gl2Var = this.I;
            if (this == gl2Var.T.d && !gl2Var.q) {
                long b = ((n6) jl2.a(gl2Var)).getRectManager().b(gl2Var);
                if (!t82.a(b, 9223372034707292159L)) {
                    return u42.H(j, b);
                }
            }
            uj3 uj3Var = this.h0;
            if (uj3Var != null) {
                vt1 vt1Var = (vt1) uj3Var;
                float[] b2 = vt1Var.b();
                if (!vt1Var.G) {
                    j = c33.b(j, b2);
                }
            }
            j = u42.H(j, this.T);
            this = this.K;
        }
        return j;
    }

    @Override // defpackage.u03
    public final void X0() {
        u0(this.T, this.U, this.N);
    }

    public final void Z0(cb3 cb3Var, p83 p83Var, boolean z) {
        if (cb3Var == this) {
            return;
        }
        cb3 cb3Var2 = this.K;
        if (cb3Var2 != null) {
            cb3Var2.Z0(cb3Var, p83Var, z);
        }
        long j = this.T;
        float f = (int) (j >> 32);
        p83Var.a -= f;
        p83Var.c -= f;
        float f2 = (int) (j & 4294967295L);
        p83Var.b -= f2;
        p83Var.d -= f2;
        uj3 uj3Var = this.h0;
        if (uj3Var != null) {
            vt1 vt1Var = (vt1) uj3Var;
            float[] a = vt1Var.a();
            if (!vt1Var.G) {
                if (a == null) {
                    p83Var.a = 0.0f;
                    p83Var.b = 0.0f;
                    p83Var.c = 0.0f;
                    p83Var.d = 0.0f;
                } else {
                    c33.c(a, p83Var);
                }
            }
            if (this.M && z) {
                long j2 = this.q;
                p83Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final long a1(cb3 cb3Var, long j) {
        if (cb3Var == this) {
            return j;
        }
        cb3 cb3Var2 = this.K;
        return (cb3Var2 == null || x92.j(cb3Var, cb3Var2)) ? h1(j) : h1(cb3Var2.a1(cb3Var, j));
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.I.M.b();
    }

    public final long b1(long j) {
        float q0;
        float n02;
        if (l1()) {
            vy3 vy3Var = this.Y;
            q0 = vy3Var.c - vy3Var.a;
        } else {
            q0 = q0();
        }
        if (l1()) {
            vy3 vy3Var2 = this.Y;
            n02 = vy3Var2.d - vy3Var2.b;
        } else {
            n02 = n0();
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - q0;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - n02;
        float max = Math.max(0.0f, intBitsToFloat / 2.0f);
        float max2 = Math.max(0.0f, intBitsToFloat2 / 2.0f);
        return (Float.floatToRawIntBits(max2) & 4294967295L) | (Float.floatToRawIntBits(max) << 32);
    }

    @Override // defpackage.ok2
    public final long c(long j) {
        if (!k1().B) {
            h72.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((n6) jl2.a(this.I)).t(U(j));
    }

    public final float c1(long j, long j2) {
        if (q0() >= Float.intBitsToFloat((int) (j2 >> 32)) && n0() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long b1 = b1(j2);
        float intBitsToFloat = Float.intBitsToFloat((int) (b1 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (b1 & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float max = Math.max(0.0f, intBitsToFloat3 < 0.0f ? -intBitsToFloat3 : intBitsToFloat3 - q0());
        long floatToRawIntBits = (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) < 0.0f ? -r9 : r9 - n0())) & 4294967295L);
        if (intBitsToFloat > 0.0f || intBitsToFloat2 > 0.0f) {
            int i = (int) (floatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i) <= intBitsToFloat) {
                int i2 = (int) (floatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i2) <= intBitsToFloat2) {
                    float intBitsToFloat4 = Float.intBitsToFloat(i);
                    float intBitsToFloat5 = Float.intBitsToFloat(i2);
                    return (intBitsToFloat5 * intBitsToFloat5) + (intBitsToFloat4 * intBitsToFloat4);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void d1(b40 b40Var, tt1 tt1Var) {
        uj3 uj3Var = this.h0;
        if (uj3Var == null) {
            long j = this.T;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            b40Var.h(f, f2);
            e1(b40Var, tt1Var);
            b40Var.h(-f, -f2);
            return;
        }
        vt1 vt1Var = (vt1) uj3Var;
        d40 d40Var = vt1Var.A;
        vt1Var.g();
        vt1Var.H = vt1Var.o.a.o > 0.0f;
        sk skVar = d40Var.p;
        skVar.A(b40Var);
        skVar.p = tt1Var;
        u42.p(d40Var, vt1Var.o);
    }

    @Override // defpackage.ok2
    public final boolean e0() {
        return k1().B;
    }

    public final void e1(b40 b40Var, tt1 tt1Var) {
        cb3 cb3Var;
        b40 b40Var2;
        tt1 tt1Var2;
        f53 m1 = m1(4);
        if (m1 == null) {
            A1(b40Var, tt1Var);
            return;
        }
        gl2 gl2Var = this.I;
        gl2Var.getClass();
        il2 sharedDrawScope = ((n6) jl2.a(gl2Var)).getSharedDrawScope();
        long j02 = x92.j0(this.q);
        sharedDrawScope.getClass();
        z83 z83Var = null;
        while (m1 != null) {
            if (m1 instanceof g01) {
                cb3Var = this;
                b40Var2 = b40Var;
                tt1Var2 = tt1Var;
                sharedDrawScope.c(b40Var2, j02, cb3Var, (g01) m1, tt1Var2);
            } else {
                cb3Var = this;
                b40Var2 = b40Var;
                tt1Var2 = tt1Var;
                if ((m1.q & 4) != 0 && (m1 instanceof gr0)) {
                    int i = 0;
                    for (f53 f53Var = ((gr0) m1).D; f53Var != null; f53Var = f53Var.t) {
                        if ((f53Var.q & 4) != 0) {
                            i++;
                            if (i == 1) {
                                m1 = f53Var;
                            } else {
                                if (z83Var == null) {
                                    z83Var = new z83(new f53[16]);
                                }
                                if (m1 != null) {
                                    z83Var.b(m1);
                                    m1 = null;
                                }
                                z83Var.b(f53Var);
                            }
                        }
                    }
                    if (i == 1) {
                        b40Var = b40Var2;
                        this = cb3Var;
                        tt1Var = tt1Var2;
                    }
                }
            }
            m1 = x92.O(z83Var);
            b40Var = b40Var2;
            this = cb3Var;
            tt1Var = tt1Var2;
        }
    }

    public abstract void f1();

    public final cb3 g1(cb3 cb3Var) {
        gl2 gl2Var = cb3Var.I;
        gl2 gl2Var2 = this.I;
        if (gl2Var == gl2Var2) {
            f53 k1 = cb3Var.k1();
            f53 k12 = k1();
            if (!k12.o.B) {
                h72.b("visitLocalAncestors called on an unattached node");
            }
            for (f53 f53Var = k12.o.s; f53Var != null; f53Var = f53Var.s) {
                if ((f53Var.q & 2) != 0 && f53Var == k1) {
                    return cb3Var;
                }
            }
            return this;
        }
        while (gl2Var.D > gl2Var2.D) {
            gl2Var = gl2Var.u();
            gl2Var.getClass();
        }
        gl2 gl2Var3 = gl2Var2;
        while (gl2Var3.D > gl2Var.D) {
            gl2Var3 = gl2Var3.u();
            gl2Var3.getClass();
        }
        while (gl2Var != gl2Var3) {
            gl2Var = gl2Var.u();
            gl2Var3 = gl2Var3.u();
            if (gl2Var == null || gl2Var3 == null) {
                kp.q("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (gl2Var3 != gl2Var2) {
            if (gl2Var != cb3Var.I) {
                return gl2Var.T.c;
            }
            return cb3Var;
        }
        return this;
    }

    @Override // defpackage.q92
    public final pk2 getLayoutDirection() {
        return this.I.N;
    }

    @Override // defpackage.ok2
    public final long h(long j) {
        if (!k1().B) {
            h72.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        ok2 B = w70.B(this);
        n6 n6Var = (n6) jl2.a(this.I);
        n6Var.D();
        return K(B, qc3.e(c33.b(j, n6Var.n0), B.U(0L)));
    }

    public final long h1(long j) {
        long j2 = this.T;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        uj3 uj3Var = this.h0;
        if (uj3Var != null) {
            vt1 vt1Var = (vt1) uj3Var;
            float[] a = vt1Var.a();
            if (a == null) {
                return 9187343241974906880L;
            }
            if (!vt1Var.G) {
                return c33.b(floatToRawIntBits, a);
            }
        }
        return floatToRawIntBits;
    }

    public abstract w03 i1();

    @Override // defpackage.ok2
    public final long j(long j) {
        long U = U(j);
        n6 n6Var = (n6) jl2.a(this.I);
        n6Var.D();
        return c33.b(U, n6Var.m0);
    }

    public final long j1() {
        return this.O.t0(this.I.O.h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.ar3, defpackage.d33
    public final Object k() {
        gl2 gl2Var = this.I;
        if (!gl2Var.T.c(64)) {
            return null;
        }
        k1();
        Object obj = null;
        for (f53 f53Var = gl2Var.T.e; f53Var != null; f53Var = f53Var.s) {
            if ((f53Var.q & 64) != 0) {
                gr0 gr0Var = f53Var;
                ?? r5 = 0;
                while (gr0Var != 0) {
                    if (gr0Var instanceof vm3) {
                        obj = ((vm3) gr0Var).M(gl2Var.M, obj);
                    } else if ((gr0Var.q & 64) != 0 && (gr0Var instanceof gr0)) {
                        f53 f53Var2 = gr0Var.D;
                        int i = 0;
                        gr0Var = gr0Var;
                        r5 = r5;
                        while (f53Var2 != null) {
                            if ((f53Var2.q & 64) != 0) {
                                i++;
                                r5 = r5;
                                if (i == 1) {
                                    gr0Var = f53Var2;
                                } else {
                                    if (r5 == 0) {
                                        r5 = new z83(new f53[16]);
                                    }
                                    if (gr0Var != 0) {
                                        r5.b(gr0Var);
                                        gr0Var = 0;
                                    }
                                    r5.b(f53Var2);
                                }
                            }
                            f53Var2 = f53Var2.t;
                            gr0Var = gr0Var;
                            r5 = r5;
                        }
                        if (i == 1) {
                        }
                    }
                    gr0Var = x92.O(r5);
                }
            }
        }
        return obj;
    }

    public abstract f53 k1();

    @Override // defpackage.ok2
    public final ok2 l() {
        boolean z = k1().B;
        gl2 gl2Var = this.I;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (gl2 gl2Var2 = gl2Var; gl2Var2 != null; gl2Var2 = gl2Var2.u()) {
                sb.append("\n|");
                sb.append(gl2Var2);
                sb.append(" isAttached=");
                sb.append(gl2Var2.I());
                sb.append(" modifier=");
                sb.append(gl2Var2.Y);
                sb.append(" tail=");
                sb.append(k1());
            }
            h72.b(sb.toString());
        }
        u1();
        return gl2Var.T.d.K;
    }

    public final boolean l1() {
        return this.a0 && !this.Y.h();
    }

    public final f53 m1(int i) {
        boolean g = db3.g(i);
        f53 k1 = k1();
        if (!g && (k1 = k1.s) == null) {
            return null;
        }
        for (f53 n1 = n1(g); n1 != null && (n1.r & i) != 0; n1 = n1.t) {
            if ((n1.q & i) != 0) {
                return n1;
            }
            if (n1 == k1) {
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.I.M.n();
    }

    public final f53 n1(boolean z) {
        f53 k1;
        wa3 wa3Var = this.I.T;
        if (wa3Var.d == this) {
            return wa3Var.f;
        }
        cb3 cb3Var = this.K;
        if (!z) {
            if (cb3Var != null) {
                return cb3Var.k1();
            }
            return null;
        }
        if (cb3Var == null || (k1 = cb3Var.k1()) == null) {
            return null;
        }
        return k1.t;
    }

    public final void o1(f53 f53Var, bb3 bb3Var, long j, tv1 tv1Var, int i, boolean z) {
        long a;
        if (f53Var == null) {
            r1(bb3Var, j, tv1Var, i, z);
            return;
        }
        if (!bb3Var.g(f53Var)) {
            o1(o35.T(f53Var, bb3Var.f()), bb3Var, j, tv1Var, i, z);
            return;
        }
        int i2 = tv1Var.q;
        h83 h83Var = tv1Var.o;
        tv1Var.d(i2 + 1, h83Var.b);
        tv1Var.q++;
        h83Var.a(f53Var);
        x73 x73Var = tv1Var.p;
        a = i07.a(-1.0f, z, false);
        x73Var.a(a);
        o1(o35.T(f53Var, bb3Var.f()), bb3Var, j, tv1Var, i, z);
        tv1Var.q = i2;
    }

    public final void p1(f53 f53Var, bb3 bb3Var, long j, tv1 tv1Var, int i, boolean z, float f) {
        long a;
        if (f53Var == null) {
            r1(bb3Var, j, tv1Var, i, z);
            return;
        }
        if (!bb3Var.g(f53Var)) {
            p1(o35.T(f53Var, bb3Var.f()), bb3Var, j, tv1Var, i, z, f);
            return;
        }
        int i2 = tv1Var.q;
        h83 h83Var = tv1Var.o;
        tv1Var.d(i2 + 1, h83Var.b);
        tv1Var.q++;
        h83Var.a(f53Var);
        x73 x73Var = tv1Var.p;
        a = i07.a(f, z, false);
        x73Var.a(a);
        z1(o35.T(f53Var, bb3Var.f()), bb3Var, j, tv1Var, i, z, f, true);
        tv1Var.q = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cc, code lost:
    
        if (defpackage.fu6.a(r19.b(), r10) > 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q1(defpackage.bb3 r16, long r17, defpackage.tv1 r19, int r20, boolean r21) {
        /*
            r15 = this;
            r3 = r17
            r5 = r19
            r6 = r20
            h83 r8 = r5.o
            int r0 = r16.f()
            f53 r1 = r15.m1(r0)
            boolean r0 = r15.M1(r3)
            r9 = 0
            r10 = 2139095040(0x7f800000, float:Infinity)
            r11 = 2147483647(0x7fffffff, float:NaN)
            r12 = 1
            if (r0 != 0) goto L51
            boolean r0 = defpackage.gt3.b(r6, r12)
            if (r0 == 0) goto L50
            long r13 = r15.j1()
            float r0 = r15.c1(r3, r13)
            int r2 = java.lang.Float.floatToRawIntBits(r0)
            r2 = r2 & r11
            if (r2 >= r10) goto L50
            int r2 = r5.q
            int r7 = r8.b
            int r7 = r7 - r12
            if (r2 != r7) goto L3a
            goto L48
        L3a:
            long r7 = defpackage.i07.b(r0, r9)
            long r9 = r5.b()
            int r2 = defpackage.fu6.a(r9, r7)
            if (r2 <= 0) goto L50
        L48:
            r7 = 0
            r2 = r16
            r8 = r0
            r0 = r15
            r0.p1(r1, r2, r3, r5, r6, r7, r8)
        L50:
            return
        L51:
            if (r1 != 0) goto L57
            r15.r1(r16, r17, r19, r20, r21)
            return
        L57:
            r0 = 32
            long r2 = r17 >> r0
            int r0 = (int) r2
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r17 & r2
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r3 = 0
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 < 0) goto L96
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 < 0) goto L96
            int r3 = r15.q0()
            float r3 = (float) r3
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L96
            int r0 = r15.n0()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L96
            r0 = r15
            r2 = r16
            r3 = r17
            r5 = r19
            r6 = r20
            r7 = r21
            r0.o1(r1, r2, r3, r5, r6, r7)
            return
        L96:
            r3 = r17
            r5 = r19
            r6 = r20
            boolean r2 = defpackage.gt3.b(r6, r12)
            if (r2 != 0) goto La5
            r2 = 2139095040(0x7f800000, float:Infinity)
            goto Lad
        La5:
            long r13 = r15.j1()
            float r2 = r15.c1(r3, r13)
        Lad:
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            r7 = r7 & r11
            if (r7 >= r10) goto Ld4
            int r7 = r5.q
            int r8 = r8.b
            int r8 = r8 - r12
            if (r7 != r8) goto Lbe
            r7 = r21
            goto Lce
        Lbe:
            r7 = r21
            long r10 = defpackage.i07.b(r2, r7)
            long r13 = r5.b()
            int r8 = defpackage.fu6.a(r13, r10)
            if (r8 <= 0) goto Lcf
        Lce:
            r9 = r12
        Lcf:
            r0 = r15
            r8 = r2
            r2 = r16
            goto Ld7
        Ld4:
            r7 = r21
            goto Lcf
        Ld7:
            r0.z1(r1, r2, r3, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb3.q1(bb3, long, tv1, int, boolean):void");
    }

    public void r1(bb3 bb3Var, long j, tv1 tv1Var, int i, boolean z) {
        cb3 cb3Var = this.J;
        if (cb3Var != null) {
            cb3Var.q1(bb3Var, cb3Var.h1(j), tv1Var, i, z);
        }
    }

    public final void s1() {
        uj3 uj3Var = this.h0;
        if (uj3Var != null) {
            ((vt1) uj3Var).c();
            return;
        }
        cb3 cb3Var = this.K;
        if (cb3Var != null) {
            cb3Var.s1();
        }
    }

    @Override // defpackage.ok2
    public final long t(ok2 ok2Var, long j) {
        return K(ok2Var, j);
    }

    public final boolean t1() {
        if (this.h0 != null && this.Q <= 0.0f) {
            return true;
        }
        cb3 cb3Var = this.K;
        if (cb3Var != null) {
            return cb3Var.t1();
        }
        return false;
    }

    public final void u1() {
        this.I.U.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [f53] */
    /* JADX WARN: Type inference failed for: r7v7, types: [f53] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [z83] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void v1() {
        f53 f53Var;
        boolean g = db3.g(128);
        f53 n1 = n1(g);
        if (n1 == null || (n1.o.r & 128) == 0) {
            return;
        }
        xi4 x = x92.x();
        bg1 e = x != null ? x.e() : null;
        xi4 I = x92.I(x);
        try {
            if (g) {
                f53Var = k1();
            } else {
                f53Var = k1().s;
                if (f53Var == null) {
                }
            }
            for (f53 n12 = n1(g); n12 != null; n12 = n12.t) {
                if ((n12.r & 128) == 0) {
                    break;
                }
                if ((n12.q & 128) != 0) {
                    gr0 gr0Var = n12;
                    ?? r8 = 0;
                    while (gr0Var != 0) {
                        if (gr0Var instanceof n33) {
                            ((n33) gr0Var).c(this.q);
                        } else if ((gr0Var.q & 128) != 0 && (gr0Var instanceof gr0)) {
                            f53 f53Var2 = gr0Var.D;
                            int i = 0;
                            gr0Var = gr0Var;
                            r8 = r8;
                            while (f53Var2 != null) {
                                if ((f53Var2.q & 128) != 0) {
                                    i++;
                                    r8 = r8;
                                    if (i == 1) {
                                        gr0Var = f53Var2;
                                    } else {
                                        if (r8 == 0) {
                                            r8 = new z83(new f53[16]);
                                        }
                                        if (gr0Var != 0) {
                                            r8.b(gr0Var);
                                            gr0Var = 0;
                                        }
                                        r8.b(f53Var2);
                                    }
                                }
                                f53Var2 = f53Var2.t;
                                gr0Var = gr0Var;
                                r8 = r8;
                            }
                            if (i == 1) {
                            }
                        }
                        gr0Var = x92.O(r8);
                    }
                }
                if (n12 == f53Var) {
                    break;
                }
            }
        } finally {
            x92.Z(x, I, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void w1() {
        boolean g = db3.g(4194304);
        f53 k1 = k1();
        if (!g && (k1 = k1.s) == null) {
            return;
        }
        for (f53 n1 = n1(g); n1 != null && (n1.r & 4194304) != 0; n1 = n1.t) {
            if ((n1.q & 4194304) != 0) {
                gr0 gr0Var = n1;
                ?? r5 = 0;
                while (gr0Var != 0) {
                    if (gr0Var instanceof mk2) {
                        ((mk2) gr0Var).q(this);
                    } else if ((gr0Var.q & 4194304) != 0 && (gr0Var instanceof gr0)) {
                        f53 f53Var = gr0Var.D;
                        int i = 0;
                        gr0Var = gr0Var;
                        r5 = r5;
                        while (f53Var != null) {
                            if ((f53Var.q & 4194304) != 0) {
                                i++;
                                r5 = r5;
                                if (i == 1) {
                                    gr0Var = f53Var;
                                } else {
                                    if (r5 == 0) {
                                        r5 = new z83(new f53[16]);
                                    }
                                    if (gr0Var != 0) {
                                        r5.b(gr0Var);
                                        gr0Var = 0;
                                    }
                                    r5.b(f53Var);
                                }
                            }
                            f53Var = f53Var.t;
                            gr0Var = gr0Var;
                            r5 = r5;
                        }
                        if (i == 1) {
                        }
                    }
                    gr0Var = x92.O(r5);
                }
            }
            if (n1 == k1) {
                return;
            }
        }
    }

    @Override // defpackage.ok2
    public final long x(long j) {
        if (!k1().B) {
            h72.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return K(w70.B(this), ((n6) jl2.a(this.I)).I(j));
    }

    public final void x1() {
        this.L = true;
        this.f0.a();
        D1();
        if (t82.a(this.T, 0L)) {
            return;
        }
        this.I.O(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [f53] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final void y1() {
        boolean g = db3.g(1048576);
        f53 n1 = n1(g);
        if (n1 == null || (n1.o.r & 1048576) == 0) {
            return;
        }
        f53 k1 = k1();
        if (!g && (k1 = k1.s) == null) {
            return;
        }
        for (f53 n12 = n1(g); n12 != null && (n12.r & 1048576) != 0; n12 = n12.t) {
            if ((n12.q & 1048576) != 0) {
                gr0 gr0Var = n12;
                ?? r4 = 0;
                while (gr0Var != 0) {
                    if (gr0Var instanceof a55) {
                        ((a55) gr0Var).R0();
                    } else if ((gr0Var.q & 1048576) != 0 && (gr0Var instanceof gr0)) {
                        f53 f53Var = gr0Var.D;
                        int i = 0;
                        gr0Var = gr0Var;
                        r4 = r4;
                        while (f53Var != null) {
                            if ((f53Var.q & 1048576) != 0) {
                                i++;
                                r4 = r4;
                                if (i == 1) {
                                    gr0Var = f53Var;
                                } else {
                                    if (r4 == 0) {
                                        r4 = new z83(new f53[16]);
                                    }
                                    if (gr0Var != 0) {
                                        r4.b(gr0Var);
                                        gr0Var = 0;
                                    }
                                    r4.b(f53Var);
                                }
                            }
                            f53Var = f53Var.t;
                            gr0Var = gr0Var;
                            r4 = r4;
                        }
                        if (i == 1) {
                        }
                    }
                    gr0Var = x92.O(r4);
                }
            }
            if (n12 == k1) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r2v20 */
    public final void z1(final f53 f53Var, final bb3 bb3Var, final long j, final tv1 tv1Var, int i, final boolean z, final float f, final boolean z2) {
        long a;
        long a2;
        long a3;
        f53 O;
        h83 h83Var = tv1Var.o;
        if (f53Var == null) {
            r1(bb3Var, j, tv1Var, i, z);
            return;
        }
        if (!bb3Var.g(f53Var)) {
            z1(o35.T(f53Var, bb3Var.f()), bb3Var, j, tv1Var, i, z, f, z2);
            return;
        }
        int i2 = i;
        if (gt3.b(i2, 3) || gt3.b(i2, 4)) {
            gr0 gr0Var = f53Var;
            z83 z83Var = null;
            while (true) {
                if (gr0Var == 0) {
                    break;
                }
                if (gr0Var instanceof bt3) {
                    long t = ((bt3) gr0Var).t();
                    int i3 = (int) (j >> 32);
                    float intBitsToFloat = Float.intBitsToFloat(i3);
                    gl2 gl2Var = this.I;
                    if (intBitsToFloat >= (-a15.a(t, gl2Var.N))) {
                        if (Float.intBitsToFloat(i3) < a15.b(t, gl2Var.N) + q0()) {
                            int i4 = (int) (j & 4294967295L);
                            if (Float.intBitsToFloat(i4) >= (-a15.d(t))) {
                                if (Float.intBitsToFloat(i4) < a15.c(t) + n0()) {
                                    final int i5 = i2;
                                    zf1 zf1Var = new zf1() { // from class: ya3
                                        @Override // defpackage.zf1
                                        public final Object a() {
                                            bb3 bb3Var2 = bb3Var;
                                            cb3.this.z1(o35.T(f53Var, bb3Var2.f()), bb3Var2, j, tv1Var, i5, z, f, z2);
                                            return t45.a;
                                        }
                                    };
                                    x73 x73Var = tv1Var.p;
                                    int i6 = tv1Var.q;
                                    int i7 = h83Var.b;
                                    if (i6 == i7 - 1) {
                                        tv1Var.d(i6 + 1, i7);
                                        tv1Var.q++;
                                        h83Var.a(f53Var);
                                        a3 = i07.a(0.0f, z, true);
                                        x73Var.a(a3);
                                        zf1Var.a();
                                        tv1Var.q = i6;
                                        return;
                                    }
                                    long b = tv1Var.b();
                                    int i8 = tv1Var.q;
                                    if (!fu6.c(b)) {
                                        if (fu6.b(b) > 0.0f) {
                                            int i9 = tv1Var.q;
                                            tv1Var.d(i9 + 1, h83Var.b);
                                            tv1Var.q++;
                                            h83Var.a(f53Var);
                                            a = i07.a(0.0f, z, true);
                                            x73Var.a(a);
                                            zf1Var.a();
                                            tv1Var.q = i9;
                                            return;
                                        }
                                        return;
                                    }
                                    int i10 = h83Var.b;
                                    int i11 = i10 - 1;
                                    tv1Var.q = i11;
                                    tv1Var.d(i10, h83Var.b);
                                    tv1Var.q++;
                                    h83Var.a(f53Var);
                                    a2 = i07.a(0.0f, z, true);
                                    x73Var.a(a2);
                                    zf1Var.a();
                                    tv1Var.q = i11;
                                    if (fu6.b(tv1Var.b()) < 0.0f) {
                                        tv1Var.d(i8 + 1, tv1Var.q + 1);
                                    }
                                    tv1Var.q = i8;
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    if ((gr0Var.q & 16) != 0 && (gr0Var instanceof gr0)) {
                        f53 f53Var2 = gr0Var.D;
                        int i12 = 0;
                        O = gr0Var;
                        z83Var = z83Var;
                        while (f53Var2 != null) {
                            if ((f53Var2.q & 16) != 0) {
                                i12++;
                                z83Var = z83Var;
                                if (i12 == 1) {
                                    O = f53Var2;
                                } else {
                                    if (z83Var == null) {
                                        z83Var = new z83(new f53[16]);
                                    }
                                    if (O != null) {
                                        z83Var.b(O);
                                        O = null;
                                    }
                                    z83Var.b(f53Var2);
                                }
                            }
                            f53Var2 = f53Var2.t;
                            O = O;
                            z83Var = z83Var;
                        }
                        if (i12 == 1) {
                            i2 = i;
                            gr0Var = O;
                            z83Var = z83Var;
                        }
                    }
                    O = x92.O(z83Var);
                    i2 = i;
                    gr0Var = O;
                    z83Var = z83Var;
                }
            }
        }
        if (z2) {
            p1(f53Var, bb3Var, j, tv1Var, i, z, f);
        } else {
            F1(f53Var, bb3Var, j, tv1Var, i, z, f);
        }
    }

    @Override // defpackage.u03
    public final ok2 K0() {
        return this;
    }
}
