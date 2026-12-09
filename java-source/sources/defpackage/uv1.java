package defpackage;

import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class uv1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ HomeActivity p;

    public /* synthetic */ uv1(HomeActivity homeActivity, byte b) {
        this.o = b;
        this.p = homeActivity;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        HomeActivity homeActivity = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int intValue = ((Integer) obj).intValue();
                int i = HomeActivity.J0;
                homeActivity.setRequestedOrientation(intValue);
                break;
            default:
                a95 a95Var = (a95) obj;
                int i2 = HomeActivity.J0;
                a95Var.getClass();
                homeActivity.u().a(t85.c(a95Var));
                break;
        }
        return t45Var;
    }
}
