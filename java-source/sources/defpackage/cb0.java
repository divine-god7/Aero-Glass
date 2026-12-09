package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cb0 implements sg1 {
    public final /* synthetic */ byte o;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sg1
    public final Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i;
        int i2;
        int i3;
        byte b = this.o;
        boolean z = false;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ut4 ut4Var = (ut4) obj;
                ht4 ht4Var = (ht4) obj2;
                zf1 zf1Var = (zf1) obj3;
                ih1 ih1Var = (ih1) obj4;
                int intValue = ((Integer) obj5).intValue();
                if ((intValue & 6) == 0) {
                    i = ((intValue & 8) == 0 ? ih1Var.f(ut4Var) : ih1Var.h(ut4Var) ? 4 : 2) | intValue;
                } else {
                    i = intValue;
                }
                if ((intValue & 48) == 0) {
                    i |= (intValue & 64) == 0 ? ih1Var.f(ht4Var) : ih1Var.h(ht4Var) ? 32 : 16;
                }
                if ((intValue & 384) == 0) {
                    i |= ih1Var.h(zf1Var) ? 256 : 128;
                }
                if (!ih1Var.U(i & 1, (i & 1171) != 1170)) {
                    ih1Var.X();
                    break;
                } else {
                    vq0.c(ut4Var, ht4Var, zf1Var, ih1Var, i & 1022);
                    break;
                }
            case 1:
                ut4 ut4Var2 = (ut4) obj;
                ht4 ht4Var2 = (ht4) obj2;
                zf1 zf1Var2 = (zf1) obj3;
                ih1 ih1Var2 = (ih1) obj4;
                int intValue2 = ((Integer) obj5).intValue();
                if ((intValue2 & 6) == 0) {
                    i2 = ((intValue2 & 8) == 0 ? ih1Var2.f(ut4Var2) : ih1Var2.h(ut4Var2) ? 4 : 2) | intValue2;
                } else {
                    i2 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i2 |= (intValue2 & 64) == 0 ? ih1Var2.f(ht4Var2) : ih1Var2.h(ht4Var2) ? 32 : 16;
                }
                if ((intValue2 & 384) == 0) {
                    i2 |= ih1Var2.h(zf1Var2) ? 256 : 128;
                }
                if (!ih1Var2.U(i2 & 1, (i2 & 1171) != 1170)) {
                    ih1Var2.X();
                    break;
                } else {
                    vq0.c(ut4Var2, ht4Var2, zf1Var2, ih1Var2, i2 & 1022);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                si1 si1Var = (si1) obj;
                zf1 zf1Var3 = (zf1) obj2;
                zf1 zf1Var4 = (zf1) obj3;
                ih1 ih1Var3 = (ih1) obj4;
                int intValue3 = ((Integer) obj5).intValue();
                si1Var.getClass();
                zf1Var3.getClass();
                zf1Var4.getClass();
                if ((intValue3 & 6) == 0) {
                    i3 = (ih1Var3.f(si1Var) ? 4 : 2) | intValue3;
                } else {
                    i3 = intValue3;
                }
                if ((intValue3 & 48) == 0) {
                    i3 |= ih1Var3.h(zf1Var3) ? 32 : 16;
                }
                if ((intValue3 & 384) == 0) {
                    i3 |= ih1Var3.h(zf1Var4) ? 256 : 128;
                }
                if (!ih1Var3.U(i3 & 1, (i3 & 1171) != 1170)) {
                    ih1Var3.X();
                    break;
                } else {
                    cg0.e(new kg0(null, 0 == true ? 1 : 0, z, 31), si1Var, null, new te0(zf1Var4, 0 == true ? 1 : 0, 3967), null, null, false, zf1Var3, ih1Var3, ((i3 << 3) & 112) | 6 | ((i3 << 21) & 234881024), 244);
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                long j = ((aw4) obj5).a;
                String obj6 = ((CharSequence) obj4).subSequence(aw4.f(j), aw4.e(j)).toString();
                Intent putExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", booleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = putExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", obj6);
                ((Context) obj).startActivity(className);
                break;
        }
        return t45Var;
    }
}
