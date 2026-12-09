package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.ed0;
import defpackage.ft2;
import defpackage.fw5;
import defpackage.g1;
import defpackage.m36;
import defpackage.q72;
import defpackage.ur6;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class Status extends g1 implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new fw5(9);
    public final int o;
    public final String p;
    public final PendingIntent q;
    public final ed0 r;

    public Status(int i, String str, PendingIntent pendingIntent, ed0 ed0Var) {
        this.o = i;
        this.p = str;
        this.q = pendingIntent;
        this.r = ed0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.o == status.o && ft2.a(this.p, status.p) && ft2.a(this.q, status.q) && ft2.a(this.r, status.r);
    }

    public final int hashCode() {
        return ft2.b(Integer.valueOf(this.o), this.p, this.q, this.r);
    }

    public final String toString() {
        q72 c = ft2.c(this);
        String str = this.p;
        if (str == null) {
            str = ur6.a(this.o);
        }
        c.e(str, "statusCode");
        c.e(this.q, "resolution");
        return c.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = m36.a(parcel);
        m36.g(parcel, this.o);
        m36.j(parcel, 2, this.p);
        m36.i(parcel, 3, this.q, i);
        m36.i(parcel, 4, this.r, i);
        m36.b(parcel, a);
    }
}
