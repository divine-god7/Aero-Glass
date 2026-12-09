package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.UserHandle;
import android.os.UserManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class k5 {
    public final Object a;
    public Object b;
    public final Object c;
    public Object d;
    public Object e;

    public k5(Context context, le2 le2Var, jf2 jf2Var, io3 io3Var) {
        le2Var.getClass();
        jf2Var.getClass();
        io3Var.getClass();
        this.a = le2Var;
        this.b = jf2Var;
        this.c = io3Var;
        Object systemService = context.getSystemService((Class<Object>) LauncherApps.class);
        if (systemService == null) {
            kp.w("Required value was null.");
            throw null;
        }
        this.d = (LauncherApps) systemService;
        Object systemService2 = context.getSystemService((Class<Object>) UserManager.class);
        if (systemService2 != null) {
            this.e = (UserManager) systemService2;
        } else {
            kp.w("Required value was null.");
            throw null;
        }
    }

    public y30 a(bw bwVar, zf1 zf1Var) {
        int i;
        int i2;
        int i3;
        cz3 cz3Var = new cz3();
        cz3Var.o = -1;
        synchronized (this.a) {
            Throwable th = (Throwable) this.b;
            if (th != null) {
                bwVar.b(th);
                return y57.q;
            }
            mq mqVar = (mq) this.c;
            do {
                i = mqVar.get();
                i2 = i + 1;
            } while (!mqVar.compareAndSet(i, i2));
            boolean z = (134217727 & i2) == 1;
            cz3Var.o = (i2 >>> 27) & 15;
            ((h83) this.d).a(bwVar);
            if (z) {
                try {
                    zf1Var.a();
                } catch (Throwable th2) {
                    synchronized (this.a) {
                        try {
                            if (((Throwable) this.b) == null) {
                                this.b = th2;
                                h83 h83Var = (h83) this.d;
                                Object[] objArr = h83Var.a;
                                int i4 = h83Var.b;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    ((bw) objArr[i5]).b(th2);
                                }
                                ((h83) this.d).d();
                                mq mqVar2 = (mq) this.c;
                                do {
                                    i3 = mqVar2.get();
                                } while (!mqVar2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            return new q72(new c((Object) bwVar, (Object) this, (Object) cz3Var, (byte) 7));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(defpackage.pe0 r10) {
        /*
            Method dump skipped, instructions count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k5.b(pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        if (r13 == r4) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(android.net.Uri r12, defpackage.pe0 r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.cf2
            if (r0 == 0) goto L13
            r0 = r13
            cf2 r0 = (defpackage.cf2) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            cf2 r0 = new cf2
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.s
            int r1 = r0.u
            r2 = 2
            r3 = 1
            bi0 r4 = defpackage.bi0.o
            if (r1 == 0) goto L38
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.u42.R(r13)
            return r13
        L2a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r11)
            r11 = 0
            return r11
        L31:
            android.net.Uri r12 = r0.r
            defpackage.u42.R(r13)
        L36:
            r8 = r12
            goto L46
        L38:
            defpackage.u42.R(r13)
            r0.r = r12
            r0.u = r3
            java.lang.Object r13 = r11.b(r0)
            if (r13 != r4) goto L36
            goto L64
        L46:
            r6 = r13
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L4e
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        L4e:
            java.lang.Object r12 = r11.e
            th0 r12 = (defpackage.th0) r12
            ib r5 = new ib
            r10 = 5
            r9 = 0
            r7 = r11
            r5.<init>(r6, r7, r8, r9, r10)
            r0.r = r9
            r0.u = r2
            java.lang.Object r11 = defpackage.kp0.Z(r12, r5, r0)
            if (r11 != r4) goto L65
        L64:
            return r4
        L65:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k5.c(android.net.Uri, pe0):java.lang.Object");
    }

    public void d(bg1 bg1Var) {
        int i;
        synchronized (this.a) {
            try {
                h83 h83Var = (h83) this.d;
                this.d = (h83) this.e;
                this.e = h83Var;
                mq mqVar = (mq) this.c;
                do {
                    i = mqVar.get();
                } while (!mqVar.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
                int i2 = h83Var.b;
                for (int i3 = 0; i3 < i2; i3++) {
                    bg1Var.k(h83Var.g(i3));
                }
                h83Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x029f, code lost:
    
        if (r1 == r12) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0267, code lost:
    
        if (r1 == r12) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x024f, code lost:
    
        if (r3.o(r1, r4) != r12) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a7, code lost:
    
        if (r1 == r12) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(java.lang.String r101, defpackage.pe0 r102) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k5.e(java.lang.String, pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        if (r9 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(android.net.Uri r8, defpackage.pe0 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.ef2
            if (r0 == 0) goto L13
            r0 = r9
            ef2 r0 = (defpackage.ef2) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            ef2 r0 = new ef2
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.r
            int r1 = r0.t
            r2 = 2
            r3 = 1
            r4 = 0
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.u42.R(r9)
            return r9
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r4
        L31:
            defpackage.u42.R(r9)
            goto L4c
        L35:
            defpackage.u42.R(r9)
            java.lang.Object r9 = r7.e
            th0 r9 = (defpackage.th0) r9
            hm r1 = new hm
            r6 = 11
            r1.<init>(r7, r8, r4, r6)
            r0.t = r3
            java.lang.Object r9 = defpackage.kp0.Z(r9, r1, r0)
            if (r9 != r5) goto L4c
            goto L58
        L4c:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L5a
            r0.t = r2
            java.lang.Object r7 = r7.e(r9, r0)
            if (r7 != r5) goto L59
        L58:
            return r5
        L59:
            return r7
        L5a:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k5.f(android.net.Uri, pe0):java.lang.Object");
    }

    public me2 g(uk ukVar, Rect rect, Bundle bundle) {
        ukVar.getClass();
        io3 io3Var = (io3) this.c;
        pg1 a = io3Var.a();
        if (a == null || !io3Var.b(ukVar)) {
            return i(ukVar, rect, bundle);
        }
        ((el) a).f(ukVar, new j5(this, ukVar, rect, bundle, (byte) 0));
        return me2.r;
    }

    public me2 h(sn snVar, Rect rect, Bundle bundle) {
        UserHandle userForSerialNumber;
        me2 me2Var = me2.q;
        me2 me2Var2 = me2.o;
        me2 me2Var3 = me2.p;
        try {
            userForSerialNumber = ((UserManager) this.e).getUserForSerialNumber(snVar.a().c);
        } catch (ActivityNotFoundException | IllegalStateException unused) {
            me2Var = me2Var3;
        } catch (ClassCastException | SecurityException unused2) {
        }
        if (userForSerialNumber == null) {
            return me2Var3;
        }
        ((LauncherApps) this.d).startShortcut(snVar.a().a, snVar.b(), rect, bundle, userForSerialNumber);
        me2Var = me2Var2;
        if (me2Var == me2Var2) {
            ((le2) this.a).a(v46.a(snVar.a().c, snVar.a().a, snVar.b()));
        }
        return me2Var;
    }

    public me2 i(uk ukVar, Rect rect, Bundle bundle) {
        UserHandle userForSerialNumber;
        me2 me2Var = me2.q;
        me2 me2Var2 = me2.o;
        me2 me2Var3 = me2.p;
        jf2 jf2Var = (jf2) this.b;
        try {
            userForSerialNumber = ((UserManager) this.e).getUserForSerialNumber(ukVar.c);
        } catch (ActivityNotFoundException | IllegalStateException unused) {
            me2Var = me2Var3;
        } catch (ClassCastException | SecurityException unused2) {
        }
        if (userForSerialNumber == null) {
            return me2Var3;
        }
        if (jf2Var.a(ukVar)) {
            jf2Var.b();
        } else {
            ((LauncherApps) this.d).startMainActivity(new ComponentName(ukVar.a, ukVar.b), userForSerialNumber, rect, bundle);
        }
        me2Var = me2Var2;
        if (me2Var == me2Var2) {
            ((le2) this.a).a(z36.a(ukVar));
        }
        return me2Var;
    }

    public me2 j(uk ukVar, Rect rect) {
        me2 me2Var = me2.q;
        me2 me2Var2 = me2.p;
        ukVar.getClass();
        try {
            UserHandle userForSerialNumber = ((UserManager) this.e).getUserForSerialNumber(ukVar.c);
            if (userForSerialNumber == null) {
                return me2Var2;
            }
            ((LauncherApps) this.d).startAppDetailsActivity(new ComponentName(ukVar.a, ukVar.b), userForSerialNumber, rect, null);
            return me2.o;
        } catch (ActivityNotFoundException | IllegalStateException unused) {
            return me2Var2;
        } catch (ClassCastException | SecurityException unused2) {
            return me2Var;
        }
    }

    public void k(Object obj, String str) {
        str.getClass();
        ((LinkedHashMap) this.a).put(str, obj);
        kn4 kn4Var = (kn4) ((LinkedHashMap) this.c).get(str);
        if (kn4Var != null) {
            kn4Var.j(obj);
        }
        kn4 kn4Var2 = (kn4) ((LinkedHashMap) this.d).get(str);
        if (kn4Var2 != null) {
            kn4Var2.j(obj);
        }
    }

    public List l(uk ukVar) {
        UserHandle userForSerialNumber;
        ukVar.getClass();
        String str = ukVar.a;
        LauncherApps launcherApps = (LauncherApps) this.d;
        boolean hasShortcutHostPermission = launcherApps.hasShortcutHostPermission();
        List<ShortcutInfo> list = s31.o;
        if (hasShortcutHostPermission && (userForSerialNumber = ((UserManager) this.e).getUserForSerialNumber(ukVar.c)) != null) {
            try {
                List<ShortcutInfo> shortcuts = launcherApps.getShortcuts(new LauncherApps.ShortcutQuery().setPackage(str).setActivity(new ComponentName(str, ukVar.b)).setQueryFlags(9), userForSerialNumber);
                if (shortcuts == null) {
                    shortcuts = list;
                }
                list = v70.J0(shortcuts, new cd1((byte) 5));
            } catch (IllegalStateException | SecurityException unused) {
            }
        }
        return gn6.e(ukVar, list);
    }

    public Intent m(uk ukVar) {
        ukVar.getClass();
        Intent addFlags = new Intent("android.intent.action.DELETE", Uri.fromParts("package", ukVar.a, null)).putExtra("android.intent.extra.USER", ((UserManager) this.e).getUserForSerialNumber(ukVar.c)).addFlags(268435456);
        addFlags.getClass();
        return addFlags;
    }

    public k5(Map map) {
        map.getClass();
        this.a = new LinkedHashMap(map);
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new ea0(this, (byte) 2);
    }

    public k5() {
        this.a = new Object();
        this.c = new mq(0);
        this.d = new h83();
        this.e = new h83();
    }

    public k5(y02 y02Var, gk2 gk2Var, la5 la5Var, Context context, th0 th0Var) {
        y02Var.getClass();
        gk2Var.getClass();
        la5Var.getClass();
        this.a = y02Var;
        this.b = gk2Var;
        this.c = la5Var;
        this.d = context;
        this.e = th0Var;
    }
}
