package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x4 implements dx0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ u4 b;
    public final /* synthetic */ er2 c;
    public final /* synthetic */ r4 d;

    public x4(Context context, u4 u4Var, er2 er2Var, r4 r4Var) {
        this.a = context;
        this.b = u4Var;
        this.c = er2Var;
        this.d = r4Var;
    }

    @Override // defpackage.dx0
    public final void a() {
        this.a.unregisterReceiver(this.b);
        this.c.f(this.d);
    }
}
