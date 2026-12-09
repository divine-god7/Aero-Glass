package defpackage;

import android.os.Bundle;
import android.os.IInterface;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class kx6 extends vx5 implements IInterface {
    public final n13 d;
    public final ms4 e;
    public final /* synthetic */ u27 f;

    public kx6(u27 u27Var, n13 n13Var, ms4 ms4Var) {
        this.f = u27Var;
        attachInterface(this, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
        this.d = n13Var;
        this.e = ms4Var;
    }

    public void a(Bundle bundle) {
        this.f.a.c(this.e);
        this.d.t("onRequestInfo", new Object[0]);
    }

    public void r(Bundle bundle) {
        this.f.a.c(this.e);
        this.d.t("onCompleteUpdate", new Object[0]);
    }
}
