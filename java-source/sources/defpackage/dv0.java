package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dv0 implements ComponentCallbacks2 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ dv0(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        byte b = this.o;
        configuration.getClass();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        switch (this.o) {
            case u42.s /* 0 */:
                ((fv0) this.p).c = null;
                break;
            default:
                ((bg1) this.p).k(b43.p);
                break;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        b43 b43Var = null;
        switch (this.o) {
            case u42.s /* 0 */:
                if (i >= 40) {
                    ((fv0) this.p).c = null;
                    break;
                }
                break;
            default:
                if (i >= 40) {
                    b43Var = b43.p;
                } else if (i != 20 && i >= 10) {
                    b43Var = b43.o;
                }
                if (b43Var != null) {
                    ((bg1) this.p).k(b43Var);
                    break;
                }
                break;
        }
    }
}
