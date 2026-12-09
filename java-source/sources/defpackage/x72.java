package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class x72 extends f53 implements l25 {
    public de5 C;
    public de5 D;

    public x72() {
        o91 o91Var = n63.g;
        this.C = o91Var;
        this.D = o91Var;
    }

    @Override // defpackage.f53
    public void W0() {
        im4.e(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new w72(this, (byte) 1));
        f1();
    }

    @Override // defpackage.f53
    public void X0() {
        this.D = this.C;
        im4.g(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new w72(this, (byte) 0));
    }

    @Override // defpackage.f53
    public final void Y0() {
        this.C = n63.g;
    }

    public void f1() {
        this.D = e1(this.C);
        im4.g(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new w72(this, (byte) 0));
    }

    @Override // defpackage.l25
    public final Object r() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }

    public de5 e1(de5 de5Var) {
        return de5Var;
    }
}
