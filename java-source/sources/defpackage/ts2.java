package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ts2 {
    public final boolean a;
    public float e;
    public long f;
    public boolean g;
    public float h;
    public final re b = u42.a(0.0f);
    public final re c = u42.a(0.0f);
    public final tm3 d = ux5.x(Boolean.FALSE);
    public final qm3 i = new qm3(0);

    public ts2(boolean z) {
        this.a = z;
    }

    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    public final void b(float f) {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = uptimeMillis - this.f;
        if (j < 1) {
            j = 1;
        }
        if (this.g && !this.a) {
            this.h = b33.x(((Math.abs(f - this.e) / j) * 1000.0f) / 2400.0f, 0.0f, 1.0f) * 0.125f;
        }
        this.e = f;
        this.f = uptimeMillis;
        this.g = true;
        qm3 qm3Var = this.i;
        qm3Var.i(qm3Var.h() + 1);
    }
}
