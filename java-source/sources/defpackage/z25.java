package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class z25 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ z25(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                i54 i54Var = (i54) obj;
                i54Var.getClass();
                hd4 hd4Var = new hd4();
                while (i54Var.A()) {
                    hd4Var.add(Integer.valueOf((int) i54Var.getLong(0)));
                }
                break;
            case 1:
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                break;
            case 5:
                break;
            case 6:
                gy0 gy0Var = (gy0) obj;
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                float f = ((ig) obj).a;
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                rh4 rh4Var = (rh4) obj;
                break;
            case 9:
                float f2 = ((ig) obj).a;
                break;
            case 10:
                qc3 qc3Var = (qc3) obj;
                break;
            case 11:
                float f3 = ((ig) obj).a;
                break;
            case w17.c /* 12 */:
                long j = ((t82) obj).a;
                break;
            case 13:
                ig igVar = (ig) obj;
                break;
            case 14:
                long j2 = ((b92) obj).a;
                break;
            case ho4.e /* 15 */:
                ig igVar2 = (ig) obj;
                int round = Math.round(igVar2.a);
                if (round < 0) {
                    round = 0;
                }
                break;
            case 16:
                vy3 vy3Var = (vy3) obj;
                break;
            case 17:
                kg kgVar = (kg) obj;
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                ((vy3) obj).getClass();
                break;
            case 24:
                ((hb4) obj).getClass();
                break;
            default:
                ((hb4) obj).getClass();
                break;
        }
        return t45Var;
    }
}
