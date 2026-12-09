package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c51 implements ax3 {
    public final /* synthetic */ byte a;
    public final mc4 b;

    public /* synthetic */ c51(mc4 mc4Var, byte b) {
        this.a = b;
        this.b = mc4Var;
    }

    @Override // defpackage.cx3
    public final Object get() {
        byte b = this.a;
        mc4 mc4Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return new b51((zw3) mc4Var.b);
            case 1:
                n81 n81Var = (n81) mc4Var.b;
                n81Var.getClass();
                rc4 rc4Var = rc4.a;
                return rc4.a(n81Var);
            default:
                return new yt2((Context) mc4Var.b);
        }
    }
}
