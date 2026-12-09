package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class es2 implements Iterator, uc2 {
    public final CharSequence o;
    public byte p;
    public int q;
    public int r;
    public int s;

    public es2(CharSequence charSequence) {
        this.o = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.p;
        if (b != 0) {
            return b == 1;
        }
        if (this.s < 0) {
            this.p = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.o;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.q; i3 < length2; i3++) {
            char charAt = charSequence.charAt(i3);
            if (charAt == '\n' || charAt == '\r') {
                i = (charAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.p = (byte) 1;
                this.s = i;
                this.r = length;
                return true;
            }
        }
        i = -1;
        this.p = (byte) 1;
        this.s = i;
        this.r = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            kp.u();
            return null;
        }
        this.p = (byte) 0;
        int i = this.r;
        int i2 = this.q;
        this.q = this.s + i;
        return this.o.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
