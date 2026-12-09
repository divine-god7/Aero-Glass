package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cx extends ex {
    public final char[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public cx() {
        /*
            r5 = this;
            bx r0 = new bx
            r1 = 16
            char[] r2 = new char[r1]
            r2 = {x003c: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70} // fill-array
            java.lang.String r3 = "base16()"
            r0.<init>(r3, r2)
            r2 = 0
            r5.<init>(r0, r2)
            r2 = 512(0x200, float:7.175E-43)
            char[] r2 = new char[r2]
            r5.d = r2
            char[] r0 = r0.b
            int r2 = r0.length
            r3 = 0
            if (r2 != r1) goto L20
            r1 = 1
            goto L21
        L20:
            r1 = r3
        L21:
            defpackage.uy5.b(r1)
        L24:
            r1 = 256(0x100, float:3.59E-43)
            if (r3 >= r1) goto L3b
            char[] r1 = r5.d
            int r2 = r3 >>> 4
            char r2 = r0[r2]
            r1[r3] = r2
            r2 = r3 | 256(0x100, float:3.59E-43)
            r4 = r3 & 15
            char r4 = r0[r4]
            r1[r2] = r4
            int r3 = r3 + 1
            goto L24
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx.<init>():void");
    }

    @Override // defpackage.ex
    public final void c(StringBuilder sb, byte[] bArr, int i) {
        uy5.g(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.d;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
