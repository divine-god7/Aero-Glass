package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wo2 implements tn2 {
    public final int a;
    public final List b;
    public final fy c;
    public final pk2 d;
    public final int e;
    public final long f;
    public final Object g;
    public final Object h;
    public final fi i;
    public int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public boolean o;
    public int p = Integer.MIN_VALUE;
    public final int[] q;

    public wo2(int i, List list, fy fyVar, pk2 pk2Var, int i2, int i3, int i4, long j, Object obj, Object obj2, fi fiVar, long j2) {
        this.a = i;
        this.b = list;
        this.c = fyVar;
        this.d = pk2Var;
        this.e = i4;
        this.f = j;
        this.g = obj;
        this.h = obj2;
        this.i = fiVar;
        int size = list.size();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            ar3 ar3Var = (ar3) list.get(i7);
            i5 += ar3Var.p;
            i6 = Math.max(i6, ar3Var.o);
        }
        this.k = i5;
        this.n = i6;
        this.q = new int[this.b.size() * 2];
        this.m = this.e;
        this.l = i5;
    }

    @Override // defpackage.tn2
    public final int a() {
        return 1;
    }

    @Override // defpackage.tn2
    public final void b(int i, int i2, int i3) {
        k(i, i2, i3);
    }

    @Override // defpackage.tn2
    public final long c(int i) {
        if (i == 0 && this.b.size() == 0) {
            return this.j & 4294967295L;
        }
        int[] iArr = this.q;
        return (iArr[r5 + 1] & 4294967295L) | (iArr[i * 2] << 32);
    }

    @Override // defpackage.tn2
    public final int d() {
        return 0;
    }

    @Override // defpackage.tn2
    public final int e() {
        return this.l;
    }

    @Override // defpackage.tn2
    public final void f() {
        this.o = true;
    }

    @Override // defpackage.tn2
    public final List g() {
        return this.b;
    }

    @Override // defpackage.tn2
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.tn2
    public final Object getKey() {
        return this.g;
    }

    @Override // defpackage.tn2
    public final int h() {
        return this.m;
    }

    public final int i() {
        int i = this.l + this.m;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final void j(zq3 zq3Var) {
        if (this.p == Integer.MIN_VALUE) {
            k72.a("position() should be called first");
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ar3 ar3Var = (ar3) list.get(i);
            int i2 = ar3Var.p;
            long c = c(i);
            this.i.a(i, this.g);
            zq3.q(zq3Var, ar3Var, t82.c(c, this.f), null, 6);
        }
    }

    public final void k(int i, int i2, int i3) {
        this.j = i;
        this.p = i3;
        List list = this.b;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            ar3 ar3Var = (ar3) list.get(i4);
            int i5 = i4 * 2;
            fy fyVar = this.c;
            if (fyVar == null) {
                throw ru3.A("null horizontalAlignment when isVertical == true");
            }
            int a = fyVar.a(ar3Var.o, i2, this.d);
            int[] iArr = this.q;
            iArr[i5] = a;
            iArr[i5 + 1] = i;
            i += ar3Var.p;
        }
    }
}
