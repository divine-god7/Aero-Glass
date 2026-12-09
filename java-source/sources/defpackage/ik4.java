package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ik4 {
    public static final /* synthetic */ int a = 0;

    public static final void a(ih1 ih1Var, g53 g53Var) {
        vz vzVar = vz.f;
        int hashCode = Long.hashCode(ih1Var.T);
        g53 U = w70.U(ih1Var, g53Var);
        to3 l = ih1Var.l();
        sb0.d.getClass();
        ih1Var.g0();
        if (ih1Var.S) {
            ih1Var.k(gl2.g0);
        } else {
            ih1Var.p0();
        }
        lo4.d(c53.t, ih1Var, vzVar);
        lo4.d(c53.s, ih1Var, l);
        lo4.c(ih1Var);
        lo4.d(c53.r, ih1Var, U);
        lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
        ih1Var.q(true);
    }

    public static final Object b(lt3 lt3Var, String str, pe0 pe0Var) {
        Object c = lt3Var.c(str, new n64((byte) 29), pe0Var);
        return c == bi0.o ? c : t45.a;
    }

    public static final int c(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static long d(long j) {
        long max = (Math.max(1, (int) (j & 4294967295L)) & 4294967295L) | (Math.max(1, b33.W(((int) (j >> 32)) * 1.2f)) << 32);
        int i = (int) (max >> 32);
        long j2 = i * ((int) (max & 4294967295L)) * 4;
        if (j2 <= 25165824) {
            return max;
        }
        return (Math.max(1, (int) (r7 * r10)) & 4294967295L) | (Math.max(1, (int) (i * Math.sqrt(2.5165824E7d / j2))) << 32);
    }
}
