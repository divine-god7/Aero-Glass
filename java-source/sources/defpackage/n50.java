package defpackage;

import java.text.CharacterIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n50 implements CharacterIterator {
    public final CharSequence o;
    public final int p;
    public int q = 0;

    public n50(CharSequence charSequence, int i) {
        this.o = charSequence;
        this.p = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.q;
        if (i == this.p) {
            return (char) 65535;
        }
        return this.o.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.q = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.p;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.q;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.p;
        if (i == 0) {
            this.q = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.q = i2;
        return this.o.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.q + 1;
        this.q = i;
        int i2 = this.p;
        if (i < i2) {
            return this.o.charAt(i);
        }
        this.q = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.q;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.q = i2;
        return this.o.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.p || i < 0) {
            kp.q("invalid position");
            return (char) 0;
        }
        this.q = i;
        return current();
    }
}
