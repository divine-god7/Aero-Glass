package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.Build;
import android.os.CancellationSignal;
import java.lang.reflect.Method;
import java.time.LocalTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class oc0 implements zf1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ oc0(byte b) {
        this.o = b;
    }

    @Override // defpackage.zf1
    public final Object a() {
        Class<?> returnType;
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                qc0.b("LocalInputManager");
                throw null;
            case 1:
                qc0.b("LocalLayoutDirection");
                throw null;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                qc0.b("LocalProvidableLocaleList");
                throw null;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return null;
            case 5:
                qc0.b("LocalTextToolbar");
                throw null;
            case 6:
                qc0.b("LocalUriHandler");
                throw null;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                cc0.b("Unexpected call to default provider");
                throw new qd2();
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return null;
            case 9:
                return Boolean.TRUE;
            case 10:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 11:
                try {
                    Method method = (Method) kf1.q.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case w17.c /* 12 */:
                return null;
            case 13:
                int i = Build.VERSION.SDK_INT;
                return new xi1(i >= 33 ? mo1.r : i >= 31 ? mo1.q : mo1.p);
            case 14:
                LocalTime now = LocalTime.now();
                return Integer.valueOf(now.getMinute() + (now.getHour() * 60));
            case ho4.e /* 15 */:
            case 16:
                return t45Var;
            case 17:
            case 18:
            case 19:
                return null;
            case 20:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 21:
                t11 t11Var = l62.a;
                return op0.a;
            case 22:
                return null;
            case 23:
                return new ey0(48.0f);
            case 24:
            case 25:
                return t45Var;
            case 26:
                return null;
            case 27:
                return vf2.b("RemoveCircle", false, new mf2((byte) 18));
            case 28:
                c52 c52Var = new c52("Trash", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var).c(1.5f, new pf2((byte) 19));
                return c52Var.b();
            default:
                return vf2.b("Info", false, new mf2((byte) 25));
        }
    }
}
