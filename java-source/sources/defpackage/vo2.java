package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vo2 implements j33 {
    public final wo2 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final j33 e;
    public final float f;
    public final boolean g;
    public final ai0 h;
    public final tu0 i;
    public final long j;
    public final int k;
    public final List l;
    public final int m;
    public final int n;
    public final int o;
    public final li3 p;
    public final int q;
    public final int r;

    public vo2(wo2 wo2Var, int i, boolean z, float f, j33 j33Var, float f2, boolean z2, ai0 ai0Var, tu0 tu0Var, long j, int i2, List list, int i3, int i4, int i5, li3 li3Var, int i6, int i7) {
        this.a = wo2Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = j33Var;
        this.f = f2;
        this.g = z2;
        this.h = ai0Var;
        this.i = tu0Var;
        this.j = j;
        this.k = i2;
        this.l = list;
        this.m = i3;
        this.n = i4;
        this.o = i5;
        this.p = li3Var;
        this.q = i6;
        this.r = i7;
    }

    @Override // defpackage.j33
    public final Map a() {
        return this.e.a();
    }

    @Override // defpackage.j33
    public final void b() {
        this.e.b();
    }

    @Override // defpackage.j33
    public final pg1 c() {
        return this.e.c();
    }

    @Override // defpackage.j33
    public final int d() {
        return this.e.d();
    }

    @Override // defpackage.j33
    public final bg1 e() {
        return this.e.e();
    }

    @Override // defpackage.j33
    public final bg1 f() {
        return this.e.f();
    }

    @Override // defpackage.j33
    public final int g() {
        return this.e.g();
    }

    public final vo2 h(int i, boolean z) {
        wo2 wo2Var;
        if (this.g) {
            return null;
        }
        List list = this.l;
        if (list.isEmpty() || (wo2Var = this.a) == null) {
            return null;
        }
        int i2 = wo2Var.i();
        int i3 = this.b - i;
        if (i3 < 0 || i3 >= i2) {
            return null;
        }
        wo2 wo2Var2 = (wo2) v70.v0(list);
        wo2 wo2Var3 = (wo2) v70.C0(list);
        if (wo2Var2.o || wo2Var3.o) {
            return null;
        }
        int i4 = wo2Var2.j;
        int i5 = this.n;
        int i6 = this.m;
        if (i < 0) {
            if (Math.min((wo2Var2.i() + i4) - i6, (wo2Var3.i() + wo2Var3.j) - i5) <= (-i)) {
                return null;
            }
        } else if (Math.min(i6 - i4, i5 - wo2Var3.j) <= i) {
            return null;
        }
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            wo2 wo2Var4 = (wo2) list.get(i7);
            wo2Var4.getClass();
            int[] iArr = wo2Var4.q;
            if (!wo2Var4.o) {
                wo2Var4.j += i;
                int length = iArr.length;
                for (int i8 = 0; i8 < length; i8++) {
                    if ((i8 & 1) != 0) {
                        iArr[i8] = iArr[i8] + i;
                    }
                }
                if (z) {
                    int size2 = wo2Var4.b.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        wo2Var4.i.a(i9, wo2Var4.g);
                    }
                }
            }
        }
        return new vo2(this.a, i3, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, list, this.m, this.n, this.o, this.p, this.q, this.r);
    }

    public final long i() {
        j33 j33Var = this.e;
        return (j33Var.g() << 32) | (j33Var.d() & 4294967295L);
    }
}
