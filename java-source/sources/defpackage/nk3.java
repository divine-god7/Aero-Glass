package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class nk3 implements pg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ nk3(byte b) {
        this.o = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj).intValue();
                mi5 mi5Var = (mi5) obj2;
                mi5Var.getClass();
                break;
            case 1:
                ls2 ls2Var = (ls2) obj2;
                ls2Var.getClass();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ls2 ls2Var2 = (ls2) obj2;
                ls2Var2.getClass();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                break;
            case 5:
                break;
            case 6:
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ls2 ls2Var3 = (ls2) obj2;
                ls2Var3.getClass();
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ls2 ls2Var4 = (ls2) obj2;
                ls2Var4.getClass();
                break;
            case 9:
                ls2 ls2Var5 = (ls2) obj;
                ls2 ls2Var6 = (ls2) obj2;
                ls2Var5.getClass();
                ls2Var6.getClass();
                break;
            case 10:
                ls2 ls2Var7 = (ls2) obj;
                ls2 ls2Var8 = (ls2) obj2;
                ls2Var7.getClass();
                ls2Var8.getClass();
                break;
            case 11:
                ls2 ls2Var9 = (ls2) obj;
                ls2Var9.getClass();
                break;
            case w17.c /* 12 */:
                ls2 ls2Var10 = (ls2) obj;
                ls2Var10.getClass();
                break;
            case 13:
                ls2 ls2Var11 = (ls2) obj;
                ls2 ls2Var12 = (ls2) obj2;
                ls2Var11.getClass();
                ls2Var12.getClass();
                break;
            case 14:
                ls2 ls2Var13 = (ls2) obj;
                ls2 ls2Var14 = (ls2) obj2;
                ls2Var13.getClass();
                ls2Var14.getClass();
                break;
            case ho4.e /* 15 */:
                ls2 ls2Var15 = (ls2) obj;
                ls2Var15.getClass();
                break;
            case 16:
                ls2 ls2Var16 = (ls2) obj;
                ls2Var16.getClass();
                break;
            case 17:
                ((Integer) obj2).getClass();
                j04.b(e44.Z(1), (ih1) obj);
                break;
            case 18:
                mr3 mr3Var = (mr3) obj2;
                Boolean valueOf = Boolean.valueOf(mr3Var.a);
                f44 f44Var = r64.a;
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                yv4 yv4Var = (yv4) obj2;
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                ya4 ya4Var = (ya4) obj2;
                Object valueOf2 = Float.valueOf(0.0f);
                ta4 ta4Var = ((ya4) obj).d;
                gb4 gb4Var = db4.t;
                Object g = ta4Var.o.g(gb4Var);
                if (g == null) {
                    g = valueOf2;
                }
                float floatValue = ((Number) g).floatValue();
                Object g2 = ya4Var.d.o.g(gb4Var);
                if (g2 != null) {
                    valueOf2 = g2;
                }
                break;
            case 25:
                List list = (List) obj2;
                ((s54) obj).getClass();
                list.getClass();
                List list2 = list;
                ArrayList arrayList = new ArrayList(w70.s(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((wd4) it.next()).name());
                }
                break;
            case 26:
                ((Integer) obj2).getClass();
                re4.m(e44.Z(1), (ih1) obj);
                break;
            case 27:
                ((bk) obj).getClass();
                ((vy3) obj2).getClass();
                break;
            case 28:
                ((af1) obj).getClass();
                ((vy3) obj2).getClass();
                break;
            default:
                ((af1) obj).getClass();
                ((vy3) obj2).getClass();
                break;
        }
        return t45Var;
    }

    public /* synthetic */ nk3(int i, byte b) {
        this.o = b;
    }
}
