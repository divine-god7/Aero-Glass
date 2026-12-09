package defpackage;

import android.os.LocaleList;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class s5 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ n6 p;

    public /* synthetic */ s5(n6 n6Var, byte b) {
        this.o = b;
        this.p = n6Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        int i = 0;
        n6 n6Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ee eeVar = n6Var.e0;
                if (eeVar != null) {
                    int childCount = eeVar.getChildCount();
                    while (i < childCount) {
                        View childAt = eeVar.getChildAt(i);
                        zd zdVar = childAt instanceof zd ? (zd) childAt : null;
                        if (zdVar != null && zdVar.isLayoutRequested()) {
                            zdVar.layout(zdVar.getLeft(), zdVar.getTop(), zdVar.getRight(), zdVar.getBottom());
                        }
                        i++;
                    }
                }
                return t45.a;
            case 1:
                if (n6Var.isAttachedToWindow()) {
                    if (n6.a1 == null) {
                        c6 c6Var = new c6();
                        n6.a1 = c6Var;
                        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                        try {
                            if (n6.W0 == null) {
                                n6.W0 = Class.forName("android.os.SystemProperties");
                            }
                            Method method = n6.Y0;
                            if (method == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = n6.W0;
                                method = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                                n6.Y0 = method;
                            }
                            if (method != null) {
                                method.invoke(null, c6Var);
                            }
                        } catch (Throwable unused) {
                        }
                        StrictMode.setVmPolicy(vmPolicy);
                    }
                    h83 h83Var = n6.Z0;
                    synchronized (h83Var) {
                        h83Var.a(n6Var);
                    }
                }
                return t45.a;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Boolean bool = (Boolean) n6Var.D.getValue();
                bool.getClass();
                return bool;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                LocaleList locales = n6Var.getConfiguration().getLocales();
                eu2 eu2Var = new eu2(new fu2(locales));
                if (locales.isEmpty()) {
                    eu2Var = new eu2(new fu2(LocaleList.getDefault()));
                }
                fu2 fu2Var = eu2Var.a;
                int size = fu2Var.a.size();
                ArrayList arrayList = new ArrayList(size);
                while (i < size) {
                    Locale locale = fu2Var.a.get(i);
                    locale.getClass();
                    arrayList.add(new cu2(locale));
                    i++;
                }
                return new du2(arrayList);
            default:
                MotionEvent motionEvent = n6Var.B0;
                if (motionEvent != null) {
                    boolean contains = w70.R(9, 7, 8).contains(Integer.valueOf(motionEvent.getActionMasked()));
                    MotionEvent motionEvent2 = n6Var.B0;
                    boolean z = motionEvent2 != null && motionEvent2.getButtonState() == 0;
                    if (contains && z) {
                        n6Var.C0 = SystemClock.uptimeMillis();
                        n6Var.post(n6Var.J0);
                    }
                }
                n6Var.P0.a();
                return t45.a;
        }
    }
}
