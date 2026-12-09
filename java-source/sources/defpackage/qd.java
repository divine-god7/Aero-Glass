package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qd implements x75 {
    public final ViewConfiguration a;

    public qd(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // defpackage.x75
    public final float a() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.x75
    public final long b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // defpackage.x75
    public final long c() {
        return 40L;
    }

    @Override // defpackage.x75
    public final long d() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // defpackage.x75
    public final float e() {
        return this.a.getScaledTouchSlop();
    }

    @Override // defpackage.x75
    public final float f() {
        if (Build.VERSION.SDK_INT >= 34) {
            return um6.b(this.a);
        }
        return 2.0f;
    }

    @Override // defpackage.x75
    public final float g() {
        if (Build.VERSION.SDK_INT >= 34) {
            return um6.a(this.a);
        }
        return 16.0f;
    }
}
