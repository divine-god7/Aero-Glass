package defpackage;

import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class s21 {
    public boolean a;
    public final Object b;
    public final Object c;

    public s21() {
        this.b = new ArrayList();
        this.a = false;
        this.c = new CopyOnWriteArrayList();
    }

    public abstract void b();

    public void e(boolean z) {
        this.a = z;
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cd3 cd3Var = (cd3) obj;
            cd3Var.f(cd3Var.g() && z);
        }
    }

    public s21(v21 v21Var) {
        this.a = false;
        this.c = new up0();
        this.b = v21Var;
    }

    public void a() {
    }

    public void c(cw cwVar) {
    }

    public void d(cw cwVar) {
    }
}
