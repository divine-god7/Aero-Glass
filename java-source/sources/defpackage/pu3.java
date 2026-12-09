package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pu3 extends uh1 {
    private static final pu3 DEFAULT_INSTANCE;
    private static volatile wm3 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private j92 strings_ = sw3.f();

    static {
        pu3 pu3Var = new pu3();
        DEFAULT_INSTANCE = pu3Var;
        uh1.j(pu3.class, pu3Var);
    }

    public static pu3 n() {
        return DEFAULT_INSTANCE;
    }

    public static ou3 p() {
        return (ou3) ((sh1) DEFAULT_INSTANCE.c(5));
    }

    @Override // defpackage.uh1
    public final Object c(int i) {
        wm3 wm3Var;
        switch (ru3.D(i)) {
            case u42.s /* 0 */:
                return (byte) 1;
            case 1:
                return null;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new vx3(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new pu3();
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new ou3();
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                wm3 wm3Var2 = PARSER;
                if (wm3Var2 != null) {
                    return wm3Var2;
                }
                synchronized (pu3.class) {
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

    public final void m(Iterable iterable) {
        x0 x0Var = (x0) this.strings_;
        if (!x0Var.d()) {
            sw3 sw3Var = (sw3) x0Var;
            int size = sw3Var.size();
            this.strings_ = sw3Var.i(size == 0 ? 10 : size * 2);
        }
        sh1.a(iterable, this.strings_);
    }

    public final j92 o() {
        return this.strings_;
    }
}
