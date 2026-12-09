package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g8 implements mj3 {
    public final tu0 a;
    public long b = 9205357640488583168L;
    public final f21 c;
    public final tm3 d;
    public final boolean e;
    public boolean f;
    public long g;
    public long h;
    public final gr0 i;

    public g8(Context context, tu0 tu0Var, long j, gk3 gk3Var) {
        this.a = tu0Var;
        f21 f21Var = new f21(context, x92.h0(j));
        this.c = f21Var;
        this.d = new tm3(t45.a, c53.y);
        this.e = true;
        this.g = 0L;
        this.h = -1L;
        f8 f8Var = new f8(this, (byte) 0);
        qs3 qs3Var = tq4.a;
        xq4 xq4Var = new xq4(null, null, null, f8Var);
        this.i = Build.VERSION.SDK_INT >= 31 ? new do4(xq4Var, this, f21Var) : new at1(xq4Var, this, f21Var, gk3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0231 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ea  */
    @Override // defpackage.mj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(long r23, int r25, defpackage.e6 r26) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8.a(long, int, e6):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    @Override // defpackage.mj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r17, defpackage.w84 r19, defpackage.ne0 r20) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8.b(long, w84, ne0):java.lang.Object");
    }

    @Override // defpackage.mj3
    public final fr0 c() {
        return this.i;
    }

    @Override // defpackage.mj3
    public final boolean d() {
        f21 f21Var = this.c;
        EdgeEffect edgeEffect = f21Var.d;
        if (edgeEffect != null && wu6.c(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = f21Var.e;
        if (edgeEffect2 != null && wu6.c(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = f21Var.f;
        if (edgeEffect3 != null && wu6.c(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = f21Var.g;
        return (edgeEffect4 == null || wu6.c(edgeEffect4) == 0.0f) ? false : true;
    }

    public final void e() {
        boolean z;
        f21 f21Var = this.c;
        EdgeEffect edgeEffect = f21Var.d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = f21Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = f21Var.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = f21Var.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            g();
        }
    }

    public final long f() {
        long j = this.b;
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            j = d7.v(this.g);
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / Float.intBitsToFloat((int) (this.g >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public final void g() {
        if (this.e) {
            this.d.setValue(t45.a);
        }
    }

    public final float h(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (f() >> 32));
        int i = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect b = this.c.b();
        return wu6.c(b) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * (-wu6.e(b, -intBitsToFloat2, 1.0f - intBitsToFloat)) : Float.intBitsToFloat(i);
    }

    public final float i(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (f() & 4294967295L));
        int i = (int) (j >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect c = this.c.c();
        return wu6.c(c) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * wu6.e(c, intBitsToFloat2, 1.0f - intBitsToFloat) : Float.intBitsToFloat(i);
    }

    public final float j(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (f() & 4294967295L));
        int i = (int) (j >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect d = this.c.d();
        return wu6.c(d) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * (-wu6.e(d, -intBitsToFloat2, intBitsToFloat)) : Float.intBitsToFloat(i);
    }

    public final float k(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (f() >> 32));
        int i = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect e = this.c.e();
        return wu6.c(e) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * wu6.e(e, intBitsToFloat2, intBitsToFloat) : Float.intBitsToFloat(i);
    }

    public final void l(long j) {
        boolean a = rh4.a(this.g, 0L);
        boolean a2 = rh4.a(j, this.g);
        this.g = j;
        if (!a2) {
            long W = (b33.W(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (b33.W(Float.intBitsToFloat((int) (j >> 32))) << 32);
            f21 f21Var = this.c;
            f21Var.c = W;
            EdgeEffect edgeEffect = f21Var.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (W >> 32), (int) (W & 4294967295L));
            }
            EdgeEffect edgeEffect2 = f21Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (W >> 32), (int) (W & 4294967295L));
            }
            EdgeEffect edgeEffect3 = f21Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (W & 4294967295L), (int) (W >> 32));
            }
            EdgeEffect edgeEffect4 = f21Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (W & 4294967295L), (int) (W >> 32));
            }
            EdgeEffect edgeEffect5 = f21Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (W >> 32), (int) (W & 4294967295L));
            }
            EdgeEffect edgeEffect6 = f21Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (W >> 32), (int) (W & 4294967295L));
            }
            EdgeEffect edgeEffect7 = f21Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (W & 4294967295L), (int) (W >> 32));
            }
            EdgeEffect edgeEffect8 = f21Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & W), (int) (W >> 32));
            }
        }
        if (a || a2) {
            return;
        }
        e();
    }
}
