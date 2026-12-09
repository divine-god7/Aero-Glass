package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class re2 implements ia1, yg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ re2(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.yg1
    public final lg1 a() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new z3(2, (l91) obj, l91.class, "share", "share(Z)V", 4);
            case 1:
                return new z3(2, (AtomicReference) obj, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new ah1(2, (i05) obj, w70.class, "suspendConversion0", "suspendConversion0(Lkotlin/jvm/functions/Function1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            default:
                return new z3(2, (y02) obj, y02.class, "setDockCapacity", "setDockCapacity(I)V", 4);
        }
    }

    public final boolean equals(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                if ((obj instanceof ia1) && (obj instanceof yg1)) {
                    break;
                }
                break;
            case 1:
                if ((obj instanceof ia1) && (obj instanceof yg1)) {
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                if ((obj instanceof ia1) && (obj instanceof yg1)) {
                    break;
                }
                break;
            default:
                if ((obj instanceof ia1) && (obj instanceof yg1)) {
                    break;
                }
                break;
        }
        return a().equals(((yg1) obj).a());
    }

    public final int hashCode() {
        switch (this.o) {
        }
        return a().hashCode();
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                l91 l91Var = (l91) obj2;
                l91Var.b.execute(new zb(l91Var, ((Boolean) obj).booleanValue(), (byte) 1));
                break;
            case 1:
                ((AtomicReference) obj2).set((hc4) obj);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                qc3 qc3Var = (qc3) obj;
                long j = qc3Var.a;
                ((i05) obj2).k(qc3Var);
                break;
            default:
                ((y02) obj2).n.k(null, Integer.valueOf(((Number) obj).intValue()));
                break;
        }
        return t45Var;
    }
}
