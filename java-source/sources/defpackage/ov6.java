package defpackage;

import android.os.RemoteException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ov6 extends pv6 {
    public final /* synthetic */ ms4 p;
    public final /* synthetic */ String q;
    public final /* synthetic */ u27 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov6(ms4 ms4Var, ms4 ms4Var2, String str, u27 u27Var) {
        super(ms4Var);
        this.r = u27Var;
        this.p = ms4Var2;
        this.q = str;
    }

    @Override // defpackage.pv6
    public final void a() {
        ms4 ms4Var = this.p;
        u27 u27Var = this.r;
        try {
            u27Var.a.m.B(u27Var.b, u27.b(), new qz6(u27Var, new n13("OnCompleteUpdateCallback"), ms4Var));
        } catch (RemoteException e) {
            u27.e.s(e, "completeUpdate(%s)", this.q);
            ms4Var.a(new RuntimeException(e));
        }
    }
}
