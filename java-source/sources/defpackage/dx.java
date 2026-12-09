package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dx extends ex {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public dx(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            r0 = 61
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            bx r1 = new bx
            char[] r4 = r4.toCharArray()
            r1.<init>(r3, r4)
            r2.<init>(r1, r0)
            char[] r2 = r1.b
            int r2 = r2.length
            r3 = 64
            if (r2 != r3) goto L1b
            r2 = 1
            goto L1c
        L1b:
            r2 = 0
        L1c:
            defpackage.uy5.b(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx.<init>(java.lang.String, java.lang.String):void");
    }

    @Override // defpackage.ex
    public final void c(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        uy5.g(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            bx bxVar = this.a;
            char[] cArr = bxVar.b;
            char[] cArr2 = bxVar.b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            b(sb, bArr, i2, i - i2);
        }
    }
}
