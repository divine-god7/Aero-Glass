package defpackage;

import com.siddastic.launcher.LauncherApplication;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xe2 extends c0 implements uh0 {
    public final /* synthetic */ LauncherApplication p;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public xe2(com.siddastic.launcher.LauncherApplication r2) {
        /*
            r1 = this;
            g70 r0 = defpackage.g70.E
            r1.p = r2
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe2.<init>(com.siddastic.launcher.LauncherApplication):void");
    }

    @Override // defpackage.uh0
    public final void r(rh0 rh0Var, Throwable th) {
        LauncherApplication launcherApplication = this.p;
        x10 x10Var = launcherApplication.B;
        if (x10Var == null) {
            x92.g0("bugReports");
            throw null;
        }
        if (x10Var.c()) {
            x10 x10Var2 = launcherApplication.B;
            if (x10Var2 != null) {
                x10Var2.d("Process work stopped", th);
            } else {
                x92.g0("bugReports");
                throw null;
            }
        }
    }
}
