package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qx4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ qx4(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                dh6.b((dx4) obj3, (ih1) obj, e44.Z(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                dh6.c((rx4) obj3, (ih1) obj, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                float floatValue = ((Float) obj).floatValue();
                float floatValue2 = ((Float) obj2).floatValue();
                mp4 mp4Var = ((bv0) obj3).d;
                float f = mp4Var.a;
                int i = 0;
                int max = Math.max(0, (int) ((floatValue * f) / 16.0f));
                int i2 = mp4Var.d;
                int min = Math.min(i2 - 1, (int) ((floatValue2 * f) / 16.0f));
                if (min >= max) {
                    int i3 = mp4Var.e;
                    while (i < i3) {
                        if (max <= min) {
                            for (int i4 = max; mp4Var.c[(i * i2) + i4] <= 0.5f; i4++) {
                                if (i4 != min) {
                                }
                            }
                            break;
                        }
                        i++;
                    }
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                float floatValue3 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ((m95) obj3).f.i(floatValue3);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                pm3 pm3Var = (pm3) obj3;
                float floatValue4 = ((Float) obj2).floatValue();
                ((xs3) obj).getClass();
                pm3Var.i(pm3Var.h() + floatValue4);
                break;
            default:
                ((Integer) obj2).getClass();
                yb5.e((ob5) obj3, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ qx4(Object obj, int i, byte b) {
        this.o = b;
        this.p = obj;
    }
}
