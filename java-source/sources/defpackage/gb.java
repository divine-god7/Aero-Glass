package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gb extends f53 implements lc0, g01, mk2 {
    public final u73 C;
    public final boolean D;
    public final float E;
    public final qs1 F;
    public final rr0 G;
    public jz3 H;
    public float I;
    public boolean K;
    public o34 M;
    public p34 N;
    public long J = 0;
    public final h83 L = new h83();

    public gb(u73 u73Var, boolean z, float f, qs1 qs1Var, rr0 rr0Var) {
        this.C = u73Var;
        this.D = z;
        this.E = f;
        this.F = qs1Var;
        this.G = rr0Var;
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.f53
    public final void W0() {
        kp0.M(S0(), null, new gy1(this, null, (byte) 26), 3);
    }

    @Override // defpackage.f53
    public final void X0() {
        o34 o34Var = this.M;
        if (o34Var != null) {
            this.N = null;
            o35.P(this);
            q72 q72Var = o34Var.r;
            p34 p34Var = (p34) ((LinkedHashMap) q72Var.p).get(this);
            if (p34Var != null) {
                p34Var.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) q72Var.p;
                p34 p34Var2 = (p34) linkedHashMap.get(this);
                if (p34Var2 != null) {
                }
                linkedHashMap.remove(this);
                o34Var.q.add(p34Var);
            }
        }
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        d40 d40Var = il2Var.o;
        il2Var.a();
        jz3 jz3Var = this.H;
        if (jz3Var != null) {
            float f = this.I;
            long j = this.F.j();
            float floatValue = ((Number) ((re) jz3Var.c).d()).floatValue();
            if (floatValue > 0.0f) {
                long b = b80.b(floatValue, j);
                if (jz3Var.a) {
                    float intBitsToFloat = Float.intBitsToFloat((int) (d40Var.d() >> 32));
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (d40Var.d() & 4294967295L));
                    sk skVar = d40Var.p;
                    long t = skVar.t();
                    skVar.i().o();
                    try {
                        ((m04) skVar.o).e(0.0f, 0.0f, intBitsToFloat, intBitsToFloat2, 1);
                        h01.a0(il2Var, b, f, 0L, 0.0f, null, 124);
                    } finally {
                        ru3.w(skVar, t);
                    }
                } else {
                    h01.a0(il2Var, b, f, 0L, 0.0f, null, 124);
                }
            }
        }
        b40 i = d40Var.p.i();
        p34 p34Var = this.N;
        if (p34Var != null) {
            long j2 = this.J;
            int W = b33.W(this.I);
            long j3 = this.F.j();
            this.G.a();
            p34Var.e(W, j2, j3);
            p34Var.draw(p5.b(i));
        }
    }

    @Override // defpackage.mk2, defpackage.n33
    public final void c(long j) {
        float D;
        this.K = true;
        tu0 tu0Var = x92.X(this).M;
        this.J = x92.j0(j);
        float f = this.E;
        if (Float.isNaN(f)) {
            long j2 = this.J;
            float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            D = qc3.d((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)) / 2.0f;
            if (this.D) {
                D += tu0Var.D(10.0f);
            }
        } else {
            D = tu0Var.D(f);
        }
        this.I = D;
        h83 h83Var = this.L;
        Object[] objArr = h83Var.a;
        int i = h83Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            e1((fv3) objArr[i2]);
        }
        h83Var.d();
    }

    public final void e1(fv3 fv3Var) {
        p34 p34Var;
        if (!(fv3Var instanceof dv3)) {
            if (fv3Var instanceof ev3) {
                p34 p34Var2 = this.N;
                if (p34Var2 != null) {
                    p34Var2.d();
                    return;
                }
                return;
            }
            if (!(fv3Var instanceof cv3) || (p34Var = this.N) == null) {
                return;
            }
            p34Var.d();
            return;
        }
        dv3 dv3Var = (dv3) fv3Var;
        long j = this.J;
        float f = this.I;
        o34 o34Var = this.M;
        if (o34Var == null) {
            Object obj = (View) x92.s(this, e7.f);
            while (!(obj instanceof ViewGroup)) {
                Object parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    kp.h("Couldn't find a valid parent for ", obj, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?");
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    o34 o34Var2 = new o34(viewGroup.getContext());
                    viewGroup.addView(o34Var2);
                    o34Var = o34Var2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof o34) {
                        o34Var = (o34) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.M = o34Var;
        }
        ArrayList arrayList = o34Var.p;
        q72 q72Var = o34Var.r;
        LinkedHashMap linkedHashMap = (LinkedHashMap) q72Var.p;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) q72Var.p;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) q72Var.q;
        p34 p34Var3 = (p34) linkedHashMap.get(this);
        if (p34Var3 == null) {
            ArrayList arrayList2 = o34Var.q;
            arrayList2.getClass();
            p34Var3 = (p34) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (p34Var3 == null) {
                if (o34Var.s > w70.G(arrayList)) {
                    p34Var3 = new p34(o34Var.getContext());
                    o34Var.addView(p34Var3);
                    arrayList.add(p34Var3);
                } else {
                    p34Var3 = (p34) arrayList.get(o34Var.s);
                    gb gbVar = (gb) linkedHashMap3.get(p34Var3);
                    if (gbVar != null) {
                        gbVar.N = null;
                        o35.P(gbVar);
                        p34 p34Var4 = (p34) linkedHashMap2.get(gbVar);
                        if (p34Var4 != null) {
                        }
                        linkedHashMap2.remove(gbVar);
                        p34Var3.c();
                    }
                }
                int i2 = o34Var.s;
                if (i2 < o34Var.o - 1) {
                    o34Var.s = i2 + 1;
                } else {
                    o34Var.s = 0;
                }
            }
            linkedHashMap2.put(this, p34Var3);
            linkedHashMap3.put(p34Var3, this);
        }
        p34 p34Var5 = p34Var3;
        int W = b33.W(f);
        long j2 = this.F.j();
        this.G.a();
        p34Var5.b(dv3Var, this.D, j, W, j2, new la(this, (byte) 1));
        this.N = p34Var5;
        o35.P(this);
    }
}
