package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ii3 implements zw3 {
    public static final jp c = new jp((byte) 28);
    public static final t51 d = new t51((byte) 4);
    public ar0 a;
    public volatile zw3 b;

    public ii3(jp jpVar, zw3 zw3Var) {
        this.a = jpVar;
        this.b = zw3Var;
    }

    public static ii3 a() {
        return new ii3(c, d);
    }

    public static ii3 b(zw3 zw3Var) {
        return new ii3(null, zw3Var);
    }

    public final void c(zw3 zw3Var) {
        ar0 ar0Var;
        if (this.b != d) {
            kp.w("provide() can be called only once.");
            return;
        }
        synchronized (this) {
            ar0Var = this.a;
            this.a = null;
            this.b = zw3Var;
        }
        ar0Var.d(zw3Var);
    }

    public final void d(ar0 ar0Var) {
        zw3 zw3Var;
        zw3 zw3Var2;
        zw3 zw3Var3 = this.b;
        t51 t51Var = d;
        if (zw3Var3 != t51Var) {
            ar0Var.d(zw3Var3);
            return;
        }
        synchronized (this) {
            zw3Var = this.b;
            if (zw3Var != t51Var) {
                zw3Var2 = zw3Var;
            } else {
                this.a = new qa0(this.a, ar0Var, (byte) 2);
                zw3Var2 = null;
            }
        }
        if (zw3Var2 != null) {
            ar0Var.d(zw3Var);
        }
    }

    @Override // defpackage.zw3
    public final Object get() {
        return this.b.get();
    }
}
