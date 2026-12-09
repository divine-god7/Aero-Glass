package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gq3 extends m0 {
    public final cq3 q;
    public int r;
    public o25 s;
    public int t;

    public gq3(cq3 cq3Var, int i) {
        super(i, cq3Var.t);
        this.q = cq3Var;
        this.r = cq3Var.h();
        this.t = -1;
        b();
    }

    public final void a() {
        if (this.r == this.q.h()) {
            return;
        }
        kp.d();
    }

    @Override // defpackage.m0, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.o;
        cq3 cq3Var = this.q;
        cq3Var.add(i, obj);
        this.o++;
        this.p = cq3Var.b();
        this.r = cq3Var.h();
        this.t = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        cq3 cq3Var = this.q;
        Object[] objArr = cq3Var.r;
        if (objArr == null) {
            this.s = null;
            return;
        }
        int i = (cq3Var.t - 1) & (-32);
        int i2 = this.o;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (cq3Var.o / 5) + 1;
        o25 o25Var = this.s;
        if (o25Var == null) {
            this.s = new o25(objArr, i2, i, i3);
            return;
        }
        o25Var.o = i2;
        o25Var.p = i;
        o25Var.q = i3;
        Object[] objArr2 = o25Var.r;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            o25Var.r = objArr2;
        }
        objArr2[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        o25Var.s = r0;
        o25Var.b(i2 - r0, 1);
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
        o25 o25Var = this.s;
        cq3 cq3Var = this.q;
        if (o25Var == null) {
            Object[] objArr = cq3Var.s;
            this.o = i + 1;
            return objArr[i];
        }
        if (o25Var.hasNext()) {
            this.o++;
            return o25Var.next();
        }
        Object[] objArr2 = cq3Var.s;
        int i2 = this.o;
        this.o = i2 + 1;
        return objArr2[i2 - o25Var.p];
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
        o25 o25Var = this.s;
        cq3 cq3Var = this.q;
        if (o25Var == null) {
            Object[] objArr = cq3Var.s;
            int i2 = i - 1;
            this.o = i2;
            return objArr[i2];
        }
        int i3 = o25Var.p;
        if (i <= i3) {
            this.o = i - 1;
            return o25Var.previous();
        }
        Object[] objArr2 = cq3Var.s;
        int i4 = i - 1;
        this.o = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.m0, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.t;
        if (i == -1) {
            throw new IllegalStateException();
        }
        cq3 cq3Var = this.q;
        cq3Var.d(i);
        int i2 = this.t;
        if (i2 < this.o) {
            this.o = i2;
        }
        this.p = cq3Var.b();
        this.r = cq3Var.h();
        this.t = -1;
        b();
    }

    @Override // defpackage.m0, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.t;
        if (i == -1) {
            throw new IllegalStateException();
        }
        cq3 cq3Var = this.q;
        cq3Var.set(i, obj);
        this.r = cq3Var.h();
        b();
    }
}
