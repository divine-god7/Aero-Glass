package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class su3 extends uh1 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final su3 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile wm3 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        su3 su3Var = new su3();
        DEFAULT_INSTANCE = su3Var;
        uh1.j(su3.class, su3Var);
    }

    public static su3 o() {
        return DEFAULT_INSTANCE;
    }

    public static qu3 w() {
        return (qu3) ((sh1) DEFAULT_INSTANCE.c(5));
    }

    public final void A(float f) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f);
    }

    public final void B(int i) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i);
    }

    public final void C(long j) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j);
    }

    public final void D(String str) {
        this.valueCase_ = 5;
        this.value_ = str;
    }

    public final void E(pu3 pu3Var) {
        this.value_ = pu3Var;
        this.valueCase_ = 6;
    }

    @Override // defpackage.uh1
    public final Object c(int i) {
        wm3 wm3Var;
        switch (ru3.D(i)) {
            case u42.s /* 0 */:
                return (byte) 1;
            case 1:
                return null;
            case FLOAT_FIELD_NUMBER /* 2 */:
                return new vx3(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", pu3.class});
            case INTEGER_FIELD_NUMBER /* 3 */:
                return new su3();
            case LONG_FIELD_NUMBER /* 4 */:
                return new qu3();
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                wm3 wm3Var2 = PARSER;
                if (wm3Var2 != null) {
                    return wm3Var2;
                }
                synchronized (su3.class) {
                    try {
                        wm3Var = PARSER;
                        if (wm3Var == null) {
                            wm3Var = new th1();
                            PARSER = wm3Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return wm3Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean m() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final i20 n() {
        return this.valueCase_ == 8 ? (i20) this.value_ : i20.q;
    }

    public final double p() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float q() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int r() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long s() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public final String t() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final pu3 u() {
        return this.valueCase_ == 6 ? (pu3) this.value_ : pu3.n();
    }

    public final int v() {
        switch (this.valueCase_) {
            case u42.s /* 0 */:
                return 9;
            case 1:
                return 1;
            case FLOAT_FIELD_NUMBER /* 2 */:
                return 2;
            case INTEGER_FIELD_NUMBER /* 3 */:
                return 3;
            case LONG_FIELD_NUMBER /* 4 */:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case DOUBLE_FIELD_NUMBER /* 7 */:
                return 7;
            case BYTES_FIELD_NUMBER /* 8 */:
                return 8;
            default:
                return 0;
        }
    }

    public final void x(boolean z) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z);
    }

    public final void y(i20 i20Var) {
        this.valueCase_ = 8;
        this.value_ = i20Var;
    }

    public final void z(double d) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d);
    }
}
