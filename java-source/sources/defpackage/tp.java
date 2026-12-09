package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tp implements Iterator, uc2 {
    public int o;
    public int p;
    public boolean q;
    public final /* synthetic */ byte r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tp(xp xpVar, byte b) {
        this(xpVar.q);
        this.r = b;
        switch (b) {
            case 1:
                this.s = xpVar;
                this(xpVar.q);
                break;
            default:
                this.s = xpVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.p < this.o;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object e;
        if (!hasNext()) {
            kp.u();
            return null;
        }
        int i = this.p;
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case u42.s /* 0 */:
                e = ((xp) obj).e(i);
                break;
            case 1:
                e = ((xp) obj).h(i);
                break;
            default:
                e = ((zp) obj).p[i];
                break;
        }
        this.p++;
        this.q = true;
        return e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.q) {
            kp.w("Call next() before removing an element.");
            return;
        }
        int i = this.p - 1;
        this.p = i;
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case u42.s /* 0 */:
                ((xp) obj).f(i);
                break;
            case 1:
                ((xp) obj).f(i);
                break;
            default:
                ((zp) obj).b(i);
                break;
        }
        this.o--;
        this.q = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tp(zp zpVar) {
        this(zpVar.q);
        this.r = (byte) 2;
        this.s = zpVar;
    }

    public tp(int i) {
        this.o = i;
    }
}
