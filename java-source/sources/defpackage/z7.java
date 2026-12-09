package defpackage;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;
import android.os.PowerManager;
import com.siddastic.launcher.HomeActivity;
import com.siddastic.launcher.lock.LockScreenActivity;
import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z7 extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    public z7(ui6 ui6Var) {
        this.a = (byte) 7;
        this.b = ui6Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b = this.a;
        ne0 ne0Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                context.getClass();
                intent.getClass();
                ((i10) obj).c(intent);
                break;
            case 1:
                context.getClass();
                intent.getClass();
                ((dc) obj).b();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                HomeActivity homeActivity = (HomeActivity) obj;
                context.getClass();
                intent.getClass();
                String action = intent.getAction();
                if (action != null) {
                    int hashCode = action.hashCode();
                    if (hashCode == -2128145023) {
                        if (action.equals("android.intent.action.SCREEN_OFF")) {
                            int i = HomeActivity.J0;
                            ks3 z2 = homeActivity.z();
                            z2.h = true;
                            if (x92.j(z2.d.getValue(), gs3.a)) {
                                z2.a.a();
                                break;
                            }
                        }
                    } else if (hashCode == -1454123155) {
                        if (action.equals("android.intent.action.SCREEN_ON")) {
                            int i2 = HomeActivity.J0;
                            homeActivity.z().h = false;
                            break;
                        }
                    } else if (hashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                        kp0.M(n63.w(homeActivity), null, new dw1(homeActivity, ne0Var, (byte) 6), 3);
                        break;
                    }
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                context.getClass();
                intent.getClass();
                LockScreenActivity lockScreenActivity = (LockScreenActivity) obj;
                od4 od4Var = lockScreenActivity.q0;
                KeyguardManager keyguardManager = (KeyguardManager) lockScreenActivity.getSystemService(KeyguardManager.class);
                if (keyguardManager != null && keyguardManager.isDeviceSecure() && !lockScreenActivity.r() && !lockScreenActivity.isFinishing()) {
                    lockScreenActivity.z(hu2.s);
                    lockScreenActivity.v(od4Var.a ? "unlocked elsewhere, fading" : "unlocked elsewhere, at once");
                    lockScreenActivity.u(od4Var.a);
                    break;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                context.getClass();
                intent.getClass();
                ((gx2) obj).c(intent.getAction(), "");
                break;
            case 5:
                context.getClass();
                intent.getClass();
                boolean j = x92.j(intent.getAction(), "android.intent.action.ACTION_POWER_DISCONNECTED");
                OverlayService overlayService = (OverlayService) obj;
                tm3 tm3Var = overlayService.K;
                if (!j) {
                    xf2 xf2Var = (xf2) overlayService.z.getValue();
                    if (xf2Var != null) {
                        o50 o50Var = xf2Var.R;
                        boolean z3 = xf2Var.X;
                        boolean booleanValue = ((Boolean) overlayService.A.getValue()).booleanValue();
                        PowerManager powerManager = (PowerManager) overlayService.getSystemService(PowerManager.class);
                        boolean z4 = powerManager != null && powerManager.isInteractive();
                        KeyguardManager keyguardManager2 = (KeyguardManager) overlayService.getSystemService(KeyguardManager.class);
                        if (keyguardManager2 != null && keyguardManager2.isKeyguardLocked()) {
                            z = true;
                        }
                        zw zwVar = (zw) overlayService.C.getValue();
                        zw zwVar2 = (zw) overlayService.E.getValue();
                        boolean booleanValue2 = ((Boolean) overlayService.F.getValue()).booleanValue();
                        o50Var.getClass();
                        zwVar.getClass();
                        zwVar2.getClass();
                        if (o50Var != o50.q && z3 && !booleanValue && z4 && !z && !booleanValue2) {
                            if (zwVar2 != zw.q) {
                                zwVar = zwVar2;
                            }
                            if (zwVar != zw.p) {
                                BatteryManager batteryManager = (BatteryManager) overlayService.getSystemService(BatteryManager.class);
                                Integer valueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(4)) : null;
                                if (valueOf != null) {
                                    int intValue = valueOf.intValue();
                                    if (intValue < 0 || intValue >= 101) {
                                        valueOf = null;
                                    }
                                    if (valueOf != null) {
                                        ns3 ns3Var = new ns3(valueOf.intValue());
                                        tm3Var.setValue(ns3Var);
                                        kp0.M(overlayService.y, null, new gy1((Object) overlayService, (Object) ns3Var, ne0Var, (byte) 20), 3);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    aj3 aj3Var = OverlayService.R;
                    tm3Var.setValue(null);
                    break;
                }
                break;
            case 6:
                context.getClass();
                intent.getClass();
                ((bg1) obj).k(intent);
                break;
            default:
                ui6 ui6Var = (ui6) obj;
                if (intent != null) {
                    String action2 = intent.getAction();
                    if (action2 != null) {
                        if (action2.hashCode() != 1279883384 || !action2.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                            gf6 gf6Var = ui6Var.t;
                            ui6.m(gf6Var);
                            gf6Var.w.a("App receiver called with unknown action");
                            break;
                        } else {
                            gf6 gf6Var2 = ui6Var.t;
                            ui6.m(gf6Var2);
                            gf6Var2.B.a("[sgtm] App Receiver notified batches are available");
                            xb6 xb6Var = ui6Var.u;
                            ui6.m(xb6Var);
                            xb6Var.b0(new dw0((Object) this, (byte) 21));
                            break;
                        }
                    } else {
                        gf6 gf6Var3 = ui6Var.t;
                        ui6.m(gf6Var3);
                        gf6Var3.w.a("App receiver called with null action");
                        break;
                    }
                } else {
                    gf6 gf6Var4 = ui6Var.t;
                    ui6.m(gf6Var4);
                    gf6Var4.w.a("App receiver called with null intent");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ z7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
