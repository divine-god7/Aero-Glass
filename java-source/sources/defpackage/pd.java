package defpackage;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pd {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public final Object e;

    public pd(XmlResourceParser xmlResourceParser) {
        this.c = xmlResourceParser;
        this.a = 0;
        tz5 tz5Var = new tz5((byte) 9);
        tz5Var.p = new float[64];
        this.e = tz5Var;
    }

    public static float c(List list, float f) {
        return ((Number) list.get(b33.y((int) Math.ceil(f * list.size()), 1, list.size()) - 1)).floatValue() / 1000000.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r7 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.v90 a(android.content.res.TypedArray r5, android.content.res.Resources.Theme r6, java.lang.String r7, int r8) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.c
            org.xmlpull.v1.XmlPullParser r0 = (org.xmlpull.v1.XmlPullParser) r0
            boolean r7 = defpackage.ml6.b(r0, r7)
            r0 = 0
            r1 = 0
            if (r7 == 0) goto L40
            android.util.TypedValue r7 = new android.util.TypedValue
            r7.<init>()
            r5.getValue(r8, r7)
            int r2 = r7.type
            r3 = 28
            if (r2 < r3) goto L26
            r3 = 31
            if (r2 > r3) goto L26
            int r6 = r7.data
            v90 r7 = new v90
            r7.<init>(r0, r6, r1)
            goto L45
        L26:
            android.content.res.Resources r7 = r5.getResources()
            int r8 = r5.getResourceId(r8, r1)
            v90 r6 = defpackage.v90.e(r7, r8, r6)     // Catch: java.lang.Exception -> L34
            r7 = r6
            goto L3d
        L34:
            r6 = move-exception
            java.lang.String r7 = "ComplexColorCompat"
            java.lang.String r8 = "Failed to inflate ComplexColor."
            android.util.Log.e(r7, r8, r6)
            r7 = r0
        L3d:
            if (r7 == 0) goto L40
            goto L45
        L40:
            v90 r7 = new v90
            r7.<init>(r0, r1, r1)
        L45:
            int r5 = r5.getChangingConfigurations()
            r4.d(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd.a(android.content.res.TypedArray, android.content.res.Resources$Theme, java.lang.String, int):v90");
    }

    public float b(TypedArray typedArray, String str, int i, float f) {
        if (ml6.b((XmlPullParser) this.c, str)) {
            f = typedArray.getFloat(i, f);
        }
        d(typedArray.getChangingConfigurations());
        return f;
    }

    public void d(int i) {
        this.a = i | this.a;
    }

    public pd() {
        this.c = new long[240];
        this.d = new boolean[240];
        this.e = new long[240];
    }
}
