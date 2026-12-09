package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c91 implements ax3 {
    public final /* synthetic */ byte a = 1;
    public final ax3 b;
    public final ax3 c;
    public final ax3 d;

    public c91(ax3 ax3Var, ax3 ax3Var2, ax3 ax3Var3) {
        this.b = ax3Var;
        this.c = ax3Var2;
        this.d = ax3Var3;
    }

    @Override // defpackage.cx3
    public final Object get() {
        byte b = this.a;
        ax3 ax3Var = this.d;
        ax3 ax3Var2 = this.c;
        ax3 ax3Var3 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Context context = (Context) ((mc4) ax3Var).b;
                rh0 rh0Var = (rh0) ax3Var3.get();
                lc4 lc4Var = (lc4) ax3Var2.get();
                context.getClass();
                rh0Var.getClass();
                lc4Var.getClass();
                return av1.u(lc4Var, new tz5(new w(lc4Var, (byte) 25), (byte) 10), n63.c(rh0Var), new bo0(context, (byte) 3));
            default:
                return new ud4((rh0) ax3Var3.get(), (ny4) ax3Var2.get(), (eo0) ax3Var.get());
        }
    }

    public c91(mc4 mc4Var, ax3 ax3Var, ax3 ax3Var2) {
        this.d = mc4Var;
        this.b = ax3Var;
        this.c = ax3Var2;
    }
}
