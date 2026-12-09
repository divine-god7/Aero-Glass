package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c15 implements kd3 {
    public final /* synthetic */ byte o;
    public long p;
    public Object q;

    public /* synthetic */ c15(zg6 zg6Var, long j) {
        this.o = (byte) 2;
        this.q = zg6Var;
        o35.q("health_monitor");
        o35.n(j > 0);
        this.p = j;
    }

    public static long a(c15 c15Var, long j, float f) {
        long f2 = qc3.f(c15Var.p, j);
        c15Var.p = f2;
        float d = ((li3) c15Var.q) == null ? qc3.d(f2) : Math.abs(c15Var.b(f2));
        if (d <= 0.0f || d < f) {
            return 9205357640488583168L;
        }
        li3 li3Var = (li3) c15Var.q;
        long j2 = c15Var.p;
        if (li3Var == null) {
            return qc3.e(c15Var.p, qc3.g(f, qc3.b(qc3.d(j2), j2)));
        }
        float b = c15Var.b(j2) - (Math.signum(c15Var.b(c15Var.p)) * f);
        long j3 = c15Var.p;
        li3 li3Var2 = (li3) c15Var.q;
        li3 li3Var3 = li3.p;
        float intBitsToFloat = Float.intBitsToFloat((int) (li3Var2 == li3Var3 ? j3 & 4294967295L : j3 >> 32));
        if (((li3) c15Var.q) == li3Var3) {
            return (Float.floatToRawIntBits(b) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L);
        }
        return (Float.floatToRawIntBits(b) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static void d(c15 c15Var) {
        c15Var.p = 0L;
    }

    public float b(long j) {
        return Float.intBitsToFloat((int) (((li3) this.q) == li3.p ? j >> 32 : j & 4294967295L));
    }

    public void c(long j) {
        this.p = j;
    }

    public void e(li3 li3Var) {
        this.q = li3Var;
    }

    public void f() {
        zg6 zg6Var = (zg6) this.q;
        zg6Var.G();
        ((ui6) zg6Var.o).y.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = zg6Var.W().edit();
        edit.remove("health_monitor:count");
        edit.remove("health_monitor:value");
        edit.putLong("health_monitor:start", currentTimeMillis);
        edit.apply();
    }

    @Override // defpackage.kd3
    public void t(Exception exc) {
        switch (this.o) {
            case 1:
                ki0 ki0Var = (ki0) this.q;
                ((AtomicLong) ki0Var.r).set(this.p);
                break;
            default:
                mz6 mz6Var = (mz6) this.q;
                ((AtomicLong) mz6Var.q).set(this.p);
                break;
        }
    }

    public /* synthetic */ c15(Object obj, long j, byte b) {
        this.o = b;
        this.q = obj;
        this.p = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c15(li3 li3Var) {
        this(li3Var, 0L, (byte) 0);
        this.o = (byte) 0;
    }
}
