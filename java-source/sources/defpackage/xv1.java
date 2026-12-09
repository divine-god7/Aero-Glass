package defpackage;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import com.siddastic.launcher.HomeActivity;
import com.siddastic.launcher.lab.GlassLabActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xv1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ HomeActivity p;

    public /* synthetic */ xv1(HomeActivity homeActivity, byte b) {
        this.o = b;
        this.p = homeActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        t45 t45Var = t45.a;
        HomeActivity homeActivity = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i = HomeActivity.J0;
                PackageManager packageManager = homeActivity.getPackageManager();
                packageManager.getClass();
                try {
                    z = packageManager.getApplicationInfo("com.android.vending", 0).enabled;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                break;
            case 1:
                int i2 = HomeActivity.J0;
                xf2 xf2Var = (xf2) homeActivity.y().c.o.getValue();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                int i3 = HomeActivity.J0;
                homeActivity.G0.setValue(Boolean.FALSE);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                int i4 = HomeActivity.J0;
                homeActivity.startActivity(new Intent(homeActivity, (Class<?>) GlassLabActivity.class));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                int i5 = HomeActivity.J0;
                homeActivity.u().a(new c5("setup_replay"));
                kp0.M(n63.w(homeActivity), null, new dw1(homeActivity, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0), 3);
                break;
            case 5:
                int i6 = HomeActivity.J0;
                homeActivity.u().a(new c5("update_accept"));
                ks3 z2 = homeActivity.z();
                o3 o3Var = homeActivity.h0;
                z2.getClass();
                o3Var.getClass();
                bo boVar = z2.f;
                if (boVar != null) {
                    try {
                        PendingIntent pendingIntent = boVar.d;
                        if ((pendingIntent != null ? pendingIntent : null) != null && !boVar.e) {
                            boVar.e = true;
                            if (pendingIntent == null) {
                                pendingIntent = null;
                            }
                            IntentSender intentSender = pendingIntent.getIntentSender();
                            intentSender.getClass();
                            o3Var.X(new d92(intentSender, null, 0, 0));
                            break;
                        }
                    } catch (Throwable unused2) {
                        break;
                    }
                }
                break;
            default:
                int i7 = HomeActivity.J0;
                homeActivity.u().a(new c5("setup_complete"));
                kp0.M(n63.w(homeActivity), null, new dw1(homeActivity, objArr3 == true ? 1 : 0, (byte) 2), 3);
                break;
        }
        return t45Var;
        return t45Var;
    }
}
