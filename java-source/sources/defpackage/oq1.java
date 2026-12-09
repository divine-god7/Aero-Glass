package defpackage;

import android.appwidget.AppWidgetProviderInfo;
import android.media.AudioManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class oq1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;

    public /* synthetic */ oq1(int i, Object obj, w83 w83Var, byte b) {
        this.o = b;
        this.q = i;
        this.p = obj;
        this.r = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        int i = 0;
        r1 = false;
        boolean z = false;
        t45 t45Var = t45.a;
        Object obj = this.r;
        Object obj2 = this.p;
        int i2 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((bg1) obj2).k(((c04) obj).a(i2));
                return t45Var;
            case 1:
                bg1 bg1Var = (bg1) obj2;
                List list = ((jd5) obj).a;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        w70.g0();
                        throw null;
                    }
                    if (i != i2) {
                        arrayList.add(obj3);
                    }
                    i = i3;
                }
                bg1Var.k(new jd5(arrayList));
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                i22.a((i22) obj2, i2, (AppWidgetProviderInfo) obj);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                y4 y4Var = (y4) obj2;
                w83 w83Var = (w83) obj;
                if (((Integer) w83Var.getValue()) == null) {
                    w83Var.setValue(Integer.valueOf(i2));
                    String str = j04.a;
                    str.getClass();
                    y4Var.a(new c5("widget_action", v23.Z(new dm3("kind", str), new dm3("action", "check"))));
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((w83) obj).setValue(null);
                ((i60) obj2).d.k(Integer.valueOf(i2));
                return t45Var;
            case 5:
                s85 s85Var = (s85) obj2;
                c23 c23Var = (c23) obj;
                if (s85Var.j(c23Var)) {
                    try {
                        ((AudioManager) c23Var.p).adjustSuggestedStreamVolume(i2, Integer.MIN_VALUE, 1);
                    } catch (RuntimeException unused) {
                    }
                } else {
                    try {
                        ((AudioManager) c23Var.p).adjustStreamVolume(mg6.a(b95.o), i2, 0);
                    } catch (SecurityException unused2) {
                        z = true;
                    } catch (RuntimeException unused3) {
                    }
                    s85Var.h(new re3((Object) s85Var, z, (Object) s85Var.k(c23Var), (byte) 4));
                }
                return t45Var;
            default:
                w83 w83Var2 = (w83) obj;
                int intValue = ((Number) ((w83) obj2).getValue()).intValue() - 1;
                int i4 = intValue >= 1 ? intValue : 1;
                if (((Boolean) w83Var2.getValue()).booleanValue()) {
                    return null;
                }
                if (i2 > i4) {
                    i2 = i4;
                }
                return Float.valueOf(i2 / i4);
        }
    }

    public /* synthetic */ oq1(Object obj, int i, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = i;
        this.r = obj2;
    }

    public /* synthetic */ oq1(Object obj, Object obj2, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.r = obj2;
        this.q = i;
    }
}
