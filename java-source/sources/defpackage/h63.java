package defpackage;

import android.view.ViewConfiguration;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h63 extends mb3 {
    public final qs1 f;
    public final i10 g;
    public zm4 h;

    public h63(x84 x84Var, qs1 qs1Var, n84 n84Var, tu0 tu0Var) {
        super(x84Var, n84Var, tu0Var);
        this.f = qs1Var;
        this.g = e44.g(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(defpackage.h63 r11, defpackage.ez3 r12, defpackage.bz3 r13, defpackage.x84 r14, defpackage.ez3 r15, long r16, defpackage.pe0 r18) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h63.f(h63, ez3, bz3, x84, ez3, long, pe0):java.lang.Object");
    }

    public static d63 j(i10 i10Var) {
        d63 d63Var = null;
        sb4 S = o35.S(new nb3(new c63(i10Var, (byte) 0), null));
        while (S.hasNext()) {
            d63 d63Var2 = (d63) S.next();
            if (d63Var != null) {
                d63Var2 = d63Var.a(d63Var2);
            }
            d63Var = d63Var2;
        }
        return d63Var;
    }

    public final float d(v84 v84Var, float f) {
        x84 x84Var = this.a;
        long i = x84Var.i(x84Var.e(f));
        x84 x84Var2 = v84Var.a;
        return x84Var.h(x84Var.f(x84Var2.d(x84Var2.k, i, 1)));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169 A[PHI: r12
      0x0169: PHI (r12v6 java.lang.Object) = (r12v4 java.lang.Object), (r12v7 java.lang.Object) binds: [B:38:0x00fe, B:28:0x0167] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x016a A[PHI: r16
      0x016a: PHI (r16v1 t45) = (r16v0 t45), (r16v2 t45) binds: [B:36:0x00d4, B:28:0x0167] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.x84 r20, defpackage.d63 r21, float r22, float r23, defpackage.pe0 r24) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h63.e(x84, d63, float, float, pe0):java.lang.Object");
    }

    public final boolean g(qs3 qs3Var) {
        long j;
        ViewConfiguration viewConfiguration = (ViewConfiguration) this.f.o;
        float f = -viewConfiguration.getScaledVerticalScrollFactor();
        float f2 = -viewConfiguration.getScaledHorizontalScrollFactor();
        List list = qs3Var.a;
        qc3 qc3Var = new qc3(0L);
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            j = qc3Var.a;
            if (i >= size) {
                break;
            }
            qc3Var = new qc3(qc3.f(j, ((xs3) list.get(i)).j));
            i++;
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f) & 4294967295L);
        x84 x84Var = this.a;
        float j2 = x84Var.j(x84Var.f(floatToRawIntBits));
        if (j2 != 0.0f) {
            q84 q84Var = x84Var.a;
            z = j2 > 0.0f ? q84Var.c() : q84Var.a();
        }
        if (z) {
            return !(this.g.c(new d63(floatToRawIntBits, ((xs3) v70.v0(qs3Var.a)).b, false)) instanceof g50);
        }
        return this.d;
    }

    public final void h(qs3 qs3Var, rs3 rs3Var, long j) {
        if (qs3Var.f == 6) {
            List list = qs3Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((xs3) list.get(i)).l()) {
                    return;
                }
            }
            if (rs3Var == rs3.o && this.d) {
                g(qs3Var);
                mb3.a(qs3Var);
            }
            if (rs3Var == rs3.p && !this.d && g(qs3Var)) {
                mb3.a(qs3Var);
            }
        }
    }

    public final void i(ai0 ai0Var) {
        if (this.h == null) {
            this.h = kp0.M(ai0Var, null, new x7(this, null, (byte) 9), 3);
        }
    }
}
