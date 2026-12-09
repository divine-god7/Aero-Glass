package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class as5 {
    public static final ab0 a = new ab0(-1309496890, false, new ek(1));
    public static final ab0 b = new ab0(-678456784, false, new ek(2));

    public static final Throwable a(Throwable th, di3 di3Var, fi4 fi4Var, dh1 dh1Var) {
        if (di3Var == null) {
            return th;
        }
        as6.b(th, new sf3(dh1Var, fi4Var, di3Var, (byte) 1));
        return th;
    }

    public static final c23 b(di3 di3Var, fi4 fi4Var) {
        return new c23(di3Var, fi4Var, (byte) 17);
    }

    public static final void c(fi4 fi4Var, xo xoVar, int i) {
        while (true) {
            int i2 = fi4Var.v;
            if (i > i2 && i < fi4Var.u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            fi4Var.N();
            if (fi4Var.x(fi4Var.v)) {
                xoVar.m();
            }
            fi4Var.i();
        }
    }

    public static wr5 d() {
        ClassLoader classLoader = as5.class.getClassLoader();
        if (wr5.class.equals(wr5.class)) {
            try {
                try {
                    if (Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(e);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            Iterator it = Arrays.asList(new as5[0]).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ServiceConfigurationError e2) {
                    Logger.getLogger(ur5.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(wr5.class.getSimpleName()), (Throwable) e2);
                }
            }
            if (arrayList.size() == 1) {
                return (wr5) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (wr5) wr5.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (ReflectiveOperationException e3) {
                throw new IllegalStateException(e3);
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
