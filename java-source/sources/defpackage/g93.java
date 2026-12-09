package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g93 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public k93 t;
    public Object u;
    public byte v;
    public /* synthetic */ Object w;
    public final /* synthetic */ bg1 x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g93(Object obj, bg1 bg1Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.z = obj;
        this.x = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((g93) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        bg1 bg1Var = this.x;
        Object obj2 = this.z;
        switch (b) {
            case u42.s /* 0 */:
                g93 g93Var = new g93((i93) obj2, bg1Var, ne0Var, (byte) 0);
                g93Var.w = obj;
                return g93Var;
            default:
                g93 g93Var2 = new g93((j93) obj2, bg1Var, ne0Var, (byte) 1);
                g93Var2.w = obj;
                return g93Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [k93] */
    /* JADX WARN: Type inference failed for: r1v0, types: [bg1, java.lang.Object, k93] */
    /* JADX WARN: Type inference failed for: r2v17, types: [k93] */
    @Override // defpackage.ax
    public final Object t(Object obj) {
        e93 e93Var;
        m93 m93Var;
        bg1 bg1Var;
        Throwable th;
        e93 e93Var2;
        i93 i93Var;
        k93 k93Var;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        m93 m93Var2;
        f93 f93Var;
        bg1 bg1Var2;
        Throwable th2;
        f93 f93Var2;
        k93 k93Var2;
        AtomicReference atomicReference3;
        AtomicReference atomicReference4;
        byte b = this.s;
        ?? r1 = this.x;
        bi0 bi0Var = bi0.o;
        Object obj2 = this.z;
        switch (b) {
            case u42.s /* 0 */:
                i93 i93Var2 = (i93) obj2;
                byte b2 = this.v;
                try {
                    try {
                        if (b2 == 0) {
                            u42.R(obj);
                            ph0 q = ((ai0) this.w).j().q(c53.x);
                            q.getClass();
                            e93Var = new e93(b93.o, (yb2) q);
                            i93Var2.a(e93Var);
                            m93Var = i93Var2.b;
                            this.w = e93Var;
                            this.t = m93Var;
                            this.u = r1;
                            this.y = i93Var2;
                            this.v = (byte) 1;
                            bg1Var = r1;
                            if (m93Var.b(this) == bi0Var) {
                                return bi0Var;
                            }
                        } else {
                            if (b2 != 1) {
                                if (b2 != 2) {
                                    kp.w("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                i93Var = (i93) this.u;
                                k93Var = this.t;
                                e93Var2 = (e93) this.w;
                                try {
                                    u42.R(obj);
                                    atomicReference2 = i93Var.a;
                                    while (!atomicReference2.compareAndSet(e93Var2, null) && atomicReference2.get() == e93Var2) {
                                    }
                                    k93Var.e(null);
                                    return obj;
                                } catch (Throwable th3) {
                                    th = th3;
                                    atomicReference = i93Var.a;
                                    while (!atomicReference.compareAndSet(e93Var2, null)) {
                                    }
                                    throw th;
                                }
                            }
                            i93Var2 = (i93) this.y;
                            bg1 bg1Var3 = (bg1) this.u;
                            ?? r0 = this.t;
                            e93 e93Var3 = (e93) this.w;
                            u42.R(obj);
                            m93Var = r0;
                            e93Var = e93Var3;
                            bg1Var = bg1Var3;
                        }
                        this.w = e93Var;
                        this.t = m93Var;
                        this.u = i93Var2;
                        this.y = null;
                        this.v = (byte) 2;
                        Object k = bg1Var.k(this);
                        if (k == bi0Var) {
                            return bi0Var;
                        }
                        k93Var = m93Var;
                        obj = k;
                        e93Var2 = e93Var;
                        i93Var = i93Var2;
                        atomicReference2 = i93Var.a;
                        while (!atomicReference2.compareAndSet(e93Var2, null)) {
                        }
                        k93Var.e(null);
                        return obj;
                    } catch (Throwable th4) {
                        th = th4;
                        e93Var2 = e93Var;
                        i93Var = i93Var2;
                        atomicReference = i93Var.a;
                        while (!atomicReference.compareAndSet(e93Var2, null) && atomicReference.get() == e93Var2) {
                        }
                        throw th;
                    }
                } finally {
                }
            default:
                j93 j93Var = (j93) obj2;
                byte b3 = this.v;
                try {
                    try {
                        if (b3 == 0) {
                            u42.R(obj);
                            ph0 q2 = ((ai0) this.w).j().q(c53.x);
                            q2.getClass();
                            f93 f93Var3 = new f93((yb2) q2);
                            AtomicReference atomicReference5 = j93Var.a;
                            while (true) {
                                f93 f93Var4 = (f93) atomicReference5.get();
                                if (f93Var4 != null) {
                                    c93 c93Var = c93.o;
                                    if (c93Var.compareTo(c93Var) < 0) {
                                        throw new CancellationException("Current mutation had a higher priority");
                                    }
                                }
                                while (!atomicReference5.compareAndSet(f93Var4, f93Var3)) {
                                    if (atomicReference5.get() != f93Var4) {
                                        break;
                                    }
                                }
                                if (f93Var4 != null) {
                                    f93Var4.a.e(new d93("Mutation interrupted"));
                                }
                                m93Var2 = j93Var.b;
                                this.w = f93Var3;
                                this.t = m93Var2;
                                this.u = r1;
                                this.y = j93Var;
                                this.v = (byte) 1;
                                if (m93Var2.b(this) == bi0Var) {
                                    return bi0Var;
                                }
                                f93Var = f93Var3;
                                bg1Var2 = r1;
                            }
                        } else {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    kp.w("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                j93Var = (j93) this.u;
                                k93Var2 = this.t;
                                f93Var2 = (f93) this.w;
                                try {
                                    u42.R(obj);
                                    atomicReference4 = j93Var.a;
                                    while (!atomicReference4.compareAndSet(f93Var2, null) && atomicReference4.get() == f93Var2) {
                                    }
                                    k93Var2.e(null);
                                    return obj;
                                } catch (Throwable th5) {
                                    th2 = th5;
                                    atomicReference3 = j93Var.a;
                                    while (!atomicReference3.compareAndSet(f93Var2, null) && atomicReference3.get() == f93Var2) {
                                    }
                                    throw th2;
                                }
                            }
                            j93Var = (j93) this.y;
                            bg1 bg1Var4 = (bg1) this.u;
                            ?? r2 = this.t;
                            f93Var = (f93) this.w;
                            u42.R(obj);
                            m93Var2 = r2;
                            bg1Var2 = bg1Var4;
                        }
                        this.w = f93Var;
                        this.t = m93Var2;
                        this.u = j93Var;
                        this.y = null;
                        this.v = (byte) 2;
                        Object k2 = bg1Var2.k(this);
                        if (k2 == bi0Var) {
                            return bi0Var;
                        }
                        k93Var2 = m93Var2;
                        obj = k2;
                        f93Var2 = f93Var;
                        atomicReference4 = j93Var.a;
                        while (!atomicReference4.compareAndSet(f93Var2, null)) {
                        }
                        k93Var2.e(null);
                        return obj;
                    } catch (Throwable th6) {
                        th2 = th6;
                        f93Var2 = f93Var;
                        atomicReference3 = j93Var.a;
                        while (!atomicReference3.compareAndSet(f93Var2, null)) {
                        }
                        throw th2;
                    }
                } finally {
                }
        }
    }
}
