package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class up3 implements Iterator, uc2 {
    public final /* synthetic */ byte o;
    public final vp3 p;

    public up3(tp3 tp3Var, byte b) {
        this.o = b;
        switch (b) {
            case 1:
                this.p = new vp3(tp3Var.p, tp3Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this.p = new vp3(tp3Var.p, tp3Var);
                break;
            default:
                this.p = new vp3(tp3Var.p, tp3Var);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        vp3 vp3Var = this.p;
        switch (b) {
        }
        return vp3Var.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.o;
        vp3 vp3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new b83(vp3Var.p, vp3Var.q, vp3Var.next());
            case 1:
                vp3Var.next();
                return vp3Var.q;
            default:
                return vp3Var.next().a;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.o;
        vp3 vp3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                vp3Var.remove();
                break;
            case 1:
                vp3Var.remove();
                break;
            default:
                vp3Var.remove();
                break;
        }
    }
}
