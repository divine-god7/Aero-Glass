package defpackage;

import android.app.KeyguardManager;
import com.siddastic.launcher.lock.LockScreenActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sw2 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ LockScreenActivity p;

    public /* synthetic */ sw2(LockScreenActivity lockScreenActivity, byte b) {
        this.o = b;
        this.p = lockScreenActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        LockScreenActivity lockScreenActivity = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i = LockScreenActivity.z0;
                lockScreenActivity.v("frame shown".concat(lockScreenActivity.q().d()));
                break;
            case 1:
                int i2 = LockScreenActivity.z0;
                lockScreenActivity.v(lockScreenActivity.hasWindowFocus() ? "still in front of the camera" : "under the camera");
                break;
            default:
                qm3 qm3Var = lockScreenActivity.d0;
                int i3 = LockScreenActivity.z0;
                KeyguardManager keyguardManager = (KeyguardManager) lockScreenActivity.getSystemService(KeyguardManager.class);
                boolean z = keyguardManager != null && keyguardManager.isKeyguardLocked();
                if (lockScreenActivity.e0 && z && !lockScreenActivity.k0 && !lockScreenActivity.isFinishing()) {
                    lockScreenActivity.e0 = false;
                    lockScreenActivity.z(hu2.t);
                    lockScreenActivity.v("unlock unanswered, back at rest");
                    qm3Var.i(qm3Var.h() + 1);
                    lockScreenActivity.m0.f();
                    break;
                }
                break;
        }
    }
}
