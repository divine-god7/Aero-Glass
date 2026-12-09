package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class bd0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;

    public /* synthetic */ bd0(Object obj, boolean z, byte b) {
        this.o = b;
        this.q = obj;
        this.p = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        r5 = r5.getRoundedCorner(r0);
     */
    @Override // defpackage.zf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a() {
        /*
            r5 = this;
            byte r0 = r5.o
            t45 r1 = defpackage.t45.a
            boolean r2 = r5.p
            java.lang.Object r5 = r5.q
            switch(r0) {
                case 0: goto L6e;
                case 1: goto L5e;
                case 2: goto L4f;
                case 3: goto L2c;
                case 4: goto L17;
                default: goto Lb;
            }
        Lb:
            ye0 r5 = (defpackage.ye0) r5
            r0 = r2 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5.k(r0)
            return r1
        L17:
            hn4 r5 = (defpackage.hn4) r5
            if (r2 == 0) goto L24
            java.lang.Object r5 = r5.getValue()
            ey0 r5 = (defpackage.ey0) r5
            float r5 = r5.o
            goto L26
        L24:
            r5 = 1123745792(0x42fb0000, float:125.5)
        L26:
            ey0 r0 = new ey0
            r0.<init>(r5)
            return r0
        L2c:
            android.view.View r5 = (android.view.View) r5
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r3 = 0
            if (r0 < r1) goto L4a
            if (r2 == 0) goto L39
            r0 = r3
            goto L3a
        L39:
            r0 = 3
        L3a:
            android.view.WindowInsets r5 = r5.getRootWindowInsets()
            if (r5 == 0) goto L4a
            android.view.RoundedCorner r5 = defpackage.z6.i(r5, r0)
            if (r5 == 0) goto L4a
            int r3 = defpackage.t04.v(r5)
        L4a:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            return r5
        L4f:
            al1 r5 = (defpackage.al1) r5
            if (r2 == 0) goto L56
            dl1 r0 = defpackage.dl1.o
            goto L58
        L56:
            dl1 r0 = defpackage.dl1.p
        L58:
            tm3 r5 = r5.n
            r5.setValue(r0)
            return r1
        L5e:
            p9 r5 = (defpackage.p9) r5
            if (r2 == 0) goto L6d
            u83 r5 = r5.i()
            if (r5 == 0) goto L6d
            bg4 r5 = (defpackage.bg4) r5
            r5.r(r1)
        L6d:
            return r1
        L6e:
            dd0 r5 = (defpackage.dd0) r5
            if (r2 == 0) goto L75
            java.lang.String r0 = "reader"
            goto L77
        L75:
            java.lang.String r0 = "writer"
        L77:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Timed out attempting to acquire a "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = " connection."
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.append(r0)
            java.lang.String r0 = "\n\nWriter pool:\n"
            r2.append(r0)
            kt3 r0 = r5.p
            r0.d(r2)
            java.lang.String r0 = "Reader pool:"
            r2.append(r0)
            r0 = 10
            r2.append(r0)
            kt3 r5 = r5.o
            r5.d(r2)
            java.lang.String r5 = r2.toString()
            r0 = 5
            defpackage.or4.g0(r0, r5)     // Catch: android.database.SQLException -> Lb5
            r5 = 0
            throw r5     // Catch: android.database.SQLException -> Lb5
        Lb5:
            r5 = move-exception
            r5.printStackTrace()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd0.a():java.lang.Object");
    }

    public /* synthetic */ bd0(boolean z, Object obj, byte b) {
        this.o = b;
        this.p = z;
        this.q = obj;
    }
}
