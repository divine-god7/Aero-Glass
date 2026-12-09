package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qf implements ia1 {
    public final /* synthetic */ byte o;
    public final Object p;
    public final Object q;
    public final Object r;

    public qf(ia1 ia1Var, rh0 rh0Var) {
        this.o = (byte) 2;
        this.p = rh0Var;
        this.q = u42.Q(rh0Var);
        this.r = new pj4(ia1Var, null, (byte) 8);
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        byte b = this.o;
        vy3 vy3Var = null;
        t45 t45Var = t45.a;
        Object obj2 = this.q;
        Object obj3 = this.r;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                a25 a25Var = (a25) obj2;
                ((yv3) obj4).setValue(Boolean.valueOf(((Boolean) obj).booleanValue() ? ((Boolean) ((pg1) ((w83) obj3).getValue()).f(a25Var.c(), a25Var.d.getValue())).booleanValue() : false));
                return t45Var;
            case 1:
                f92 f92Var = (f92) obj;
                ArrayList arrayList = (ArrayList) obj4;
                if (f92Var instanceof dv3) {
                    arrayList.add(f92Var);
                } else if (f92Var instanceof ev3) {
                    arrayList.remove(((ev3) f92Var).a);
                } else if (f92Var instanceof cv3) {
                    arrayList.remove(((cv3) f92Var).a);
                }
                kp0.M((ai0) obj2, null, new nd(arrayList, (hv1) obj3, f92Var, (ne0) null), 3);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Object b2 = sq6.b((rh0) obj4, obj, obj2, (pj4) obj3, ne0Var);
                return b2 == bi0.o ? b2 : t45Var;
            default:
                dm3 dm3Var = (dm3) obj;
                Long l = (Long) dm3Var.o;
                boolean booleanValue = ((Boolean) dm3Var.p).booleanValue();
                y61 y61Var = (y61) obj4;
                y61Var.a = l;
                y61Var.b = booleanValue;
                lm4 lm4Var = li5.a;
                bg1 bg1Var = (bg1) ((w83) obj3).getValue();
                if (booleanValue && l != null) {
                    vy3Var = (vy3) ((zz0) obj2).d.get(new Long(l.longValue()));
                }
                bg1Var.k(vy3Var);
                return t45Var;
        }
    }

    public /* synthetic */ qf(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    public qf(y61 y61Var, w83 w83Var, zz0 zz0Var) {
        this.o = (byte) 3;
        this.p = y61Var;
        this.r = w83Var;
        this.q = zz0Var;
    }
}
