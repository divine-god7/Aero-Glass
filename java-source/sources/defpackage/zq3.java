package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class zq3 implements tu0 {
    public boolean o;

    public static void i(zq3 zq3Var, ar3 ar3Var, int i, int i2) {
        zq3Var.h(ar3Var);
        ar3Var.u0(t82.c((i2 & 4294967295L) | (i << 32), ar3Var.s), 0.0f, null);
    }

    public static void j(zq3 zq3Var, ar3 ar3Var, long j) {
        zq3Var.h(ar3Var);
        ar3Var.u0(t82.c(j, ar3Var.s), 0.0f, null);
    }

    public static void k(zq3 zq3Var, ar3 ar3Var, int i, int i2) {
        long j = (i << 32) | (i2 & 4294967295L);
        if (zq3Var.e() == pk2.o || zq3Var.g() == 0) {
            zq3Var.h(ar3Var);
            ar3Var.u0(t82.c(j, ar3Var.s), 0.0f, null);
        } else {
            int g = (zq3Var.g() - ar3Var.o) - ((int) (j >> 32));
            zq3Var.h(ar3Var);
            ar3Var.u0(t82.c((g << 32) | (((int) (j & 4294967295L)) & 4294967295L), ar3Var.s), 0.0f, null);
        }
    }

    public static void l(zq3 zq3Var, ar3 ar3Var, int i, int i2) {
        tf2 tf2Var = br3.a;
        long j = (i << 32) | (i2 & 4294967295L);
        if (zq3Var.e() == pk2.o || zq3Var.g() == 0) {
            zq3Var.h(ar3Var);
            ar3Var.u0(t82.c(j, ar3Var.s), 0.0f, tf2Var);
        } else {
            int g = (zq3Var.g() - ar3Var.o) - ((int) (j >> 32));
            zq3Var.h(ar3Var);
            ar3Var.u0(t82.c((g << 32) | (((int) (j & 4294967295L)) & 4294967295L), ar3Var.s), 0.0f, tf2Var);
        }
    }

    public static /* synthetic */ void p(zq3 zq3Var, ar3 ar3Var, int i, int i2, bg1 bg1Var, int i3) {
        if ((i3 & 8) != 0) {
            bg1Var = br3.a;
        }
        zq3Var.o(ar3Var, i, i2, 0.0f, bg1Var);
    }

    public static void q(zq3 zq3Var, ar3 ar3Var, long j, gl glVar, int i) {
        bg1 bg1Var = glVar;
        if ((i & 4) != 0) {
            bg1Var = br3.a;
        }
        zq3Var.h(ar3Var);
        ar3Var.u0(t82.c(j, ar3Var.s), 0.0f, bg1Var);
    }

    public float a(e22 e22Var) {
        return Float.NaN;
    }

    public abstract ok2 c();

    public abstract pk2 e();

    public abstract int g();

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(ar3 ar3Var) {
        if (ar3Var instanceof a63) {
            ((a63) ar3Var).o(this.o);
        }
    }

    public final void o(ar3 ar3Var, int i, int i2, float f, bg1 bg1Var) {
        h(ar3Var);
        ar3Var.u0(t82.c((i2 & 4294967295L) | (i << 32), ar3Var.s), f, bg1Var);
    }
}
