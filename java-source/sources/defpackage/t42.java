package defpackage;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t42 implements ComponentCallbacks {
    public final /* synthetic */ kn4 o;

    public t42(kn4 kn4Var) {
        this.o = kn4Var;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.o.k(null, Boolean.valueOf((configuration.uiMode & 48) == 32));
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
