package defpackage;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f55 extends bn2 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f55(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // defpackage.bn2
    public final boolean f(long j, Object obj) {
        switch (this.b) {
            case u42.s /* 0 */:
                return h55.g ? h55.e(j, obj) : ((byte) ((h55.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
            default:
                return ((Unsafe) this.a).getBoolean(obj, j);
        }
    }

    @Override // defpackage.bn2
    public final double g(long j, Object obj) {
        switch (this.b) {
            case u42.s /* 0 */:
                return Double.longBitsToDouble(((Unsafe) this.a).getLong(obj, j));
            default:
                return ((Unsafe) this.a).getDouble(obj, j);
        }
    }

    @Override // defpackage.bn2
    public final float h(long j, Object obj) {
        switch (this.b) {
            case u42.s /* 0 */:
                return Float.intBitsToFloat(((Unsafe) this.a).getInt(obj, j));
            default:
                return ((Unsafe) this.a).getFloat(obj, j);
        }
    }

    @Override // defpackage.bn2
    public final void i(Object obj, long j, boolean z) {
        switch (this.b) {
            case u42.s /* 0 */:
                if (!h55.g) {
                    h55.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    h55.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                ((Unsafe) this.a).putBoolean(obj, j, z);
                break;
        }
    }

    @Override // defpackage.bn2
    public final void j(long j, Object obj, byte b) {
        switch (this.b) {
            case u42.s /* 0 */:
                if (!h55.g) {
                    h55.l(j, obj, b);
                    break;
                } else {
                    h55.k(j, obj, b);
                    break;
                }
            default:
                ((Unsafe) this.a).putByte(obj, j, b);
                break;
        }
    }

    @Override // defpackage.bn2
    public final void k(Object obj, long j, double d) {
        switch (this.b) {
            case u42.s /* 0 */:
                ((Unsafe) this.a).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                ((Unsafe) this.a).putDouble(obj, j, d);
                break;
        }
    }

    @Override // defpackage.bn2
    public final void l(Object obj, long j, float f) {
        switch (this.b) {
            case u42.s /* 0 */:
                ((Unsafe) this.a).putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                ((Unsafe) this.a).putFloat(obj, j, f);
                break;
        }
    }

    @Override // defpackage.bn2
    public boolean o() {
        switch (this.b) {
            case 1:
                if (!super.o()) {
                    return false;
                }
                try {
                    Class<?> cls = ((Unsafe) this.a).getClass();
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getByte", Object.class, cls2);
                    cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                    cls.getMethod("getBoolean", Object.class, cls2);
                    cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                    cls.getMethod("getFloat", Object.class, cls2);
                    cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                    cls.getMethod("getDouble", Object.class, cls2);
                    cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                    return true;
                } catch (Throwable th) {
                    h55.i(th);
                    return false;
                }
            default:
                return super.o();
        }
    }

    @Override // defpackage.bn2
    public final boolean p() {
        switch (this.b) {
            case u42.s /* 0 */:
                break;
            default:
                Unsafe unsafe = (Unsafe) this.a;
                if (unsafe != null) {
                    try {
                        Class<?> cls = unsafe.getClass();
                        cls.getMethod("objectFieldOffset", Field.class);
                        Class cls2 = Long.TYPE;
                        cls.getMethod("getLong", Object.class, cls2);
                        if (h55.c() != null) {
                            try {
                                Class<?> cls3 = unsafe.getClass();
                                cls3.getMethod("getByte", cls2);
                                cls3.getMethod("putByte", cls2, Byte.TYPE);
                                cls3.getMethod("getInt", cls2);
                                cls3.getMethod("putInt", cls2, Integer.TYPE);
                                cls3.getMethod("getLong", cls2);
                                cls3.getMethod("putLong", cls2, cls2);
                                cls3.getMethod("copyMemory", cls2, cls2, cls2);
                                cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                                break;
                            } catch (Throwable th) {
                                h55.i(th);
                                return false;
                            }
                        }
                    } catch (Throwable th2) {
                        h55.i(th2);
                        return false;
                    }
                }
                break;
        }
        return false;
    }
}
