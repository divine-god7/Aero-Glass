package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xp3 implements Iterator, uc2 {
    public final /* synthetic */ byte o;
    public final yp3 p;

    public xp3(sp3 sp3Var, byte b) {
        this.o = b;
        switch (b) {
            case 1:
                this.p = new yp3(sp3Var.o, sp3Var.q, (byte) 0);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this.p = new yp3(sp3Var.o, sp3Var.q, (byte) 0);
                break;
            default:
                this.p = new yp3(sp3Var.o, sp3Var.q, (byte) 0);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        yp3 yp3Var = this.p;
        switch (b) {
        }
        return yp3Var.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.o;
        yp3 yp3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new w13(yp3Var.p, yp3Var.a().a, (byte) 0);
            case 1:
                Object obj = yp3Var.p;
                yp3Var.a();
                return obj;
            default:
                return yp3Var.a().a;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
