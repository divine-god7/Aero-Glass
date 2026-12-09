package defpackage;

import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vi3 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ OverlayService p;
    public final /* synthetic */ xf2 q;
    public final /* synthetic */ int r;

    public /* synthetic */ vi3(OverlayService overlayService, xf2 xf2Var, int i, byte b) {
        this.o = b;
        this.p = overlayService;
        this.q = xf2Var;
        this.r = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.r;
        xf2 xf2Var = this.q;
        OverlayService overlayService = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        aj3 aj3Var = OverlayService.R;
        switch (b) {
            case u42.s /* 0 */:
                overlayService.e(xf2Var, ih1Var, e44.Z(i | 1));
                break;
            case 1:
                overlayService.e(xf2Var, ih1Var, e44.Z(i | 1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                overlayService.c(xf2Var, ih1Var, e44.Z(i | 1));
                break;
            default:
                overlayService.c(xf2Var, ih1Var, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }
}
