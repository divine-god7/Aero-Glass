package defpackage;

import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xf1 {
    public final Executor a;
    public final ca0 b;
    public final Object c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final z h;

    public xf1(Executor executor, ca0 ca0Var) {
        executor.getClass();
        this.a = executor;
        this.b = ca0Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new z(this, (byte) 6);
    }

    public final void a() {
        synchronized (this.c) {
            try {
                this.f = true;
                ArrayList arrayList = this.g;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((zf1) obj).a();
                }
                this.g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
