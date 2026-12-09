package defpackage;

import android.service.notification.StatusBarNotification;
import com.siddastic.launcher.core.data.notifications.DotsListenerService;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cu0 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ cu0(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        float f = 17.0f;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                char c = ' ';
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) / 402.0f;
                int i = 0;
                while (i < 3) {
                    char c2 = c;
                    h01.a0(h01Var, b80.b(0.45f, b80.b), intBitsToFloat * f, (Float.floatToRawIntBits(ru3.z(i - 1, 44.0f, 201.0f, intBitsToFloat)) << c2) | (Float.floatToRawIntBits(596.0f * intBitsToFloat) & 4294967295L), 0.0f, null, 120);
                    i++;
                    c = c2;
                    f = 17.0f;
                }
                h01.a0(h01Var, ro.m, intBitsToFloat * 5.0f, (Float.floatToRawIntBits(201.0f * intBitsToFloat) << c) | (Float.floatToRawIntBits(intBitsToFloat * 596.0f) & 4294967295L), 0.0f, null, 120);
                break;
            case 1:
                et1 et1Var = (et1) obj;
                et1Var.getClass();
                et1Var.b(new cu0((byte) 7));
                et1Var.a(new cu0((byte) 8));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                et1 et1Var2 = (et1) obj;
                et1Var2.getClass();
                et1Var2.c(new cu0((byte) 17));
                et1Var2.a(new cu0((byte) 18));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                et1 et1Var3 = (et1) obj;
                et1Var3.getClass();
                et1Var3.b(new cu0((byte) 14));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                et1 et1Var4 = (et1) obj;
                et1Var4.getClass();
                et1Var4.a(new cu0((byte) 10));
                break;
            case 5:
                et1 et1Var5 = (et1) obj;
                et1Var5.getClass();
                et1Var5.c(new cu0((byte) 15));
                et1Var5.a(new cu0((byte) 16));
                break;
            case 6:
                et1 et1Var6 = (et1) obj;
                et1Var6.getClass();
                et1Var6.c(new cu0((byte) 12));
                et1Var6.a(new cu0((byte) 13));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                hn3 hn3Var = (hn3) obj;
                hn3Var.getClass();
                vv0.d(hn3Var, 6.5f, 6.0f, 17.5f, 18.0f, 3.5f);
                vv0.d(hn3Var, 8.2f, 7.7f, 15.8f, 16.3f, 2.0f);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                hn3 hn3Var2 = (hn3) obj;
                hn3Var2.getClass();
                vv0.d(hn3Var2, 8.5f, 2.0f, 15.5f, 5.5f, 1.0f);
                vv0.d(hn3Var2, 8.5f, 18.5f, 15.5f, 22.0f, 1.0f);
                break;
            case 9:
                hn3 hn3Var3 = (hn3) obj;
                hn3Var3.getClass();
                vv0.d(hn3Var3, 7.0f, 2.5f, 17.0f, 21.5f, 2.8f);
                hn3Var3.e(10.5f, 18.5f);
                hn3Var3.d(13.5f, 18.5f);
                break;
            case 10:
                hn3 hn3Var4 = (hn3) obj;
                ru3.x(hn3Var4, 6.0f, 11.0f, 8.2f, 6.5f);
                hn3Var4.d(15.8f, 6.5f);
                hn3Var4.d(18.0f, 11.0f);
                hn3Var4.b();
                vv0.d(hn3Var4, 2.5f, 10.5f, 21.5f, 17.0f, 2.5f);
                vv0.a(hn3Var4, 7.0f, 17.5f, 2.2f);
                vv0.a(hn3Var4, 17.0f, 17.5f, 2.2f);
                break;
            case 11:
                hn3 hn3Var5 = (hn3) obj;
                hn3Var5.getClass();
                vv0.d(hn3Var5, 7.0f, 3.0f, 17.0f, 21.0f, 5.0f);
                hn3Var5.e(12.0f, 3.5f);
                hn3Var5.d(12.0f, 9.0f);
                break;
            case w17.c /* 12 */:
                hn3 hn3Var6 = (hn3) obj;
                hn3Var6.getClass();
                vv0.d(hn3Var6, 2.5f, 6.5f, 21.5f, 17.5f, 2.0f);
                break;
            case 13:
                hn3 hn3Var7 = (hn3) obj;
                hn3Var7.getClass();
                Iterator it = w70.R(Float.valueOf(6.0f), Float.valueOf(9.3f), Float.valueOf(12.6f), Float.valueOf(15.9f)).iterator();
                while (it.hasNext()) {
                    float floatValue = ((Number) it.next()).floatValue();
                    vv0.d(hn3Var7, floatValue - 0.9f, 8.8f, floatValue + 0.9f, 10.6f, 0.4f);
                    vv0.d(hn3Var7, floatValue + 0.75f, 11.6f, floatValue + 2.55f, 13.4f, 0.4f);
                }
                vv0.d(hn3Var7, 8.0f, 14.4f, 16.0f, 15.8f, 0.6f);
                break;
            case 14:
                hn3 hn3Var8 = (hn3) obj;
                hn3Var8.getClass();
                vv0.d(hn3Var8, 2.0f, 7.5f, 22.0f, 17.5f, 5.0f);
                hn3Var8.e(7.2f, 10.0f);
                hn3Var8.d(8.8f, 10.0f);
                hn3Var8.d(8.8f, 11.7f);
                hn3Var8.d(10.5f, 11.7f);
                hn3Var8.d(10.5f, 13.3f);
                hn3Var8.d(8.8f, 13.3f);
                hn3Var8.d(8.8f, 15.0f);
                hn3Var8.d(7.2f, 15.0f);
                hn3Var8.d(7.2f, 13.3f);
                hn3Var8.d(5.5f, 13.3f);
                hn3Var8.d(5.5f, 11.7f);
                hn3Var8.d(7.2f, 11.7f);
                hn3Var8.b();
                vv0.a(hn3Var8, 15.5f, 13.5f, 1.2f);
                vv0.a(hn3Var8, 18.0f, 11.0f, 1.2f);
                break;
            case ho4.e /* 15 */:
                hn3 hn3Var9 = (hn3) obj;
                ru3.x(hn3Var9, 4.5f, 15.0f, 4.5f, 12.0f);
                hn3Var9.a(7.5f, 7.5f, false, true, 19.5f, 12.0f);
                hn3Var9.d(19.5f, 15.0f);
                break;
            case 16:
                hn3 hn3Var10 = (hn3) obj;
                hn3Var10.getClass();
                vv0.d(hn3Var10, 3.0f, 13.0f, 8.0f, 20.5f, 2.0f);
                vv0.d(hn3Var10, 16.0f, 13.0f, 21.0f, 20.5f, 2.0f);
                break;
            case 17:
                hn3 hn3Var11 = (hn3) obj;
                hn3Var11.getClass();
                vv0.d(hn3Var11, 4.5f, 5.0f, 19.5f, 15.0f, 1.5f);
                break;
            case 18:
                hn3 hn3Var12 = (hn3) obj;
                hn3Var12.getClass();
                vv0.d(hn3Var12, 2.0f, 16.5f, 22.0f, 18.5f, 1.0f);
                break;
            case 19:
                et1 et1Var7 = (et1) obj;
                et1Var7.getClass();
                et1Var7.c(new cu0((byte) 9));
                break;
            case 20:
                et1 et1Var8 = (et1) obj;
                et1Var8.getClass();
                et1Var8.c(new cu0((byte) 11));
                break;
            case 21:
                int i2 = DotsListenerService.z;
                String str = ((StatusBarNotification) obj).getNotification().category;
                str.getClass();
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                bk bkVar = (bk) obj;
                bkVar.getClass();
                break;
            case 25:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.p(0.55f);
                t24Var.q(0.55f);
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.p(0.55f);
                t24Var2.q(0.55f);
                t24Var2.F(ok4.a(1.0f, 0.5f));
                break;
            default:
                ((hb4) obj).getClass();
                break;
        }
        return t45Var;
    }
}
