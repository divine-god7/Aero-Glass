package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kz implements mj3 {
    public final float a;
    public float d;
    public float e;
    public final fz b = new fz();
    public final fz c = new fz();
    public final cz f = new cz(this);

    public kz(float f) {
        this.a = f;
    }

    @Override // defpackage.mj3
    public final long a(long j, int i, e6 e6Var) {
        long j2;
        boolean z = i == 1;
        fz fzVar = this.c;
        fz fzVar2 = this.b;
        if (z) {
            fzVar2.e++;
            fzVar2.f = false;
            fzVar.e++;
            fzVar.f = false;
        }
        if (z) {
            float a = fzVar2.a(Float.intBitsToFloat((int) (j >> 32)), this.d);
            j2 = (Float.floatToRawIntBits(fzVar.a(Float.intBitsToFloat((int) (j & 4294967295L)), this.e)) & 4294967295L) | (Float.floatToRawIntBits(a) << 32);
        } else {
            j2 = 0;
        }
        long e = qc3.e(j, j2);
        x84 x84Var = (x84) e6Var.p;
        long j3 = new qc3(x84Var.d(x84Var.k, e, x84Var.j)).a;
        long e2 = qc3.e(e, j3);
        if (!z) {
            if (Float.intBitsToFloat((int) (e2 >> 32)) != 0.0f) {
                fzVar2.b = true;
            }
            if (Float.intBitsToFloat((int) (e2 & 4294967295L)) != 0.0f) {
                fzVar.b = true;
            }
            return qc3.f(j2, j3);
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (e2 >> 32));
        float f = this.d;
        if (intBitsToFloat == 0.0f) {
            fzVar2.getClass();
        } else {
            fzVar2.c(f);
            float f2 = fzVar2.c + intBitsToFloat;
            fzVar2.c = f2;
            fzVar2.a.i(mz.a(f2, f));
        }
        float intBitsToFloat2 = Float.intBitsToFloat((int) (e2 & 4294967295L));
        float f3 = this.e;
        if (intBitsToFloat2 == 0.0f) {
            fzVar.getClass();
            return j;
        }
        fzVar.c(f3);
        float f4 = fzVar.c + intBitsToFloat2;
        fzVar.c = f4;
        fzVar.a.i(mz.a(f4, f3));
        return j;
    }

    @Override // defpackage.mj3
    public final Object b(long j, w84 w84Var, ne0 ne0Var) {
        float f = this.a * 3000.0f;
        this.b.b = false;
        this.c.b = false;
        Object o = n63.o(new iz(this, j, w84Var, f, null), ne0Var);
        return o == bi0.o ? o : t45.a;
    }

    @Override // defpackage.mj3
    public final fr0 c() {
        return this.f;
    }

    @Override // defpackage.mj3
    public final boolean d() {
        return Math.abs(this.b.a.h()) >= 0.5f || Math.abs(this.c.a.h()) >= 0.5f;
    }

    public final void e(ai0 ai0Var) {
        fz fzVar = this.b;
        ne0 ne0Var = null;
        if (fzVar.a.h() != 0.0f && !fzVar.f) {
            kp0.M(ai0Var, null, new jz(this, ne0Var, (byte) 0), 3);
        }
        fz fzVar2 = this.c;
        if (fzVar2.a.h() == 0.0f || fzVar2.f) {
            return;
        }
        kp0.M(ai0Var, null, new jz(this, ne0Var, (byte) 1), 3);
    }
}
