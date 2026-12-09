package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f20 implements Iterator {
    public final /* synthetic */ byte o = 0;
    public int p = 0;
    public final int q;
    public final /* synthetic */ Object r;

    public f20(ir5 ir5Var) {
        this.r = ir5Var;
        this.q = ir5Var.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.o) {
            case u42.s /* 0 */:
                if (this.p < this.q) {
                }
                break;
            default:
                if (this.p < this.q) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b;
        byte b2 = this.o;
        Object obj = this.r;
        int i = this.q;
        switch (b2) {
            case u42.s /* 0 */:
                int i2 = this.p;
                if (i2 < i) {
                    this.p = i2 + 1;
                    b = ((i20) obj).i(i2);
                } else {
                    kp.u();
                    b = 0;
                }
                return Byte.valueOf(b);
            default:
                int i3 = this.p;
                if (i3 < i) {
                    this.p = i3 + 1;
                    return Byte.valueOf(((ir5) obj).b(i3));
                }
                kp.u();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public f20(i20 i20Var) {
        this.r = i20Var;
        this.q = i20Var.size();
    }
}
