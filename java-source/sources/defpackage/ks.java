package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ks implements ec3 {
    public static final ks a = new ks();
    public static final c71 b = c71.c("appId");
    public static final c71 c = c71.c("deviceModel");
    public static final c71 d = c71.c("sessionSdkVersion");
    public static final c71 e = c71.c("osVersion");
    public static final c71 f = c71.c("logEnvironment");
    public static final c71 g = c71.c("androidAppInfo");

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        wo woVar = (wo) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.a(b, woVar.a);
        fc3Var.a(c, Build.MODEL);
        fc3Var.a(d, "4.0.1");
        fc3Var.a(e, Build.VERSION.RELEASE);
        fc3Var.a(f, uz2.p);
        fc3Var.a(g, woVar.b);
    }
}
