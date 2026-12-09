package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qh6 implements k04, id3, bq4, ry6 {
    public final /* synthetic */ byte o;
    public final Object p;

    public qh6() {
        this.o = (byte) 7;
        this.p = new AtomicInteger();
    }

    public b17 a(String str, boolean z) {
        return new b17(str, (pt1) this.p, z);
    }

    @Override // defpackage.k04
    public void accept(Object obj, Object obj2) {
        int i = ju6.j;
        ot6 ot6Var = new ot6((ms4) obj2);
        zu6 zu6Var = (zu6) ((cv6) obj).s();
        byte[] a = ((ay6) this.p).a();
        Parcel I = zu6Var.I();
        gz5.c(I, ot6Var);
        I.writeByteArray(a);
        zu6Var.K(I, 31);
    }

    public void b(int i, String str, List list, boolean z, boolean z2) {
        af6 af6Var;
        ui6 ui6Var = (ui6) ((ki6) this.p).o;
        int i2 = i - 1;
        if (i2 == 0) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            af6Var = gf6Var.A;
        } else if (i2 != 1) {
            if (i2 == 3) {
                gf6 gf6Var2 = ui6Var.t;
                ui6.m(gf6Var2);
                af6Var = gf6Var2.B;
            } else if (i2 != 4) {
                gf6 gf6Var3 = ui6Var.t;
                ui6.m(gf6Var3);
                af6Var = gf6Var3.z;
            } else if (z) {
                gf6 gf6Var4 = ui6Var.t;
                ui6.m(gf6Var4);
                af6Var = gf6Var4.x;
            } else if (z2) {
                gf6 gf6Var5 = ui6Var.t;
                ui6.m(gf6Var5);
                af6Var = gf6Var5.w;
            } else {
                gf6 gf6Var6 = ui6Var.t;
                ui6.m(gf6Var6);
                af6Var = gf6Var6.y;
            }
        } else if (z) {
            gf6 gf6Var7 = ui6Var.t;
            ui6.m(gf6Var7);
            af6Var = gf6Var7.u;
        } else if (z2) {
            gf6 gf6Var8 = ui6Var.t;
            ui6.m(gf6Var8);
            af6Var = gf6Var8.t;
        } else {
            gf6 gf6Var9 = ui6Var.t;
            ui6.m(gf6Var9);
            af6Var = gf6Var9.v;
        }
        int size = list.size();
        if (size == 1) {
            af6Var.b(list.get(0), str);
            return;
        }
        if (size == 2) {
            af6Var.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            af6Var.a(str);
        } else {
            af6Var.d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    @Override // defpackage.ry6
    public void c(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        xx6 xx6Var = (xx6) this.p;
        if (!isEmpty) {
            xx6Var.e().b0(new ge5((byte) 9, this, str, str2, bundle, false));
            return;
        }
        ui6 ui6Var = xx6Var.A;
        if (ui6Var != null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.b(str2, "AppId not known when logging event");
        }
    }

    @Override // defpackage.bq4
    public Object get() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new yu3(new l47((bq4) ((sh) obj).b));
            default:
                u53 u53Var = (u53) ((bq4) obj).get();
                u53Var.getClass();
                k35 k35Var = new k35(wx5.d);
                return new s53(k35Var, u53Var.p.schedule(k35Var, 10000L, TimeUnit.MILLISECONDS));
        }
    }

    @Override // defpackage.id3
    public void j(t67 t67Var) {
        uv6 uv6Var = (uv6) this.p;
        if (t67Var.d) {
            uv6Var.cancel(false);
            return;
        }
        if (t67Var.j()) {
            uv6Var.u(t67Var.h());
            return;
        }
        Exception g = t67Var.g();
        if (g == null) {
            throw new IllegalStateException();
        }
        uv6Var.v(g);
    }

    public /* synthetic */ qh6(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    public qh6(ot6 ot6Var, byte[] bArr) {
        this.o = (byte) 1;
        this.p = bArr;
    }
}
