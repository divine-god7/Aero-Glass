package defpackage;

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class og4 {
    public final gd4 a;
    public final vc4 b;
    public final uc4 c;
    public final ny4 d;
    public final eo0 e;
    public final qv3 f;
    public final rh0 g;
    public kc4 h;
    public boolean i;
    public boolean j;
    public String k;

    public og4(gd4 gd4Var, vc4 vc4Var, uc4 uc4Var, ny4 ny4Var, eo0 eo0Var, qv3 qv3Var, rh0 rh0Var) {
        gd4Var.getClass();
        vc4Var.getClass();
        uc4Var.getClass();
        ny4Var.getClass();
        eo0Var.getClass();
        qv3Var.getClass();
        rh0Var.getClass();
        this.a = gd4Var;
        this.b = vc4Var;
        this.c = uc4Var;
        this.d = ny4Var;
        this.e = eo0Var;
        this.f = qv3Var;
        this.g = rh0Var;
        this.k = "";
        kp0.M(n63.c(rh0Var), null, new kg4(this, null, (byte) 0), 3);
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        kp0.M(n63.c(this.g), null, new kg4(this, null, (byte) 1), 3);
    }

    public final void b() {
        this.i = true;
        kc4 kc4Var = this.h;
        if (kc4Var == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        ne0 ne0Var = null;
        if (kc4Var == null) {
            x92.g0("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(kc4Var) || c(kc4Var)) {
            kp0.M(n63.c(this.g), null, new x7(this, kc4Var, ne0Var, (byte) 11), 3);
        }
    }

    public final boolean c(kc4 kc4Var) {
        Map map = kc4Var.c;
        boolean z = true;
        qv3 qv3Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + qv3Var.a());
            return true;
        }
        qv3Var.getClass();
        ov3 ov3Var = (ov3) map.get(qv3Var.a());
        if (ov3Var != null && ov3Var.a == qv3Var.c && x92.j(ov3Var.b, qv3Var.b())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + qv3Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (defpackage.q11.d(r8) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (defpackage.q11.d(r8) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(defpackage.kc4 r11) {
        /*
            r10 = this;
            ky4 r0 = r11.b
            pc4 r11 = r11.a
            java.lang.String r1 = "Session "
            java.lang.String r2 = "FirebaseSessions"
            r3 = 0
            if (r0 == 0) goto L77
            ny4 r4 = r10.d
            r4.getClass()
            ky4 r4 = defpackage.ny4.a()
            g70 r5 = defpackage.q11.p
            long r4 = r4.a
            long r6 = r0.a
            long r4 = r4 - r6
            s11 r0 = defpackage.s11.MILLISECONDS
            long r4 = defpackage.u42.U(r4, r0)
            gd4 r10 = r10.a
            yd4 r0 = r10.a
            q11 r0 = r0.d()
            r6 = 0
            if (r0 == 0) goto L3a
            long r8 = r0.o
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 <= 0) goto L3a
            boolean r0 = defpackage.q11.d(r8)
            if (r0 != 0) goto L3a
            goto L57
        L3a:
            yd4 r10 = r10.b
            q11 r10 = r10.d()
            if (r10 == 0) goto L4f
            long r8 = r10.o
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 <= 0) goto L4f
            boolean r10 = defpackage.q11.d(r8)
            if (r10 != 0) goto L4f
            goto L57
        L4f:
            r10 = 30
            s11 r0 = defpackage.s11.MINUTES
            long r8 = defpackage.u42.T(r10, r0)
        L57:
            int r10 = defpackage.q11.c(r4, r8)
            if (r10 <= 0) goto L5e
            r3 = 1
        L5e:
            if (r3 == 0) goto L76
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r1)
            java.lang.String r11 = r11.a
            r10.append(r11)
            java.lang.String r11 = " is expired"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.util.Log.d(r2, r10)
        L76:
            return r3
        L77:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r1)
            java.lang.String r11 = r11.a
            r10.append(r11)
            java.lang.String r11 = " has not backgrounded yet"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.util.Log.d(r2, r10)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og4.d(kc4):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r6, defpackage.lg4 r7, defpackage.ne0 r8) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og4.e(java.lang.String, lg4, ne0):java.lang.Object");
    }
}
