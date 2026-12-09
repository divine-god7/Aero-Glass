package defpackage;

import android.os.CancellationSignal;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pb0 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pb0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                ((zm4) obj).e(null);
                break;
            default:
                tu4 tu4Var = (tu4) obj;
                if (tu4Var != null) {
                    vp2 vp2Var = tu4Var.d;
                    if (vp2Var != null) {
                        vp2Var.e(aw4.b);
                    }
                    vp2 vp2Var2 = tu4Var.d;
                    if (vp2Var2 != null) {
                        vp2Var2.f(aw4.b);
                        break;
                    }
                }
                break;
        }
    }
}
