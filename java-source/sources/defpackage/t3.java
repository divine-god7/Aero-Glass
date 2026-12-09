package defpackage;

import java.io.Closeable;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t3 implements f85 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.f85
    public final c85 b(Class cls, p73 p73Var) {
        c85 c85Var;
        switch (this.a) {
            case u42.s /* 0 */:
                se1 se1Var = new se1();
                se1Var.o = true;
                se1Var.p = p73Var;
                return new v3(new ln0(((on0) ((u3) n63.u(ux5.s(((la0) this.b).getApplicationContext()), u3.class))).b), se1Var);
            default:
                final q24 q24Var = new q24();
                n13 n13Var = (n13) this.b;
                or4.n(p73Var);
                on0 on0Var = (on0) n13Var.o;
                pn0 pn0Var = new pn0();
                pn0Var.a = new nn0(on0Var, 0, (byte) 1);
                pn0Var.b = new nn0(on0Var, 1, (byte) 1);
                pn0Var.c = new nn0(on0Var, 2, (byte) 1);
                pn0Var.d = new nn0(on0Var, 3, (byte) 1);
                pn0Var.e = new nn0(on0Var, 4, (byte) 1);
                pn0Var.f = new nn0(on0Var, 5, (byte) 1);
                pn0Var.g = new nn0(on0Var, 6, (byte) 1);
                pn0 pn0Var2 = (pn0) ((kv1) n63.u(pn0Var, kv1.class));
                pn0Var2.getClass();
                a9 a = pz3.a(7);
                a.k("fn", pn0Var2.a);
                a.k("qg0", pn0Var2.b);
                a.k("g11", pn0Var2.c);
                a.k("zf3", pn0Var2.d);
                a.k("hm4", pn0Var2.e);
                a.k("dd5", pn0Var2.f);
                a.k("jk5", pn0Var2.g);
                cx3 cx3Var = (cx3) a.f().get(cls.getName());
                bg1 bg1Var = (bg1) p73Var.a.get(lv1.d);
                ((kv1) n63.u(pn0Var, kv1.class)).getClass();
                Object obj = pz3.r.get(cls);
                if (obj == null) {
                    if (bg1Var != null) {
                        throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                    }
                    if (cx3Var == null) {
                        throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
                    }
                    c85Var = (c85) cx3Var.get();
                } else {
                    if (cx3Var != null) {
                        throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
                    }
                    if (bg1Var == null) {
                        throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
                    }
                    c85Var = (c85) bg1Var.k(obj);
                }
                Closeable closeable = new Closeable() { // from class: iv1
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        uj6.b();
                        Iterator it = q24.this.a.iterator();
                        if (it.hasNext()) {
                            ge.q(it.next());
                            throw null;
                        }
                    }
                };
                c85Var.getClass();
                d85 d85Var = c85Var.a;
                if (d85Var.d) {
                    d85.a(closeable);
                } else {
                    synchronized (d85Var.a) {
                        d85Var.c.add(closeable);
                    }
                }
                return c85Var;
        }
    }
}
