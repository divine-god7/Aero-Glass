package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wp5 extends aq5 {
    public static final wp5 b = new wp5(bq5.a);
    public final AtomicReference a;

    public wp5(aq5 aq5Var) {
        this.a = new AtomicReference(aq5Var);
    }

    @Override // defpackage.aq5
    public final void a(String str, Level level, boolean z) {
        ((aq5) this.a.get()).a(str, level, z);
    }

    @Override // defpackage.aq5
    public final jq5 b() {
        return ((aq5) this.a.get()).b();
    }

    @Override // defpackage.aq5
    public final fp6 c() {
        return ((aq5) this.a.get()).c();
    }
}
