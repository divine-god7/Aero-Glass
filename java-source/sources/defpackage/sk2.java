package defpackage;

import android.text.Layout;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sk2 implements jm3 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.List] */
    public sk2(rg rgVar, tu0 tu0Var, od1 od1Var, iw4 iw4Var, List list, boolean z) {
        int i;
        String str;
        int i2;
        List list2;
        rg rgVar2 = rgVar;
        iw4 iw4Var2 = iw4Var;
        this.b = rgVar2;
        this.c = list;
        final byte b = 0;
        zf1 zf1Var = new zf1(this) { // from class: s63
            public final /* synthetic */ sk2 p;

            {
                this.p = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11 */
            /* JADX WARN: Type inference failed for: r0v12 */
            /* JADX WARN: Type inference failed for: r0v15 */
            /* JADX WARN: Type inference failed for: r0v18 */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v3 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v9 */
            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                im3 im3Var = null;
                int i3 = 1;
                sk2 sk2Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        ArrayList arrayList = (ArrayList) sk2Var.a;
                        if (!arrayList.isEmpty()) {
                            ?? r0 = arrayList.get(0);
                            float a = ((im3) r0).a.a();
                            int size = arrayList.size() - 1;
                            boolean z2 = r0;
                            if (1 <= size) {
                                while (true) {
                                    Object obj = arrayList.get(i3);
                                    float a2 = ((im3) obj).a.a();
                                    r0 = z2;
                                    if (Float.compare(a, a2) < 0) {
                                        r0 = obj;
                                        a = a2;
                                    }
                                    if (i3 != size) {
                                        i3++;
                                        z2 = r0;
                                    }
                                }
                            }
                            im3Var = r0;
                        }
                        im3 im3Var2 = im3Var;
                        return Float.valueOf(im3Var2 != null ? im3Var2.a.a() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) sk2Var.a;
                        if (!arrayList2.isEmpty()) {
                            ?? r02 = arrayList2.get(0);
                            float c = ((im3) r02).a.i.c();
                            int size2 = arrayList2.size() - 1;
                            boolean z3 = r02;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj2 = arrayList2.get(i3);
                                    float c2 = ((im3) obj2).a.i.c();
                                    r02 = z3;
                                    if (Float.compare(c, c2) < 0) {
                                        r02 = obj2;
                                        c = c2;
                                    }
                                    if (i3 != size2) {
                                        i3++;
                                        z3 = r02;
                                    }
                                }
                            }
                            im3Var = r02;
                        }
                        im3 im3Var3 = im3Var;
                        return Float.valueOf(im3Var3 != null ? im3Var3.a.i.c() : 0.0f);
                }
            }
        };
        kp2 kp2Var = kp2.p;
        this.d = e44.K(kp2Var, zf1Var);
        final byte b2 = 1;
        this.e = e44.K(kp2Var, new zf1(this) { // from class: s63
            public final /* synthetic */ sk2 p;

            {
                this.p = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11 */
            /* JADX WARN: Type inference failed for: r0v12 */
            /* JADX WARN: Type inference failed for: r0v15 */
            /* JADX WARN: Type inference failed for: r0v18 */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v3 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v9 */
            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                im3 im3Var = null;
                int i3 = 1;
                sk2 sk2Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        ArrayList arrayList = (ArrayList) sk2Var.a;
                        if (!arrayList.isEmpty()) {
                            ?? r0 = arrayList.get(0);
                            float a = ((im3) r0).a.a();
                            int size = arrayList.size() - 1;
                            boolean z2 = r0;
                            if (1 <= size) {
                                while (true) {
                                    Object obj = arrayList.get(i3);
                                    float a2 = ((im3) obj).a.a();
                                    r0 = z2;
                                    if (Float.compare(a, a2) < 0) {
                                        r0 = obj;
                                        a = a2;
                                    }
                                    if (i3 != size) {
                                        i3++;
                                        z2 = r0;
                                    }
                                }
                            }
                            im3Var = r0;
                        }
                        im3 im3Var2 = im3Var;
                        return Float.valueOf(im3Var2 != null ? im3Var2.a.a() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) sk2Var.a;
                        if (!arrayList2.isEmpty()) {
                            ?? r02 = arrayList2.get(0);
                            float c = ((im3) r02).a.i.c();
                            int size2 = arrayList2.size() - 1;
                            boolean z3 = r02;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj2 = arrayList2.get(i3);
                                    float c2 = ((im3) obj2).a.i.c();
                                    r02 = z3;
                                    if (Float.compare(c, c2) < 0) {
                                        r02 = obj2;
                                        c = c2;
                                    }
                                    if (i3 != size2) {
                                        i3++;
                                        z3 = r02;
                                    }
                                }
                            }
                            im3Var = r02;
                        }
                        im3 im3Var3 = im3Var;
                        return Float.valueOf(im3Var3 != null ? im3Var3.a.i.c() : 0.0f);
                }
            }
        });
        lm3 lm3Var = iw4Var2.b;
        rg rgVar3 = sg.a;
        ArrayList arrayList = rgVar2.r;
        String str2 = rgVar2.p;
        s31 s31Var = s31.o;
        List J0 = arrayList != null ? v70.J0(arrayList, new cd1((byte) 9)) : s31Var;
        ArrayList arrayList2 = new ArrayList();
        rp rpVar = new rp();
        int size = J0.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            qg qgVar = (qg) J0.get(i3);
            qg d = qg.d(qgVar, lm3Var.a((lm3) qgVar.a), b, 14);
            Object obj = d.a;
            int i5 = d.c;
            int i6 = d.b;
            while (i4 < i6 && !rpVar.isEmpty()) {
                qg qgVar2 = (qg) rpVar.last();
                List list3 = J0;
                int i7 = qgVar2.c;
                s31 s31Var2 = s31Var;
                Object obj2 = qgVar2.a;
                if (i6 < i7) {
                    arrayList2.add(new qg(i4, i6, obj2));
                    i4 = i6;
                    J0 = list3;
                    s31Var = s31Var2;
                } else {
                    int i8 = size;
                    arrayList2.add(new qg(i4, i7, obj2));
                    i4 = qgVar2.c;
                    while (!rpVar.isEmpty() && i4 == ((qg) rpVar.last()).c) {
                        rpVar.removeLast();
                    }
                    J0 = list3;
                    s31Var = s31Var2;
                    size = i8;
                }
            }
            List list4 = J0;
            s31 s31Var3 = s31Var;
            int i9 = size;
            if (i4 < i6) {
                arrayList2.add(new qg(i4, i6, lm3Var));
                i4 = i6;
            }
            qg qgVar3 = (qg) rpVar.i();
            if (qgVar3 != null) {
                int i10 = qgVar3.c;
                Object obj3 = qgVar3.a;
                int i11 = qgVar3.b;
                if (i11 == i6 && i10 == i5) {
                    rpVar.removeLast();
                    rpVar.addLast(new qg(i6, i5, ((lm3) obj3).a((lm3) obj)));
                } else if (i11 == i10) {
                    arrayList2.add(new qg(i11, i10, obj3));
                    rpVar.removeLast();
                    rpVar.addLast(new qg(i6, i5, obj));
                } else {
                    if (i10 < i5) {
                        kp.k();
                        throw null;
                    }
                    rpVar.addLast(new qg(i6, i5, ((lm3) obj3).a((lm3) obj)));
                }
            } else {
                rpVar.addLast(new qg(i6, i5, obj));
            }
            i3++;
            J0 = list4;
            s31Var = s31Var3;
            size = i9;
            b = 0;
        }
        s31 s31Var4 = s31Var;
        while (i4 <= str2.length() && !rpVar.isEmpty()) {
            qg qgVar4 = (qg) rpVar.last();
            Object obj4 = qgVar4.a;
            int i12 = qgVar4.c;
            arrayList2.add(new qg(i4, i12, obj4));
            while (!rpVar.isEmpty() && i12 == ((qg) rpVar.last()).c) {
                rpVar.removeLast();
            }
            i4 = i12;
        }
        if (i4 < str2.length()) {
            arrayList2.add(new qg(i4, str2.length(), lm3Var));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new qg(0, 0, lm3Var));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i13 = i;
        while (i13 < size2) {
            qg qgVar5 = (qg) arrayList2.get(i13);
            int i14 = qgVar5.b;
            int i15 = qgVar5.c;
            String substring = i14 != i15 ? str2.substring(i14, i15) : "";
            List b3 = sg.b(rgVar2, i14, i15, new w5((byte) 10));
            rg rgVar4 = new rg(substring, b3 == null ? s31Var4 : b3);
            lm3 lm3Var2 = (lm3) qgVar5.a;
            if (lm3Var2.b == 0) {
                str = str2;
                i2 = size2;
                lm3Var2 = new lm3(lm3Var2.a, lm3Var.b, lm3Var2.c, lm3Var2.d, lm3Var2.e, lm3Var2.f, lm3Var2.g, lm3Var2.h, lm3Var2.i);
            } else {
                str = str2;
                i2 = size2;
            }
            iw4 iw4Var3 = new iw4(iw4Var2.a, lm3Var.a(lm3Var2));
            ?? r5 = rgVar4.o;
            s31 s31Var5 = r5 == 0 ? s31Var4 : r5;
            List list5 = (List) this.c;
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i16 = 0;
            while (i16 < size3) {
                qg qgVar6 = (qg) list5.get(i16);
                int i17 = qgVar6.b;
                lm3 lm3Var3 = lm3Var;
                int i18 = qgVar6.c;
                if (sg.c(i14, i15, i17, i18)) {
                    if (i14 > i17 || i18 > i15) {
                        i72.a("placeholder can not overlap with paragraph.");
                    }
                    list2 = list5;
                    arrayList4.add(new qg(i17 - i14, i18 - i14, qgVar6.a));
                } else {
                    list2 = list5;
                }
                i16++;
                list5 = list2;
                lm3Var = lm3Var3;
            }
            arrayList3.add(new im3(new ga(substring, iw4Var3, s31Var5, arrayList4, od1Var, tu0Var, z), i14, i15));
            i13++;
            rgVar2 = rgVar;
            iw4Var2 = iw4Var;
            str2 = str;
            size2 = i2;
        }
        this.a = arrayList3;
    }

    @Override // defpackage.jm3
    public float a() {
        return ((Number) ((yl2) this.d).getValue()).floatValue();
    }

    @Override // defpackage.jm3
    public boolean b() {
        ArrayList arrayList = (ArrayList) this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((im3) arrayList.get(i)).a.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jm3
    public float c() {
        return ((Number) ((yl2) this.e).getValue()).floatValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0074, code lost:
    
        if (r6.getRunCount() == 1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.text.Bidi d(int r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.b
            android.text.Layout r0 = (android.text.Layout) r0
            java.lang.Object r1 = r14.a
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r2 = r14.c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object r3 = r14.d
            boolean[] r3 = (boolean[]) r3
            boolean r4 = r3[r15]
            if (r4 == 0) goto L1b
            java.lang.Object r14 = r2.get(r15)
            java.text.Bidi r14 = (java.text.Bidi) r14
            return r14
        L1b:
            r4 = 0
            if (r15 != 0) goto L20
            r5 = r4
            goto L2c
        L20:
            int r5 = r15 + (-1)
            java.lang.Object r5 = r1.get(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
        L2c:
            java.lang.Object r1 = r1.get(r15)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r11 = r1 - r5
            java.lang.Object r6 = r14.e
            char[] r6 = (char[]) r6
            if (r6 == 0) goto L44
            int r7 = r6.length
            if (r7 >= r11) goto L42
            goto L44
        L42:
            r7 = r6
            goto L47
        L44:
            char[] r6 = new char[r11]
            goto L42
        L47:
            java.lang.CharSequence r6 = r0.getText()
            android.text.TextUtils.getChars(r6, r5, r1, r7, r4)
            boolean r1 = java.text.Bidi.requiresBidi(r7, r4, r11)
            r5 = 0
            r13 = 1
            if (r1 == 0) goto L76
            int r1 = r14.h(r15)
            int r1 = r0.getLineForOffset(r1)
            int r0 = r0.getParagraphDirection(r1)
            r1 = -1
            if (r0 != r1) goto L67
            r12 = r13
            goto L68
        L67:
            r12 = r4
        L68:
            java.text.Bidi r6 = new java.text.Bidi
            r9 = 0
            r10 = 0
            r8 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            int r0 = r6.getRunCount()
            if (r0 != r13) goto L77
        L76:
            r6 = r5
        L77:
            r2.set(r15, r6)
            r3[r15] = r13
            if (r6 == 0) goto L87
            java.lang.Object r15 = r14.e
            char[] r15 = (char[]) r15
            if (r7 != r15) goto L86
            r7 = r5
            goto L87
        L86:
            r7 = r15
        L87:
            r14.e = r7
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk2.d(int):java.text.Bidi");
    }

    public float e(int i, boolean z) {
        Layout layout = (Layout) this.b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    public float f(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        Layout layout = (Layout) this.b;
        if (!z2) {
            return e(i, z);
        }
        int a = b27.a(layout, i, z2);
        int lineStart = layout.getLineStart(a);
        int lineEnd = layout.getLineEnd(a);
        if (i != lineStart && i != lineEnd) {
            return e(i, z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return e(i, z);
        }
        int g = g(i, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(h(g))) == -1;
        int i4 = i(lineEnd, lineStart);
        int h = h(g);
        int i5 = lineStart - h;
        int i6 = i4 - h;
        Bidi d = d(g);
        Bidi createLineBidi = d != null ? d.createLineBidi(i5, i6) : null;
        if (createLineBidi == null || createLineBidi.getRunCount() == 1) {
            boolean isRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == isRtlCharAt) {
                z3 = !z3;
            }
            return i == lineStart ? z3 : !z3 ? layout.getLineLeft(a) : layout.getLineRight(a);
        }
        int runCount = createLineBidi.getRunCount();
        rk2[] rk2VarArr = new rk2[runCount];
        for (int i7 = 0; i7 < runCount; i7++) {
            rk2VarArr[i7] = new rk2(createLineBidi.getRunStart(i7) + lineStart, createLineBidi.getRunLimit(i7) + lineStart, createLineBidi.getRunLevel(i7) % 2 == 1);
        }
        int runCount2 = createLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i8 = 0; i8 < runCount2; i8++) {
            bArr[i8] = (byte) createLineBidi.getRunLevel(i8);
        }
        Bidi.reorderVisually(bArr, 0, rk2VarArr, 0, runCount);
        if (i == lineStart) {
            int i9 = 0;
            while (true) {
                if (i9 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (rk2VarArr[i9].a == i) {
                    i3 = i9;
                    break;
                }
                i9++;
            }
            boolean z4 = (z || z3 == rk2VarArr[i3].c) ? !z3 : z3;
            return (i3 == 0 && z4) ? layout.getLineLeft(a) : (i3 != runCount - 1 || z4) ? z4 ? layout.getPrimaryHorizontal(rk2VarArr[i3 - 1].a) : layout.getPrimaryHorizontal(rk2VarArr[i3 + 1].a) : layout.getLineRight(a);
        }
        int i10 = i > i4 ? i(i, lineStart) : i;
        int i11 = 0;
        while (true) {
            if (i11 >= runCount) {
                i2 = -1;
                break;
            }
            if (rk2VarArr[i11].b == i10) {
                i2 = i11;
                break;
            }
            i11++;
        }
        boolean z5 = (z || z3 == rk2VarArr[i2].c) ? z3 : !z3;
        return (i2 == 0 && z5) ? layout.getLineLeft(a) : (i2 != runCount - 1 || z5) ? z5 ? layout.getPrimaryHorizontal(rk2VarArr[i2 - 1].b) : layout.getPrimaryHorizontal(rk2VarArr[i2 + 1].b) : layout.getLineRight(a);
    }

    public int g(int i, boolean z) {
        int i2;
        ArrayList arrayList = (ArrayList) this.a;
        Integer valueOf = Integer.valueOf(i);
        int size = arrayList.size();
        arrayList.getClass();
        w70.a0(arrayList.size(), size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int l = or4.l((Comparable) arrayList.get(i2), valueOf);
            if (l >= 0) {
                if (l <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        int i5 = i2 < 0 ? -(i2 + 1) : i2 + 1;
        if (z && i5 > 0) {
            int i6 = i5 - 1;
            if (i == ((Number) arrayList.get(i6)).intValue()) {
                return i6;
            }
        }
        return i5;
    }

    public int h(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.a).get(i - 1)).intValue();
    }

    public int i(int i, int i2) {
        while (i > i2) {
            char charAt = ((Layout) this.b).getText().charAt(i - 1);
            if (charAt != ' ' && charAt != '\n' && charAt != 5760 && ((x92.p(charAt, 8192) < 0 || x92.p(charAt, 8202) > 0 || charAt == 8199) && charAt != 8287 && charAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    public sk2(Layout layout) {
        this.b = layout;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            int z = ko4.z(((Layout) this.b).getText(), '\n', i, 4);
            i = z < 0 ? ((Layout) this.b).getText().length() : z + 1;
            arrayList.add(Integer.valueOf(i));
        } while (i < ((Layout) this.b).getText().length());
        this.a = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        this.c = arrayList2;
        this.d = new boolean[((ArrayList) this.a).size()];
        ((ArrayList) this.a).size();
    }
}
