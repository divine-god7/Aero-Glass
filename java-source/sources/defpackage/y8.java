package defpackage;

import android.content.Context;
import android.content.pm.LauncherApps;
import android.graphics.Typeface;
import android.os.UserManager;
import java.nio.ByteBuffer;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y8 {
    public static final Object e = new Object();
    public final Object a;
    public Object b;
    public final Object c;
    public final Object d;

    public y8(Typeface typeface, n43 n43Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.c = typeface;
        this.a = n43Var;
        this.b = new o43(1024);
        int a = n43Var.a(6);
        if (a != 0) {
            int i5 = a + n43Var.o;
            i = ((ByteBuffer) n43Var.r).getInt(((ByteBuffer) n43Var.r).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.d = new char[i * 2];
        int a2 = n43Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + n43Var.o;
            i2 = ((ByteBuffer) n43Var.r).getInt(((ByteBuffer) n43Var.r).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            v35 v35Var = new v35(this, i7);
            m43 b = v35Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? ((ByteBuffer) b.r).getInt(a3 + b.o) : 0, (char[]) this.d, i7 * 2);
            m43 b2 = v35Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.o;
                i3 = ((ByteBuffer) b2.r).getInt(((ByteBuffer) b2.r).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                kp.q("invalid metadata codepoint length");
                throw null;
            }
            o43 o43Var = (o43) this.b;
            m43 b3 = v35Var.b();
            int a5 = b3.a(16);
            if (a5 != 0) {
                int i9 = a5 + b3.o;
                i4 = ((ByteBuffer) b3.r).getInt(((ByteBuffer) b3.r).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            o43Var.a(v35Var, 0, i4 - 1);
        }
    }

    public static void a(y8 y8Var, q93 q93Var) {
        y8Var.getClass();
        q93Var.getClass();
        if (((LinkedHashSet) y8Var.b).add(q93Var)) {
            t93 t93Var = (t93) y8Var.d;
            if (q93Var.c != null) {
                kp.h("Handler '", q93Var, "' is already registered with a dispatcher");
                return;
            }
            t93Var.e.addFirst(q93Var);
            q93Var.c = y8Var;
            t93Var.b();
        }
    }

    public void b(s93 s93Var) {
        if (((LinkedHashSet) this.c).add(s93Var)) {
            ((t93) this.d).a(this, s93Var, -1);
        }
    }

    public void c(zc3 zc3Var, int i) {
        if (i != 1 && i != 0) {
            k64.a(ru3.j(i, "Unsupported priority value: "));
        } else if (((LinkedHashSet) this.c).add(zc3Var)) {
            ((t93) this.d).a(this, zc3Var, i);
        }
    }

    public void d(s93 s93Var, o93 o93Var) {
        t93 t93Var = (t93) this.d;
        if (t93Var.g != 0) {
            return;
        }
        q93 c = t93Var.c(-1);
        t93Var.f = c;
        t93Var.g = -1;
        t93Var.h = s93Var;
        if (o93Var != null) {
            if (c != null) {
                c.d(o93Var);
            }
            t93Var.a.k(null, new v93(o93Var));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0065, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(defpackage.pe0 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.c
            ep0 r0 = (defpackage.ep0) r0
            boolean r1 = r7 instanceof defpackage.go0
            if (r1 == 0) goto L17
            r1 = r7
            go0 r1 = (defpackage.go0) r1
            int r2 = r1.t
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.t = r2
            goto L1c
        L17:
            go0 r1 = new go0
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.r
            int r2 = r1.t
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            defpackage.u42.R(r7)
            goto L5b
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r3
        L33:
            defpackage.u42.R(r7)
            goto L68
        L37:
            defpackage.u42.R(r7)
            java.lang.Object r7 = r6.b
            java.util.List r7 = (java.util.List) r7
            bi0 r2 = defpackage.bi0.o
            if (r7 == 0) goto L5e
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L49
            goto L5e
        L49:
            e92 r7 = r0.d()
            jo0 r5 = new jo0
            r5.<init>(r0, r6, r3)
            r1.t = r4
            java.lang.Object r7 = r7.a(r5, r1)
            if (r7 != r2) goto L5b
            goto L67
        L5b:
            sn0 r7 = (defpackage.sn0) r7
            goto L6a
        L5e:
            r1.t = r5
            r6 = 0
            java.lang.Object r7 = r0.i(r6, r1)
            if (r7 != r2) goto L68
        L67:
            return r2
        L68:
            sn0 r7 = (defpackage.sn0) r7
        L6a:
            m04 r6 = r0.h
            r6.u(r7)
            t45 r6 = defpackage.t45.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y8.e(pe0):java.lang.Object");
    }

    public c85 f(o60 o60Var, String str) {
        c85 c85Var;
        c85 a;
        synchronized (((g70) this.c)) {
            try {
                c85Var = (c85) ((h85) this.a).b.get(str);
                if (o60Var.d(c85Var)) {
                    f85 f85Var = (f85) this.d;
                    if (f85Var instanceof j64) {
                        j64 j64Var = (j64) f85Var;
                        c85Var.getClass();
                        er2 er2Var = j64Var.d;
                        if (er2Var != null) {
                            f44 f44Var = j64Var.e;
                            f44Var.getClass();
                            j37.a(c85Var, f44Var, er2Var);
                        }
                    }
                    c85Var.getClass();
                } else {
                    p73 p73Var = new p73((nk0) this.b);
                    p73Var.a.put(b33.f, str);
                    f85 f85Var2 = (f85) this.d;
                    try {
                        try {
                            a = f85Var2.c(o60Var, p73Var);
                        } catch (AbstractMethodError unused) {
                            a = f85Var2.a(o35.L(o60Var));
                        }
                    } catch (AbstractMethodError unused2) {
                        a = f85Var2.b(o35.L(o60Var), p73Var);
                    }
                    c85Var = a;
                    h85 h85Var = (h85) this.a;
                    h85Var.getClass();
                    c85Var.getClass();
                    c85 c85Var2 = (c85) h85Var.b.put(str, c85Var);
                    if (c85Var2 != null) {
                        c85Var2.U();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c85Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005a, code lost:
    
        if (r10.b(r1) == r7) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069 A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x007c, blocks: (B:25:0x005d, B:29:0x0069), top: B:24:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r2v4, types: [k93] */
    /* JADX WARN: Type inference failed for: r9v0, types: [y8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(defpackage.pe0 r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.d
            q90 r0 = (defpackage.q90) r0
            boolean r1 = r10 instanceof defpackage.z44
            if (r1 == 0) goto L17
            r1 = r10
            z44 r1 = (defpackage.z44) r1
            int r2 = r1.u
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.u = r2
            goto L1c
        L17:
            z44 r1 = new z44
            r1.<init>(r9, r10)
        L1c:
            java.lang.Object r10 = r1.s
            int r2 = r1.u
            r3 = 2
            r4 = 1
            t45 r5 = defpackage.t45.a
            r6 = 0
            bi0 r7 = defpackage.bi0.o
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L35
            k93 r9 = r1.r
            defpackage.u42.R(r10)     // Catch: java.lang.Throwable -> L33
            goto L75
        L33:
            r10 = move-exception
            goto L80
        L35:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            return r6
        L3b:
            k93 r2 = r1.r
            defpackage.u42.R(r10)
            r10 = r2
            goto L5d
        L42:
            defpackage.u42.R(r10)
            java.lang.Object r10 = r0.R()
            boolean r10 = r10 instanceof defpackage.d62
            if (r10 != 0) goto L4e
            return r5
        L4e:
            java.lang.Object r10 = r9.a
            m93 r10 = (defpackage.m93) r10
            r1.r = r10
            r1.u = r4
            java.lang.Object r2 = r10.b(r1)
            if (r2 != r7) goto L5d
            goto L73
        L5d:
            java.lang.Object r2 = r0.R()     // Catch: java.lang.Throwable -> L7c
            boolean r2 = r2 instanceof defpackage.d62     // Catch: java.lang.Throwable -> L7c
            if (r2 != 0) goto L69
            r10.e(r6)
            return r5
        L69:
            r1.r = r10     // Catch: java.lang.Throwable -> L7c
            r1.u = r3     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r9 = r9.e(r1)     // Catch: java.lang.Throwable -> L7c
            if (r9 != r7) goto L74
        L73:
            return r7
        L74:
            r9 = r10
        L75:
            r0.X(r5)     // Catch: java.lang.Throwable -> L33
            r9.e(r6)
            return r5
        L7c:
            r9 = move-exception
            r8 = r10
            r10 = r9
            r9 = r8
        L80:
            r9.e(r6)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y8.g(pe0):java.lang.Object");
    }

    public y8(h85 h85Var, f85 f85Var, nk0 nk0Var) {
        h85Var.getClass();
        nk0Var.getClass();
        this.a = h85Var;
        this.d = f85Var;
        this.b = nk0Var;
        this.c = new g70((byte) 22);
    }

    public y8(Context context) {
        this.a = context;
        Object systemService = context.getSystemService((Class<Object>) LauncherApps.class);
        ne0 ne0Var = null;
        if (systemService != null) {
            this.b = (LauncherApps) systemService;
            Object systemService2 = context.getSystemService((Class<Object>) UserManager.class);
            if (systemService2 != null) {
                this.c = (UserManager) systemService2;
                this.d = new l30(new h9(this, ne0Var, (byte) 0), p31.o, -2, b10.o);
                return;
            }
            kp.w("Required value was null.");
            throw null;
        }
        kp.w("Required value was null.");
        throw null;
    }

    public y8(Context context, Optional optional) {
        optional.getClass();
        this.a = context;
        this.d = optional;
        Object systemService = context.getSystemService((Class<Object>) LauncherApps.class);
        if (systemService != null) {
            this.b = (LauncherApps) systemService;
            Object systemService2 = context.getSystemService((Class<Object>) UserManager.class);
            if (systemService2 != null) {
                this.c = (UserManager) systemService2;
                return;
            } else {
                kp.w("Required value was null.");
                throw null;
            }
        }
        kp.w("Required value was null.");
        throw null;
    }

    public y8(q3 q3Var) {
        this.a = q3Var;
        this.d = new t93();
        new LinkedHashSet();
        this.b = new LinkedHashSet();
        this.c = new LinkedHashSet();
    }

    public y8(ai0 ai0Var, e6 e6Var, eb0 eb0Var, h9 h9Var) {
        ai0Var.getClass();
        this.a = ai0Var;
        this.d = h9Var;
        this.b = e44.g(Integer.MAX_VALUE, 6, null);
        this.c = new n13((byte) 2);
        yb2 yb2Var = (yb2) ai0Var.j().q(c53.x);
        if (yb2Var != null) {
            yb2Var.w(new o4(e6Var, this, eb0Var, (byte) 5));
        }
    }

    public y8(ep0 ep0Var, List list) {
        this.c = ep0Var;
        this.a = new m93();
        this.d = o35.b();
        this.b = v70.N0(list);
    }
}
