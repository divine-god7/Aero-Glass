package defpackage;

import android.os.Trace;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class f33 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;

    public f33(gp0 gp0Var, g44 g44Var, ed1 ed1Var) {
        int i;
        Object a;
        b44 b44Var = gp0Var.f;
        za6 za6Var = gp0Var.c;
        c54 c54Var = gp0Var.o;
        String str = gp0Var.b;
        this.c = gp0Var;
        this.d = g44Var;
        Object obj = gp0Var.e;
        this.e = obj == null ? s31.o : obj;
        pf1 pf1Var = null;
        if (c54Var != null) {
            this.g = null;
            if (c54Var.b()) {
                a = new fn3(new c23(this, c54Var), str == null ? ":memory:" : str, ed1Var);
            } else if (str == null) {
                a = es6.b(new c23(this, c54Var));
            } else {
                c23 c23Var = new c23(this, c54Var);
                int ordinal = b44Var.ordinal();
                if (ordinal == 1) {
                    i = 1;
                } else {
                    if (ordinal != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + b44Var + '\'').toString());
                    }
                    i = 4;
                }
                int ordinal2 = b44Var.ordinal();
                if (ordinal2 != 1 && ordinal2 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + b44Var + '\'').toString());
                }
                a = es6.a(c23Var, str, i);
            }
            this.f = a;
        } else {
            if (za6Var == null) {
                kp.q("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            pf1Var = new pf1(gp0Var.a, str, new c92(this, g44Var.a));
            this.g = pf1Var;
            this.f = new fn3(new m04(pf1Var), str == null ? ":memory:" : str, ed1Var);
        }
        boolean z = b44Var == b44.p;
        if (pf1Var != null) {
            pf1Var.setWriteAheadLoggingEnabled(z);
        }
    }

    public static void a(b54 b54Var) {
        i54 E = b54Var.E("PRAGMA busy_timeout");
        try {
            E.A();
            long j = E.getLong(0);
            b33.u(E, null);
            if (j < 3000) {
                or4.s(b54Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b33.u(E, th);
                throw th2;
            }
        }
    }

    public static boolean d(gl2 gl2Var, od0 od0Var) {
        boolean N0;
        gl2 gl2Var2 = gl2Var.v;
        kl2 kl2Var = gl2Var.U;
        if (gl2Var2 == null) {
            return false;
        }
        if (od0Var != null) {
            if (gl2Var2 != null) {
                a13 a13Var = kl2Var.q;
                a13Var.getClass();
                N0 = a13Var.N0(od0Var.a);
            }
            N0 = false;
        } else {
            a13 a13Var2 = kl2Var.q;
            od0 od0Var2 = a13Var2 != null ? a13Var2.B : null;
            if (od0Var2 != null && gl2Var2 != null) {
                a13Var2.getClass();
                N0 = a13Var2.N0(od0Var2.a);
            }
            N0 = false;
        }
        gl2 u = gl2Var.u();
        if (N0 && u != null) {
            if (u.v == null) {
                gl2.W(u, false, 3);
                return N0;
            }
            if (gl2Var.s() == el2.o) {
                gl2.U(u, false, 3);
                return N0;
            }
            if (gl2Var.s() == el2.p) {
                u.T(false);
            }
        }
        return N0;
    }

    public static boolean e(gl2 gl2Var, od0 od0Var) {
        boolean z;
        el2 el2Var = el2.q;
        if (od0Var != null) {
            if (gl2Var.Q == el2Var) {
                gl2Var.e();
            }
            z = gl2Var.U.p.M0(od0Var.a);
        } else {
            h33 h33Var = gl2Var.U.p;
            od0 od0Var2 = h33Var.x ? new od0(h33Var.r) : null;
            if (od0Var2 != null) {
                if (gl2Var.Q == el2Var) {
                    gl2Var.e();
                }
                z = gl2Var.U.p.M0(od0Var2.a);
            } else {
                gl2Var.getClass();
                z = false;
            }
        }
        gl2 u = gl2Var.u();
        if (z && u != null) {
            if (gl2Var.r() == el2.o) {
                gl2.W(u, false, 3);
                return z;
            }
            if (gl2Var.r() == el2.p) {
                u.V(false);
            }
        }
        return z;
    }

    public static boolean j(gl2 gl2Var) {
        a13 a13Var;
        q03 q03Var;
        if (gl2Var.U.e) {
            return (gl2Var.s() == el2.q && ((a13Var = gl2Var.U.q) == null || (q03Var = a13Var.F) == null || !q03Var.f())) ? false : true;
        }
        return false;
    }

    public static boolean k(gl2 gl2Var) {
        if (!gl2Var.q()) {
            return false;
        }
        do {
            if (gl2Var.r() == el2.q && !gl2Var.U.p.L.f()) {
                gl2 u = gl2Var.u();
                if ((u != null ? u.U.d : null) != cl2.o) {
                    return false;
                }
            }
            gl2Var = gl2Var.u();
            if (gl2Var == null) {
                return false;
            }
        } while (!gl2Var.J());
        return true;
    }

    public static boolean l(gl2 gl2Var) {
        a13 a13Var;
        q03 q03Var;
        kl2 kl2Var = gl2Var.U;
        return gl2Var.J() || kl2Var.p.H || k(gl2Var) || x92.j(gl2Var.K(), Boolean.TRUE) || j(gl2Var) || kl2Var.p.L.f() || !((a13Var = kl2Var.q) == null || (q03Var = a13Var.F) == null || !q03Var.f());
    }

    public void b(b54 b54Var) {
        Object k24Var;
        g44 g44Var = (g44) this.d;
        a(b54Var);
        gp0 gp0Var = (gp0) this.c;
        b44 b44Var = gp0Var.f;
        b44 b44Var2 = b44.p;
        if (b44Var == b44Var2) {
            or4.s(b54Var, "PRAGMA journal_mode = WAL");
        } else {
            or4.s(b54Var, "PRAGMA journal_mode = TRUNCATE");
        }
        if (gp0Var.f == b44Var2) {
            or4.s(b54Var, "PRAGMA synchronous = NORMAL");
        } else {
            or4.s(b54Var, "PRAGMA synchronous = FULL");
        }
        i54 E = b54Var.E("PRAGMA user_version");
        try {
            E.A();
            int i = (int) E.getLong(0);
            b33.u(E, null);
            int i2 = g44Var.a;
            int i3 = g44Var.a;
            if (i != i2) {
                or4.s(b54Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        p(b54Var);
                    } else {
                        q(b54Var, i, i3);
                    }
                    or4.s(b54Var, "PRAGMA user_version = " + i3);
                    k24Var = t45.a;
                } catch (Throwable th) {
                    k24Var = new k24(th);
                }
                if (!(k24Var instanceof k24)) {
                    or4.s(b54Var, "END TRANSACTION");
                }
                Throwable a = l24.a(k24Var);
                if (a != null) {
                    or4.s(b54Var, "ROLLBACK TRANSACTION");
                    throw a;
                }
            }
            r(b54Var);
        } finally {
        }
    }

    public void c(boolean z) {
        f44 f44Var = (f44) this.e;
        z83 z83Var = (z83) f44Var.p;
        if (z) {
            gl2 gl2Var = (gl2) this.c;
            if (gl2Var.d0 > 0) {
                z83Var.g();
                z83Var.b(gl2Var);
                gl2Var.c0 = true;
            }
        }
        if (z83Var.q != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                f44Var.o();
            } finally {
                Trace.endSection();
            }
        }
    }

    public void f() {
        z83 z83Var = (z83) this.g;
        int i = z83Var.q;
        if (i != 0) {
            Object[] objArr = z83Var.o;
            for (int i2 = 0; i2 < i; i2++) {
                e33 e33Var = (e33) objArr[i2];
                if (e33Var.a.I()) {
                    boolean z = e33Var.b;
                    gl2 gl2Var = e33Var.a;
                    boolean z2 = e33Var.c;
                    if (z) {
                        gl2.U(gl2Var, z2, 2);
                    } else {
                        gl2.W(gl2Var, z2, 2);
                    }
                }
            }
            z83Var.g();
        }
    }

    public void g(gl2 gl2Var) {
        z83 z = gl2Var.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var2 = (gl2) objArr[i2];
            if (x92.j(gl2Var2.K(), Boolean.TRUE) && !gl2Var2.e0) {
                if (((sk) this.d).d(gl2Var2)) {
                    gl2Var2.L();
                }
                g(gl2Var2);
            }
        }
    }

    public void h(gl2 gl2Var, boolean z) {
        if (!this.a) {
            h72.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? gl2Var.U.e : gl2Var.q()) {
            h72.a("node not yet measured");
        }
        i(gl2Var, z);
    }

    public void i(gl2 gl2Var, boolean z) {
        a13 a13Var;
        q03 q03Var;
        z83 z2 = gl2Var.z();
        Object[] objArr = z2.o;
        int i = z2.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var2 = (gl2) objArr[i2];
            el2 el2Var = el2.o;
            if ((!z && (gl2Var2.r() == el2Var || gl2Var2.U.p.L.f())) || (z && (gl2Var2.s() == el2Var || ((a13Var = gl2Var2.U.q) != null && (q03Var = a13Var.F) != null && q03Var.f())))) {
                boolean N = b33.N(gl2Var2);
                kl2 kl2Var = gl2Var2.U;
                if (N && !z) {
                    if (kl2Var.e && ((sk) this.d).d(gl2Var2)) {
                        t(gl2Var2, true);
                    } else {
                        h(gl2Var2, true);
                    }
                }
                if (z ? kl2Var.e : gl2Var2.q()) {
                    t(gl2Var2, z);
                }
                if (!(z ? kl2Var.e : gl2Var2.q())) {
                    i(gl2Var2, z);
                }
            }
        }
        if (z ? gl2Var.U.e : gl2Var.q()) {
            t(gl2Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [f53] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public boolean m(zf1 zf1Var) {
        boolean z;
        f53 f53Var;
        boolean z2;
        gl2 gl2Var;
        boolean z3;
        boolean t;
        sk skVar = (sk) this.d;
        m04 m04Var = (m04) skVar.o;
        gl2 gl2Var2 = (gl2) this.c;
        if (!gl2Var2.I()) {
            h72.a("performMeasureAndLayout called with unattached root");
        }
        if (!gl2Var2.J()) {
            h72.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.a) {
            h72.a("performMeasureAndLayout called during measure layout");
        }
        boolean z4 = false;
        if (((od0) this.h) != null) {
            this.a = true;
            this.b = true;
            try {
                if (skVar.x()) {
                    z = false;
                    while (true) {
                        m04 m04Var2 = (m04) skVar.q;
                        ek4 ek4Var = (ek4) m04Var2.p;
                        m04 m04Var3 = (m04) skVar.p;
                        ek4 ek4Var2 = (ek4) m04Var3.p;
                        if (!((ek4) m04Var.p).isEmpty()) {
                            gl2Var = (gl2) ((ek4) m04Var.p).first();
                            m04Var.o(gl2Var);
                            z3 = gl2Var.v != null;
                            z2 = false;
                        } else if (!ek4Var2.isEmpty()) {
                            gl2Var = (gl2) ek4Var2.first();
                            m04Var3.o(gl2Var);
                            z3 = gl2Var.v != null;
                            z2 = true;
                        } else {
                            if (ek4Var.isEmpty()) {
                                break;
                            }
                            gl2 gl2Var3 = (gl2) ek4Var.first();
                            m04Var2.o(gl2Var3);
                            z2 = true;
                            gl2Var = gl2Var3;
                            z3 = false;
                        }
                        if (z2) {
                            t = s(gl2Var, z3);
                        } else {
                            t = t(gl2Var, z3);
                            if (gl2Var.U.f) {
                                skVar.a(gl2Var, ha2.p);
                            }
                            if (gl2Var.p()) {
                                skVar.a(gl2Var, ha2.r);
                            }
                        }
                        if (gl2Var == gl2Var2 && t) {
                            z = true;
                        }
                    }
                    if (zf1Var != null) {
                        zf1Var.a();
                    }
                } else {
                    z = false;
                }
            } finally {
            }
        } else {
            z = false;
        }
        z83 z83Var = (z83) this.f;
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        int i2 = 0;
        while (i2 < i) {
            wa3 wa3Var = ((gl2) objArr[i2]).T;
            n72 n72Var = wa3Var.c;
            boolean g = db3.g(4194304);
            f53 f53Var2 = n72Var.p0;
            if (g || (f53Var2 = f53Var2.s) != null) {
                tf2 tf2Var = cb3.i0;
                f53 n1 = n72Var.n1(g);
                while (n1 != null && (n1.r & 4194304) != 0) {
                    if ((n1.q & 4194304) != 0) {
                        gr0 gr0Var = n1;
                        z83 z83Var2 = null;
                        while (gr0Var != 0) {
                            if (gr0Var instanceof mk2) {
                                ((mk2) gr0Var).q(wa3Var.c);
                            } else if ((gr0Var.q & 4194304) != 0 && (gr0Var instanceof gr0)) {
                                f53 f53Var3 = gr0Var.D;
                                ?? r15 = z4;
                                f53Var = gr0Var;
                                z83Var2 = z83Var2;
                                while (f53Var3 != null) {
                                    if ((f53Var3.q & 4194304) != 0) {
                                        r15++;
                                        z83Var2 = z83Var2;
                                        if (r15 == 1) {
                                            f53Var = f53Var3;
                                        } else {
                                            if (z83Var2 == null) {
                                                z83Var2 = new z83(new f53[16]);
                                            }
                                            if (f53Var != null) {
                                                z83Var2.b(f53Var);
                                                f53Var = null;
                                            }
                                            z83Var2.b(f53Var3);
                                        }
                                    }
                                    f53Var3 = f53Var3.t;
                                    f53Var = f53Var;
                                    z83Var2 = z83Var2;
                                    r15 = r15;
                                }
                                if (r15 == 1) {
                                    z4 = false;
                                    gr0Var = f53Var;
                                    z83Var2 = z83Var2;
                                }
                            }
                            f53Var = x92.O(z83Var2);
                            z4 = false;
                            gr0Var = f53Var;
                            z83Var2 = z83Var2;
                        }
                    }
                    if (n1 != f53Var2) {
                        n1 = n1.t;
                        z4 = false;
                    }
                }
            }
            i2++;
            z4 = false;
        }
        z83Var.g();
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[Catch: all -> 0x0067, TryCatch #1 {all -> 0x0067, blocks: (B:20:0x003e, B:22:0x0062, B:25:0x0078, B:27:0x0081, B:28:0x0084, B:31:0x0092, B:33:0x009a, B:34:0x009f, B:36:0x00a7, B:37:0x00aa, B:39:0x00b0, B:41:0x00b6, B:43:0x00c1, B:44:0x00ca, B:47:0x0069, B:49:0x0075), top: B:19:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a A[Catch: all -> 0x0067, TryCatch #1 {all -> 0x0067, blocks: (B:20:0x003e, B:22:0x0062, B:25:0x0078, B:27:0x0081, B:28:0x0084, B:31:0x0092, B:33:0x009a, B:34:0x009f, B:36:0x00a7, B:37:0x00aa, B:39:0x00b0, B:41:0x00b6, B:43:0x00c1, B:44:0x00ca, B:47:0x0069, B:49:0x0075), top: B:19:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f A[Catch: all -> 0x0067, TryCatch #1 {all -> 0x0067, blocks: (B:20:0x003e, B:22:0x0062, B:25:0x0078, B:27:0x0081, B:28:0x0084, B:31:0x0092, B:33:0x009a, B:34:0x009f, B:36:0x00a7, B:37:0x00aa, B:39:0x00b0, B:41:0x00b6, B:43:0x00c1, B:44:0x00ca, B:47:0x0069, B:49:0x0075), top: B:19:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[Catch: all -> 0x0067, TryCatch #1 {all -> 0x0067, blocks: (B:20:0x003e, B:22:0x0062, B:25:0x0078, B:27:0x0081, B:28:0x0084, B:31:0x0092, B:33:0x009a, B:34:0x009f, B:36:0x00a7, B:37:0x00aa, B:39:0x00b0, B:41:0x00b6, B:43:0x00c1, B:44:0x00ca, B:47:0x0069, B:49:0x0075), top: B:19:0x003e }] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [f53] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [f53] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void n(defpackage.gl2 r13, long r14) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f33.n(gl2, long):void");
    }

    public void o() {
        gl2 gl2Var = (gl2) this.c;
        sk skVar = (sk) this.d;
        if (skVar.x()) {
            if (!gl2Var.I()) {
                h72.a("performMeasureAndLayout called with unattached root");
            }
            if (!gl2Var.J()) {
                h72.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.a) {
                h72.a("performMeasureAndLayout called during measure layout");
            }
            if (((od0) this.h) != null) {
                this.a = true;
                this.b = false;
                try {
                    if ((((ek4) ((m04) skVar.q).p).isEmpty() || ((ek4) ((m04) skVar.o).p).isEmpty()) ? false : true) {
                        if (gl2Var.v != null) {
                            v(gl2Var, true);
                        } else {
                            u(gl2Var);
                        }
                    }
                    v(gl2Var, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        this.a = false;
                        this.b = false;
                    }
                }
            }
        }
    }

    public void p(b54 b54Var) {
        g44 g44Var = (g44) this.d;
        b54Var.getClass();
        i54 E = b54Var.E("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (E.A()) {
                if (E.getLong(0) == 0) {
                    z = true;
                }
            }
            b33.u(E, null);
            g44Var.a(b54Var);
            if (!z) {
                d4 g = g44Var.g(b54Var);
                if (!g.b) {
                    throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + g.c).toString());
                }
            }
            or4.s(b54Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            or4.s(b54Var, o26.d(g44Var.b));
            g44Var.c(b54Var);
            Iterator it = ((List) this.e).iterator();
            while (it.hasNext()) {
                ((a44) it.next()).getClass();
                a44.a(b54Var);
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q(defpackage.b54 r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f33.q(b54, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e4 A[LOOP:0: B:24:0x00de->B:26:0x00e4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r(defpackage.b54 r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f33.r(b54):void");
    }

    public boolean s(gl2 gl2Var, boolean z) {
        od0 od0Var;
        gl2 u;
        gl2 gl2Var2 = (gl2) this.c;
        boolean z2 = gl2Var.e0;
        kl2 kl2Var = gl2Var.U;
        if (!z2 && l(gl2Var)) {
            if (gl2Var == gl2Var2) {
                od0Var = (od0) this.h;
                od0Var.getClass();
            } else {
                od0Var = null;
            }
            if (z) {
                r3 = kl2Var.e ? d(gl2Var, od0Var) : false;
                if ((r3 || kl2Var.f) && x92.j(gl2Var.K(), Boolean.TRUE)) {
                    gl2Var.L();
                }
            } else {
                boolean e = gl2Var.q() ? e(gl2Var, od0Var) : false;
                if (gl2Var.p() && (gl2Var == gl2Var2 || ((u = gl2Var.u()) != null && u.J() && kl2Var.p.H))) {
                    if (gl2Var == gl2Var2) {
                        if (gl2Var.Q == el2.q) {
                            gl2Var.f();
                        }
                        gl2 u2 = gl2Var.u();
                        zq3.k(u2 != null ? u2.T.c.D : ((n6) jl2.a(gl2Var)).getPlacementScope(), kl2Var.p, 0, 0);
                    } else {
                        gl2Var.S();
                    }
                    f44 f44Var = (f44) this.e;
                    if (gl2Var.d0 > 0) {
                        ((z83) f44Var.p).b(gl2Var);
                        gl2Var.c0 = true;
                    }
                }
                r3 = e;
            }
            f();
        }
        return r3;
    }

    public boolean t(gl2 gl2Var, boolean z) {
        od0 od0Var;
        boolean z2 = false;
        if (!gl2Var.e0 && l(gl2Var)) {
            if (gl2Var == ((gl2) this.c)) {
                od0Var = (od0) this.h;
                od0Var.getClass();
            } else {
                od0Var = null;
            }
            if (z) {
                if (gl2Var.U.e) {
                    z2 = d(gl2Var, od0Var);
                }
            } else if (gl2Var.q()) {
                z2 = e(gl2Var, od0Var);
            }
            f();
        }
        return z2;
    }

    public void u(gl2 gl2Var) {
        z83 z = gl2Var.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var2 = (gl2) objArr[i2];
            if (gl2Var2.r() == el2.o || gl2Var2.U.p.L.f()) {
                if (b33.N(gl2Var2)) {
                    v(gl2Var2, true);
                } else {
                    u(gl2Var2);
                }
            }
        }
    }

    public void v(gl2 gl2Var, boolean z) {
        od0 od0Var;
        if (gl2Var.e0) {
            return;
        }
        if (gl2Var == ((gl2) this.c)) {
            od0Var = (od0) this.h;
            od0Var.getClass();
        } else {
            od0Var = null;
        }
        if (z) {
            d(gl2Var, od0Var);
        } else {
            e(gl2Var, od0Var);
        }
    }

    public boolean w(gl2 gl2Var, boolean z) {
        int ordinal = gl2Var.U.d.ordinal();
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal == 2 || ordinal == 3) {
                ((z83) this.g).b(new e33(gl2Var, false, z));
            } else {
                if (ordinal != 4) {
                    kp.r();
                    return false;
                }
                if (!gl2Var.q() || z) {
                    gl2Var.U.p.I = true;
                    if (!gl2Var.e0 && (gl2Var.J() || k(gl2Var))) {
                        gl2 u = gl2Var.u();
                        if (u == null || !u.q()) {
                            ((sk) this.d).a(gl2Var, ha2.q);
                        }
                        if (!this.b) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void x(long j) {
        gl2 gl2Var = (gl2) this.c;
        od0 od0Var = (od0) this.h;
        if (od0Var == null ? false : od0.b(od0Var.a, j)) {
            return;
        }
        if (this.a) {
            h72.a("updateRootConstraints called while measuring");
        }
        this.h = new od0(j);
        boolean I = gl2Var.I();
        kl2 kl2Var = gl2Var.U;
        if (I) {
            gl2 gl2Var2 = gl2Var.v;
            if (gl2Var2 != null) {
                kl2Var.e = true;
            }
            kl2Var.p.I = true;
            ((sk) this.d).a(gl2Var, gl2Var2 != null ? ha2.o : ha2.q);
        }
    }

    public f33(gp0 gp0Var, tf2 tf2Var, wc1 wc1Var) {
        this.c = gp0Var;
        this.d = new z34();
        List list = gp0Var.e;
        s31 s31Var = s31.o;
        this.e = list == null ? s31Var : list;
        v70.G0(list == null ? s31Var : list, new a44(new iz1(this, (byte) 27)));
        throw new qb3(0);
    }

    public f33(gl2 gl2Var) {
        this.c = gl2Var;
        this.d = new sk((byte) 5);
        this.e = new f44((byte) 10);
        this.f = new z83(new gl2[16]);
        this.g = new z83(new e33[16]);
    }
}
