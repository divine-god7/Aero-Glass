package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j64 implements f85 {
    public final Application a;
    public final e85 b;
    public final Bundle c;
    public final er2 d;
    public final f44 e;

    public j64(Application application, i64 i64Var, Bundle bundle) {
        e85 e85Var;
        this.e = i64Var.c();
        this.d = i64Var.h();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            e85Var = e85.c;
            if (e85Var == null) {
                e85Var = new e85(application);
                e85.c = e85Var;
            }
        } else {
            e85Var = new e85(null);
        }
        this.b = e85Var;
    }

    @Override // defpackage.f85
    public final c85 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        kp.q("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.f85
    public final c85 b(Class cls, p73 p73Var) {
        List list;
        Constructor c;
        List list2;
        o63 o63Var = b33.f;
        LinkedHashMap linkedHashMap = p73Var.a;
        String str = (String) linkedHashMap.get(o63Var);
        if (str == null) {
            kp.w("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(or4.d) == null || linkedHashMap.get(or4.e) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            kp.w("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(e85.d);
        boolean isAssignableFrom = ae.class.isAssignableFrom(cls);
        if (!isAssignableFrom || application == null) {
            list = l64.b;
            c = l64.c(cls, list);
        } else {
            list2 = l64.a;
            c = l64.c(cls, list2);
        }
        return c == null ? this.b.b(cls, p73Var) : (!isAssignableFrom || application == null) ? l64.d(cls, c, or4.n(p73Var)) : l64.d(cls, c, application, or4.n(p73Var));
    }

    @Override // defpackage.f85
    public final c85 c(o60 o60Var, p73 p73Var) {
        return b(o35.L(o60Var), p73Var);
    }

    public final c85 d(Class cls, String str) {
        List list;
        Constructor c;
        List list2;
        er2 er2Var = this.d;
        if (er2Var == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = ae.class.isAssignableFrom(cls);
        Application application = this.a;
        if (!isAssignableFrom || application == null) {
            list = l64.b;
            c = l64.c(cls, list);
        } else {
            list2 = l64.a;
            c = l64.c(cls, list2);
        }
        if (c != null) {
            f44 f44Var = this.e;
            f44Var.getClass();
            b64 b = j37.b(f44Var, er2Var, str, this.c);
            c85 d = (!isAssignableFrom || application == null) ? l64.d(cls, c, b.j()) : l64.d(cls, c, application, b.j());
            d.T("androidx.lifecycle.savedstate.vm.tag", b);
            return d;
        }
        if (application != null) {
            return this.b.a(cls);
        }
        g85 g85Var = g85.a;
        if (g85Var == null) {
            g85Var = new g85();
            g85.a = g85Var;
        }
        return g85Var.a(cls);
    }
}
