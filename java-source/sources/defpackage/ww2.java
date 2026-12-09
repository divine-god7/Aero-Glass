package defpackage;

import android.app.KeyguardManager;
import com.siddastic.launcher.lock.LockScreenActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ww2 extends KeyguardManager.KeyguardDismissCallback {
    public final /* synthetic */ LockScreenActivity a;
    public final /* synthetic */ zf1 b;

    public ww2(LockScreenActivity lockScreenActivity, zf1 zf1Var) {
        this.a = lockScreenActivity;
        this.b = zf1Var;
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissCancelled() {
        LockScreenActivity lockScreenActivity = this.a;
        qm3 qm3Var = lockScreenActivity.d0;
        if (lockScreenActivity.e0) {
            lockScreenActivity.e0 = false;
            lockScreenActivity.z(hu2.t);
            qm3Var.i(qm3Var.h() + 1);
            lockScreenActivity.m0.f();
        }
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissError() {
        LockScreenActivity lockScreenActivity = this.a;
        qm3 qm3Var = lockScreenActivity.d0;
        if (lockScreenActivity.e0) {
            lockScreenActivity.e0 = false;
            lockScreenActivity.z(hu2.t);
            qm3Var.i(qm3Var.h() + 1);
            lockScreenActivity.m0.f();
        }
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissSucceeded() {
        LockScreenActivity lockScreenActivity = this.a;
        lockScreenActivity.e0 = false;
        lockScreenActivity.z(hu2.r);
        this.b.a();
        lockScreenActivity.u(true);
    }
}
