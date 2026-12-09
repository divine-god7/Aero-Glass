package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ul2 implements ib0 {
    public final z83 A;
    public int B;
    public int C;
    public final String D;
    public final gl2 o;
    public fc0 p;
    public jp4 q;
    public int r;
    public int s;
    public final q83 t;
    public final q83 u;
    public final ol2 v;
    public final ll2 w;
    public final q83 x;
    public final ip4 y;
    public final q83 z;

    public ul2(gl2 gl2Var, jp4 jp4Var) {
        this.o = gl2Var;
        this.q = jp4Var;
        long[] jArr = u64.a;
        this.t = new q83();
        this.u = new q83();
        this.v = new ol2(this);
        this.w = new ll2(this);
        this.x = new q83();
        this.y = new ip4();
        this.z = new q83();
        this.A = new z83(new Object[16]);
        this.D = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void d(ml2 ml2Var) {
        r83 r83Var;
        fo3 fo3Var = ml2Var.f;
        if (fo3Var != null) {
            fo3Var.h.set(ho3.p);
            wz3 wz3Var = fo3Var.k;
            if (wz3Var.d.h()) {
                r83Var = wz3Var.d;
                r83 r83Var2 = v64.a;
                wz3Var.d = new r83();
                wz3Var.c.g();
            } else {
                r83Var = null;
            }
            wz3Var.b();
            kc0 kc0Var = fo3Var.a;
            kc0Var.E = null;
            if (r83Var != null) {
                kc0Var.I.k = r83Var;
                kc0Var.K = (byte) 2;
            }
            ml2Var.f = null;
            kc0 kc0Var2 = ml2Var.c;
            if (kc0Var2 != null) {
                kc0Var2.p();
            }
            ml2Var.c = null;
        }
    }

    @Override // defpackage.ib0
    public final void a() {
        kc0 kc0Var;
        gl2 gl2Var = this.o;
        gl2Var.E = true;
        q83 q83Var = this.t;
        Object[] objArr = q83Var.c;
        long[] jArr = q83Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && (kc0Var = ((ml2) objArr[(i << 3) + i3]).c) != null) {
                            kc0Var.p();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        gl2Var.Q();
        gl2Var.E = false;
        q83Var.a();
        this.u.a();
        this.C = 0;
        this.B = 0;
        this.x.a();
        h();
    }

    public final void b(ml2 ml2Var, boolean z) {
        fo3 fo3Var = ml2Var.f;
        if (fo3Var != null) {
            xi4 x = x92.x();
            bg1 e = x != null ? x.e() : null;
            xi4 I = x92.I(x);
            try {
                gl2 gl2Var = this.o;
                gl2Var.E = true;
                if (z) {
                    while (!fo3Var.c()) {
                        try {
                            fo3Var.e(new kp((byte) 17));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                fo3Var.a();
                ml2Var.f = null;
                gl2Var.E = false;
            } finally {
                x92.Z(x, I, e);
            }
        }
    }

    @Override // defpackage.ib0
    public final void c() {
        i(true);
    }

    public final fp4 e(Object obj) {
        return !this.o.I() ? new sl2() : new tl2(this, obj);
    }

    public final void f(int i) {
        boolean z;
        boolean z2 = false;
        this.B = 0;
        List o = this.o.o();
        y83 y83Var = (y83) o;
        int i2 = (y83Var.o.q - this.C) - 1;
        if (i <= i2) {
            this.y.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object g = this.t.g((gl2) y83Var.get(i3));
                    g.getClass();
                    this.y.o.a(((ml2) g).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.q.g(this.y);
            xi4 x = x92.x();
            bg1 e = x != null ? x.e() : null;
            xi4 I = x92.I(x);
            z = false;
            while (i2 >= i) {
                try {
                    gl2 gl2Var = (gl2) ((y83) o).get(i2);
                    Object g2 = this.t.g(gl2Var);
                    g2.getClass();
                    ml2 ml2Var = (ml2) g2;
                    Object obj = ml2Var.a;
                    if (this.y.o.c(obj)) {
                        this.B++;
                        if (((Boolean) ml2Var.g.getValue()).booleanValue()) {
                            kl2 kl2Var = gl2Var.U;
                            h33 h33Var = kl2Var.p;
                            el2 el2Var = el2.q;
                            h33Var.z = el2Var;
                            a13 a13Var = kl2Var.q;
                            if (a13Var != null) {
                                a13Var.x = el2Var;
                            }
                            l(ml2Var, false);
                            if (ml2Var.h) {
                                z = true;
                            }
                        }
                    } else {
                        gl2 gl2Var2 = this.o;
                        gl2Var2.E = true;
                        this.t.k(gl2Var);
                        kc0 kc0Var = ml2Var.c;
                        if (kc0Var != null) {
                            kc0Var.p();
                        }
                        this.o.R(i2, 1);
                        gl2Var2.E = false;
                    }
                    this.u.k(obj);
                    i2--;
                } catch (Throwable th) {
                    x92.Z(x, I, e);
                    throw th;
                }
            }
            x92.Z(x, I, e);
        } else {
            z = false;
        }
        if (z) {
            synchronized (ej4.c) {
                r83 r83Var = ej4.j.h;
                if (r83Var != null) {
                    if (r83Var.h()) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                ej4.c();
            }
        }
        h();
    }

    public final void g(Object obj) {
        h();
        gl2 gl2Var = (gl2) this.x.k(obj);
        gl2 gl2Var2 = this.o;
        if (gl2Var != null) {
            if (this.C <= 0) {
                h72.b("No pre-composed items to dispose");
            }
            int i = ((y83) gl2Var2.o()).o.i(gl2Var);
            if (i < ((y83) gl2Var2.o()).o.q - this.C) {
                h72.b("Item is not in pre-composed item range");
            }
            this.B++;
            this.C--;
            ml2 ml2Var = (ml2) this.t.g(gl2Var);
            if (ml2Var != null) {
                d(ml2Var);
            }
            int i2 = (((y83) gl2Var2.o()).o.q - this.C) - this.B;
            j(i, i2);
            f(i2);
        }
        if (this.A.h(obj)) {
            gl2.W(gl2Var2, true, 6);
        }
    }

    public final void h() {
        int i = ((y83) this.o.o()).o.q;
        int i2 = this.t.e;
        if (i2 != i) {
            h72.a("Inconsistency between the count of nodes tracked by the state (" + i2 + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        int i3 = this.B;
        int i4 = this.C;
        if ((i - i3) - i4 < 0) {
            StringBuilder s = ru3.s("Incorrect state. Total children ", i, ". Reusable children ", i3, ". Precomposed children ");
            s.append(i4);
            h72.a(s.toString());
        }
        int i5 = this.x.e;
        int i6 = this.C;
        if (i5 == i6) {
            return;
        }
        h72.a("Incorrect state. Precomposed children " + i6 + ". Map size " + i5);
    }

    public final void i(boolean z) {
        this.C = 0;
        this.x.a();
        List o = this.o.o();
        int i = ((y83) o).o.q;
        if (this.B != i) {
            this.B = i;
            xi4 x = x92.x();
            bg1 e = x != null ? x.e() : null;
            xi4 I = x92.I(x);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    gl2 gl2Var = (gl2) ((y83) o).get(i2);
                    ml2 ml2Var = (ml2) this.t.g(gl2Var);
                    if (ml2Var != null && ((Boolean) ml2Var.g.getValue()).booleanValue()) {
                        kl2 kl2Var = gl2Var.U;
                        h33 h33Var = kl2Var.p;
                        el2 el2Var = el2.q;
                        h33Var.z = el2Var;
                        a13 a13Var = kl2Var.q;
                        if (a13Var != null) {
                            a13Var.x = el2Var;
                        }
                        l(ml2Var, z);
                        ml2Var.a = ux5.i;
                    }
                } catch (Throwable th) {
                    x92.Z(x, I, e);
                    throw th;
                }
            }
            x92.Z(x, I, e);
            this.u.a();
        }
        h();
    }

    public final void j(int i, int i2) {
        gl2 gl2Var = this.o;
        gl2Var.E = true;
        gl2Var.M(i, i2, 1);
        gl2Var.E = false;
    }

    public final void k(Object obj, pg1 pg1Var, boolean z) {
        gl2 gl2Var = this.o;
        if (gl2Var.I()) {
            h();
            if (this.u.c(obj)) {
                return;
            }
            this.z.k(obj);
            q83 q83Var = this.x;
            Object g = q83Var.g(obj);
            if (g == null) {
                g = n(obj);
                if (g != null) {
                    j(((y83) gl2Var.o()).o.i(g), ((y83) gl2Var.o()).o.q);
                    this.C++;
                } else {
                    int i = ((y83) gl2Var.o()).o.q;
                    gl2 gl2Var2 = new gl2(2);
                    gl2Var.E = true;
                    gl2Var.B(i, gl2Var2);
                    gl2Var.E = false;
                    this.C++;
                    g = gl2Var2;
                }
                q83Var.m(obj, g);
            }
            m((gl2) g, obj, z, pg1Var);
        }
    }

    public final void l(ml2 ml2Var, boolean z) {
        kc0 kc0Var;
        if (z || !ml2Var.h) {
            ml2Var.g = ux5.x(Boolean.FALSE);
        } else {
            ml2Var.g.setValue(Boolean.FALSE);
        }
        if (ml2Var.f != null) {
            d(ml2Var);
            return;
        }
        if (z) {
            kc0 kc0Var2 = ml2Var.c;
            if (kc0Var2 != null) {
                kc0Var2.o();
                return;
            }
            return;
        }
        mi3 outOfFrameExecutor = ((n6) jl2.a(this.o)).getOutOfFrameExecutor();
        if (outOfFrameExecutor != null) {
            ((n6) outOfFrameExecutor).G(new e9(ml2Var, (byte) 13));
        } else {
            if (ml2Var.h || (kc0Var = ml2Var.c) == null) {
                return;
            }
            kc0Var.o();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00bd A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ab, B:47:0x00bd, B:49:0x00d2, B:51:0x00d6, B:52:0x011a, B:55:0x00e3, B:56:0x00ee, B:58:0x00f2, B:60:0x0107, B:63:0x0111, B:64:0x010c, B:65:0x0117, B:66:0x00c0, B:69:0x0092, B:70:0x009e, B:71:0x0124, B:72:0x012e), top: B:36:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ab, B:47:0x00bd, B:49:0x00d2, B:51:0x00d6, B:52:0x011a, B:55:0x00e3, B:56:0x00ee, B:58:0x00f2, B:60:0x0107, B:63:0x0111, B:64:0x010c, B:65:0x0117, B:66:0x00c0, B:69:0x0092, B:70:0x009e, B:71:0x0124, B:72:0x012e), top: B:36:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ab, B:47:0x00bd, B:49:0x00d2, B:51:0x00d6, B:52:0x011a, B:55:0x00e3, B:56:0x00ee, B:58:0x00f2, B:60:0x0107, B:63:0x0111, B:64:0x010c, B:65:0x0117, B:66:0x00c0, B:69:0x0092, B:70:0x009e, B:71:0x0124, B:72:0x012e), top: B:36:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ab, B:47:0x00bd, B:49:0x00d2, B:51:0x00d6, B:52:0x011a, B:55:0x00e3, B:56:0x00ee, B:58:0x00f2, B:60:0x0107, B:63:0x0111, B:64:0x010c, B:65:0x0117, B:66:0x00c0, B:69:0x0092, B:70:0x009e, B:71:0x0124, B:72:0x012e), top: B:36:0x0076 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(defpackage.gl2 r10, java.lang.Object r11, boolean r12, defpackage.pg1 r13) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul2.m(gl2, java.lang.Object, boolean, pg1):void");
    }

    public final gl2 n(Object obj) {
        q83 q83Var;
        int i;
        if (this.B == 0) {
            return null;
        }
        y83 y83Var = (y83) this.o.o();
        int i2 = y83Var.o.q - this.C;
        int i3 = i2 - this.B;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            q83Var = this.t;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object g = q83Var.g((gl2) y83Var.get(i5));
            g.getClass();
            if (x92.j(((ml2) g).a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (i4 >= i3) {
                Object g2 = q83Var.g((gl2) y83Var.get(i4));
                g2.getClass();
                ml2 ml2Var = (ml2) g2;
                Object obj2 = ml2Var.a;
                if (obj2 == ux5.i || this.q.i(obj, obj2)) {
                    ml2Var.a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
            i5 = i4;
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            j(i5, i3);
        }
        this.B--;
        gl2 gl2Var = (gl2) y83Var.get(i3);
        Object g3 = q83Var.g(gl2Var);
        g3.getClass();
        ml2 ml2Var2 = (ml2) g3;
        ml2Var2.g = ux5.x(Boolean.TRUE);
        ml2Var2.e = true;
        ml2Var2.d = true;
        return gl2Var;
    }
}
