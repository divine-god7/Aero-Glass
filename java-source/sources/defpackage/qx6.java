package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qx6 {
    public final xx6 a;
    public int b = 1;
    public long c = a();

    public qx6(xx6 xx6Var) {
        this.a = xx6Var;
    }

    public final long a() {
        xx6 xx6Var = this.a;
        o35.t(xx6Var);
        long longValue = ((Long) xc6.w.a(null)).longValue();
        long longValue2 = ((Long) xc6.x.a(null)).longValue();
        for (int i = 1; i < this.b; i++) {
            longValue += longValue;
            if (longValue >= longValue2 || longValue < 0) {
                longValue = longValue2;
                break;
            }
        }
        xx6Var.b().getClass();
        return Math.min(longValue, longValue2) + System.currentTimeMillis();
    }
}
