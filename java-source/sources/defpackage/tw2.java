package defpackage;

import android.app.KeyguardManager;
import com.siddastic.launcher.lock.LockScreenActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tw2 extends KeyguardManager.KeyguardDismissCallback {
    public final /* synthetic */ LockScreenActivity a;

    public tw2(LockScreenActivity lockScreenActivity) {
        this.a = lockScreenActivity;
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissCancelled() {
        int i = LockScreenActivity.z0;
        LockScreenActivity lockScreenActivity = this.a;
        lockScreenActivity.y(false);
        lockScreenActivity.m0.f();
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissError() {
        int i = LockScreenActivity.z0;
        LockScreenActivity lockScreenActivity = this.a;
        lockScreenActivity.y(false);
        lockScreenActivity.m0.f();
    }
}
