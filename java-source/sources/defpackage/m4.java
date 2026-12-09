package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class m4 {
    public final n4 a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public n4 h;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public m4(n4 n4Var) {
        this.a = n4Var;
    }

    public final void a(i4 i4Var, int i, cb3 cb3Var) {
        long j;
        float f = i;
        long floatToRawIntBits = Float.floatToRawIntBits(f) << 32;
        long floatToRawIntBits2 = Float.floatToRawIntBits(f) & 4294967295L;
        loop0: while (true) {
            j = floatToRawIntBits | floatToRawIntBits2;
            do {
                j = b(cb3Var, j);
                cb3Var = cb3Var.K;
                cb3Var.getClass();
                if (cb3Var.equals(this.a.p())) {
                    break loop0;
                }
            } while (!c(cb3Var).containsKey(i4Var));
            float d = d(cb3Var, i4Var);
            long floatToRawIntBits3 = Float.floatToRawIntBits(d);
            long floatToRawIntBits4 = Float.floatToRawIntBits(d);
            floatToRawIntBits = floatToRawIntBits3 << 32;
            floatToRawIntBits2 = floatToRawIntBits4 & 4294967295L;
        }
        int round = Math.round(i4Var instanceof b22 ? Float.intBitsToFloat((int) (j & 4294967295L)) : Float.intBitsToFloat((int) (j >> 32)));
        HashMap hashMap = this.i;
        if (hashMap.containsKey(i4Var)) {
            int intValue = ((Number) v23.X(hashMap, i4Var)).intValue();
            b22 b22Var = l4.a;
            round = ((Number) i4Var.a.f(Integer.valueOf(intValue), Integer.valueOf(round))).intValue();
        }
        hashMap.put(i4Var, Integer.valueOf(round));
    }

    public long b(cb3 cb3Var, long j) {
        uj3 uj3Var = cb3Var.h0;
        if (uj3Var != null) {
            vt1 vt1Var = (vt1) uj3Var;
            float[] b = vt1Var.b();
            if (!vt1Var.G) {
                j = c33.b(j, b);
            }
        }
        return u42.H(j, cb3Var.T);
    }

    public Map c(cb3 cb3Var) {
        return cb3Var.R0().a();
    }

    public int d(cb3 cb3Var, i4 i4Var) {
        return cb3Var.l0(i4Var);
    }

    public final boolean e() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean f() {
        i();
        return this.h != null;
    }

    public final void g() {
        this.b = true;
        n4 n4Var = this.a;
        n4 q = n4Var.q();
        if (q == null) {
            return;
        }
        if (this.c) {
            q.Y();
        } else if (this.e || this.d) {
            q.requestLayout();
        }
        if (this.f) {
            n4Var.Y();
        }
        if (this.g) {
            n4Var.requestLayout();
        }
        q.a().g();
    }

    public final void h() {
        HashMap hashMap = this.i;
        hashMap.clear();
        w wVar = new w((Object) this, (byte) 3);
        n4 n4Var = this.a;
        n4Var.i(wVar);
        hashMap.putAll(c(n4Var.p()));
        this.b = false;
    }

    public final void i() {
        m4 a;
        m4 a2;
        boolean e = e();
        n4 n4Var = this.a;
        if (!e) {
            n4 q = n4Var.q();
            if (q == null) {
                return;
            }
            n4Var = q.a().h;
            if (n4Var == null || !n4Var.a().e()) {
                n4 n4Var2 = this.h;
                if (n4Var2 == null || n4Var2.a().e()) {
                    return;
                }
                n4 q2 = n4Var2.q();
                if (q2 != null && (a2 = q2.a()) != null) {
                    a2.i();
                }
                n4 q3 = n4Var2.q();
                n4Var = (q3 == null || (a = q3.a()) == null) ? null : a.h;
            }
        }
        this.h = n4Var;
    }
}
