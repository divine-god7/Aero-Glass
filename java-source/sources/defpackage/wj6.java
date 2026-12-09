package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wj6 {
    public static final tz3 f(long j, long j2, long j3, long j4, long j5, f53 f53Var, float[] fArr) {
        cb3 U = x92.U(f53Var, 2);
        gl2 X = x92.X(f53Var);
        boolean J = X.J();
        wa3 wa3Var = X.T;
        if (!J) {
            return null;
        }
        if (wa3Var.d == U) {
            return new tz3(j, j2, j3, j4, j5, f53Var, fArr);
        }
        long j6 = U.q;
        cb3 cb3Var = wa3Var.d;
        cb3Var.getClass();
        long M = u42.M(cb3Var.K(U, (Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
        return new tz3(M, (4294967295L & (((int) (M & 4294967295L)) + ((int) (j6 & 4294967295L)))) | ((((int) (M >> 32)) + ((int) (j6 >> 32))) << 32), j3, j4, j5, f53Var, fArr);
    }

    public boolean a(f1 f1Var, b1 b1Var, b1 b1Var2) {
        synchronized (f1Var) {
            try {
                if (f1Var.p != b1Var) {
                    return false;
                }
                f1Var.p = b1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b(f1 f1Var, Object obj, Object obj2) {
        synchronized (f1Var) {
            try {
                if (f1Var.o != obj) {
                    return false;
                }
                f1Var.o = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(f1 f1Var, e1 e1Var, e1 e1Var2) {
        synchronized (f1Var) {
            try {
                if (f1Var.q != e1Var) {
                    return false;
                }
                f1Var.q = e1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(e1 e1Var, e1 e1Var2) {
        e1Var.b = e1Var2;
    }

    public void e(e1 e1Var, Thread thread) {
        e1Var.a = thread;
    }
}
