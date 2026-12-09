package defpackage;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class f5 implements zf1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ f5(byte b) {
        this.o = b;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                t11 t11Var = g5.a;
                return pa3.a;
            case 1:
                return new Handler(Looper.getMainLooper());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return "DEFAULT_TEST_TAG";
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return UUID.randomUUID();
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Resources system = Resources.getSystem();
                system.getClass();
                int identifier = system.getIdentifier("config_screenBrightnessSettingMaximum", "integer", "android");
                int i = 0;
                if (identifier != 0) {
                    try {
                        i = system.getInteger(identifier);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
                return Integer.valueOf(i);
            case 5:
            case 6:
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return t45Var;
            case 9:
                return new ck4(x92.b(1308617531));
            case 10:
                return null;
            case 11:
            case w17.c /* 12 */:
            case 13:
            case 14:
            case ho4.e /* 15 */:
            case 16:
                return t45Var;
            case 17:
                return ux5.x(Boolean.FALSE);
            case 18:
                return ux5.x(Boolean.FALSE);
            case 19:
                return ux5.x(sg0.o);
            case 20:
                return Boolean.TRUE;
            case 21:
                return -1;
            case 22:
                return Float.valueOf(1.0f);
            case 23:
                return Float.valueOf(0.0f);
            case 24:
                return Float.valueOf(1.0f);
            case 25:
                return Float.valueOf(0.0f);
            case 26:
                return Float.valueOf(0.0f);
            case 27:
                return Float.valueOf(1.0f);
            case 28:
                return Float.valueOf(1.0f);
            default:
                return Float.valueOf(0.0f);
        }
    }
}
