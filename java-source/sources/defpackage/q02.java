package defpackage;

import android.content.pm.LauncherApps;
import android.os.UserHandle;
import android.os.UserManager;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q02 extends rq4 implements pg1 {
    public final /* synthetic */ y02 s;
    public final /* synthetic */ String t;
    public final /* synthetic */ List u;
    public final /* synthetic */ long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q02(y02 y02Var, String str, List list, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = y02Var;
        this.t = str;
        this.u = list;
        this.v = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        q02 q02Var = (q02) r((ne0) obj2, (ai0) obj);
        t45 t45Var = t45.a;
        q02Var.t(t45Var);
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new q02(this.s, this.t, this.u, this.v, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        UserHandle userForSerialNumber;
        u42.R(obj);
        k5 k5Var = this.s.d;
        List<String> list = this.u;
        String str = this.t;
        str.getClass();
        LauncherApps launcherApps = (LauncherApps) k5Var.d;
        if (launcherApps.hasShortcutHostPermission() && (userForSerialNumber = ((UserManager) k5Var.e).getUserForSerialNumber(this.v)) != null) {
            try {
                launcherApps.pinShortcuts(str, list, userForSerialNumber);
            } catch (IllegalStateException | SecurityException unused) {
            }
        }
        return t45.a;
    }
}
