package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bd6 extends yl5 implements hd6 {
    public bd6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", (byte) 3);
    }

    @Override // defpackage.hd6
    public final List A(String str, String str2, String str3) {
        Parcel I = I();
        I.writeString(null);
        I.writeString(str2);
        I.writeString(str3);
        Parcel c = c(I, 17);
        ArrayList createTypedArrayList = c.createTypedArrayList(at5.CREATOR);
        c.recycle();
        return createTypedArrayList;
    }

    @Override // defpackage.hd6
    public final void C(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        K(I, 20);
    }

    @Override // defpackage.hd6
    public final void D(k57 k57Var, List list) {
        Parcel I = I();
        gz5.b(I, k57Var);
        I.writeTypedList(list);
        K(I, 32);
    }

    @Override // defpackage.hd6
    public final void E(ey5 ey5Var, k57 k57Var) {
        Parcel I = I();
        gz5.b(I, ey5Var);
        gz5.b(I, k57Var);
        K(I, 1);
    }

    @Override // defpackage.hd6
    public final void F(k57 k57Var, nw6 nw6Var, ud6 ud6Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        gz5.b(I, nw6Var);
        gz5.c(I, ud6Var);
        K(I, 29);
    }

    @Override // defpackage.hd6
    public final dw5 G(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        Parcel c = c(I, 21);
        dw5 dw5Var = (dw5) gz5.a(c, dw5.CREATOR);
        c.recycle();
        return dw5Var;
    }

    @Override // defpackage.hd6
    public final void f(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        K(I, 25);
    }

    @Override // defpackage.hd6
    public final void g(at5 at5Var, k57 k57Var) {
        Parcel I = I();
        gz5.b(I, at5Var);
        gz5.b(I, k57Var);
        K(I, 12);
    }

    @Override // defpackage.hd6
    public final List h(String str, String str2, String str3, boolean z) {
        Parcel I = I();
        I.writeString(null);
        I.writeString(str2);
        I.writeString(str3);
        ClassLoader classLoader = gz5.a;
        I.writeInt(z ? 1 : 0);
        Parcel c = c(I, 15);
        ArrayList createTypedArrayList = c.createTypedArrayList(ky6.CREATOR);
        c.recycle();
        return createTypedArrayList;
    }

    @Override // defpackage.hd6
    public final void j(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        K(I, 27);
    }

    @Override // defpackage.hd6
    public final void k(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        K(I, 18);
    }

    @Override // defpackage.hd6
    public final void l(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        K(I, 33);
    }

    @Override // defpackage.hd6
    public final List m(String str, String str2, k57 k57Var) {
        Parcel I = I();
        I.writeString(str);
        I.writeString(str2);
        gz5.b(I, k57Var);
        Parcel c = c(I, 16);
        ArrayList createTypedArrayList = c.createTypedArrayList(at5.CREATOR);
        c.recycle();
        return createTypedArrayList;
    }

    @Override // defpackage.hd6
    public final void n(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        K(I, 4);
    }

    @Override // defpackage.hd6
    public final byte[] o(String str, ey5 ey5Var) {
        Parcel I = I();
        gz5.b(I, ey5Var);
        I.writeString(str);
        Parcel c = c(I, 9);
        byte[] createByteArray = c.createByteArray();
        c.recycle();
        return createByteArray;
    }

    @Override // defpackage.hd6
    public final void p(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        K(I, 6);
    }

    @Override // defpackage.hd6
    public final void q(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        K(I, 26);
    }

    @Override // defpackage.hd6
    public final void s(k57 k57Var, qr5 qr5Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        gz5.b(I, qr5Var);
        K(I, 30);
    }

    @Override // defpackage.hd6
    public final String u(k57 k57Var) {
        Parcel I = I();
        gz5.b(I, k57Var);
        Parcel c = c(I, 11);
        String readString = c.readString();
        c.recycle();
        return readString;
    }

    @Override // defpackage.hd6
    public final void v(ky6 ky6Var, k57 k57Var) {
        Parcel I = I();
        gz5.b(I, ky6Var);
        gz5.b(I, k57Var);
        K(I, 2);
    }

    @Override // defpackage.hd6
    public final void w(long j, String str, String str2, String str3) {
        Parcel I = I();
        I.writeLong(j);
        I.writeString(str);
        I.writeString(str2);
        I.writeString(str3);
        K(I, 10);
    }

    @Override // defpackage.hd6
    public final List x(String str, String str2, boolean z, k57 k57Var) {
        Parcel I = I();
        I.writeString(str);
        I.writeString(str2);
        ClassLoader classLoader = gz5.a;
        I.writeInt(z ? 1 : 0);
        gz5.b(I, k57Var);
        Parcel c = c(I, 14);
        ArrayList createTypedArrayList = c.createTypedArrayList(ky6.CREATOR);
        c.recycle();
        return createTypedArrayList;
    }

    @Override // defpackage.hd6
    public final void y(Bundle bundle, k57 k57Var) {
        Parcel I = I();
        gz5.b(I, bundle);
        gz5.b(I, k57Var);
        K(I, 19);
    }
}
