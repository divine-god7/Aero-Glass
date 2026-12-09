package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hq3 extends n0 {
    public final dq3 q;
    public int r;
    public p25 s;
    public int t;

    public hq3(dq3 dq3Var, int i) {
        super(i, dq3Var.v);
        this.q = dq3Var;
        this.r = dq3Var.h();
        this.t = -1;
        b();
    }

    public final void a() {
        if (this.r == this.q.h()) {
            return;
        }
        kp.d();
    }

    @Override // defpackage.n0, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.o;
        dq3 dq3Var = this.q;
        dq3Var.add(i, obj);
        this.o++;
        this.p = dq3Var.b();
        this.r = dq3Var.h();
        this.t = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        dq3 dq3Var = this.q;
        Object[] objArr = dq3Var.t;
        if (objArr == null) {
            this.s = null;
            return;
        }
        int i = (dq3Var.v - 1) & (-32);
        int i2 = this.o;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (dq3Var.r / 5) + 1;
        p25 p25Var = this.s;
        if (p25Var == null) {
            this.s = new p25(objArr, i2, i, i3);
            return;
        }
        p25Var.o = i2;
        p25Var.p = i;
        p25Var.q = i3;
        Object[] objArr2 = p25Var.r;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            p25Var.r = objArr2;
        }
        objArr2[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        p25Var.s = r0;
        p25Var.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            kp.u();
            return null;
        }
        int i = this.o;
        this.t = i;
        p25 p25Var = this.s;
        dq3 dq3Var = this.q;
        if (p25Var == null) {
            Object[] objArr = dq3Var.u;
            this.o = i + 1;
            return objArr[i];
        }
        if (p25Var.hasNext()) {
            this.o++;
            return p25Var.next();
        }
        Object[] objArr2 = dq3Var.u;
        int i2 = this.o;
        this.o = i2 + 1;
        return objArr2[i2 - p25Var.p];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            kp.u();
            return null;
        }
        int i = this.o;
        this.t = i - 1;
        p25 p25Var = this.s;
        dq3 dq3Var = this.q;
        if (p25Var == null) {
            Object[] objArr = dq3Var.u;
            int i2 = i - 1;
            this.o = i2;
            return objArr[i2];
        }
        int i3 = p25Var.p;
        if (i <= i3) {
            this.o = i - 1;
            return p25Var.previous();
        }
        Object[] objArr2 = dq3Var.u;
        int i4 = i - 1;
        this.o = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.n0, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.t;
        if (i == -1) {
            throw new IllegalStateException();
        }
        dq3 dq3Var = this.q;
        dq3Var.d(i);
        int i2 = this.t;
        if (i2 < this.o) {
            this.o = i2;
        }
        this.p = dq3Var.b();
        this.r = dq3Var.h();
        this.t = -1;
        b();
    }

    @Override // defpackage.n0, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.t;
        if (i == -1) {
            throw new IllegalStateException();
        }
        dq3 dq3Var = this.q;
        dq3Var.set(i, obj);
        this.r = dq3Var.h();
        b();
    }
}
