package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k14 extends rq4 implements pg1 {
    public final /* synthetic */ l14 s;
    public final /* synthetic */ xg4 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ n42 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k14(l14 l14Var, xg4 xg4Var, int i, n42 n42Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = l14Var;
        this.t = xg4Var;
        this.u = i;
        this.v = n42Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((k14) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new k14(this.s, this.t, this.u, this.v, ne0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x005b  */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r8) {
        /*
            r7 = this;
            defpackage.u42.R(r8)
            l14 r8 = r7.s
            k5 r0 = r8.p
            int r8 = r8.s
            xg4 r1 = r7.t
            r1.getClass()
            java.lang.Object r2 = r0.d
            android.content.pm.LauncherApps r2 = (android.content.pm.LauncherApps) r2
            boolean r3 = r2.hasShortcutHostPermission()
            r4 = 0
            if (r3 != 0) goto L1b
        L19:
            r0 = r4
            goto L51
        L1b:
            java.lang.Object r0 = r0.e
            android.os.UserManager r0 = (android.os.UserManager) r0
            long r5 = r1.c
            android.os.UserHandle r0 = r0.getUserForSerialNumber(r5)
            if (r0 != 0) goto L28
            goto L19
        L28:
            android.content.pm.LauncherApps$ShortcutQuery r3 = new android.content.pm.LauncherApps$ShortcutQuery
            r3.<init>()
            java.lang.String r5 = r1.a
            android.content.pm.LauncherApps$ShortcutQuery r3 = r3.setPackage(r5)
            java.lang.String r1 = r1.b
            java.util.List r1 = defpackage.w70.Q(r1)
            android.content.pm.LauncherApps$ShortcutQuery r1 = r3.setShortcutIds(r1)
            r3 = 11
            android.content.pm.LauncherApps$ShortcutQuery r1 = r1.setQueryFlags(r3)
            java.util.List r0 = r2.getShortcuts(r1, r0)     // Catch: java.lang.Throwable -> L19
            if (r0 != 0) goto L4b
            s31 r0 = defpackage.s31.o     // Catch: java.lang.Throwable -> L19
        L4b:
            java.lang.Object r0 = defpackage.v70.w0(r0)     // Catch: java.lang.Throwable -> L19
            android.content.pm.ShortcutInfo r0 = (android.content.pm.ShortcutInfo) r0     // Catch: java.lang.Throwable -> L19
        L51:
            if (r0 == 0) goto L58
            android.graphics.drawable.Drawable r8 = r2.getShortcutIconDrawable(r0, r8)     // Catch: java.lang.Throwable -> L58
            goto L59
        L58:
            r8 = r4
        L59:
            if (r8 == 0) goto L6c
            android.graphics.Paint r0 = defpackage.f42.a
            r0 = 8
            int r1 = r7.u
            n42 r7 = r7.v
            android.graphics.Bitmap r7 = defpackage.f42.c(r8, r1, r7, r0)
            z8 r4 = new z8
            r4.<init>(r7)
        L6c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k14.t(java.lang.Object):java.lang.Object");
    }
}
