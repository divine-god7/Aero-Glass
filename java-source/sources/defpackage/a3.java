package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import defpackage.a3;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a3 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ a3(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        boolean z = false;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        Account account = null;
        ed0 ed0Var = null;
        in5 in5Var = null;
        ArrayList arrayList = null;
        Intent intent = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayList2 = null;
        m32 m32Var = null;
        switch (this.a) {
            case u42.s /* 0 */:
                parcel.getClass();
                return new b3(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 1:
                return new dq0(parcel.readInt());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new d92((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new a3(3);
                    public final int o;
                    public final MediaDescriptionCompat p;

                    {
                        this.o = parcel.readInt();
                        this.p = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.o + ", mDescription=" + this.p + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i7) {
                        parcel2.writeInt(this.o);
                        this.p.writeToParcel(parcel2, i7);
                    }
                };
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 5:
                return new MediaMetadataCompat(parcel);
            case 6:
                return new MediaSessionCompat$QueueItem(parcel);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new MediaSessionCompat$Token(parcel.readParcelable(null));
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new ParcelImpl(parcel);
            case 9:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.o = parcel.readInt();
                parcelableVolumeInfo.q = parcel.readInt();
                parcelableVolumeInfo.r = parcel.readInt();
                parcelableVolumeInfo.s = parcel.readInt();
                parcelableVolumeInfo.p = parcel.readInt();
                return parcelableVolumeInfo;
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new RatingCompat(parcel.readFloat(), parcel.readInt());
            case w17.c /* 12 */:
                n24 n24Var = new n24();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i7 = m24.e;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(m32.c);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof m32)) {
                        l32 l32Var = new l32();
                        l32Var.d = readStrongBinder;
                        m32Var = l32Var;
                    } else {
                        m32Var = (m32) queryLocalInterface;
                    }
                }
                n24Var.o = m32Var;
                return n24Var;
            case 13:
                int q = j36.q(parcel);
                int i8 = 0;
                while (parcel.dataPosition() < q) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        z = j36.k(parcel, readInt);
                    } else if (c != 2) {
                        j36.p(parcel, readInt);
                    } else {
                        i8 = j36.m(parcel, readInt);
                    }
                }
                j36.i(parcel, q);
                return new n53(i8, z);
            case 14:
                int q2 = j36.q(parcel);
                while (parcel.dataPosition() < q2) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 1) {
                        i6 = j36.m(parcel, readInt2);
                    } else if (c2 != 2) {
                        j36.p(parcel, readInt2);
                    } else {
                        arrayList2 = j36.h(parcel, readInt2, p43.CREATOR);
                    }
                }
                j36.i(parcel, q2);
                return new qs4(i6, arrayList2);
            case ho4.e /* 15 */:
                int q3 = j36.q(parcel);
                while (parcel.dataPosition() < q3) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        j36.p(parcel, readInt3);
                    } else {
                        pendingIntent = (PendingIntent) j36.e(parcel, readInt3, PendingIntent.CREATOR);
                    }
                }
                j36.i(parcel, q3);
                return new o53(pendingIntent);
            case 16:
                int q4 = j36.q(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < q4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        i5 = j36.m(parcel, readInt4);
                    } else if (c3 == 2) {
                        i9 = j36.m(parcel, readInt4);
                    } else if (c3 != 3) {
                        j36.p(parcel, readInt4);
                    } else {
                        intent = (Intent) j36.e(parcel, readInt4, Intent.CREATOR);
                    }
                }
                j36.i(parcel, q4);
                return new am5(i5, i9, intent);
            case 17:
                int q5 = j36.q(parcel);
                long j = 0;
                int i10 = 0;
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                Uri uri = null;
                String str5 = null;
                String str6 = null;
                ArrayList arrayList3 = null;
                String str7 = null;
                String str8 = null;
                while (parcel.dataPosition() < q5) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            i10 = j36.m(parcel, readInt5);
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            str = j36.f(parcel, readInt5);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            str2 = j36.f(parcel, readInt5);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            str3 = j36.f(parcel, readInt5);
                            break;
                        case 5:
                            str4 = j36.f(parcel, readInt5);
                            break;
                        case 6:
                            uri = (Uri) j36.e(parcel, readInt5, Uri.CREATOR);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            str5 = j36.f(parcel, readInt5);
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            j = j36.n(parcel, readInt5);
                            break;
                        case '\t':
                            str6 = j36.f(parcel, readInt5);
                            break;
                        case '\n':
                            arrayList3 = j36.h(parcel, readInt5, Scope.CREATOR);
                            break;
                        case 11:
                            str7 = j36.f(parcel, readInt5);
                            break;
                        case w17.c /* 12 */:
                            str8 = j36.f(parcel, readInt5);
                            break;
                        default:
                            j36.p(parcel, readInt5);
                            break;
                    }
                }
                j36.i(parcel, q5);
                return new GoogleSignInAccount(i10, str, str2, str3, str4, uri, str5, j, str6, arrayList3, str7, str8);
            case 18:
                int q6 = j36.q(parcel);
                String str9 = null;
                String str10 = null;
                while (parcel.dataPosition() < q6) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 1) {
                        arrayList = j36.h(parcel, readInt6, j61.CREATOR);
                    } else if (c4 == 2) {
                        z2 = j36.k(parcel, readInt6);
                    } else if (c4 == 3) {
                        str9 = j36.f(parcel, readInt6);
                    } else if (c4 != 4) {
                        j36.p(parcel, readInt6);
                    } else {
                        str10 = j36.f(parcel, readInt6);
                    }
                }
                j36.i(parcel, q6);
                return new jh(arrayList, z2, str9, str10);
            case 19:
                int q7 = j36.q(parcel);
                boolean z3 = false;
                while (parcel.dataPosition() < q7) {
                    int readInt7 = parcel.readInt();
                    char c5 = (char) readInt7;
                    if (c5 == 1) {
                        i4 = j36.m(parcel, readInt7);
                    } else if (c5 != 2) {
                        j36.p(parcel, readInt7);
                    } else {
                        z3 = j36.k(parcel, readInt7);
                    }
                }
                j36.i(parcel, q7);
                return new p53(i4, z3);
            case 20:
                int q8 = j36.q(parcel);
                ArrayList<String> arrayList4 = null;
                String str11 = null;
                while (parcel.dataPosition() < q8) {
                    int readInt8 = parcel.readInt();
                    char c6 = (char) readInt8;
                    if (c6 == 1) {
                        int o = j36.o(parcel, readInt8);
                        int dataPosition = parcel.dataPosition();
                        if (o == 0) {
                            arrayList4 = null;
                        } else {
                            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(dataPosition + o);
                            arrayList4 = createStringArrayList;
                        }
                    } else if (c6 != 2) {
                        j36.p(parcel, readInt8);
                    } else {
                        str11 = j36.f(parcel, readInt8);
                    }
                }
                j36.i(parcel, q8);
                return new xm5(str11, arrayList4);
            case 21:
                int q9 = j36.q(parcel);
                while (parcel.dataPosition() < q9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        i3 = j36.m(parcel, readInt9);
                    } else if (c7 != 2) {
                        j36.p(parcel, readInt9);
                    } else {
                        in5Var = (in5) j36.e(parcel, readInt9, in5.CREATOR);
                    }
                }
                j36.i(parcel, q9);
                return new an5(i3, in5Var);
            case 22:
                int q10 = j36.q(parcel);
                kn5 kn5Var = null;
                while (parcel.dataPosition() < q10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 1) {
                        i2 = j36.m(parcel, readInt10);
                    } else if (c8 == 2) {
                        ed0Var = (ed0) j36.e(parcel, readInt10, ed0.CREATOR);
                    } else if (c8 != 3) {
                        j36.p(parcel, readInt10);
                    } else {
                        kn5Var = (kn5) j36.e(parcel, readInt10, kn5.CREATOR);
                    }
                }
                j36.i(parcel, q10);
                return new bn5(i2, ed0Var, kn5Var);
            case 23:
                int q11 = j36.q(parcel);
                long j2 = 0;
                long j3 = 0;
                int i11 = -1;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < q11) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 1:
                            i12 = j36.m(parcel, readInt11);
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            i13 = j36.m(parcel, readInt11);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            i14 = j36.m(parcel, readInt11);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            j2 = j36.n(parcel, readInt11);
                            break;
                        case 5:
                            j3 = j36.n(parcel, readInt11);
                            break;
                        case 6:
                            str12 = j36.f(parcel, readInt11);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            str13 = j36.f(parcel, readInt11);
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            i15 = j36.m(parcel, readInt11);
                            break;
                        case '\t':
                            i11 = j36.m(parcel, readInt11);
                            break;
                        default:
                            j36.p(parcel, readInt11);
                            break;
                    }
                }
                j36.i(parcel, q11);
                return new p43(i12, i13, i14, j2, j3, str12, str13, i15, i11);
            case 24:
                int q12 = j36.q(parcel);
                int i16 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < q12) {
                    int readInt12 = parcel.readInt();
                    char c9 = (char) readInt12;
                    if (c9 == 1) {
                        i = j36.m(parcel, readInt12);
                    } else if (c9 == 2) {
                        account = (Account) j36.e(parcel, readInt12, Account.CREATOR);
                    } else if (c9 == 3) {
                        i16 = j36.m(parcel, readInt12);
                    } else if (c9 != 4) {
                        j36.p(parcel, readInt12);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) j36.e(parcel, readInt12, GoogleSignInAccount.CREATOR);
                    }
                }
                j36.i(parcel, q12);
                return new in5(i, account, i16, googleSignInAccount);
            case 25:
                int q13 = j36.q(parcel);
                int i17 = 0;
                boolean z4 = false;
                boolean z5 = false;
                IBinder iBinder = null;
                ed0 ed0Var2 = null;
                while (parcel.dataPosition() < q13) {
                    int readInt13 = parcel.readInt();
                    char c10 = (char) readInt13;
                    if (c10 == 1) {
                        i17 = j36.m(parcel, readInt13);
                    } else if (c10 == 2) {
                        iBinder = j36.l(parcel, readInt13);
                    } else if (c10 == 3) {
                        ed0Var2 = (ed0) j36.e(parcel, readInt13, ed0.CREATOR);
                    } else if (c10 == 4) {
                        z4 = j36.k(parcel, readInt13);
                    } else if (c10 != 5) {
                        j36.p(parcel, readInt13);
                    } else {
                        z5 = j36.k(parcel, readInt13);
                    }
                }
                j36.i(parcel, q13);
                return new kn5(i17, iBinder, ed0Var2, z4, z5);
            case 26:
                int q14 = j36.q(parcel);
                int i18 = 0;
                int i19 = 0;
                PendingIntent pendingIntent2 = null;
                String str14 = null;
                Integer num = null;
                while (parcel.dataPosition() < q14) {
                    int readInt14 = parcel.readInt();
                    char c11 = (char) readInt14;
                    if (c11 == 1) {
                        i18 = j36.m(parcel, readInt14);
                    } else if (c11 == 2) {
                        i19 = j36.m(parcel, readInt14);
                    } else if (c11 == 3) {
                        pendingIntent2 = (PendingIntent) j36.e(parcel, readInt14, PendingIntent.CREATOR);
                    } else if (c11 == 4) {
                        str14 = j36.f(parcel, readInt14);
                    } else if (c11 != 5) {
                        j36.p(parcel, readInt14);
                    } else {
                        int o2 = j36.o(parcel, readInt14);
                        if (o2 == 0) {
                            num = null;
                        } else {
                            j36.s(parcel, o2, 4);
                            num = Integer.valueOf(parcel.readInt());
                        }
                    }
                }
                j36.i(parcel, q14);
                return new ed0(i18, i19, pendingIntent2, str14, num);
            case 27:
                int q15 = j36.q(parcel);
                long j4 = 0;
                long j5 = 0;
                int i20 = 0;
                while (parcel.dataPosition() < q15) {
                    int readInt15 = parcel.readInt();
                    char c12 = (char) readInt15;
                    if (c12 == 1) {
                        j4 = j36.n(parcel, readInt15);
                    } else if (c12 == 2) {
                        i20 = j36.m(parcel, readInt15);
                    } else if (c12 != 3) {
                        j36.p(parcel, readInt15);
                    } else {
                        j5 = j36.n(parcel, readInt15);
                    }
                }
                j36.i(parcel, q15);
                return new qr5(i20, j4, j5);
            default:
                int q16 = j36.q(parcel);
                int i21 = 0;
                boolean z6 = false;
                boolean z7 = false;
                int i22 = 0;
                int i23 = 0;
                while (parcel.dataPosition() < q16) {
                    int readInt16 = parcel.readInt();
                    char c13 = (char) readInt16;
                    if (c13 == 1) {
                        i21 = j36.m(parcel, readInt16);
                    } else if (c13 == 2) {
                        z6 = j36.k(parcel, readInt16);
                    } else if (c13 == 3) {
                        z7 = j36.k(parcel, readInt16);
                    } else if (c13 == 4) {
                        i22 = j36.m(parcel, readInt16);
                    } else if (c13 != 5) {
                        j36.p(parcel, readInt16);
                    } else {
                        i23 = j36.m(parcel, readInt16);
                    }
                }
                j36.i(parcel, q16);
                return new l44(i21, z6, z7, i22, i23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case u42.s /* 0 */:
                return new b3[i];
            case 1:
                return new dq0[i];
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new d92[i];
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new MediaBrowserCompat$MediaItem[i];
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new MediaDescriptionCompat[i];
            case 5:
                return new MediaMetadataCompat[i];
            case 6:
                return new MediaSessionCompat$QueueItem[i];
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new MediaSessionCompat$Token[i];
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new ParcelImpl[i];
            case 9:
                return new ParcelableVolumeInfo[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new RatingCompat[i];
            case w17.c /* 12 */:
                return new n24[i];
            case 13:
                return new n53[i];
            case 14:
                return new qs4[i];
            case ho4.e /* 15 */:
                return new o53[i];
            case 16:
                return new am5[i];
            case 17:
                return new GoogleSignInAccount[i];
            case 18:
                return new jh[i];
            case 19:
                return new p53[i];
            case 20:
                return new xm5[i];
            case 21:
                return new an5[i];
            case 22:
                return new bn5[i];
            case 23:
                return new p43[i];
            case 24:
                return new in5[i];
            case 25:
                return new kn5[i];
            case 26:
                return new ed0[i];
            case 27:
                return new qr5[i];
            default:
                return new l44[i];
        }
    }
}
