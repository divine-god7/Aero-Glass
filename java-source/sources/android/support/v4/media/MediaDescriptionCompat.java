package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a3;
import defpackage.v33;
import defpackage.w33;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a3((byte) 4);
    public final String o;
    public final CharSequence p;
    public final CharSequence q;
    public final CharSequence r;
    public final Bitmap s;
    public final Uri t;
    public final Bundle u;
    public final Uri v;
    public MediaDescription w;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.o = str;
        this.p = charSequence;
        this.q = charSequence2;
        this.r = charSequence3;
        this.s = bitmap;
        this.t = uri;
        this.u = bundle;
        this.v = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.support.v4.media.MediaDescriptionCompat a(java.lang.Object r13) {
        /*
            r0 = 0
            if (r13 == 0) goto L5c
            android.media.MediaDescription r13 = (android.media.MediaDescription) r13
            java.lang.String r2 = defpackage.v33.g(r13)
            java.lang.CharSequence r3 = defpackage.v33.i(r13)
            java.lang.CharSequence r4 = defpackage.v33.h(r13)
            java.lang.CharSequence r5 = defpackage.v33.c(r13)
            android.graphics.Bitmap r6 = defpackage.v33.e(r13)
            android.net.Uri r7 = defpackage.v33.f(r13)
            android.os.Bundle r1 = defpackage.v33.d(r13)
            if (r1 == 0) goto L27
            android.os.Bundle r1 = defpackage.a43.e(r1)
        L27:
            java.lang.String r8 = "android.support.v4.media.description.MEDIA_URI"
            if (r1 == 0) goto L32
            android.os.Parcelable r9 = r1.getParcelable(r8)
            android.net.Uri r9 = (android.net.Uri) r9
            goto L33
        L32:
            r9 = r0
        L33:
            if (r9 == 0) goto L4c
            java.lang.String r10 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r11 = r1.containsKey(r10)
            if (r11 == 0) goto L46
            int r11 = r1.size()
            r12 = 2
            if (r11 != r12) goto L46
            r8 = r0
            goto L4d
        L46:
            r1.remove(r8)
            r1.remove(r10)
        L4c:
            r8 = r1
        L4d:
            if (r9 == 0) goto L50
            goto L54
        L50:
            android.net.Uri r9 = defpackage.w33.a(r13)
        L54:
            android.support.v4.media.MediaDescriptionCompat r1 = new android.support.v4.media.MediaDescriptionCompat
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.w = r13
            return r1
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.MediaDescriptionCompat.a(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.p) + ", " + ((Object) this.q) + ", " + ((Object) this.r);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescription = this.w;
        if (mediaDescription == null) {
            MediaDescription.Builder b = v33.b();
            v33.n(b, this.o);
            v33.p(b, this.p);
            v33.o(b, this.q);
            v33.j(b, this.r);
            v33.l(b, this.s);
            v33.m(b, this.t);
            v33.k(b, this.u);
            w33.b(b, this.v);
            mediaDescription = v33.a(b);
            this.w = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i);
    }
}
