package defpackage;

import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dj3 implements dx0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ OverlayService b;

    public /* synthetic */ dj3(OverlayService overlayService, byte b) {
        this.a = b;
        this.b = overlayService;
    }

    @Override // defpackage.dx0
    public final void a() {
        byte b = this.a;
        OverlayService overlayService = this.b;
        switch (b) {
            case u42.s /* 0 */:
                hj3 hj3Var = overlayService.N;
                if (hj3Var != null) {
                    hj3Var.g(false);
                }
                overlayService.Q.setValue(Boolean.FALSE);
                break;
            default:
                hj3 hj3Var2 = overlayService.O;
                if (hj3Var2 != null) {
                    hj3Var2.a(0);
                }
                hj3 hj3Var3 = overlayService.O;
                if (hj3Var3 != null) {
                    hj3Var3.e(false);
                }
                overlayService.g().c(w85.r);
                break;
        }
    }
}
