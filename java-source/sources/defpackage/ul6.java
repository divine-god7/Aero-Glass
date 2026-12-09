package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ul6 extends dz5 implements hd6 {
    public final xx6 d;
    public Boolean e;
    public String f;

    public ul6(xx6 xx6Var) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        o35.t(xx6Var);
        this.d = xx6Var;
        this.f = null;
    }

    @Override // defpackage.hd6
    public final List A(String str, String str2, String str3) {
        I(str, true);
        xx6 xx6Var = this.d;
        try {
            return (List) xx6Var.e().Z(new lj6(this, str, str2, str3, (byte) 3)).get();
        } catch (InterruptedException | ExecutionException e) {
            xx6Var.d().t.b(e, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.hd6
    public final void C(k57 k57Var) {
        o35.q(k57Var.o);
        o35.t(k57Var.G);
        b(new xi6(this, k57Var, (byte) 4));
    }

    @Override // defpackage.hd6
    public final void D(k57 k57Var, List list) {
        c(k57Var);
        J(new d14((byte) 8, this, k57Var, list, false));
    }

    @Override // defpackage.hd6
    public final void E(ey5 ey5Var, k57 k57Var) {
        o35.t(ey5Var);
        c(k57Var);
        J(new d14(this, ey5Var, k57Var, (byte) 3));
    }

    @Override // defpackage.hd6
    public final void F(k57 k57Var, nw6 nw6Var, ud6 ud6Var) {
        c(k57Var);
        String str = k57Var.o;
        o35.t(str);
        this.d.e().b0(new ge5(this, str, nw6Var, ud6Var, (byte) 2));
    }

    @Override // defpackage.hd6
    public final dw5 G(k57 k57Var) {
        c(k57Var);
        String str = k57Var.o;
        o35.q(str);
        xx6 xx6Var = this.d;
        try {
            return (dw5) xx6Var.e().a0(new rn5(this, (Object) k57Var, (byte) 1)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            xx6Var.d().t.c("Failed to get consent. appId", gf6.V(str), e);
            return new dw5(null);
        }
    }

    public final void I(String str, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(str);
        xx6 xx6Var = this.d;
        if (isEmpty) {
            xx6Var.d().t.a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                Boolean bool = this.e;
                if (bool == null) {
                    boolean z2 = true;
                    if (!"com.google.android.gms".equals(this.f) && !vl6.c(xx6Var.A.o, Binder.getCallingUid()) && !pt1.a(xx6Var.A.o).b(Binder.getCallingUid())) {
                        z2 = false;
                    }
                    bool = Boolean.valueOf(z2);
                    this.e = bool;
                }
                if (bool.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                xx6Var.d().t.b(gf6.V(str), "Measurement Service called with invalid calling package. appId");
                throw e;
            }
        }
        if (this.f == null) {
            Context context = xx6Var.A.o;
            int callingUid = Binder.getCallingUid();
            int i = ot1.e;
            if (vl6.d(callingUid, context, str)) {
                this.f = str;
            }
        }
        if (str.equals(this.f)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    public final void J(Runnable runnable) {
        xx6 xx6Var = this.d;
        if (xx6Var.e().Y()) {
            runnable.run();
        } else {
            xx6Var.e().b0(runnable);
        }
    }

    @Override // defpackage.dz5
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        boolean z;
        xx6 xx6Var = this.d;
        ArrayList arrayList = null;
        kd6 kd6Var = null;
        ud6 ud6Var = null;
        switch (i) {
            case 1:
                ey5 ey5Var = (ey5) gz5.a(parcel, ey5.CREATOR);
                k57 k57Var = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                E(ey5Var, k57Var);
                parcel2.writeNoException();
                return true;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ky6 ky6Var = (ky6) gz5.a(parcel, ky6.CREATOR);
                k57 k57Var2 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                v(ky6Var, k57Var2);
                parcel2.writeNoException();
                return true;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
            case su3.BYTES_FIELD_NUMBER /* 8 */:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                k57 k57Var3 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                n(k57Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                ey5 ey5Var2 = (ey5) gz5.a(parcel, ey5.CREATOR);
                String readString = parcel.readString();
                parcel.readString();
                gz5.d(parcel);
                o35.t(ey5Var2);
                o35.q(readString);
                I(readString, true);
                J(new d14(this, ey5Var2, readString, (byte) 4));
                parcel2.writeNoException();
                return true;
            case 6:
                k57 k57Var4 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                p(k57Var4);
                parcel2.writeNoException();
                return true;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                k57 k57Var5 = (k57) gz5.a(parcel, k57.CREATOR);
                z = parcel.readInt() != 0;
                gz5.d(parcel);
                c(k57Var5);
                String str = k57Var5.o;
                o35.t(str);
                try {
                    List<oy6> list = (List) xx6Var.e().Z(new rn5(this, (Object) str, (byte) 2)).get();
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (oy6 oy6Var : list) {
                        if (!z && vy6.y0(oy6Var.c)) {
                        }
                        arrayList2.add(new ky6(oy6Var));
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException | ExecutionException e) {
                    xx6Var.d().t.c("Failed to get user properties. appId", gf6.V(str), e);
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                ey5 ey5Var3 = (ey5) gz5.a(parcel, ey5.CREATOR);
                String readString2 = parcel.readString();
                gz5.d(parcel);
                byte[] o = o(readString2, ey5Var3);
                parcel2.writeNoException();
                parcel2.writeByteArray(o);
                return true;
            case 10:
                long readLong = parcel.readLong();
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                gz5.d(parcel);
                w(readLong, readString3, readString4, readString5);
                parcel2.writeNoException();
                return true;
            case 11:
                k57 k57Var6 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                String u = u(k57Var6);
                parcel2.writeNoException();
                parcel2.writeString(u);
                return true;
            case w17.c /* 12 */:
                at5 at5Var = (at5) gz5.a(parcel, at5.CREATOR);
                k57 k57Var7 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                g(at5Var, k57Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                at5 at5Var2 = (at5) gz5.a(parcel, at5.CREATOR);
                gz5.d(parcel);
                o35.t(at5Var2);
                o35.t(at5Var2.q);
                o35.q(at5Var2.o);
                I(at5Var2.o, true);
                J(new m30(this, new at5(at5Var2), false, (byte) 14));
                parcel2.writeNoException();
                return true;
            case 14:
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                ClassLoader classLoader = gz5.a;
                z = parcel.readInt() != 0;
                k57 k57Var8 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                List x = x(readString6, readString7, z, k57Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(x);
                return true;
            case ho4.e /* 15 */:
                String readString8 = parcel.readString();
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                ClassLoader classLoader2 = gz5.a;
                z = parcel.readInt() != 0;
                gz5.d(parcel);
                List h = h(readString8, readString9, readString10, z);
                parcel2.writeNoException();
                parcel2.writeTypedList(h);
                return true;
            case 16:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                k57 k57Var9 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                List m = m(readString11, readString12, k57Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(m);
                return true;
            case 17:
                String readString13 = parcel.readString();
                String readString14 = parcel.readString();
                String readString15 = parcel.readString();
                gz5.d(parcel);
                List A = A(readString13, readString14, readString15);
                parcel2.writeNoException();
                parcel2.writeTypedList(A);
                return true;
            case 18:
                k57 k57Var10 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                k(k57Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                k57 k57Var11 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                y(bundle, k57Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                k57 k57Var12 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                C(k57Var12);
                parcel2.writeNoException();
                return true;
            case 21:
                k57 k57Var13 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                dw5 G = G(k57Var13);
                parcel2.writeNoException();
                if (G == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                G.writeToParcel(parcel2, 1);
                return true;
            case 24:
                k57 k57Var14 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                c(k57Var14);
                o35.t(k57Var14.o);
                List list2 = Collections.EMPTY_LIST;
                parcel2.writeNoException();
                parcel2.writeTypedList(list2);
                return true;
            case 25:
                k57 k57Var15 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                f(k57Var15);
                parcel2.writeNoException();
                return true;
            case 26:
                k57 k57Var16 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                q(k57Var16);
                parcel2.writeNoException();
                return true;
            case 27:
                k57 k57Var17 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                j(k57Var17);
                parcel2.writeNoException();
                return true;
            case 29:
                k57 k57Var18 = (k57) gz5.a(parcel, k57.CREATOR);
                nw6 nw6Var = (nw6) gz5.a(parcel, nw6.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    ud6Var = queryLocalInterface instanceof ud6 ? (ud6) queryLocalInterface : new od6(readStrongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback", (byte) 3);
                }
                gz5.d(parcel);
                F(k57Var18, nw6Var, ud6Var);
                parcel2.writeNoException();
                return true;
            case 30:
                k57 k57Var19 = (k57) gz5.a(parcel, k57.CREATOR);
                qr5 qr5Var = (qr5) gz5.a(parcel, qr5.CREATOR);
                gz5.d(parcel);
                s(k57Var19, qr5Var);
                parcel2.writeNoException();
                return true;
            case 31:
                k57 k57Var20 = (k57) gz5.a(parcel, k57.CREATOR);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    kd6Var = queryLocalInterface2 instanceof kd6 ? (kd6) queryLocalInterface2 : new kd6(readStrongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback", (byte) 3);
                }
                gz5.d(parcel);
                c(k57Var20);
                String str2 = k57Var20.o;
                o35.t(str2);
                xx6Var.e().b0(new d14(this, kd6Var, str2));
                parcel2.writeNoException();
                return true;
            case 32:
                k57 k57Var21 = (k57) gz5.a(parcel, k57.CREATOR);
                ArrayList createTypedArrayList = parcel.createTypedArrayList(vw5.CREATOR);
                gz5.d(parcel);
                D(k57Var21, createTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 33:
                k57 k57Var22 = (k57) gz5.a(parcel, k57.CREATOR);
                gz5.d(parcel);
                l(k57Var22);
                parcel2.writeNoException();
                return true;
        }
    }

    public final void b(Runnable runnable) {
        xx6 xx6Var = this.d;
        if (xx6Var.e().Y()) {
            runnable.run();
        } else {
            xx6Var.e().d0(runnable);
        }
    }

    public final void c(k57 k57Var) {
        o35.t(k57Var);
        String str = k57Var.o;
        o35.q(str);
        I(str, false);
        this.d.l0().a0(k57Var.p);
    }

    @Override // defpackage.hd6
    public final void f(k57 k57Var) {
        o35.q(k57Var.o);
        o35.t(k57Var.G);
        b(new xi6(this, k57Var, (byte) 7));
    }

    @Override // defpackage.hd6
    public final void g(at5 at5Var, k57 k57Var) {
        o35.t(at5Var);
        o35.t(at5Var.q);
        c(k57Var);
        at5 at5Var2 = new at5(at5Var);
        at5Var2.o = k57Var.o;
        J(new d14(this, at5Var2, k57Var, (byte) 2));
    }

    @Override // defpackage.hd6
    public final List h(String str, String str2, String str3, boolean z) {
        I(str, true);
        xx6 xx6Var = this.d;
        try {
            List<oy6> list = (List) xx6Var.e().Z(new lj6(this, str, str2, str3, (byte) 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (oy6 oy6Var : list) {
                if (!z && vy6.y0(oy6Var.c)) {
                }
                arrayList.add(new ky6(oy6Var));
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            xx6Var.d().t.c("Failed to get user properties as. appId", gf6.V(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.hd6
    public final void j(k57 k57Var) {
        c(k57Var);
        J(new xi6(this, k57Var, (byte) 0));
    }

    @Override // defpackage.hd6
    public final void k(k57 k57Var) {
        String str = k57Var.o;
        o35.q(str);
        I(str, false);
        J(new xi6(this, k57Var, (byte) 2));
    }

    @Override // defpackage.hd6
    public final void l(k57 k57Var) {
        c(k57Var);
        J(new xi6(this, k57Var, (byte) 1));
    }

    @Override // defpackage.hd6
    public final List m(String str, String str2, k57 k57Var) {
        c(k57Var);
        String str3 = k57Var.o;
        o35.t(str3);
        xx6 xx6Var = this.d;
        try {
            return (List) xx6Var.e().Z(new lj6(this, str3, str, str2, (byte) 2)).get();
        } catch (InterruptedException | ExecutionException e) {
            xx6Var.d().t.b(e, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.hd6
    public final void n(k57 k57Var) {
        c(k57Var);
        J(new xi6(this, k57Var, (byte) 5));
    }

    @Override // defpackage.hd6
    public final byte[] o(String str, ey5 ey5Var) {
        o35.q(str);
        o35.t(ey5Var);
        I(str, true);
        xx6 xx6Var = this.d;
        af6 af6Var = xx6Var.d().A;
        ui6 ui6Var = xx6Var.A;
        fe6 fe6Var = ui6Var.x;
        String str2 = ey5Var.o;
        af6Var.b(fe6Var.a(str2), "Log and bundle. event");
        xx6Var.b().getClass();
        long nanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) xx6Var.e().a0(new ci6(this, ey5Var, str)).get();
            if (bArr == null) {
                xx6Var.d().t.b(gf6.V(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            xx6Var.b().getClass();
            xx6Var.d().A.d("Log and bundle processed. event, size, time_ms", ui6Var.x.a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            xx6Var.d().t.d("Failed to log and bundle. appId, event, error", gf6.V(str), ui6Var.x.a(str2), e);
            return null;
        }
    }

    @Override // defpackage.hd6
    public final void p(k57 k57Var) {
        c(k57Var);
        J(new xi6(this, k57Var, (byte) 3));
    }

    @Override // defpackage.hd6
    public final void q(k57 k57Var) {
        o35.q(k57Var.o);
        o35.t(k57Var.G);
        b(new xi6(this, k57Var, (byte) 6));
    }

    @Override // defpackage.hd6
    public final void s(k57 k57Var, qr5 qr5Var) {
        c(k57Var);
        J(new d14((byte) 7, this, k57Var, qr5Var, false));
    }

    @Override // defpackage.hd6
    public final String u(k57 k57Var) {
        c(k57Var);
        xx6 xx6Var = this.d;
        try {
            return (String) xx6Var.e().Z(new rn5(xx6Var, k57Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            xx6Var.d().t.c("Failed to get app instance id. appId", gf6.V(k57Var.o), e);
            return null;
        }
    }

    @Override // defpackage.hd6
    public final void v(ky6 ky6Var, k57 k57Var) {
        o35.t(ky6Var);
        c(k57Var);
        J(new d14(this, ky6Var, k57Var, (byte) 5));
    }

    @Override // defpackage.hd6
    public final void w(long j, String str, String str2, String str3) {
        J(new qc6(this, str2, str3, str, j, (byte) 1));
    }

    @Override // defpackage.hd6
    public final List x(String str, String str2, boolean z, k57 k57Var) {
        c(k57Var);
        String str3 = k57Var.o;
        o35.t(str3);
        xx6 xx6Var = this.d;
        try {
            List<oy6> list = (List) xx6Var.e().Z(new lj6(this, str3, str, str2, (byte) 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (oy6 oy6Var : list) {
                if (!z && vy6.y0(oy6Var.c)) {
                }
                arrayList.add(new ky6(oy6Var));
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            xx6Var.d().t.c("Failed to query user properties. appId", gf6.V(str3), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.hd6
    public final void y(Bundle bundle, k57 k57Var) {
        c(k57Var);
        String str = k57Var.o;
        o35.t(str);
        J(new ge5(this, bundle, str, k57Var, (byte) 3));
    }
}
