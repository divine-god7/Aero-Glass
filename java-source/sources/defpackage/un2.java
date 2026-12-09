package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class un2 implements hn4 {
    public final byte o;
    public final short p;
    public final tm3 q;
    public int r;

    /* JADX WARN: Multi-variable type inference failed */
    public un2(int i, int i2, int i3) {
        this.o = i2;
        this.p = i3;
        int i4 = (i / i2) * i2;
        this.q = new tm3(b33.g0(Math.max(i4 - i3, 0), i4 + i2 + i3), o63.y);
        this.r = i;
    }

    public final void b(int i) {
        if (i != this.r) {
            this.r = i;
            byte b = this.o;
            int i2 = (i / b) * b;
            short s = this.p;
            this.q.setValue(b33.g0(Math.max(i2 - s, 0), i2 + b + s));
        }
    }

    @Override // defpackage.hn4
    public final Object getValue() {
        return (w82) this.q.getValue();
    }
}
