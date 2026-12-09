package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rc4 {
    public static final rc4 a = new rc4();
    public static final k44 b;

    static {
        mc2 mc2Var = new mc2();
        mc2Var.a(qc4.class, ns.a);
        mc2Var.a(xc4.class, os.a);
        mc2Var.a(xn0.class, ls.a);
        mc2Var.a(wo.class, ks.a);
        mc2Var.a(l5.class, js.a);
        mc2Var.a(rv3.class, ms.a);
        mc2Var.r = true;
        b = new k44(mc2Var);
    }

    public static wo a(n81 n81Var) {
        n81Var.a();
        Context context = n81Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = String.valueOf(packageInfo.getLongVersionCode());
        n81Var.a();
        String str = n81Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        n81Var.a();
        rv3 b2 = ez5.b(context);
        n81Var.a();
        return new wo(str, new l5(packageName, str2, valueOf, b2, ez5.a(context)));
    }
}
