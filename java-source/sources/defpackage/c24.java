package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class c24 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i, new TypedValue(), 0, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface b(android.content.Context r12, int r13, android.util.TypedValue r14, int r15, defpackage.uh r16, boolean r17) {
        /*
            r7 = r16
            android.content.res.Resources r2 = r12.getResources()
            r0 = 1
            r2.getValue(r13, r14, r0)
            java.lang.String r9 = "ResourcesCompat"
            java.lang.CharSequence r0 = r14.string
            if (r0 == 0) goto Lbe
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "res/"
            boolean r0 = r4.startsWith(r0)
            r10 = 0
            r11 = -3
            if (r0 != 0) goto L25
            if (r7 == 0) goto L9b
            r7.a(r11)
            goto L9b
        L25:
            int r0 = r14.assetCookie
            b13 r1 = defpackage.s35.b
            java.lang.String r0 = defpackage.s35.d(r2, r13, r4, r0, r15)
            java.lang.Object r0 = r1.c(r0)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L3d
            if (r7 == 0) goto L3a
            r7.b(r0)
        L3a:
            r10 = r0
            goto L9b
        L3d:
            java.lang.String r0 = r4.toLowerCase()     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            java.lang.String r1 = ".xml"
            boolean r0 = r0.endsWith(r1)     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            if (r0 == 0) goto L70
            android.content.res.XmlResourceParser r0 = r2.getXml(r13)     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            fe1 r1 = defpackage.gy6.a(r0, r2)     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            if (r1 != 0) goto L64
            java.lang.String r12 = "Failed to find font-family tag"
            android.util.Log.e(r9, r12)     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            if (r7 == 0) goto L9b
            r7.a(r11)     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            goto L9b
        L5e:
            r0 = move-exception
            r12 = r0
            goto L83
        L61:
            r0 = move-exception
            r12 = r0
            goto L8d
        L64:
            int r5 = r14.assetCookie     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            r0 = r12
            r3 = r13
            r6 = r15
            r8 = r17
            android.graphics.Typeface r10 = defpackage.s35.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            goto L9b
        L70:
            int r12 = r14.assetCookie     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            android.graphics.Typeface r12 = defpackage.s35.c(r2, r13, r4, r12, r15)     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            if (r7 == 0) goto L7d
            if (r12 == 0) goto L7f
            r7.b(r12)     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
        L7d:
            r10 = r12
            goto L9b
        L7f:
            r7.a(r11)     // Catch: java.io.IOException -> L5e org.xmlpull.v1.XmlPullParserException -> L61
            goto L7d
        L83:
            java.lang.String r14 = "Failed to read xml resource "
            java.lang.String r14 = r14.concat(r4)
            android.util.Log.e(r9, r14, r12)
            goto L96
        L8d:
            java.lang.String r14 = "Failed to parse xml resource "
            java.lang.String r14 = r14.concat(r4)
            android.util.Log.e(r9, r14, r12)
        L96:
            if (r7 == 0) goto L9b
            r7.a(r11)
        L9b:
            if (r10 != 0) goto Lbd
            if (r7 == 0) goto La0
            goto Lbd
        La0:
            android.content.res.Resources$NotFoundException r12 = new android.content.res.Resources$NotFoundException
            java.lang.String r13 = java.lang.Integer.toHexString(r13)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Font resource ID #0x"
            r14.<init>(r15)
            r14.append(r13)
            java.lang.String r13 = " could not be retrieved."
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            r12.<init>(r13)
            throw r12
        Lbd:
            return r10
        Lbe:
            android.content.res.Resources$NotFoundException r12 = new android.content.res.Resources$NotFoundException
            java.lang.String r15 = r2.getResourceName(r13)
            java.lang.String r13 = java.lang.Integer.toHexString(r13)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Resource \""
            r0.<init>(r1)
            r0.append(r15)
            java.lang.String r15 = "\" ("
            r0.append(r15)
            r0.append(r13)
            java.lang.String r13 = ") is not a Font: "
            r0.append(r13)
            r0.append(r14)
            java.lang.String r13 = r0.toString()
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c24.b(android.content.Context, int, android.util.TypedValue, int, uh, boolean):android.graphics.Typeface");
    }
}
