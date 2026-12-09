package defpackage;

import android.os.Looper;
import com.siddastic.launcher.LauncherApplication;
import com.siddastic.launcher.lock.LockScreenActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zw1 implements zf1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ zw1(byte b) {
        this.o = b;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return t45Var;
            case 1:
                return ux5.x(Boolean.FALSE);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ux5.x(Boolean.FALSE);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ux5.x(null);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ux5.x(Boolean.FALSE);
            case 5:
                return ux5.x(Boolean.FALSE);
            case 6:
                int i = LauncherApplication.D;
                StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                stackTrace.getClass();
                return stackTrace;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new ym2(0, 0);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return null;
            case 22:
                int i2 = LockScreenActivity.z0;
            case 9:
            case 10:
            case 11:
            case w17.c /* 12 */:
            case 13:
            case 14:
            case ho4.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return t45Var;
            case 23:
                int i3 = LockScreenActivity.z0;
                return t45Var;
            case 24:
                return new qm3(0);
            case 25:
                return ux5.x(Boolean.FALSE);
            case 26:
                return ux5.x(Boolean.FALSE);
            case 27:
                return t45Var;
            case 28:
                return ux5.x(Boolean.FALSE);
            default:
                return null;
        }
    }
}
