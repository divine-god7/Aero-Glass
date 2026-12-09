package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class f53 implements fr0 {
    public ti1 A;
    public boolean B;
    public me0 p;
    public int q;
    public f53 s;
    public f53 t;
    public oc3 u;
    public cb3 v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public f53 o = this;
    public int r = -1;

    public final ai0 S0() {
        me0 me0Var = this.p;
        if (me0Var != null) {
            return me0Var;
        }
        me0 c = n63.c(((n6) x92.Y(this)).getCoroutineContext().l(new ac2((yb2) ((n6) x92.Y(this)).getCoroutineContext().q(c53.x))));
        this.p = c;
        return c;
    }

    public boolean T0() {
        return !(this instanceof uw);
    }

    public void U0() {
        if (this.B) {
            h72.b("node attached multiple times");
        }
        if (this.v == null) {
            h72.b("attach invoked on a node without a coordinator");
        }
        this.B = true;
        this.y = true;
    }

    public void V0() {
        if (!this.B) {
            h72.b("Cannot detach a node that is not attached");
        }
        if (this.y) {
            h72.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.z) {
            h72.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.B = false;
        me0 me0Var = this.p;
        if (me0Var != null) {
            n63.l(me0Var, new l53((byte) 0));
            this.p = null;
        }
    }

    public void Z0() {
        if (!this.B) {
            h72.b("reset() called on an unattached node");
        }
        Y0();
    }

    public void a1() {
        if (!this.B) {
            h72.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.y) {
            h72.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.y = false;
        W0();
        this.z = true;
    }

    public void b1() {
        if (!this.B) {
            h72.b("node detached multiple times");
        }
        if (this.v == null) {
            h72.b("detach invoked on a node without a coordinator");
        }
        if (!this.z) {
            h72.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.z = false;
        ti1 ti1Var = this.A;
        if (ti1Var != null) {
            ti1Var.a();
        }
        X0();
    }

    public void c1(f53 f53Var) {
        this.o = f53Var;
    }

    public void d1(cb3 cb3Var) {
        this.v = cb3Var;
    }

    public void W0() {
    }

    public void X0() {
    }

    public void Y0() {
    }
}
