package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pm2 implements j33 {
    public final rm2 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final j33 e;
    public final float f;
    public final boolean g;
    public final ai0 h;
    public final tu0 i;
    public final int j;
    public final bg1 k;
    public final bg1 l;
    public final int m;
    public final List n;
    public final int o;
    public final int p;
    public final int q;
    public final li3 r;
    public final int s;
    public final int t;

    public pm2(rm2 rm2Var, int i, boolean z, float f, j33 j33Var, float f2, boolean z2, ai0 ai0Var, tu0 tu0Var, int i2, bg1 bg1Var, bg1 bg1Var2, int i3, List list, int i4, int i5, int i6, li3 li3Var, int i7, int i8) {
        this.a = rm2Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = j33Var;
        this.f = f2;
        this.g = z2;
        this.h = ai0Var;
        this.i = tu0Var;
        this.j = i2;
        this.k = bg1Var;
        this.l = bg1Var2;
        this.m = i3;
        this.n = list;
        this.o = i4;
        this.p = i5;
        this.q = i6;
        this.r = li3Var;
        this.s = i7;
        this.t = i8;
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

    public final pm2 h(int i, boolean z) {
        rm2 rm2Var;
        int i2;
        if (this.g) {
            return null;
        }
        List list = this.n;
        if (list.isEmpty() || (rm2Var = this.a) == null) {
            return null;
        }
        int i3 = rm2Var.g;
        int i4 = this.b - i;
        if (i4 < 0 || i4 >= i3) {
            return null;
        }
        qm2 qm2Var = (qm2) v70.v0(list);
        qm2 qm2Var2 = (qm2) v70.C0(list);
        if (qm2Var.s || qm2Var2.s) {
            return null;
        }
        int i5 = this.p;
        int i6 = this.o;
        li3 li3Var = this.r;
        if (i < 0) {
            if (Math.min((qm2Var.i() + j27.a(qm2Var, li3Var)) - i6, (qm2Var2.i() + j27.a(qm2Var2, li3Var)) - i5) <= (-i)) {
                return null;
            }
        } else if (Math.min(i6 - j27.a(qm2Var, li3Var), i5 - j27.a(qm2Var2, li3Var)) <= i) {
            return null;
        }
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            qm2 qm2Var3 = (qm2) list.get(i7);
            qm2Var3.getClass();
            if (qm2Var3.s) {
                i2 = i4;
            } else {
                long j = qm2Var3.p;
                i2 = i4;
                qm2Var3.p = (((int) (j >> 32)) << 32) | ((((int) (j & 4294967295L)) + i) & 4294967295L);
                if (z) {
                    int size2 = qm2Var3.e.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        qm2Var3.h.a(i8, qm2Var3.b);
                    }
                }
            }
            i7++;
            i4 = i2;
        }
        return new pm2(this.a, i4, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, list, this.o, this.p, this.q, li3Var, this.s, this.t);
    }

    public final long i() {
        j33 j33Var = this.e;
        return (j33Var.g() << 32) | (j33Var.d() & 4294967295L);
    }
}
