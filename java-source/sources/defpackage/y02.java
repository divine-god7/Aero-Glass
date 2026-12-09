package defpackage;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y02 {
    public static final cu1 r = new cu1(4, 6);
    public static final jk4 s = new jk4(2, 2);
    public static final Set t = aq.E0(new uq1[]{uq1.C, uq1.s});
    public static final jk4 u = new jk4(3, 2);
    public static final List v = w70.R(uq1.t, uq1.y, uq1.D);
    public static final List w = w70.R("com.google.android.gm", "com.google.android.apps.maps");
    public static final List x = w70.R("com.android.vending", "com.google.android.gm", "com.google.android.apps.maps", "com.google.android.apps.photos", "com.google.android.youtube", "com.google.android.calendar", "com.android.calendar", "com.google.android.deskclock", "com.android.deskclock", "com.android.settings");
    public static final pb5 y = new pb5("Osaka", "Japan", 34.69374d, 135.50218d);
    public final f44 a;
    public final gp b;
    public final t7 c;
    public final k5 d;
    public final gc5 e;
    public final th0 f;
    public final kc5 g;
    public final md5 h;
    public final jf2 i;
    public final kn4 j;
    public final ay3 k;
    public final kn4 l;
    public final kn4 m;
    public final kn4 n;
    public final m93 o;
    public final ay3 p;
    public final ay3 q;

    public y02(f44 f44Var, gp gpVar, t7 t7Var, k5 k5Var, gc5 gc5Var, th0 th0Var, kc5 kc5Var, md5 md5Var, jf2 jf2Var) {
        gpVar.getClass();
        gc5Var.getClass();
        this.a = f44Var;
        this.b = gpVar;
        this.c = t7Var;
        this.d = k5Var;
        this.e = gc5Var;
        this.f = th0Var;
        this.g = kc5Var;
        this.h = md5Var;
        this.i = jf2Var;
        kn4 f = o35.f(x31.o);
        this.j = f;
        this.k = or4.e(f);
        kn4 f2 = o35.f(null);
        this.l = f2;
        kn4 f3 = o35.f(r);
        this.m = f3;
        this.n = o35.f(4);
        this.o = new m93();
        this.p = or4.e(f2);
        this.q = or4.e(f3);
    }

    public static Object a(y02 y02Var, Collection collection, Long l, pe0 pe0Var, int i) {
        if ((i & 1) != 0) {
            collection = kf2.a();
        }
        if ((i & 2) != 0) {
            l = null;
        }
        y02Var.getClass();
        return y02Var.c(pe0Var, new rd((Object) collection, (Object) y02Var, (Object) l, (byte) 22));
    }

    public static final boolean f(LinkedHashMap linkedHashMap, long j) {
        aw3 aw3Var = (aw3) linkedHashMap.get(Long.valueOf(j));
        return (aw3Var == null || aw3Var.c) ? false : true;
    }

    public final Object b(jz1 jz1Var, pe0 pe0Var) {
        kn4 kn4Var = this.l;
        jz1 jz1Var2 = (jz1) kn4Var.getValue();
        ne0 ne0Var = null;
        Set f = jz1Var2 != null ? jz1Var2.f() : null;
        if (f == null) {
            f = x31.o;
        }
        LinkedHashSet N = ld4.N(new Integer(0), ld4.O(f, jz1Var.f()));
        kn4Var.k(null, jz1Var);
        Object Z = kp0.Z(this.f, new p((Object) this, (Object) jz1Var, (Object) N, ne0Var, (byte) 18), pe0Var);
        return Z == bi0.o ? Z : t45.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ab, code lost:
    
        if (b(r15, r0) == r5) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ad, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0051, code lost:
    
        if (r14.b(r0) == r5) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:26:0x0054, B:28:0x005e, B:31:0x006a, B:33:0x0095, B:36:0x009b, B:38:0x00a1), top: B:25:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a A[Catch: all -> 0x0064, TRY_ENTER, TryCatch #0 {all -> 0x0064, blocks: (B:26:0x0054, B:28:0x005e, B:31:0x006a, B:33:0x0095, B:36:0x009b, B:38:0x00a1), top: B:25:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r13v0, types: [y02] */
    /* JADX WARN: Type inference failed for: r15v4, types: [k93] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ne0 r14, defpackage.bg1 r15) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof defpackage.b02
            if (r0 == 0) goto L13
            r0 = r14
            b02 r0 = (defpackage.b02) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            b02 r0 = new b02
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.t
            int r1 = r0.v
            r2 = 2
            r3 = 1
            r4 = 0
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L42
            if (r1 == r3) goto L38
            if (r1 != r2) goto L32
            k93 r13 = r0.s
            defpackage.u42.R(r14)     // Catch: java.lang.Throwable -> L2e
            goto Laf
        L2e:
            r0 = move-exception
            r14 = r0
            goto Lb5
        L32:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r13)
            return r4
        L38:
            k93 r15 = r0.s
            bg1 r1 = r0.r
            defpackage.u42.R(r14)
            r14 = r15
            r15 = r1
            goto L54
        L42:
            defpackage.u42.R(r14)
            r0.r = r15
            m93 r14 = r13.o
            r0.s = r14
            r0.v = r3
            java.lang.Object r1 = r14.b(r0)
            if (r1 != r5) goto L54
            goto Lad
        L54:
            kn4 r1 = r13.l     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L64
            jz1 r1 = (defpackage.jz1) r1     // Catch: java.lang.Throwable -> L64
            if (r1 != 0) goto L6a
            java.lang.Boolean r13 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L64
            r14.e(r4)
            return r13
        L64:
            r0 = move-exception
            r13 = r0
            r12 = r14
            r14 = r13
            r13 = r12
            goto Lb5
        L6a:
            ay3 r3 = r13.q     // Catch: java.lang.Throwable -> L64
            in4 r3 = r3.o     // Catch: java.lang.Throwable -> L64
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L64
            cu1 r3 = (defpackage.cu1) r3     // Catch: java.lang.Throwable -> L64
            jz1 r6 = r1.p(r3)     // Catch: java.lang.Throwable -> L64
            kn4 r1 = r13.n     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L64
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L64
            int r9 = r1.intValue()     // Catch: java.lang.Throwable -> L64
            r10 = 0
            r11 = 11
            r7 = 0
            r8 = 0
            jz1 r1 = defpackage.jz1.a(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r15 = r15.k(r1)     // Catch: java.lang.Throwable -> L64
            jz1 r15 = (defpackage.jz1) r15     // Catch: java.lang.Throwable -> L64
            if (r15 != 0) goto L9b
            java.lang.Boolean r13 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L64
            r14.e(r4)
            return r13
        L9b:
            boolean r1 = r15.equals(r1)     // Catch: java.lang.Throwable -> L64
            if (r1 != 0) goto Lae
            r0.r = r4     // Catch: java.lang.Throwable -> L64
            r0.s = r14     // Catch: java.lang.Throwable -> L64
            r0.v = r2     // Catch: java.lang.Throwable -> L64
            java.lang.Object r13 = r13.b(r15, r0)     // Catch: java.lang.Throwable -> L64
            if (r13 != r5) goto Lae
        Lad:
            return r5
        Lae:
            r13 = r14
        Laf:
            java.lang.Boolean r14 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L2e
            r13.e(r4)
            return r14
        Lb5:
            r13.e(r4)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y02.c(ne0, bg1):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (defpackage.e44.A(r9, r0) == r5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r7, java.time.LocalDate r8, defpackage.pe0 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.c02
            if (r0 == 0) goto L13
            r0 = r9
            c02 r0 = (defpackage.c02) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            c02 r0 = new c02
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.u
            int r1 = r0.w
            r2 = 0
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            az3 r6 = r0.t
            defpackage.u42.R(r9)
            goto L6e
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L33:
            java.time.LocalDate r8 = r0.s
            java.lang.String r7 = r0.r
            defpackage.u42.R(r9)
            goto L52
        L3b:
            defpackage.u42.R(r9)
            ya1 r9 = new ya1
            ay3 r1 = r6.p
            r9.<init>(r1, r4)
            r0.r = r7
            r0.s = r8
            r0.w = r4
            java.lang.Object r9 = defpackage.e44.A(r9, r0)
            if (r9 != r5) goto L52
            goto L6c
        L52:
            az3 r9 = new az3
            r9.<init>()
            rd r1 = new rd
            r4 = 23
            r1.<init>(r9, r7, r8, r4)
            r0.r = r2
            r0.s = r2
            r0.t = r9
            r0.w = r3
            java.lang.Object r6 = r6.c(r0, r1)
            if (r6 != r5) goto L6d
        L6c:
            return r5
        L6d:
            r6 = r9
        L6e:
            boolean r6 = r6.o
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y02.d(java.lang.String, java.time.LocalDate, pe0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.nh r13, defpackage.nh r14, defpackage.pe0 r15) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y02.e(nh, nh, pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        if (r8 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.Long r7, defpackage.pe0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.e02
            if (r0 == 0) goto L13
            r0 = r8
            e02 r0 = (defpackage.e02) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            e02 r0 = new e02
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.u42.R(r8)
            return r8
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L31:
            java.lang.Long r7 = r0.r
            defpackage.u42.R(r8)
            goto L4c
        L37:
            defpackage.u42.R(r8)
            ya1 r8 = new ya1
            ay3 r1 = r6.p
            r8.<init>(r1, r4)
            r0.r = r7
            r0.u = r4
            java.lang.Object r8 = defpackage.e44.A(r8, r0)
            if (r8 != r5) goto L4c
            goto L62
        L4c:
            jz1 r8 = (defpackage.jz1) r8
            java.util.HashSet r8 = r8.e()
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L64
            r0.r = r2
            r0.u = r3
            java.lang.Object r6 = a(r6, r2, r7, r0, r4)
            if (r6 != r5) goto L63
        L62:
            return r5
        L63:
            return r6
        L64:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y02.g(java.lang.Long, pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        if (r7 == r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.pe0 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.f02
            if (r0 == 0) goto L13
            r0 = r7
            f02 r0 = (defpackage.f02) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            f02 r0 = new f02
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.u42.R(r7)
            return r7
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L31:
            defpackage.u42.R(r7)
            goto L48
        L35:
            defpackage.u42.R(r7)
            ya1 r7 = new ya1
            ay3 r1 = r6.p
            r7.<init>(r1, r4)
            r0.t = r4
            java.lang.Object r7 = defpackage.e44.A(r7, r0)
            if (r7 != r5) goto L48
            goto L72
        L48:
            jz1 r7 = (defpackage.jz1) r7
            java.util.HashSet r1 = r7.e()
            kf2 r4 = defpackage.kf2.r
            java.util.LinkedHashSet r1 = defpackage.ld4.N(r4, r1)
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L74
            java.util.HashSet r7 = r7.e()
            boolean r7 = r7.contains(r4)
            if (r7 != 0) goto L74
            java.util.List r7 = defpackage.w70.Q(r4)
            java.util.Collection r7 = (java.util.Collection) r7
            r0.t = r3
            java.lang.Object r6 = a(r6, r7, r2, r0, r3)
            if (r6 != r5) goto L73
        L72:
            return r5
        L73:
            return r6
        L74:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y02.h(pe0):java.lang.Object");
    }

    public final jz1 i(jz1 jz1Var, qm4 qm4Var, int i) {
        if (i != -1) {
            return jz1Var.l(qm4Var, b33.y(i, 0, w70.G(jz1Var.a)), new p40(0, 0), (cu1) this.q.o.getValue());
        }
        qm4 qm4Var2 = qm4Var;
        if ((qm4Var2 instanceof qm4) || (qm4Var2 instanceof pd5)) {
            return jz1.a(jz1Var, null, null, 0, v70.F0(w70.Q(qm4Var2), jz1Var.d), 7);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        if (r14 == r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.md5 r13, defpackage.ne0 r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof defpackage.g02
            if (r0 == 0) goto L13
            r0 = r14
            g02 r0 = (defpackage.g02) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            g02 r0 = new g02
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.r
            int r1 = r0.t
            r2 = 2
            r3 = 1
            t45 r4 = defpackage.t45.a
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L38
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2c
            defpackage.u42.R(r14)
            return r4
        L2c:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r12)
            r12 = 0
            return r12
        L33:
            defpackage.u42.R(r14)
            r8 = r12
            goto L5b
        L38:
            defpackage.u42.R(r14)
            kn4 r14 = r12.l
            java.lang.Object r14 = r14.getValue()
            r7 = r14
            jz1 r7 = (defpackage.jz1) r7
            if (r7 != 0) goto L47
            goto L74
        L47:
            ib r6 = new ib
            r11 = 4
            r10 = 0
            r8 = r12
            r9 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            r0.t = r3
            th0 r12 = r8.f
            java.lang.Object r14 = defpackage.kp0.Z(r12, r6, r0)
            if (r14 != r5) goto L5b
            goto L73
        L5b:
            java.util.List r14 = (java.util.List) r14
            r12 = r14
            java.util.Collection r12 = (java.util.Collection) r12
            boolean r12 = r12.isEmpty()
            if (r12 != 0) goto L74
            ap1 r12 = new ap1
            r12.<init>(r14, r3)
            r0.t = r2
            java.lang.Object r12 = r8.c(r0, r12)
            if (r12 != r5) goto L74
        L73:
            return r5
        L74:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y02.j(md5, ne0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (c(r0, r7) != r4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (defpackage.e44.A(r7, r0) == r4) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(boolean r6, defpackage.pe0 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.h02
            if (r0 == 0) goto L13
            r0 = r7
            h02 r0 = (defpackage.h02) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            h02 r0 = new h02
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.s
            int r1 = r0.u
            r2 = 2
            r3 = 1
            bi0 r4 = defpackage.bi0.o
            if (r1 == 0) goto L37
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.u42.R(r7)
            goto L5e
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            r5 = 0
            return r5
        L31:
            boolean r6 = r0.r
            defpackage.u42.R(r7)
            goto L4c
        L37:
            defpackage.u42.R(r7)
            ya1 r7 = new ya1
            ay3 r1 = r5.p
            r7.<init>(r1, r3)
            r0.r = r6
            r0.u = r3
            java.lang.Object r7 = defpackage.e44.A(r7, r0)
            if (r7 != r4) goto L4c
            goto L5d
        L4c:
            gi r7 = new gi
            r1 = 12
            r7.<init>(r1, r6)
            r0.r = r6
            r0.u = r2
            java.lang.Object r5 = r5.c(r0, r7)
            if (r5 != r4) goto L5e
        L5d:
            return r4
        L5e:
            t45 r5 = defpackage.t45.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y02.k(boolean, pe0):java.lang.Object");
    }
}
