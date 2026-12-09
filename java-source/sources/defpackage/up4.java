package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class up4 extends bg4 implements in4 {
    public up4(int i) {
        super(1, Integer.MAX_VALUE, b10.p);
        r(Integer.valueOf(i));
    }

    @Override // defpackage.in4
    public final Object getValue() {
        Integer valueOf;
        synchronized (this) {
            Object[] objArr = this.v;
            objArr.getClass();
            valueOf = Integer.valueOf(((Number) objArr[((int) ((this.w + ((int) ((p() + this.y) - this.w))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return valueOf;
    }

    public final void x(int i) {
        synchronized (this) {
            Object[] objArr = this.v;
            objArr.getClass();
            r(Integer.valueOf(((Number) objArr[((int) ((this.w + ((int) ((p() + this.y) - this.w))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
