package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uu6 implements ServiceConnection, fx, gx {
    public volatile boolean o;
    public volatile ie6 p;
    public final /* synthetic */ hv6 q;

    public uu6(hv6 hv6Var) {
        this.q = hv6Var;
    }

    @Override // defpackage.fx
    public final void a(int i) {
        ui6 ui6Var = (ui6) this.q.o;
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        xb6Var.X();
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.A.a("Service connection suspended");
        xb6 xb6Var2 = ui6Var.u;
        ui6.m(xb6Var2);
        xb6Var2.b0(new dw0(this, (byte) 12));
    }

    @Override // defpackage.gx
    public final void b(ed0 ed0Var) {
        hv6 hv6Var = this.q;
        xb6 xb6Var = ((ui6) hv6Var.o).u;
        ui6.m(xb6Var);
        xb6Var.X();
        gf6 gf6Var = ((ui6) hv6Var.o).t;
        if (gf6Var == null || !gf6Var.p) {
            gf6Var = null;
        }
        if (gf6Var != null) {
            gf6Var.B.b(ed0Var, "Service connection failed");
        }
        synchronized (this) {
            this.o = false;
            this.p = null;
        }
        xb6 xb6Var2 = ((ui6) this.q.o).u;
        ui6.m(xb6Var2);
        xb6Var2.b0(new m30(this, ed0Var, false, (byte) 25));
    }

    @Override // defpackage.fx
    public final void c() {
        xb6 xb6Var = ((ui6) this.q.o).u;
        ui6.m(xb6Var);
        xb6Var.X();
        synchronized (this) {
            try {
                o35.t(this.p);
                hd6 hd6Var = (hd6) this.p.s();
                xb6 xb6Var2 = ((ui6) this.q.o).u;
                ui6.m(xb6Var2);
                xb6Var2.b0(new iu6(this, hd6Var, (byte) 1));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.p = null;
                this.o = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        xb6 xb6Var = ((ui6) this.q.o).u;
        ui6.m(xb6Var);
        xb6Var.X();
        synchronized (this) {
            byte b = 0;
            if (iBinder == null) {
                this.o = false;
                gf6 gf6Var = ((ui6) this.q.o).t;
                ui6.m(gf6Var);
                gf6Var.t.a("Service connected with null binder");
                return;
            }
            hd6 hd6Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    hd6Var = queryLocalInterface instanceof hd6 ? (hd6) queryLocalInterface : new bd6(iBinder);
                    gf6 gf6Var2 = ((ui6) this.q.o).t;
                    ui6.m(gf6Var2);
                    gf6Var2.B.a("Bound to IMeasurementService interface");
                } else {
                    gf6 gf6Var3 = ((ui6) this.q.o).t;
                    ui6.m(gf6Var3);
                    gf6Var3.t.b(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                gf6 gf6Var4 = ((ui6) this.q.o).t;
                ui6.m(gf6Var4);
                gf6Var4.t.a("Service connect failed to get IMeasurementService");
            }
            if (hd6Var == null) {
                this.o = false;
                try {
                    k44 l = k44.l();
                    hv6 hv6Var = this.q;
                    l.u(((ui6) hv6Var.o).o, hv6Var.q);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                xb6 xb6Var2 = ((ui6) this.q.o).u;
                ui6.m(xb6Var2);
                xb6Var2.b0(new iu6(this, hd6Var, b));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ui6 ui6Var = (ui6) this.q.o;
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        xb6Var.X();
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.A.a("Service disconnected");
        xb6 xb6Var2 = ui6Var.u;
        ui6.m(xb6Var2);
        xb6Var2.b0(new m30(this, componentName, false, (byte) 24));
    }
}
