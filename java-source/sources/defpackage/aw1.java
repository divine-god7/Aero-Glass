package defpackage;

import com.siddastic.launcher.HomeActivity;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class aw1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ HomeActivity p;

    public /* synthetic */ aw1(HomeActivity homeActivity, byte b) {
        this.o = b;
        this.p = homeActivity;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        HomeActivity homeActivity = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int intValue = ((Integer) obj).intValue();
                int i = HomeActivity.J0;
                homeActivity.B().m(homeActivity, intValue, 4272);
                return t45.a;
            case 1:
                float floatValue = ((Float) obj).floatValue();
                int i2 = HomeActivity.J0;
                homeActivity.x().l = floatValue;
                return t45.a;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                int i3 = HomeActivity.J0;
                xk.f(homeActivity, (String) obj);
                return t45.a;
            default:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(weakReference.get() == null || weakReference.get() == homeActivity);
        }
    }
}
