package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w25 extends t25 {
    public final /* synthetic */ byte r;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.r) {
            case u42.s /* 0 */:
                int i = this.q;
                this.q = i + 2;
                return this.o[i];
            default:
                int i2 = this.q;
                this.q = i2 + 2;
                return this.o[i2 + 1];
        }
    }
}
