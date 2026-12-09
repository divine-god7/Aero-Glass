package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ep3 implements Iterator, uc2 {
    public final /* synthetic */ byte o = 2;
    public final Iterator p;

    public ep3(zo3 zo3Var) {
        t25[] t25VarArr = new t25[8];
        for (int i = 0; i < 8; i++) {
            t25VarArr[i] = new y25(this);
        }
        this.p = new bp3(zo3Var, t25VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.o) {
            case u42.s /* 0 */:
                return ((ap3) this.p).q;
            case 1:
                return ((bp3) this.p).q;
            default:
                return this.p.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.o) {
            case u42.s /* 0 */:
                return (Map.Entry) ((ap3) this.p).next();
            case 1:
                return (Map.Entry) ((bp3) this.p).next();
            default:
                return (n65) this.p.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.o) {
            case u42.s /* 0 */:
                ((ap3) this.p).remove();
                return;
            case 1:
                ((bp3) this.p).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ep3(yo3 yo3Var) {
        s25[] s25VarArr = new s25[8];
        for (int i = 0; i < 8; i++) {
            s25VarArr[i] = new x25(this);
        }
        this.p = new ap3(yo3Var, s25VarArr);
    }

    public ep3(l65 l65Var) {
        this.p = l65Var.x.iterator();
    }
}
