package defpackage;

import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yi3 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ lg1 r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean t;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yi3(z8 z8Var, boolean z, boolean z2, zf1 zf1Var, int i) {
        this.o = (byte) 3;
        this.p = z8Var;
        this.q = z;
        this.t = z2;
        this.r = zf1Var;
        this.s = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        byte b2 = this.s;
        lg1 lg1Var = this.r;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                aj3 aj3Var = OverlayService.R;
                int Z = e44.Z(b2 | 1);
                ((OverlayService) obj3).a(this.q, (ab0) lg1Var, (ih1) obj, Z, this.t ? 1 : 0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                aj3 aj3Var2 = OverlayService.R;
                int Z2 = e44.Z(b2 | 1);
                ((OverlayService) obj3).a(this.q, (ab0) lg1Var, (ih1) obj, Z2, this.t ? 1 : 0);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                aj3 aj3Var3 = OverlayService.R;
                int Z3 = e44.Z(b2 | 1);
                ((OverlayService) obj3).a(this.q, (ab0) lg1Var, (ih1) obj, Z3, this.t ? 1 : 0);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z4 = e44.Z(b2 | 1);
                da5.e((z8) obj3, this.q, this.t, (zf1) lg1Var, (ih1) obj, Z4);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yi3(OverlayService overlayService, boolean z, ab0 ab0Var, int i, int i2, byte b) {
        this.o = b;
        this.p = overlayService;
        this.q = z;
        this.r = ab0Var;
        this.s = i;
        this.t = i2;
    }
}
