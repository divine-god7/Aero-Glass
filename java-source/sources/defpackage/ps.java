package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ps {
    public final long a;
    public final long b;
    public final long c;

    public ps(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        long j4 = lw4.c;
        if (lw4.a(j, j4)) {
            kp.q("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
            throw null;
        }
        if (lw4.a(j2, j4)) {
            kp.q("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
            throw null;
        }
        if (lw4.a(j3, j4)) {
            kp.q("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
            throw null;
        }
        if (mw4.a(lw4.b(j), lw4.b(j2))) {
            wn4.b(j, j2);
            if (Float.compare(lw4.c(j), lw4.c(j2)) > 0) {
                this.a = j2;
                j = j2;
            }
        }
        if (mw4.a(lw4.b(j3), 4294967296L)) {
            long j5 = wn4.j(1.0E-4f, 4294967296L);
            wn4.b(j3, j5);
            if (Float.compare(lw4.c(j3), lw4.c(j5)) < 0) {
                kp.q("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
                throw null;
            }
        }
        if (lw4.c(j) < 0.0f) {
            kp.q("AutoSize.StepBased: minFontSize must not be negative");
            throw null;
        }
        if (lw4.c(j2) >= 0.0f) {
            return;
        }
        kp.q("AutoSize.StepBased: maxFontSize must not be negative");
        throw null;
    }

    public static boolean a(qv4 qv4Var) {
        r63 r63Var = qv4Var.b;
        long j = qv4Var.c;
        int i = qv4Var.a.f;
        if (i == 1 || i == 3) {
            return ((float) ((int) (j >> 32))) < r63Var.d || r63Var.c || ((float) ((int) (j & 4294967295L))) < r63Var.e;
        }
        if (i != 4 && i != 5 && i != 2) {
            kp.q(ru3.o("TextOverflow type ", pk4.f(i), " is not supported."));
            return false;
        }
        int i2 = r63Var.f;
        if (i2 != 0) {
            if (i2 == 1) {
                return qv4Var.l(0);
            }
            if (i == 4 || i == 5) {
                return ((float) ((int) (j >> 32))) < r63Var.d || r63Var.c || ((float) ((int) (j & 4294967295L))) < r63Var.e;
            }
            if (i == 2) {
                return qv4Var.l(i2 - 1);
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof ps)) {
            return false;
        }
        ps psVar = (ps) obj;
        return lw4.a(psVar.a, this.a) && lw4.a(psVar.b, this.b) && lw4.a(psVar.c, this.c);
    }

    public final int hashCode() {
        mw4[] mw4VarArr = lw4.b;
        return Long.hashCode(this.c) + yk2.b(Long.hashCode(this.a) * 31, 31, this.b);
    }
}
