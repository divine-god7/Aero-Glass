package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qm2 implements tn2 {
    public final int a;
    public final Object b;
    public final int c;
    public final pk2 d;
    public final List e;
    public final long f;
    public final Object g;
    public final fi h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public int n = Integer.MIN_VALUE;
    public final long o;
    public long p;
    public int q;
    public int r;
    public boolean s;

    public qm2(int i, Object obj, int i2, int i3, pk2 pk2Var, int i4, int i5, List list, long j, Object obj2, fi fiVar, long j2, int i6, int i7) {
        this.a = i;
        this.b = obj;
        this.c = i2;
        this.d = pk2Var;
        this.e = list;
        this.f = j;
        this.g = obj2;
        this.h = fiVar;
        this.i = i6;
        this.j = i7;
        int size = list.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i8 = Math.max(i8, ((ar3) list.get(i9)).p);
        }
        this.k = i8;
        this.m = i3;
        this.l = i8;
        this.o = (this.c << 32) | (i8 & 4294967295L);
        this.p = 0L;
        this.q = -1;
        this.r = -1;
    }

    @Override // defpackage.tn2
    public final int a() {
        return this.j;
    }

    @Override // defpackage.tn2
    public final void b(int i, int i2, int i3) {
        k(i, 0, i2, i3, -1, -1);
    }

    @Override // defpackage.tn2
    public final long c(int i) {
        return this.p;
    }

    @Override // defpackage.tn2
    public final int d() {
        return this.i;
    }

    @Override // defpackage.tn2
    public final int e() {
        return this.l;
    }

    @Override // defpackage.tn2
    public final void f() {
        this.s = true;
    }

    @Override // defpackage.tn2
    public final List g() {
        return this.e;
    }

    @Override // defpackage.tn2
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.tn2
    public final Object getKey() {
        return this.b;
    }

    @Override // defpackage.tn2
    public final int h() {
        return this.m;
    }

    public final int i() {
        return this.l + this.m;
    }

    public final void j(zq3 zq3Var) {
        if (this.n == Integer.MIN_VALUE) {
            k72.a("position() should be called first");
        }
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ar3 ar3Var = (ar3) list.get(i);
            int i2 = ar3Var.p;
            long j = this.p;
            this.h.a(i, this.b);
            zq3.q(zq3Var, ar3Var, t82.c(j, this.f), null, 6);
        }
    }

    public final void k(int i, int i2, int i3, int i4, int i5, int i6) {
        this.n = i4;
        if (this.d == pk2.p) {
            i2 = (i3 - i2) - this.c;
        }
        this.p = (i2 << 32) | (i & 4294967295L);
        this.q = i5;
        this.r = i6;
    }
}
