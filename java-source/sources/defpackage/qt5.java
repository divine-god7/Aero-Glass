package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qt5 extends ur5 {
    public final /* synthetic */ byte p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qt5(Unsafe unsafe, byte b) {
        super(unsafe);
        this.p = b;
    }

    @Override // defpackage.ur5
    public final void B(Object obj, long j, double d) {
        switch (this.p) {
            case u42.s /* 0 */:
                ((Unsafe) this.o).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                ((Unsafe) this.o).putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.ur5
    public final boolean n(long j, Object obj) {
        switch (this.p) {
            case u42.s /* 0 */:
                if (!tt5.e) {
                    break;
                } else {
                    break;
                }
            default:
                if (!tt5.e) {
                    break;
                } else {
                    break;
                }
        }
        return tt5.j(j, obj);
    }

    @Override // defpackage.ur5
    public final void q(Object obj, long j, boolean z) {
        switch (this.p) {
            case u42.s /* 0 */:
                if (!tt5.e) {
                    tt5.l(obj, j, z);
                    break;
                } else {
                    tt5.k(obj, j, z);
                    break;
                }
            default:
                if (!tt5.e) {
                    tt5.l(obj, j, z);
                    break;
                } else {
                    tt5.k(obj, j, z);
                    break;
                }
        }
    }

    @Override // defpackage.ur5
    public final float s(long j, Object obj) {
        switch (this.p) {
        }
        return Float.intBitsToFloat(((Unsafe) this.o).getInt(obj, j));
    }

    @Override // defpackage.ur5
    public final void w(Object obj, long j, float f) {
        switch (this.p) {
            case u42.s /* 0 */:
                ((Unsafe) this.o).putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                ((Unsafe) this.o).putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.ur5
    public final double y(long j, Object obj) {
        switch (this.p) {
        }
        return Double.longBitsToDouble(((Unsafe) this.o).getLong(obj, j));
    }
}
