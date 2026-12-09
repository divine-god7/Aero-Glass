package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wc4 implements ax3 {
    public final /* synthetic */ byte a;
    public final ax3 b;
    public final ax3 c;

    public /* synthetic */ wc4(ax3 ax3Var, ax3 ax3Var2, byte b) {
        this.a = b;
        this.b = ax3Var;
        this.c = ax3Var2;
    }

    @Override // defpackage.cx3
    public final Object get() {
        byte b = this.a;
        ax3 ax3Var = this.c;
        ax3 ax3Var2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return new vc4((ny4) ax3Var2.get(), (b65) ax3Var.get());
            default:
                return new gd4((yd4) ax3Var2.get(), (yd4) ax3Var.get());
        }
    }
}
