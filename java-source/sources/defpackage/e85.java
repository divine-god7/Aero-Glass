package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class e85 extends g85 {
    public static e85 c;
    public static final c53 d = new c53(23);
    public final Application b;

    public e85(Application application) {
        this.b = application;
    }

    @Override // defpackage.g85, defpackage.f85
    public final c85 a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // defpackage.g85, defpackage.f85
    public final c85 b(Class cls, p73 p73Var) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) p73Var.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!ae.class.isAssignableFrom(cls)) {
            return ux5.p(cls);
        }
        kp.q("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final c85 d(Class cls, Application application) {
        if (!ae.class.isAssignableFrom(cls)) {
            return ux5.p(cls);
        }
        try {
            c85 c85Var = (c85) cls.getConstructor(Application.class).newInstance(application);
            c85Var.getClass();
            return c85Var;
        } catch (IllegalAccessException e) {
            k64.c("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            k64.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            k64.c("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            k64.c("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
