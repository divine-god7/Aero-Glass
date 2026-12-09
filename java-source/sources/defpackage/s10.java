package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s10 {
    public static final Set h = aq.E0(new String[]{"iconPack", "spotlightPins"});
    public final Context a;
    public final x10 b;
    public final gk2 c;
    public final gx2 d;
    public final xb3 e;
    public final fv0 f;
    public final la5 g;

    public s10(Context context, x10 x10Var, gk2 gk2Var, gx2 gx2Var, xb3 xb3Var, fv0 fv0Var, la5 la5Var) {
        x10Var.getClass();
        gk2Var.getClass();
        gx2Var.getClass();
        xb3Var.getClass();
        fv0Var.getClass();
        la5Var.getClass();
        this.a = context;
        this.b = x10Var;
        this.c = gk2Var;
        this.d = gx2Var;
        this.e = xb3Var;
        this.f = fv0Var;
        this.g = la5Var;
    }

    public static final boolean c(s10 s10Var, String str) {
        return o35.y(s10Var.a, str) == 0;
    }

    public final List a(xf2 xf2Var) {
        lj1 R = kp0.R(this.a, xf2Var.b, xf2Var.a);
        return w70.R("Drawn as " + n63.O(R), String.valueOf(R));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.pe0 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.l10
            if (r0 == 0) goto L13
            r0 = r5
            l10 r0 = (defpackage.l10) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            l10 r0 = new l10
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.r
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.u42.R(r5)
            goto L3e
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.u42.R(r5)
            gk2 r5 = r4.c
            ha1 r5 = r5.b
            r0.t = r2
            java.lang.Object r5 = defpackage.e44.A(r5, r0)
            bi0 r0 = defpackage.bi0.o
            if (r5 != r0) goto L3e
            return r0
        L3e:
            xf2 r5 = (defpackage.xf2) r5
            boolean r0 = r5.i0
            boolean r5 = r5.j0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "On "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", offered "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            gx2 r4 = r4.d
            ay3 r0 = r4.q
            in4 r0 = r0.o
            java.lang.Object r0 = r0.getValue()
            lw2 r0 = (defpackage.lw2) r0
            if (r0 == 0) goto L78
            java.lang.String r0 = r0.name()
            if (r0 == 0) goto L78
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            r0.getClass()
            goto L7a
        L78:
            java.lang.String r0 = "not since the launcher started"
        L7a:
            java.lang.String r1 = "Last time it was put up: "
            java.lang.String r0 = r1.concat(r0)
            ay3 r4 = r4.o
            in4 r4 = r4.o
            java.lang.Object r4 = r4.getValue()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unlocked through "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = " times since the launcher started"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String[] r4 = new java.lang.String[]{r5, r0, r4}
            java.util.List r4 = defpackage.w70.R(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s10.b(pe0):java.lang.Object");
    }

    public final void d(me0 me0Var) {
        me0Var.getClass();
        x10 x10Var = this.b;
        if (x10Var.c()) {
            ne0 ne0Var = null;
            byte b = 0;
            x10Var.b("Launcher settings", new p10(this, ne0Var, b));
            x10Var.b("Permissions and roles", new q10(this, ne0Var, b));
            byte b2 = 1;
            x10Var.b("Lock Screen", new p10(this, ne0Var, b2));
            x10Var.b("Notifications", new q10(this, ne0Var, b2));
            x10Var.b("Glass", new qc(this, null));
            x10Var.b("Depth effect", new q10(this, ne0Var, (byte) 2));
            x10Var.b("Wallpaper", new q10(this, ne0Var, (byte) 3));
            x10Var.b("Window blur (the volume panel over other apps)", new r10(1, null));
            kp0.M(me0Var, null, new n10(this, ne0Var, b), 3);
            kp0.M(me0Var, null, new n10(this, ne0Var, b2), 3);
            o35.V(this.a, new o10(me0Var, this), new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"), null, 4);
        }
    }
}
