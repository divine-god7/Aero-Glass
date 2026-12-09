package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ba0 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ ba0(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.o) {
            case u42.s /* 0 */:
                la0 la0Var = (la0) this.p;
                la0Var.o.a(new r4((fd3) this.q, la0Var, (byte) 1));
                return;
            case 1:
                ((ii3) this.p).c((zw3) this.q);
                return;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                hp2 hp2Var = (hp2) this.p;
                zw3 zw3Var = (zw3) this.q;
                synchronized (hp2Var) {
                    try {
                        if (hp2Var.b == null) {
                            hp2Var.a.add(zw3Var);
                        } else {
                            hp2Var.b.add(zw3Var.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((x94) this.p).g((vd3) this.q, t45.a);
                return;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Runnable runnable = (Runnable) this.p;
                i15 i15Var = (i15) this.q;
                try {
                    runnable.run();
                    return;
                } finally {
                    i15Var.a();
                }
            default:
                jl5 jl5Var = (jl5) this.p;
                er2 er2Var = (er2) this.q;
                if (jl5Var.q) {
                    return;
                }
                jl5Var.r = er2Var;
                er2Var.a(jl5Var);
                return;
        }
    }
}
