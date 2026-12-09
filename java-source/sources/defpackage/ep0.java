package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ep0 implements eo0 {
    public final k71 a;
    public final gi0 b;
    public final ai0 c;
    public final po0 d;
    public final m93 e;
    public int f;
    public zm4 g;
    public final m04 h;
    public final y8 i;
    public final gr4 j;
    public final gr4 k;
    public final y8 l;

    public ep0(k71 k71Var, List list, gi0 gi0Var, ai0 ai0Var) {
        ai0Var.getClass();
        this.a = k71Var;
        this.b = gi0Var;
        this.c = ai0Var;
        ne0 ne0Var = null;
        final byte b = 0;
        this.d = new po0(new qo0(this, ne0Var, b), (byte) 3);
        this.e = new m93();
        this.h = new m04((byte) 8);
        this.i = new y8(this, list);
        this.j = new gr4(new zf1(this) { // from class: fo0
            public final /* synthetic */ ep0 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                ep0 ep0Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        k71 k71Var2 = ep0Var.a;
                        File canonicalFile = ((File) k71Var2.c.a()).getCanonicalFile();
                        synchronized (k71.e) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = k71.d;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new n71(canonicalFile, k71Var2.a, (e92) k71Var2.b.k(canonicalFile), new e9(canonicalFile, (byte) 5));
                    default:
                        return ((n71) ep0Var.j.getValue()).c;
                }
            }
        });
        final byte b2 = 1;
        this.k = new gr4(new zf1(this) { // from class: fo0
            public final /* synthetic */ ep0 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                ep0 ep0Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        k71 k71Var2 = ep0Var.a;
                        File canonicalFile = ((File) k71Var2.c.a()).getCanonicalFile();
                        synchronized (k71.e) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = k71.d;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new n71(canonicalFile, k71Var2.a, (e92) k71Var2.b.k(canonicalFile), new e9(canonicalFile, (byte) 5));
                    default:
                        return ((n71) ep0Var.j.getValue()).c;
                }
            }
        });
        this.l = new y8(ai0Var, new e6(this, (byte) 4), new eb0((byte) 10), new h9(this, ne0Var, (byte) 5));
    }

    @Override // defpackage.eo0
    public final Object a(pg1 pg1Var, pe0 pe0Var) {
        n55 n55Var = (n55) pe0Var.g().q(y57.z);
        if (n55Var != null) {
            n55Var.a(this);
        }
        return kp0.Z(new n55(n55Var, this), new p(this, pg1Var, null, (byte) 6), pe0Var);
    }

    @Override // defpackage.eo0
    public final ha1 b() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:11:0x0041, B:13:0x0049, B:15:0x004d, B:16:0x0053), top: B:10:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.pe0 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.ro0
            if (r0 == 0) goto L13
            r0 = r5
            ro0 r0 = (defpackage.ro0) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            ro0 r0 = new ro0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.s
            int r1 = r0.u
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L28
            m93 r0 = r0.r
            defpackage.u42.R(r5)
            goto L41
        L28:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r3
        L2e:
            defpackage.u42.R(r5)
            m93 r5 = r4.e
            r0.r = r5
            r0.u = r2
            java.lang.Object r0 = r5.b(r0)
            bi0 r1 = defpackage.bi0.o
            if (r0 != r1) goto L40
            return r1
        L40:
            r0 = r5
        L41:
            int r5 = r4.f     // Catch: java.lang.Throwable -> L51
            int r5 = r5 + (-1)
            r4.f = r5     // Catch: java.lang.Throwable -> L51
            if (r5 != 0) goto L55
            zm4 r5 = r4.g     // Catch: java.lang.Throwable -> L51
            if (r5 == 0) goto L53
            r5.e(r3)     // Catch: java.lang.Throwable -> L51
            goto L53
        L51:
            r4 = move-exception
            goto L5b
        L53:
            r4.g = r3     // Catch: java.lang.Throwable -> L51
        L55:
            r0.e(r3)
            t45 r4 = defpackage.t45.a
            return r4
        L5b:
            r0.e(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep0.c(pe0):java.lang.Object");
    }

    public final e92 d() {
        return (e92) this.k.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.d43 r8, defpackage.pe0 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.so0
            if (r0 == 0) goto L13
            r0 = r9
            so0 r0 = (defpackage.so0) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            so0 r0 = new so0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            q90 r7 = r0.r
            defpackage.u42.R(r9)     // Catch: java.lang.Throwable -> L28
            goto L66
        L28:
            r8 = move-exception
            goto L61
        L2a:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r2
        L30:
            defpackage.u42.R(r9)
            q90 r9 = r8.a()
            rh0 r1 = r8.b()     // Catch: java.lang.Throwable -> L5b
            rh0 r4 = r0.p     // Catch: java.lang.Throwable -> L5e
            r4.getClass()     // Catch: java.lang.Throwable -> L5e
            rh0 r1 = r1.l(r4)     // Catch: java.lang.Throwable -> L5b
            x7 r4 = new x7     // Catch: java.lang.Throwable -> L5b
            r5 = 3
            r4.<init>(r7, r8, r2, r5)     // Catch: java.lang.Throwable -> L5b
            r0.r = r9     // Catch: java.lang.Throwable -> L5b
            r0.u = r3     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r7 = defpackage.kp0.Z(r1, r4, r0)     // Catch: java.lang.Throwable -> L5b
            bi0 r8 = defpackage.bi0.o
            if (r7 != r8) goto L57
            return r8
        L57:
            r6 = r9
            r9 = r7
            r7 = r6
            goto L66
        L5b:
            r8 = move-exception
        L5c:
            r7 = r9
            goto L61
        L5e:
            r7 = move-exception
            r8 = r7
            goto L5c
        L61:
            k24 r9 = new k24
            r9.<init>(r8)
        L66:
            java.lang.Throwable r8 = defpackage.l24.a(r9)
            if (r8 != 0) goto L70
            r7.X(r9)
            goto L7c
        L70:
            r7.getClass()
            t90 r9 = new t90
            r0 = 0
            r9.<init>(r8, r0)
            r7.X(r9)
        L7c:
            t45 r7 = defpackage.t45.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep0.e(d43, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #0 {all -> 0x0058, blocks: (B:11:0x0041, B:13:0x0048), top: B:10:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.pe0 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.to0
            if (r0 == 0) goto L13
            r0 = r5
            to0 r0 = (defpackage.to0) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            to0 r0 = new to0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.s
            int r1 = r0.u
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L28
            m93 r0 = r0.r
            defpackage.u42.R(r5)
            goto L41
        L28:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r3
        L2e:
            defpackage.u42.R(r5)
            m93 r5 = r4.e
            r0.r = r5
            r0.u = r2
            java.lang.Object r0 = r5.b(r0)
            bi0 r1 = defpackage.bi0.o
            if (r0 != r1) goto L40
            return r1
        L40:
            r0 = r5
        L41:
            int r5 = r4.f     // Catch: java.lang.Throwable -> L58
            int r5 = r5 + r2
            r4.f = r5     // Catch: java.lang.Throwable -> L58
            if (r5 != r2) goto L5a
            ai0 r5 = r4.c     // Catch: java.lang.Throwable -> L58
            vo0 r1 = new vo0     // Catch: java.lang.Throwable -> L58
            r2 = 0
            r1.<init>(r4, r3, r2)     // Catch: java.lang.Throwable -> L58
            r2 = 3
            zm4 r5 = defpackage.kp0.M(r5, r3, r1, r2)     // Catch: java.lang.Throwable -> L58
            r4.g = r5     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r4 = move-exception
            goto L60
        L5a:
            r0.e(r3)
            t45 r4 = defpackage.t45.a
            return r4
        L60:
            r0.e(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep0.f(pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        if (r1.g(r0) != r4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0046, code lost:
    
        if (r7 == r4) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.pe0 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.wo0
            if (r0 == 0) goto L13
            r0 = r7
            wo0 r0 = (defpackage.wo0) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            wo0 r0 = new wo0
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.s
            int r1 = r0.u
            r2 = 2
            r3 = 1
            bi0 r4 = defpackage.bi0.o
            if (r1 == 0) goto L39
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            int r0 = r0.r
            defpackage.u42.R(r7)     // Catch: java.lang.Throwable -> L2c
            goto L5c
        L2c:
            r7 = move-exception
            goto L63
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            r6 = 0
            return r6
        L35:
            defpackage.u42.R(r7)
            goto L49
        L39:
            defpackage.u42.R(r7)
            e92 r7 = r6.d()
            r0.u = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r4) goto L49
            goto L5b
        L49:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            y8 r1 = r6.i     // Catch: java.lang.Throwable -> L5f
            r0.r = r7     // Catch: java.lang.Throwable -> L5f
            r0.u = r2     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r6 = r1.g(r0)     // Catch: java.lang.Throwable -> L5f
            if (r6 != r4) goto L5c
        L5b:
            return r4
        L5c:
            t45 r6 = defpackage.t45.a
            return r6
        L5f:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L63:
            wx3 r1 = new wx3
            r1.<init>(r7, r0)
            m04 r6 = r6.h
            r6.u(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep0.g(pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        if (r11 == r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (r11 == r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005c, code lost:
    
        if (r11 == r7) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(boolean r10, defpackage.ne0 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.xo0
            if (r0 == 0) goto L13
            r0 = r11
            xo0 r0 = (defpackage.xo0) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            xo0 r0 = new xo0
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.t
            int r1 = r0.v
            m04 r2 = r9.h
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            bi0 r7 = defpackage.bi0.o
            if (r1 == 0) goto L43
            if (r1 == r5) goto L3b
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            defpackage.u42.R(r11)
            goto La3
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            return r6
        L37:
            defpackage.u42.R(r11)
            goto L8b
        L3b:
            boolean r10 = r0.r
            gn4 r1 = r0.s
            defpackage.u42.R(r11)
            goto L5f
        L43:
            defpackage.u42.R(r11)
            gn4 r1 = r2.l()
            boolean r11 = r1 instanceof defpackage.k45
            if (r11 != 0) goto Lb7
            e92 r11 = r9.d()
            r0.s = r1
            r0.r = r10
            r0.v = r5
            java.lang.Object r11 = r11.b(r0)
            if (r11 != r7) goto L5f
            goto La2
        L5f:
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            boolean r5 = r1 instanceof defpackage.sn0
            if (r5 == 0) goto L6f
            r8 = r1
            sn0 r8 = (defpackage.sn0) r8
            int r8 = r8.a
            goto L70
        L6f:
            r8 = -1
        L70:
            if (r5 == 0) goto L75
            if (r11 != r8) goto L75
            return r1
        L75:
            if (r10 == 0) goto L8e
            e92 r10 = r9.d()
            yo0 r11 = new yo0
            r11.<init>(r9, r6)
            r0.s = r6
            r0.v = r4
            java.lang.Object r11 = r10.a(r11, r0)
            if (r11 != r7) goto L8b
            goto La2
        L8b:
            dm3 r11 = (defpackage.dm3) r11
            goto La5
        L8e:
            e92 r10 = r9.d()
            zo0 r11 = new zo0
            r1 = 0
            r11.<init>(r9, r8, r6, r1)
            r0.s = r6
            r0.v = r3
            java.lang.Object r11 = r10.d(r11, r0)
            if (r11 != r7) goto La3
        La2:
            return r7
        La3:
            dm3 r11 = (defpackage.dm3) r11
        La5:
            java.lang.Object r9 = r11.o
            gn4 r9 = (defpackage.gn4) r9
            java.lang.Object r10 = r11.p
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb6
            r2.u(r9)
        Lb6:
            return r9
        Lb7:
            java.lang.String r9 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            defpackage.kp.w(r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep0.h(boolean, ne0):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|73|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0058, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0123 A[Catch: all -> 0x014c, TryCatch #2 {all -> 0x014c, blocks: (B:27:0x0113, B:29:0x0123, B:33:0x0128), top: B:26:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0128 A[Catch: all -> 0x014c, TRY_LEAVE, TryCatch #2 {all -> 0x014c, blocks: (B:27:0x0113, B:29:0x0123, B:33:0x0128), top: B:26:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097 A[Catch: fi0 -> 0x0058, TryCatch #0 {fi0 -> 0x0058, blocks: (B:37:0x0053, B:38:0x00ed, B:41:0x005d, B:42:0x00d2, B:57:0x0072, B:59:0x0097, B:60:0x009d, B:66:0x007c, B:69:0x00c3), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(boolean r11, defpackage.pe0 r12) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep0.i(boolean, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.lang.Object r10, boolean r11, defpackage.pe0 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.cp0
            if (r0 == 0) goto L13
            r0 = r12
            cp0 r0 = (defpackage.cp0) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            cp0 r0 = new cp0
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.s
            int r1 = r0.u
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            cz3 r9 = r0.r
            defpackage.u42.R(r12)
            goto L55
        L27:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            r9 = 0
            return r9
        L2e:
            defpackage.u42.R(r12)
            cz3 r4 = new cz3
            r4.<init>()
            gr4 r12 = r9.j
            java.lang.Object r12 = r12.getValue()
            n71 r12 = (defpackage.n71) r12
            dp0 r3 = new dp0
            r8 = 0
            r5 = r9
            r6 = r10
            r7 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r0.r = r4
            r0.u = r2
            java.lang.Object r9 = r12.b(r3, r0)
            bi0 r10 = defpackage.bi0.o
            if (r9 != r10) goto L54
            return r10
        L54:
            r9 = r4
        L55:
            int r9 = r9.o
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep0.j(java.lang.Object, boolean, pe0):java.lang.Object");
    }
}
