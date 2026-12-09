package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class js implements ec3 {
    public static final js a = new js();
    public static final c71 b = c71.c("packageName");
    public static final c71 c = c71.c("versionName");
    public static final c71 d = c71.c("appBuildVersion");
    public static final c71 e = c71.c("deviceManufacturer");
    public static final c71 f = c71.c("currentProcessDetails");
    public static final c71 g = c71.c("appProcessDetails");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        l5 l5Var = (l5) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.a(b, l5Var.a);
        fc3Var.a(c, l5Var.b);
        fc3Var.a(d, l5Var.c);
        fc3Var.a(e, Build.MANUFACTURER);
        fc3Var.a(f, l5Var.d);
        fc3Var.a(g, l5Var.e);
    }
}
