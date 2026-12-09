package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dp5 implements Iterator {
    public final /* synthetic */ byte o;
    public int p = 0;
    public final /* synthetic */ AbstractSet q;

    public /* synthetic */ dp5(AbstractSet abstractSet, byte b) {
        this.o = b;
        this.q = abstractSet;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        AbstractSet abstractSet = this.q;
        switch (b) {
            case u42.s /* 0 */:
                if (this.p < ((fp5) ((sp) abstractSet).p).e) {
                    break;
                }
                break;
            default:
                hq5 hq5Var = (hq5) abstractSet;
                if (this.p < hq5Var.d() - hq5Var.b()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.o;
        AbstractSet abstractSet = this.q;
        switch (b) {
            case u42.s /* 0 */:
                int i = this.p;
                this.p = i + 1;
                fp5 fp5Var = (fp5) ((sp) abstractSet).p;
                return fp5Var.d(fp5Var.d[i] & 31);
            default:
                int i2 = this.p;
                hq5 hq5Var = (hq5) abstractSet;
                if (i2 >= hq5Var.d() - hq5Var.b()) {
                    kp.u();
                    return null;
                }
                iq5 iq5Var = hq5Var.p;
                Object obj = iq5Var.o[hq5Var.b() + i2];
                this.p = i2 + 1;
                return obj;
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
}
