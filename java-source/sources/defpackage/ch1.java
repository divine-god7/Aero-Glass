package defpackage;

import defpackage.e0;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ch1 extends e0.f implements Runnable {
    public bt2 s;

    @Override // defpackage.e0
    public final void m() {
        this.s = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bt2 bt2Var = this.s;
        if (bt2Var != null) {
            w(bt2Var);
        }
    }

    @Override // defpackage.e0
    public final String t() {
        bt2 bt2Var = this.s;
        if (bt2Var == null) {
            return null;
        }
        return "delegate=[" + bt2Var + "]";
    }
}
