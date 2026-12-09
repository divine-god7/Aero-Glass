package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class w5 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ w5(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return Boolean.TRUE;
            case 1:
                return Boolean.valueOf(e44.H((ya4) obj));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Long) obj).getClass();
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ad2[] ad2VarArr = eb4.a;
                ((hb4) obj).b(db4.w, t45Var);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Long) obj).getClass();
                return t45Var;
            case 5:
                return t45Var;
            case 6:
                zd zdVar = (zd) obj;
                zdVar.getHandler().post(new u9(zdVar.F, (byte) 3));
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return t45Var;
            case 9:
                return t45Var;
            case 10:
                return Boolean.valueOf(!(((ng) obj) instanceof lm3));
            case 11:
                ((um2) obj).getClass();
                return new bu1(l27.a(um2.b));
            case w17.c /* 12 */:
                ((um2) obj).getClass();
                return new bu1(l27.a(um2.b));
            case 13:
                bk bkVar = (bk) obj;
                bkVar.getClass();
                return bkVar.a.toString();
            case 14:
                bk bkVar2 = (bk) obj;
                bkVar2.getClass();
                return bkVar2.a.toString();
            case ho4.e /* 15 */:
                ((hb4) obj).getClass();
                return t45Var;
            case 16:
                ((hb4) obj).getClass();
                return t45Var;
            case 17:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.b(hb4Var);
                return t45Var;
            case 18:
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.b(hb4Var2);
                return t45Var;
            case 19:
                hb4 hb4Var3 = (hb4) obj;
                hb4Var3.getClass();
                eb4.b(hb4Var3);
                return t45Var;
            case 20:
                ((hb4) obj).getClass();
                return t45Var;
            case 21:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.i(1);
                return t45Var;
            case 22:
                gq2 gq2Var = (gq2) obj;
                gq2Var.getClass();
                return gq2Var.a.toString();
            case 23:
                hb4 hb4Var4 = (hb4) obj;
                hb4Var4.getClass();
                eb4.b(hb4Var4);
                return t45Var;
            case 24:
                bk bkVar3 = (bk) obj;
                bkVar3.getClass();
                return bkVar3.a.toString();
            case 25:
                ((hb4) obj).getClass();
                return t45Var;
            case 26:
                bk bkVar4 = (bk) obj;
                bkVar4.getClass();
                return bkVar4.a.toString();
            case 27:
                ((hb4) obj).getClass();
                return t45Var;
            case 28:
                bk bkVar5 = (bk) obj;
                bkVar5.getClass();
                return bkVar5.b;
            default:
                x23 x23Var = (x23) obj;
                x23Var.getClass();
                Integer valueOf = Integer.valueOf(x23Var.b().o);
                String group = x23Var.a.group();
                group.getClass();
                return new dm3(valueOf, group);
        }
    }
}
