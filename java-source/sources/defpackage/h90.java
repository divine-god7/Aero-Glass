package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h90 extends v {
    public zf1 X;
    public boolean Y;
    public final y73 Z;
    public final y73 a0;
    public xs3 b0;
    public zm4 c0;
    public zm4 d0;
    public boolean e0;
    public boolean f0;
    public long g0;
    public boolean h0;
    public p62 i0;
    public zm4 j0;
    public zm4 k0;
    public boolean l0;
    public boolean m0;
    public long n0;
    public boolean o0;

    public h90(zf1 zf1Var, zf1 zf1Var2, u73 u73Var, t34 t34Var, boolean z, boolean z2) {
        super(u73Var, z, z2, null, t34Var, zf1Var);
        this.X = zf1Var2;
        this.Y = true;
        int i = d03.a;
        this.Z = new y73(6);
        this.a0 = new y73(6);
        this.g0 = -1L;
        this.n0 = -1L;
    }

    @Override // defpackage.x62
    public final void I() {
        u1(true);
    }

    @Override // defpackage.x62
    public final void N(a9 a9Var, rs3 rs3Var) {
        o1();
        if (this.I && this.M == null) {
            gi1 a = ty6.a(this);
            e1(a);
            this.M = a;
        }
        byte b = 1;
        int i = 0;
        if (rs3Var != rs3.p) {
            if (rs3Var != rs3.q || this.i0 == null || this.m0) {
                return;
            }
            List h = a9Var.h();
            int size = h.size();
            while (i < size) {
                p62 p62Var = (p62) ((ArrayList) h).get(i);
                if (p62Var.f() && p62Var != this.i0) {
                    u1(true);
                    return;
                }
                i++;
            }
            return;
        }
        if (this.i0 == null) {
            List h2 = a9Var.h();
            int size2 = h2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (v07.a((p62) ((ArrayList) h2).get(i2))) {
                    p62 p62Var2 = (p62) ((ArrayList) a9Var.h()).get(0);
                    p62Var2.a();
                    this.i0 = p62Var2;
                    if (this.I) {
                        zm4 zm4Var = this.k0;
                        ne0 ne0Var = null;
                        if (zm4Var != null && zm4Var.b()) {
                            if (p62Var2.e() - this.n0 < ((x75) x92.s(this, qc0.t)).c()) {
                                this.o0 = true;
                                return;
                            }
                            this.l0 = true;
                            zm4 zm4Var2 = this.k0;
                            if (zm4Var2 != null) {
                                zm4Var2.e(null);
                            }
                            this.k0 = null;
                        }
                        this.m0 = false;
                        m1(p62Var2);
                        if (this.X != null) {
                            this.j0 = kp0.M(S0(), null, new g90(this, ne0Var, b), 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.m0) {
            List h3 = a9Var.h();
            int size3 = h3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                p62 p62Var3 = (p62) ((ArrayList) h3).get(i3);
                if (!p62Var3.d() || p62Var3.c()) {
                    List h4 = a9Var.h();
                    int size4 = h4.size();
                    while (i < size4) {
                        ((p62) ((ArrayList) h4).get(i)).a();
                        i++;
                    }
                    return;
                }
            }
            p62 p62Var4 = (p62) ((ArrayList) a9Var.h()).get(0);
            p62Var4.a();
            long e = p62Var4.e();
            p62 p62Var5 = this.i0;
            p62Var5.getClass();
            v1(e, p62Var5);
            return;
        }
        List h5 = a9Var.h();
        int size5 = h5.size();
        for (int i4 = 0; i4 < size5; i4++) {
            p62 p62Var6 = (p62) ((ArrayList) h5).get(i4);
            if (p62Var6.f() || !p62Var6.d() || p62Var6.c()) {
                float e2 = ((x75) x92.s(this, qc0.t)).e();
                List h6 = a9Var.h();
                int size6 = h6.size();
                for (int i5 = 0; i5 < size6; i5++) {
                    p62 p62Var7 = (p62) ((ArrayList) h6).get(i5);
                    long b2 = p62Var7.b();
                    p62 p62Var8 = this.i0;
                    p62Var8.getClass();
                    boolean z = Math.abs(qc3.d(qc3.e(b2, p62Var8.b()))) > e2;
                    if (p62Var7.f() || z) {
                        u1(true);
                        return;
                    }
                }
                return;
            }
        }
        p62 p62Var9 = (p62) ((ArrayList) a9Var.h()).get(0);
        p62Var9.a();
        long e3 = p62Var9.e();
        p62 p62Var10 = this.i0;
        p62Var10.getClass();
        v1(e3, p62Var10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v, defpackage.bt3
    public final void S(qs3 qs3Var, rs3 rs3Var, long j) {
        super.S(qs3Var, rs3Var, j);
        Object[] objArr = 0;
        if (rs3Var != rs3.p) {
            if (rs3Var != rs3.q || this.b0 == null || this.f0) {
                return;
            }
            List list = qs3Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                xs3 xs3Var = (xs3) list.get(i);
                if (xs3Var.l() && xs3Var != this.b0) {
                    u1(false);
                    return;
                }
            }
            return;
        }
        ne0 ne0Var = null;
        if (this.b0 == null) {
            if (gs4.e(qs3Var, true)) {
                xs3 xs3Var2 = (xs3) qs3Var.a.get(0);
                xs3Var2.a();
                this.b0 = xs3Var2;
                if (this.I) {
                    zm4 zm4Var = this.d0;
                    if (zm4Var != null && zm4Var.b()) {
                        if (xs3Var2.k() - this.g0 < ((x75) x92.s(this, qc0.t)).c()) {
                            this.h0 = true;
                            return;
                        }
                        this.e0 = true;
                        zm4 zm4Var2 = this.d0;
                        if (zm4Var2 != null) {
                            zm4Var2.e(null);
                        }
                        this.d0 = null;
                    }
                    this.f0 = false;
                    n1(xs3Var2);
                    if (this.X != null) {
                        this.c0 = kp0.M(S0(), null, new g90(this, ne0Var, objArr == true ? 1 : 0), 3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean a = xg6.a(qs3Var);
        List list2 = qs3Var.a;
        if (a && !this.f0 && this.I && this.X != null) {
            zm4 zm4Var3 = this.c0;
            if (zm4Var3 != null) {
                zm4Var3.e(null);
            }
            this.c0 = null;
            zf1 zf1Var = this.X;
            if (zf1Var != null) {
                zf1Var.a();
            }
            if (this.Y) {
                ((vu1) x92.s(this, qc0.l)).a(0);
            }
            this.f0 = true;
        }
        if (this.f0) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!ky5.d((xs3) list2.get(i2))) {
                    int size3 = list2.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        ((xs3) list2.get(i3)).a();
                    }
                    return;
                }
            }
            xs3 xs3Var3 = (xs3) list2.get(0);
            xs3Var3.a();
            long k = xs3Var3.k();
            xs3 xs3Var4 = this.b0;
            xs3Var4.getClass();
            w1(k, xs3Var4);
            return;
        }
        int size4 = list2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            if (!ky5.c((xs3) list2.get(i4))) {
                long j1 = j1(j);
                int size5 = list2.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    xs3 xs3Var5 = (xs3) list2.get(i5);
                    if (xs3Var5.l() || ky5.f(xs3Var5, j, j1)) {
                        u1(false);
                        return;
                    }
                }
                return;
            }
        }
        xs3 xs3Var6 = (xs3) list2.get(0);
        xs3Var6.a();
        long k2 = xs3Var6.k();
        xs3 xs3Var7 = this.b0;
        xs3Var7.getClass();
        w1(k2, xs3Var7);
    }

    @Override // defpackage.f53
    public final void Y0() {
        x1();
    }

    @Override // defpackage.v
    public final void h1(hb4 hb4Var) {
        if (this.X != null) {
            e9 e9Var = new e9(this, (byte) 3);
            ad2[] ad2VarArr = eb4.a;
            hb4Var.b(sa4.c, new r1(null, e9Var));
        }
    }

    @Override // defpackage.v
    public final void p1() {
        x1();
    }

    @Override // defpackage.v
    public final boolean q1(KeyEvent keyEvent) {
        boolean z;
        long a = u17.a(keyEvent);
        ne0 ne0Var = null;
        if (this.X != null) {
            y73 y73Var = this.Z;
            if (y73Var.d(a) == null) {
                y73Var.g(a, kp0.M(S0(), null, new g90(this, ne0Var, (byte) 2), 3));
                z = true;
                return z;
            }
        }
        z = false;
        return z;
    }

    @Override // defpackage.v
    public final void r1(KeyEvent keyEvent) {
        long a = u17.a(keyEvent);
        y73 y73Var = this.Z;
        boolean z = false;
        if (y73Var.d(a) != null) {
            yb2 yb2Var = (yb2) y73Var.d(a);
            if (yb2Var != null) {
                if (yb2Var.b()) {
                    yb2Var.e(null);
                } else {
                    z = true;
                }
            }
            y73Var.f(a);
        }
        if (z) {
            return;
        }
        s1();
    }

    public final void u1(boolean z) {
        if (z) {
            this.i0 = null;
            zm4 zm4Var = this.j0;
            if (zm4Var != null) {
                zm4Var.e(null);
            }
            this.j0 = null;
            zm4 zm4Var2 = this.k0;
            if (zm4Var2 != null) {
                zm4Var2.e(null);
            }
            this.k0 = null;
            this.l0 = false;
            this.m0 = false;
            this.n0 = -1L;
            this.o0 = false;
        } else {
            this.b0 = null;
            zm4 zm4Var3 = this.c0;
            if (zm4Var3 != null) {
                zm4Var3.e(null);
            }
            this.c0 = null;
            zm4 zm4Var4 = this.d0;
            if (zm4Var4 != null) {
                zm4Var4.e(null);
            }
            this.d0 = null;
            this.e0 = false;
            this.f0 = false;
            this.g0 = -1L;
            this.h0 = false;
        }
        k1(z);
    }

    public final void v1(long j, p62 p62Var) {
        if (this.I && !this.o0) {
            l1(true, p62Var.b());
            this.n0 = j;
            if (!this.m0 && !this.l0) {
                s1();
            }
        }
        this.i0 = null;
        this.o0 = false;
        this.l0 = false;
        zm4 zm4Var = this.j0;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        this.j0 = null;
        this.m0 = false;
    }

    public final void w1(long j, xs3 xs3Var) {
        if (this.I && !this.h0) {
            l1(false, xs3Var.e());
            this.g0 = j;
            if (!this.f0 && !this.e0) {
                s1();
            }
        }
        this.b0 = null;
        this.h0 = false;
        this.e0 = false;
        zm4 zm4Var = this.c0;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        this.c0 = null;
        this.f0 = false;
    }

    @Override // defpackage.bt3
    public final void x0() {
        s22 s22Var;
        u73 u73Var = this.E;
        if (u73Var != null && (s22Var = this.Q) != null) {
            u73Var.b(new t22(s22Var));
        }
        this.Q = null;
        u1(false);
    }

    public final void x1() {
        char c;
        long j;
        long j2;
        char c2;
        y73 y73Var = this.Z;
        Object[] objArr = y73Var.c;
        long[] jArr = y73Var.a;
        int length = jArr.length - 2;
        char c3 = 7;
        if (length >= 0) {
            int i = 0;
            j = 128;
            while (true) {
                long j3 = jArr[i];
                j2 = 255;
                if ((((~j3) << c3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j3 & 255) < 128) {
                            c2 = c3;
                            ((yb2) objArr[(i << 3) + i3]).e(null);
                        } else {
                            c2 = c3;
                        }
                        j3 >>= 8;
                        i3++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    c = c3;
                }
                if (i == length) {
                    break;
                }
                i++;
                c3 = c;
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
        }
        y73Var.a();
        y73 y73Var2 = this.a0;
        Object[] objArr2 = y73Var2.c;
        long[] jArr2 = y73Var2.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr2[i4];
                if ((((~j4) << c) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length2)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j4 & j2) < j) {
                            ((fc2) ((f90) objArr2[(i4 << 3) + i6]).b()).e(null);
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                }
                if (i4 == length2) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        y73Var2.a();
    }
}
