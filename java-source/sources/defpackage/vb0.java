package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vb0 implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ wb0 o;

    public vb0(wb0 wb0Var) {
        this.o = wb0Var;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.o.f(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        wb0 wb0Var = this.o;
        wb0Var.g.a.clear();
        w14 w14Var = wb0Var.h;
        synchronized (w14Var) {
            w14Var.a.c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        wb0 wb0Var = this.o;
        wb0Var.g.a.clear();
        w14 w14Var = wb0Var.h;
        synchronized (w14Var) {
            w14Var.a.c();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.o.t.c.setValue(Boolean.valueOf(z));
    }
}
