package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uy3 implements zq2 {
    public final /* synthetic */ byte o;
    public final Object p;

    public /* synthetic */ uy3(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                i64 i64Var = (i64) obj;
                if (qq2Var != qq2.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                br2Var.h().f(this);
                Bundle m = i64Var.c().m("androidx.savedstate.Restarter");
                if (m == null) {
                    return;
                }
                ArrayList<String> stringArrayList = m.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    kp.w("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                int size = stringArrayList.size();
                int i = 0;
                while (i < size) {
                    String str = stringArrayList.get(i);
                    i++;
                    String str2 = str;
                    try {
                        Class<? extends U> asSubclass = Class.forName(str2, false, uy3.class.getClassLoader()).asSubclass(f64.class);
                        asSubclass.getClass();
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object newInstance = declaredConstructor.newInstance(null);
                                newInstance.getClass();
                                ((tp2) ((f64) newInstance)).a(i64Var);
                            } catch (Exception e) {
                                throw new RuntimeException(nt4.c("Failed to instantiate ", str2), e);
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        throw new RuntimeException(ru3.o("Class ", str2, " wasn't found"), e3);
                    }
                }
                return;
            case 1:
                la0 la0Var = (la0) obj;
                if (la0Var.s == null) {
                    ga0 ga0Var = (ga0) la0Var.getLastNonConfigurationInstance();
                    if (ga0Var != null) {
                        la0Var.s = ga0Var.a;
                    }
                    if (la0Var.s == null) {
                        la0Var.s = new h85((byte) 0);
                    }
                }
                la0Var.o.f(this);
                return;
            default:
                if (qq2Var != qq2.ON_CREATE) {
                    kp.v(qq2Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    br2Var.h().f(this);
                    ((d64) obj).b();
                    return;
                }
        }
    }
}
