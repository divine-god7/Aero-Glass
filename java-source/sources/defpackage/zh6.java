package defpackage;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zh6 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ zh6(ki6 ki6Var, String str, byte b) {
        this.a = b;
        this.b = ki6Var;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        String str = this.c;
        ki6 ki6Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return new rn6(new zh6(ki6Var, str, (byte) 1));
            case 1:
                da6 da6Var = ki6Var.p.q;
                xx6.V(da6Var);
                db6 Y0 = da6Var.Y0(str);
                HashMap hashMap = new HashMap();
                hashMap.put("platform", "android");
                hashMap.put("package_name", str);
                ((ui6) ki6Var.o).r.X();
                hashMap.put("gmp_version", 192000L);
                if (Y0 != null) {
                    String R = Y0.R();
                    if (R != null) {
                        hashMap.put("app_version", R);
                    }
                    hashMap.put("app_version_int", Long.valueOf(Y0.T()));
                    hashMap.put("dynamite_version", Long.valueOf(Y0.b()));
                }
                return hashMap;
            default:
                c23 c23Var = new c23(ki6Var, str);
                lv6 lv6Var = new lv6("internal.remoteConfig", (byte) 0);
                lv6Var.p.put("getValue", new rn6(lv6Var, c23Var));
                return lv6Var;
        }
    }
}
