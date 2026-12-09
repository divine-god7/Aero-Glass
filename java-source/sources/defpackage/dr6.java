package defpackage;

import android.content.ClipData;
import android.os.Looper;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class dr6 {
    public static final a70 a(rg rgVar) {
        SpannableString spannableString;
        List list = rgVar.q;
        List list2 = s31.o;
        List list3 = list == null ? list2 : list;
        CharSequence charSequence = rgVar.p;
        if (!list3.isEmpty()) {
            SpannableString spannableString2 = new SpannableString(charSequence);
            k44 k44Var = new k44();
            k44Var.o = Parcel.obtain();
            if (list == null) {
                list = list2;
            }
            int size = list.size();
            int i = 0;
            SpannableString spannableString3 = spannableString2;
            while (i < size) {
                qg qgVar = (qg) list.get(i);
                kk4 kk4Var = (kk4) qgVar.a;
                int i2 = qgVar.b;
                int i3 = qgVar.c;
                ((Parcel) k44Var.o).recycle();
                k44Var.o = Parcel.obtain();
                cv4 cv4Var = kk4Var.a;
                long j = kk4Var.l;
                long j2 = kk4Var.h;
                int i4 = i;
                long j3 = kk4Var.b;
                List list4 = list;
                int i5 = size;
                long c = cv4Var.c();
                long j4 = b80.l;
                if (g45.a(c, j4)) {
                    spannableString = spannableString3;
                } else {
                    k44Var.g((byte) 1);
                    spannableString = spannableString3;
                    ((Parcel) k44Var.o).writeLong(kk4Var.a.c());
                }
                long j5 = lw4.c;
                byte b = 2;
                if (!lw4.a(j3, j5)) {
                    k44Var.g((byte) 2);
                    k44Var.i(j3);
                }
                qe1 qe1Var = kk4Var.c;
                if (qe1Var != null) {
                    k44Var.g((byte) 3);
                    ((Parcel) k44Var.o).writeInt(qe1Var.o);
                }
                me1 me1Var = kk4Var.d;
                if (me1Var != null) {
                    int i6 = me1Var.a;
                    k44Var.g((byte) 4);
                    k44Var.g((i6 != 0 && i6 == 1) ? (byte) 1 : (byte) 0);
                }
                ne1 ne1Var = kk4Var.e;
                if (ne1Var != null) {
                    int i7 = ne1Var.a;
                    k44Var.g((byte) 5);
                    if (i7 != 0) {
                        if (i7 == 65535) {
                            b = 1;
                        } else if (i7 != 1) {
                            if (i7 == 2) {
                                b = 3;
                            }
                        }
                        k44Var.g(b);
                    }
                    b = 0;
                    k44Var.g(b);
                }
                String str = kk4Var.g;
                if (str != null) {
                    k44Var.g((byte) 6);
                    ((Parcel) k44Var.o).writeString(str);
                }
                if (!lw4.a(j2, j5)) {
                    k44Var.g((byte) 7);
                    k44Var.i(j2);
                }
                jx jxVar = kk4Var.i;
                if (jxVar != null) {
                    float f = jxVar.a;
                    k44Var.g((byte) 8);
                    k44Var.h(f);
                }
                dv4 dv4Var = kk4Var.j;
                if (dv4Var != null) {
                    k44Var.g((byte) 9);
                    k44Var.h(dv4Var.a);
                    k44Var.h(dv4Var.b);
                }
                if (!g45.a(j, j4)) {
                    k44Var.g((byte) 10);
                    ((Parcel) k44Var.o).writeLong(j);
                }
                yt4 yt4Var = kk4Var.m;
                if (yt4Var != null) {
                    k44Var.g((byte) 11);
                    ((Parcel) k44Var.o).writeInt(yt4Var.a);
                }
                mf4 mf4Var = kk4Var.n;
                if (mf4Var != null) {
                    k44Var.g((byte) 12);
                    ((Parcel) k44Var.o).writeLong(mf4Var.a);
                    long j6 = mf4Var.b;
                    k44Var.h(Float.intBitsToFloat((int) (j6 >> 32)));
                    k44Var.h(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    k44Var.h(mf4Var.c);
                }
                SpannableString spannableString4 = spannableString;
                spannableString4.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) k44Var.o).marshall(), 0)), i2, i3, 33);
                i = i4 + 1;
                spannableString3 = spannableString4;
                list = list4;
                size = i5;
            }
            charSequence = spannableString3;
        }
        return new a70(ClipData.newPlainText("plain text", charSequence));
    }

    public static boolean b() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
