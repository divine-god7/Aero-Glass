package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b91 implements ax3 {
    public final /* synthetic */ byte a;
    public final mc4 b;
    public final ax3 c;

    public b91(ax3 ax3Var, mc4 mc4Var) {
        this.a = (byte) 2;
        this.c = ax3Var;
        this.b = mc4Var;
    }

    @Override // defpackage.cx3
    public final Object get() {
        byte b = this.a;
        mc4 mc4Var = this.b;
        ax3 ax3Var = this.c;
        switch (b) {
            case u42.s /* 0 */:
                Context context = (Context) mc4Var.b;
                rh0 rh0Var = (rh0) ax3Var.get();
                context.getClass();
                rh0Var.getClass();
                return av1.u(y57.x, new tz5(new b71((byte) 1), (byte) 10), n63.c(rh0Var), new bo0(context, (byte) 2));
            case 1:
                return new qv3((Context) mc4Var.b, (b65) ax3Var.get());
            default:
                return new p04((wo) ax3Var.get(), (rh0) mc4Var.b);
        }
    }

    public /* synthetic */ b91(mc4 mc4Var, ax3 ax3Var, byte b) {
        this.a = b;
        this.b = mc4Var;
        this.c = ax3Var;
    }
}
