package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class eg3 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;

    public /* synthetic */ eg3(zf1 zf1Var, byte b) {
        this.o = b;
        this.p = zf1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        zf1 zf1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((ld2) obj).getClass();
                zf1Var.a();
                break;
            case 1:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(b33.x(((Number) zf1Var.a()).floatValue(), 0.0f, 1.0f));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zf1Var.a();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zf1Var.a();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                zf1Var.a();
                break;
            case 5:
                zf1Var.a();
                break;
            case 6:
                zf1Var.a();
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.c(1.0f - b33.x(((Number) zf1Var.a()).floatValue(), 0.0f, 1.0f));
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                t24 t24Var3 = (t24) obj;
                t24Var3.getClass();
                t24Var3.c(1.0f - b33.x((((Number) zf1Var.a()).floatValue() - 0.15f) / 0.29999998f, 0.0f, 1.0f));
                break;
            case 9:
                ((ld2) obj).getClass();
                zf1Var.a();
                break;
            case 10:
                break;
            case 11:
                t24 t24Var4 = (t24) obj;
                t24Var4.getClass();
                t24Var4.c(b33.x((((Number) zf1Var.a()).floatValue() - 0.35f) / 0.65f, 0.0f, 1.0f));
                break;
            case w17.c /* 12 */:
                t24 t24Var5 = (t24) obj;
                t24Var5.getClass();
                t24Var5.c(b33.x(((Number) zf1Var.a()).floatValue(), 0.0f, 1.0f));
                break;
            case 13:
                t24 t24Var6 = (t24) obj;
                t24Var6.getClass();
                t24Var6.I(((Number) zf1Var.a()).floatValue());
                break;
            case 14:
                t24 t24Var7 = (t24) obj;
                t24Var7.getClass();
                t24Var7.I(((Number) zf1Var.a()).floatValue());
                break;
            case ho4.e /* 15 */:
                t24 t24Var8 = (t24) obj;
                t24Var8.getClass();
                t24Var8.I(((Number) zf1Var.a()).floatValue());
                break;
            case 16:
                zf1Var.a();
                break;
            default:
                zf1Var.a();
                break;
        }
        return t45Var;
    }
}
