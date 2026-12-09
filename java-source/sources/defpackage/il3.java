package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class il3 implements j33 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final li3 e;
    public final int f;
    public final int g;
    public final int h;
    public final m33 i;
    public final m33 j;
    public final float k;
    public final int l;
    public final boolean m;
    public final vi4 n;
    public final j33 o;
    public final boolean p;
    public final List q;
    public final List r;
    public final ai0 s;
    public final tu0 t;
    public final long u;

    public il3(List list, int i, int i2, int i3, li3 li3Var, int i4, int i5, int i6, m33 m33Var, m33 m33Var2, float f, int i7, boolean z, vi4 vi4Var, j33 j33Var, boolean z2, List list2, List list3, ai0 ai0Var, tu0 tu0Var, long j) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = li3Var;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = m33Var;
        this.j = m33Var2;
        this.k = f;
        this.l = i7;
        this.m = z;
        this.n = vi4Var;
        this.o = j33Var;
        this.p = z2;
        this.q = list2;
        this.r = list3;
        this.s = ai0Var;
        this.t = tu0Var;
        this.u = j;
    }

    @Override // defpackage.j33
    public final Map a() {
        return this.o.a();
    }

    @Override // defpackage.j33
    public final void b() {
        this.o.b();
    }

    @Override // defpackage.j33
    public final pg1 c() {
        return this.o.c();
    }

    @Override // defpackage.j33
    public final int d() {
        return this.o.d();
    }

    @Override // defpackage.j33
    public final bg1 e() {
        return this.o.e();
    }

    @Override // defpackage.j33
    public final bg1 f() {
        return this.o.f();
    }

    @Override // defpackage.j33
    public final int g() {
        return this.o.g();
    }

    public final il3 h(int i) {
        int i2;
        int i3 = this.b + this.c;
        if (this.p) {
            return null;
        }
        List list = this.a;
        if (list.isEmpty() || this.i == null || (i2 = this.l - i) < 0 || i2 >= i3) {
            return null;
        }
        float f = this.k - (i3 != 0 ? i / i3 : 0.0f);
        if (this.j == null || f >= 0.5f || f <= -0.5f) {
            return null;
        }
        m33 m33Var = (m33) v70.v0(list);
        m33 m33Var2 = (m33) v70.C0(list);
        int i4 = this.g;
        int i5 = this.f;
        if (i < 0) {
            if (Math.min((m33Var.k + i3) - i5, (m33Var2.k + i3) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - m33Var.k, i4 - m33Var2.k) <= i) {
            return null;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((m33) list.get(i6)).a(i);
        }
        List list2 = this.q;
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((m33) list2.get(i7)).a(i);
        }
        List list3 = this.r;
        int size3 = list3.size();
        for (int i8 = 0; i8 < size3; i8++) {
            ((m33) list3.get(i8)).a(i);
        }
        return new il3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, f, i2, this.m || i > 0, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public final long i() {
        j33 j33Var = this.o;
        return (j33Var.g() << 32) | (j33Var.d() & 4294967295L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ il3(int r24, int r25, int r26, defpackage.li3 r27, int r28, int r29, int r30, defpackage.vi4 r31, defpackage.j33 r32, defpackage.ai0 r33, defpackage.tu0 r34, long r35) {
        /*
            r23 = this;
            r13 = 0
            r16 = 0
            s31 r1 = defpackage.s31.o
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r17 = r1
            r18 = r1
            r0 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r14 = r31
            r15 = r32
            r19 = r33
            r20 = r34
            r21 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il3.<init>(int, int, int, li3, int, int, int, vi4, j33, ai0, tu0, long):void");
    }
}
