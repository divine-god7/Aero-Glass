package defpackage;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mt4 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Drawable p;

    public /* synthetic */ mt4(Drawable drawable, byte b) {
        this.o = b;
        this.p = drawable;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Drawable drawable = this.p;
        switch (b) {
            case u42.s /* 0 */:
                long j = ((b80) obj).a;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Number) obj3).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    av6.C.c(drawable, ih1Var, 48);
                    break;
                }
            default:
                long j2 = ((b80) obj).a;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Number) obj3).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    av6.C.c(drawable, ih1Var2, 48);
                    break;
                }
        }
        return t45Var;
    }
}
