package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wm5 extends km5 {
    public final ms4 b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wm5(ct2 ct2Var, ms4 ms4Var) {
        this(4, ms4Var);
        this.c = (byte) 1;
        this.d = ct2Var;
    }

    @Override // defpackage.km5
    public final boolean a(em5 em5Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case u42.s /* 0 */:
                return ((om5) obj).a.a;
            default:
                om5 om5Var = (om5) em5Var.i.get((ct2) obj);
                return om5Var != null && om5Var.a.a;
        }
    }

    @Override // defpackage.km5
    public final j61[] b(em5 em5Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case u42.s /* 0 */:
                return (j61[]) ((om5) obj).a.c;
            default:
                om5 om5Var = (om5) em5Var.i.get((ct2) obj);
                if (om5Var == null) {
                    return null;
                }
                return (j61[]) om5Var.a.c;
        }
    }

    @Override // defpackage.km5
    public final void c(Status status) {
        this.b.a(new ih(status));
    }

    @Override // defpackage.km5
    public final void d(Exception exc) {
        this.b.a(exc);
    }

    @Override // defpackage.km5
    public final void e(em5 em5Var) {
        try {
            h(em5Var);
        } catch (DeadObjectException e) {
            c(km5.g(e));
            throw e;
        } catch (RemoteException e2) {
            c(km5.g(e2));
        } catch (RuntimeException e3) {
            this.b.a(e3);
        }
    }

    @Override // defpackage.km5
    public final /* bridge */ /* synthetic */ void f(c23 c23Var, boolean z) {
        byte b = this.c;
    }

    public final void h(em5 em5Var) {
        switch (this.c) {
            case u42.s /* 0 */:
                ij3 ij3Var = ((om5) this.d).a;
                ((au6) ((jz3) ij3Var.d).b).accept(em5Var.e, this.b);
                ct2 ct2Var = (ct2) ((w73) ((om5) this.d).a.b).b;
                if (ct2Var != null) {
                    em5Var.i.put(ct2Var, (om5) this.d);
                    break;
                }
                break;
            default:
                om5 om5Var = (om5) em5Var.i.remove((ct2) this.d);
                if (om5Var == null) {
                    this.b.b(Boolean.FALSE);
                    break;
                } else {
                    bh bhVar = em5Var.e;
                    ((hb6) ((jz3) om5Var.b.o).c).getClass();
                    int i = ju6.j;
                    w73 w73Var = (w73) om5Var.a.b;
                    w73Var.a = null;
                    w73Var.b = null;
                    break;
                }
        }
    }

    public wm5(int i, ms4 ms4Var) {
        super(i);
        this.b = ms4Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wm5(om5 om5Var, ms4 ms4Var) {
        this(3, ms4Var);
        this.c = (byte) 0;
        this.d = om5Var;
    }

    private final /* bridge */ /* synthetic */ void i(c23 c23Var, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(c23 c23Var, boolean z) {
    }
}
