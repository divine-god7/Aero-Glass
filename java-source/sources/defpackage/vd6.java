package defpackage;

import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vd6 extends e86 {
    public jn5 q;
    public boolean r;
    public final zd6 s;
    public final kc6 t;
    public final fc6 u;

    public vd6(ui6 ui6Var) {
        super(ui6Var);
        this.r = true;
        this.s = new zd6(ui6Var);
        this.t = new kc6(ui6Var);
        this.u = new fc6(ui6Var);
    }

    @Override // defpackage.e86
    public final boolean U() {
        return false;
    }

    public final void V() {
        G();
        if (this.q == null) {
            this.q = new jn5(Looper.getMainLooper(), (byte) 2);
        }
    }
}
