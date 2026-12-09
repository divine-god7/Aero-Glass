package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j51 implements dx3 {
    public final /* synthetic */ byte a;
    public final dx3 b;

    public /* synthetic */ j51(dx3 dx3Var, byte b) {
        this.a = b;
        this.b = dx3Var;
    }

    @Override // defpackage.cx3
    public final Object get() {
        byte b = this.a;
        dx3 dx3Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                String packageName = ((Context) dx3Var.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                kp.t("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new b74(Integer.valueOf(b74.r).intValue(), (Context) dx3Var.get(), "com.google.android.datatransport.events");
        }
    }
}
