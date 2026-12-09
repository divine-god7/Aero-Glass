package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class cb4 implements pg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ cb4(byte b) {
        this.o = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                break;
            case 1:
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).getClass();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ge.q(obj);
                ge.q(obj2);
                break;
            case 5:
                if (obj == null) {
                    break;
                }
                break;
            case 6:
                ph0 ph0Var = (ph0) obj2;
                if (ph0Var instanceof sx4) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    int intValue = num != null ? num.intValue() : 1;
                    if (intValue != 0) {
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                sx4 sx4Var = (sx4) obj;
                ph0 ph0Var2 = (ph0) obj2;
                if (sx4Var == null) {
                    if (ph0Var2 instanceof sx4) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                xx4 xx4Var = (xx4) obj;
                ph0 ph0Var3 = (ph0) obj2;
                if (ph0Var3 instanceof sx4) {
                    sx4 sx4Var2 = (sx4) ph0Var3;
                    rh0 rh0Var = xx4Var.a;
                    Object c = sx4Var2.c();
                    Object[] objArr = xx4Var.b;
                    int i = xx4Var.d;
                    objArr[i] = c;
                    sx4[] sx4VarArr = xx4Var.c;
                    xx4Var.d = i + 1;
                    sx4VarArr[i] = sx4Var2;
                    break;
                }
                break;
            case 9:
                ((p12) obj).getClass();
                ((vy3) obj2).getClass();
                break;
            default:
                c53.v.k(obj);
                break;
        }
        return t45Var;
    }
}
