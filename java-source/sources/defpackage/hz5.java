package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class hz5 {
    public static final ab0 a = new ab0(1072610672, false, new db0((byte) 22));

    public static final void a(et4 et4Var, Context context, boolean z, String str, long j) {
        if (aw4.c(j) || str.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        Context context2 = context;
        List list = (List) y46.a.k(context2);
        if (list.isEmpty()) {
            return;
        }
        h83 h83Var = et4Var.a;
        h83 h83Var2 = et4Var.a;
        tt4 tt4Var = tt4.b;
        h83Var.a(tt4Var);
        int size = list.size();
        int i = 0;
        while (i < size) {
            ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            h83Var2.a(new ot4(new vv3(i), resolveInfo.loadLabel(packageManager).toString(), 0, new gf3(context2, resolveInfo, z, str, j)));
            i++;
            context2 = context;
        }
        h83Var2.a(tt4Var);
    }
}
