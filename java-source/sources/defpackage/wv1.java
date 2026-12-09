package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class wv1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ HomeActivity p;

    public /* synthetic */ wv1(HomeActivity homeActivity, byte b) {
        this.o = b;
        this.p = homeActivity;
    }

    @Override // defpackage.zf1
    public final Object a() {
        qk6 qk6Var;
        byte b = this.o;
        byte b2 = 0;
        HomeActivity homeActivity = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i = HomeActivity.J0;
                SharedPreferences sharedPreferences = homeActivity.getSharedPreferences("updates", 0);
                sharedPreferences.getClass();
                return sharedPreferences;
            case 1:
                int i2 = HomeActivity.J0;
                Context applicationContext = homeActivity.getApplicationContext();
                synchronized (ux5.class) {
                    qk6Var = ux5.a;
                    if (qk6Var == null) {
                        Context applicationContext2 = applicationContext.getApplicationContext();
                        if (applicationContext2 != null) {
                            applicationContext = applicationContext2;
                        }
                        qk6 qk6Var2 = new qk6(new o8(applicationContext, false));
                        ux5.a = qk6Var2;
                        qk6Var = qk6Var2;
                    }
                }
                eb6 eb6Var = (eb6) qk6Var.o.zza();
                eb6Var.getClass();
                return new ks3(eb6Var, new c23(new wv1(homeActivity, b2)));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                int i3 = HomeActivity.J0;
                return new bs3(e26.a(homeActivity.getApplicationContext()), new xv1(homeActivity, b2));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                wd2 wd2Var = homeActivity.z0;
                l14 l14Var = homeActivity.n0;
                if (l14Var != null) {
                    return new fi1(homeActivity, wd2Var, l14Var);
                }
                x92.g0("icons");
                throw null;
            default:
                int i4 = HomeActivity.J0;
                return new s85(km6.b(homeActivity), new uv1(homeActivity, (byte) 1));
        }
    }
}
