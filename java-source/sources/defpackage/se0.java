package defpackage;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class se0 implements pg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ se0(byte b) {
        this.o = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        boolean z = false;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((Boolean) obj2).booleanValue();
                ((re0) obj).getClass();
                return t45Var;
            case 1:
                eg0 eg0Var = (eg0) obj2;
                ((s54) obj).getClass();
                eg0Var.getClass();
                if (!((Boolean) eg0Var.b.getValue()).booleanValue() ? eg0Var.c.h() > 0.0f : eg0Var.a.h() > 0.5f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return Integer.valueOf(Color.HSVToColor(new float[]{((Float) obj).floatValue() * 360.0f, ((Float) obj2).floatValue(), 0.89f}));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t24 t24Var = (t24) obj;
                float floatValue = ((Float) obj2).floatValue();
                t24Var.getClass();
                t24Var.c(nz5.i(ns0.x(floatValue), 0.0f, 0.45f));
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                t24 t24Var2 = (t24) obj;
                float floatValue2 = ((Float) obj2).floatValue();
                t24Var2.getClass();
                t24Var2.c(1.0f - nz5.i(ns0.x(floatValue2), 0.0f, 0.45f));
                return t45Var;
            case 5:
                t24 t24Var3 = (t24) obj;
                float floatValue3 = ((Float) obj2).floatValue();
                t24Var3.getClass();
                t24Var3.c(nz5.i(ns0.x(floatValue3), 0.0f, 0.45f));
                return t45Var;
            case 6:
                t24 t24Var4 = (t24) obj;
                float floatValue4 = ((Float) obj2).floatValue();
                t24Var4.getClass();
                float x = ns0.x(floatValue4);
                t24Var4.c(x);
                float f = (x * 0.100000024f) + 0.9f;
                t24Var4.p(f);
                t24Var4.q(f);
                t24Var4.F(ok4.a(1.0f, 0.0f));
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                t24 t24Var5 = (t24) obj;
                float floatValue5 = ((Float) obj2).floatValue();
                t24Var5.getClass();
                float x2 = ns0.x(floatValue5);
                float f2 = 1.0f - (0.06f * x2);
                t24Var5.p(f2);
                t24Var5.q(f2);
                t24Var5.c(1.0f - nz5.i(x2, 0.0f, 0.45f));
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                t24 t24Var6 = (t24) obj;
                float floatValue6 = ((Float) obj2).floatValue();
                t24Var6.getClass();
                t24Var6.c(nz5.i(ns0.x(floatValue6), 0.0f, 0.45f));
                return t45Var;
            case 9:
                t24 t24Var7 = (t24) obj;
                float floatValue7 = ((Float) obj2).floatValue();
                t24Var7.getClass();
                z05 z05Var = ns0.o;
                float f3 = z05Var.c;
                float h = 1.0f - (nz5.h(floatValue7, f3, 140.0f + f3, z05Var.g, z05Var.h) * 0.12f);
                t24Var7.p(h);
                t24Var7.q(h);
                return t45Var;
            case 10:
                t24 t24Var8 = (t24) obj;
                float floatValue8 = ((Float) obj2).floatValue();
                t24Var8.getClass();
                z05 z05Var2 = ns0.k;
                float f4 = z05Var2.e;
                float f5 = z05Var2.f;
                float d = 1.0f - (((1.0f - nz5.d(nz5.i(floatValue8, f5, 1500.0f))) * nz5.d(nz5.i(floatValue8, f4, f5))) * 0.06f);
                t24Var8.p(d);
                t24Var8.q(d);
                return t45Var;
            case 11:
                t24 t24Var9 = (t24) obj;
                float floatValue9 = ((Float) obj2).floatValue();
                t24Var9.getClass();
                t24Var9.c(nz5.h(floatValue9, 1200.0f, 1500.0f, 2400.0f, 2650.0f));
                return t45Var;
            case w17.c /* 12 */:
                t24 t24Var10 = (t24) obj;
                float floatValue10 = ((Float) obj2).floatValue();
                t24Var10.getClass();
                float sin = (((float) Math.sin(nz5.i(floatValue10, 1580.0f, 1820.0f) * 3.1415927f)) * 0.08f) + 1.0f;
                t24Var10.p(sin);
                t24Var10.q(sin);
                return t45Var;
            case 13:
                t24 t24Var11 = (t24) obj;
                float floatValue11 = ((Float) obj2).floatValue();
                t24Var11.getClass();
                t24Var11.c(1.0f - nz5.i(ns0.x(floatValue11), 0.0f, 0.45f));
                return t45Var;
            case 14:
                t24 t24Var12 = (t24) obj;
                float floatValue12 = ((Float) obj2).floatValue();
                t24Var12.getClass();
                t24Var12.c(nz5.h(floatValue12, 1650.0f, 1900.0f, 3300.0f, 3550.0f));
                return t45Var;
            case ho4.e /* 15 */:
                t24 t24Var13 = (t24) obj;
                float floatValue13 = ((Float) obj2).floatValue();
                t24Var13.getClass();
                t24Var13.c(nz5.h(floatValue13, 1900.0f, 2300.0f, 3000.0f, 3300.0f));
                return t45Var;
            case 16:
                t24 t24Var14 = (t24) obj;
                float floatValue14 = ((Float) obj2).floatValue();
                t24Var14.getClass();
                t24Var14.c(((int) (floatValue14 / 500.0f)) % 2 == 0 ? 1.0f : 0.0f);
                return t45Var;
            case 17:
                t24 t24Var15 = (t24) obj;
                float floatValue15 = ((Float) obj2).floatValue();
                t24Var15.getClass();
                t24Var15.c((1.0f - nz5.i(floatValue15, 3450.0f, 3750.0f)) * nz5.d(nz5.i(floatValue15, 2400.0f, 2600.0f)));
                return t45Var;
            case 18:
                t24 t24Var16 = (t24) obj;
                ((Float) obj2).floatValue();
                t24Var16.getClass();
                t24Var16.c(0.6f);
                return t45Var;
            case 19:
                t24 t24Var17 = (t24) obj;
                ((Float) obj2).floatValue();
                t24Var17.getClass();
                t24Var17.c(0.6f);
                return t45Var;
            case 20:
                ((Integer) obj2).getClass();
                t61.l(e44.Z(1), (ih1) obj);
                return t45Var;
            case 21:
                ((Integer) obj2).getClass();
                ps1.x(e44.Z(1), (ih1) obj);
                return t45Var;
            case 22:
                ((Integer) obj2).getClass();
                ps1.v(e44.Z(1), (ih1) obj);
                return t45Var;
            case 23:
                ((ne2) obj).getClass();
                ((ne2) obj2).getClass();
                return "";
            case 24:
                ((Integer) obj2).getClass();
                o26.c(e44.Z(1), (ih1) obj);
                return t45Var;
            case 25:
                ((Integer) obj2).intValue();
                return new bu1(l27.a(1));
            case 26:
                ym2 ym2Var = (ym2) obj2;
                return w70.R(Integer.valueOf(ym2Var.d.b.h()), Integer.valueOf(ym2Var.d.c.h()));
            case 27:
                bp2 bp2Var = (bp2) obj2;
                return w70.R(Integer.valueOf(bp2Var.e.b.h()), Integer.valueOf(bp2Var.e.c.h()));
            case 28:
                ((p12) obj).getClass();
                ((vy3) obj2).getClass();
                return t45Var;
            default:
                s52 s52Var = (s52) obj2;
                ((s54) obj).getClass();
                s52Var.getClass();
                ArrayList arrayList = new ArrayList(w70.s(s52Var, 10));
                Iterator<E> it = s52Var.iterator();
                while (it.hasNext()) {
                    arrayList.add(((yf3) it.next()).name());
                }
                return arrayList;
        }
    }

    public /* synthetic */ se0(int i, byte b) {
        this.o = b;
    }
}
