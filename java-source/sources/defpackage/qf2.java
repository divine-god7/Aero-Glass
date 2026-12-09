package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qf2 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ qf2(int i, vo2 vo2Var) {
        this.o = (byte) 24;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        Context context;
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                hn3 hn3Var = (hn3) obj;
                hn3Var.getClass();
                vf2.f(hn3Var, 2.5f, 13.5f, 21.5f, 20.5f, 3.0f);
                Iterator it = w70.R(Float.valueOf(4.1f), Float.valueOf(8.3f), Float.valueOf(12.5f), Float.valueOf(16.7f)).iterator();
                while (it.hasNext()) {
                    float floatValue = ((Number) it.next()).floatValue();
                    vf2.f(hn3Var, floatValue, 15.4f, floatValue + 3.2f, 18.6f, 0.9f);
                }
                return t45Var;
            case 1:
                hn3 hn3Var2 = (hn3) obj;
                hn3Var2.getClass();
                Iterator it2 = w70.R(Float.valueOf(5.0f), Float.valueOf(10.5f), Float.valueOf(16.0f)).iterator();
                while (it2.hasNext()) {
                    float floatValue2 = ((Number) it2.next()).floatValue();
                    vf2.f(hn3Var2, floatValue2, 5.0f, floatValue2 + 3.0f, 8.0f, 0.9f);
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                hn3 hn3Var3 = (hn3) obj;
                hn3Var3.getClass();
                hn3Var3.e(15.41f, 3.54f);
                hn3Var3.a(4.5f, 4.5f, true, false, 20.4f, 8.95f);
                hn3Var3.a(3.8f, 3.8f, false, true, 15.41f, 3.54f);
                hn3Var3.b();
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                hn3 hn3Var4 = (hn3) obj;
                hn3Var4.getClass();
                Iterator it3 = w70.R(Float.valueOf(8.0f), Float.valueOf(12.0f), Float.valueOf(16.0f)).iterator();
                while (it3.hasNext()) {
                    float floatValue3 = ((Number) it3.next()).floatValue();
                    hn3Var4.e(floatValue3, 17.0f);
                    hn3Var4.d(floatValue3 - 1.2f, 20.5f);
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                hn3 hn3Var5 = (hn3) obj;
                ru3.x(hn3Var5, 5.5f, 17.0f, 10.0f, 11.0f);
                hn3Var5.d(13.0f, 14.5f);
                hn3Var5.d(15.0f, 12.5f);
                hn3Var5.d(18.5f, 17.0f);
                hn3Var5.b();
                return t45Var;
            case 5:
                hn3 hn3Var6 = (hn3) obj;
                hn3Var6.getClass();
                hn3Var6.e(11.6f, 11.6f);
                hn3Var6.c(13.4f, 12.6f, 13.6f, 15.1f, 11.9f, 16.9f);
                hn3Var6.c(10.2f, 18.7f, 7.0f, 19.4f, 4.0f, 20.0f);
                hn3Var6.c(4.9f, 17.9f, 5.1f, 15.5f, 6.7f, 13.5f);
                hn3Var6.c(8.1f, 11.8f, 10.1f, 10.9f, 11.6f, 11.6f);
                hn3Var6.b();
                return t45Var;
            case 6:
                hn3 hn3Var7 = (hn3) obj;
                ru3.x(hn3Var7, 16.0f, 1.5f, 16.0f, 2.5f);
                hn3Var7.e(22.5f, 8.0f);
                hn3Var7.d(21.5f, 8.0f);
                hn3Var7.e(20.6f, 3.4f);
                hn3Var7.d(19.9f, 4.1f);
                hn3Var7.e(11.4f, 3.4f);
                hn3Var7.d(12.1f, 4.1f);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                hn3 hn3Var8 = (hn3) obj;
                ru3.x(hn3Var8, 4.0f, 8.0f, 20.0f, 8.0f);
                hn3Var8.e(6.0f, 12.0f);
                hn3Var8.d(18.0f, 12.0f);
                hn3Var8.e(4.0f, 16.0f);
                hn3Var8.d(20.0f, 16.0f);
                hn3Var8.e(8.0f, 20.0f);
                hn3Var8.d(16.0f, 20.0f);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                l42 l42Var = (l42) obj;
                l42Var.getClass();
                c52 c52Var = l42Var.a;
                ck4 ck4Var = new ck4(b80.b);
                int i = m65.a;
                hn3 hn3Var9 = new hn3();
                vf2.a(hn3Var9, 16.0f, 8.0f, 3.6f);
                c52.a(c52Var, hn3Var9.a, 0, ck4Var, null, 0.0f, 0, 0);
                l42Var.c(1.5f, new qf2((byte) 6));
                return t45Var;
            case 9:
                l42 l42Var2 = (l42) obj;
                l42Var2.getClass();
                c52 c52Var2 = l42Var2.a;
                ck4 ck4Var2 = new ck4(b80.b);
                int i2 = m65.a;
                c52.a(c52Var2, ge.f(3.0f, 5.0f, 21.0f, 19.0f, 2.5f).a, 0, null, ck4Var2, 1.5f, 1, 1);
                l42Var2.a(new qf2((byte) 4));
                ck4 ck4Var3 = new ck4(b80.b);
                int i3 = m65.a;
                hn3 hn3Var10 = new hn3();
                vf2.a(hn3Var10, 16.0f, 9.0f, 1.6f);
                c52.a(c52Var2, hn3Var10.a, 0, ck4Var3, null, 0.0f, 0, 0);
                return t45Var;
            case 10:
                l42 l42Var3 = (l42) obj;
                l42Var3.getClass();
                c52 c52Var3 = l42Var3.a;
                ck4 ck4Var4 = new ck4(b80.b);
                int i4 = m65.a;
                hn3 hn3Var11 = new hn3();
                vf2.c(hn3Var11, vf2.c);
                c52.a(c52Var3, hn3Var11.a, 0, ck4Var4, null, 0.0f, 0, 0);
                return t45Var;
            case 11:
                l42 l42Var4 = (l42) obj;
                l42Var4.getClass();
                l42Var4.c(1.35f, new pf2((byte) 17));
                c52 c52Var4 = l42Var4.a;
                ck4 ck4Var5 = new ck4(b80.b);
                int i5 = m65.a;
                hn3 hn3Var12 = new hn3();
                vf2.a(hn3Var12, 12.0f, 12.0f, 1.6f);
                c52.a(c52Var4, hn3Var12.a, 0, ck4Var5, null, 0.0f, 0, 0);
                return t45Var;
            case w17.c /* 12 */:
                l42 l42Var5 = (l42) obj;
                l42Var5.getClass();
                c52 c52Var5 = l42Var5.a;
                Iterator it4 = w70.R(Float.valueOf(7.0f), Float.valueOf(12.0f), Float.valueOf(17.0f)).iterator();
                while (it4.hasNext()) {
                    float floatValue4 = ((Number) it4.next()).floatValue();
                    ck4 ck4Var6 = new ck4(b80.b);
                    int i6 = m65.a;
                    hn3 hn3Var13 = new hn3();
                    vf2.a(hn3Var13, 5.5f, floatValue4, 1.4f);
                    c52 c52Var6 = c52Var5;
                    c52.a(c52Var6, hn3Var13.a, 0, ck4Var6, null, 0.0f, 0, 0);
                    ck4 ck4Var7 = new ck4(b80.b);
                    int i7 = m65.a;
                    c52.a(c52Var6, ru3.g(9.5f, floatValue4, 19.0f, floatValue4).a, 0, null, ck4Var7, 1.5f, 1, 1);
                    c52Var5 = c52Var6;
                }
                return t45Var;
            case 13:
                l42 l42Var6 = (l42) obj;
                l42Var6.getClass();
                c52 c52Var7 = l42Var6.a;
                ck4 ck4Var8 = new ck4(b80.b);
                int i8 = m65.a;
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new on3(12.0f - 8.5f, 12.0f));
                arrayList.add(new sn3(8.5f, 8.5f, 0.0f, true, true, 2.0f * 8.5f, 0.0f));
                arrayList.add(new sn3(8.5f, 8.5f, 0.0f, true, true, (-2.0f) * 8.5f, 0.0f));
                arrayList.add(kn3.c);
                c52.a(c52Var7, arrayList, 0, null, ck4Var8, 1.5f, 1, 1);
                l42Var6.c(1.5f, new nf2((byte) 21));
                ck4 ck4Var9 = new ck4(b80.b);
                int i9 = m65.a;
                hn3 hn3Var14 = new hn3();
                vf2.a(hn3Var14, 12.0f, 16.4f, 1.0f);
                c52.a(c52Var7, hn3Var14.a, 0, ck4Var9, null, 0.0f, 0, 0);
                return t45Var;
            case 14:
                hn3 hn3Var15 = (hn3) obj;
                ru3.x(hn3Var15, 4.8f, 17.5f, 19.2f, 17.5f);
                hn3Var15.c(19.6f, 17.5f, 19.7f, 17.0f, 19.4f, 16.7f);
                hn3Var15.c(18.2f, 15.4f, 17.2f, 14.0f, 17.2f, 11.5f);
                hn3Var15.c(17.2f, 7.6f, 15.1f, 5.4f, 13.0f, 4.9f);
                hn3Var15.c(12.9f, 4.2f, 12.5f, 3.6f, 12.0f, 3.6f);
                hn3Var15.c(11.5f, 3.6f, 11.1f, 4.2f, 11.0f, 4.9f);
                hn3Var15.c(8.9f, 5.4f, 6.8f, 7.6f, 6.8f, 11.5f);
                hn3Var15.c(6.8f, 14.0f, 5.8f, 15.4f, 4.6f, 16.7f);
                hn3Var15.c(4.3f, 17.0f, 4.4f, 17.5f, 4.8f, 17.5f);
                hn3Var15.b();
                return t45Var;
            case ho4.e /* 15 */:
                hn3 hn3Var16 = (hn3) obj;
                hn3Var16.getClass();
                hn3Var16.e(9.6f, 18.6f);
                hn3Var16.c(9.9f, 19.9f, 10.9f, 20.7f, 12.0f, 20.7f);
                hn3Var16.c(13.1f, 20.7f, 14.1f, 19.9f, 14.4f, 18.6f);
                hn3Var16.b();
                return t45Var;
            case 16:
                ((fi0) obj).getClass();
                return new m83(true);
            case 17:
                return t45Var;
            case 18:
                List list = (List) obj;
                return new ym2(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 19:
                ((Integer) obj).getClass();
                return s31.o;
            case 20:
                ((Integer) obj).getClass();
                return -1;
            case 21:
                ((Integer) obj).getClass();
                return null;
            case 22:
                return t45Var;
            case 23:
                List list2 = (List) obj;
                return new bp2(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue());
            case 24:
                return t45Var;
            case 25:
                return t45Var;
            case 26:
                return t45Var;
            case 27:
                return t45Var;
            case 28:
                ((hb4) obj).getClass();
                return t45Var;
            default:
                to3 to3Var = (to3) obj;
                t11 t11Var = e7.b;
                to3Var.getClass();
                Context context2 = (Context) n63.N(to3Var, t11Var);
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        context = null;
                    } else if (context2 instanceof Activity) {
                        context = context2;
                    } else {
                        context2 = ((ContextWrapper) context2).getBaseContext();
                    }
                }
                return (Activity) context;
        }
    }

    public /* synthetic */ qf2(byte b) {
        this.o = b;
    }
}
