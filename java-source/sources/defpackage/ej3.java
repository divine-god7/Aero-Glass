package defpackage;

import android.os.SystemClock;
import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ej3 implements dx0 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ bj3 b;
    public final /* synthetic */ OverlayService c;
    public final /* synthetic */ w83 d;

    public ej3(boolean z, bj3 bj3Var, OverlayService overlayService, w83 w83Var) {
        this.a = z;
        this.b = bj3Var;
        this.c = overlayService;
        this.d = w83Var;
    }

    @Override // defpackage.dx0
    public final void a() {
        if (this.a) {
            rp rpVar = gm3.a;
            boolean z = this.b.a;
            Object obj = gm3.b;
            w83 w83Var = this.d;
            aj3 aj3Var = OverlayService.R;
            boolean booleanValue = ((Boolean) w83Var.getValue()).booleanValue();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            String str = z ? "frosted" : "solid";
            if (obj == null) {
                obj = "not heard";
            }
            String str2 = "Volume panel over an app at " + elapsedRealtime + "ms: " + str + " (window blur " + obj + ", Reduce Transparency " + booleanValue + ")";
            rp rpVar2 = gm3.a;
            synchronized (rpVar2) {
                rpVar2.addLast(str2);
                while (true) {
                    rp rpVar3 = gm3.a;
                    if (rpVar3.q <= 10) {
                        break;
                    } else {
                        rpVar3.removeFirst();
                    }
                }
            }
            if (this.c.f().c()) {
                this.c.f().d(str2, null);
            }
        }
    }
}
