package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.text.Bidi;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class vi6 {
    public static final j61 a;
    public static final j61 b;
    public static final j61 c;
    public static final j61[] d;

    static {
        j61 j61Var = new j61("commit_to_configuration_v2_api", -1, 1L, true);
        a = j61Var;
        j61 j61Var2 = new j61("get_serving_version_api", -1, 1L, true);
        j61 j61Var3 = new j61("get_experiment_tokens_api", -1, 1L, true);
        j61 j61Var4 = new j61("register_flag_update_listener_api", -1, 2L, true);
        b = j61Var4;
        j61 j61Var5 = new j61("sync_after_api", -1, 1L, true);
        j61 j61Var6 = new j61("sync_after_for_application_api", -1, 1L, true);
        j61 j61Var7 = new j61("set_app_wide_properties_api", -1, 1L, true);
        j61 j61Var8 = new j61("set_runtime_properties_api", -1, 1L, true);
        j61 j61Var9 = new j61("get_storage_info_api", -1, 1L, true);
        c = j61Var9;
        d = new j61[]{j61Var, j61Var2, j61Var3, j61Var4, j61Var5, j61Var6, j61Var7, j61Var8, j61Var9, new j61("get_registered_packages_api", -1, 1L, true)};
    }

    public static final float a(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    public static final int[] b(ov4 ov4Var, Layout layout, sk2 sk2Var, RectF rectF, int i, pw2 pw2Var) {
        int i2;
        c23 c23Var = i == 1 ? new c23(ov4Var.f.getText(), ov4Var.k(), (byte) 24) : new c23(ov4Var.f.getText(), ov4Var.a, (byte) 11);
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > ov4Var.d(lineForVertical) && (lineForVertical = lineForVertical + 1) >= ov4Var.g) {
            return null;
        }
        int i3 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < ov4Var.h(0)) {
            return null;
        }
        int c2 = c(ov4Var, layout, sk2Var, i3, rectF, c23Var, pw2Var, true);
        while (true) {
            i2 = i3;
            if (c2 != -1 || i2 >= lineForVertical2) {
                break;
            }
            i3 = i2 + 1;
            c2 = c(ov4Var, layout, sk2Var, i3, rectF, c23Var, pw2Var, true);
        }
        if (c2 == -1) {
            return null;
        }
        int c3 = c(ov4Var, layout, sk2Var, lineForVertical2, rectF, c23Var, pw2Var, false);
        while (c3 == -1 && i2 < lineForVertical2) {
            int i4 = lineForVertical2 - 1;
            c3 = c(ov4Var, layout, sk2Var, i4, rectF, c23Var, pw2Var, false);
            lineForVertical2 = i4;
        }
        if (c3 == -1) {
            return null;
        }
        return new int[]{c23Var.A(c2 + 1), c23Var.u(c3 - 1)};
    }

    public static final int c(ov4 ov4Var, Layout layout, sk2 sk2Var, int i, RectF rectF, c23 c23Var, pw2 pw2Var, boolean z) {
        rk2[] rk2VarArr;
        rk2[] rk2VarArr2;
        int i2;
        int u;
        int i3;
        int i4;
        int A;
        Bidi createLineBidi;
        boolean z2;
        float a2;
        float a3;
        float f;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i5 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i5];
        Layout layout2 = ov4Var.f;
        int lineStart2 = layout2.getLineStart(i);
        int e = ov4Var.e(i);
        if (i5 < (e - lineStart2) * 2) {
            i72.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        c22 c22Var = new c22(ov4Var);
        boolean z3 = false;
        boolean z4 = layout2.getParagraphDirection(i) == 1;
        int i6 = 0;
        while (lineStart2 < e) {
            boolean isRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z4 && !isRtlCharAt) {
                a2 = c22Var.a(lineStart2, z3, z3, true);
                f = c22Var.a(lineStart2 + 1, true, true, true);
                z2 = z4;
            } else if (z4 && isRtlCharAt) {
                z2 = z4;
                f = c22Var.a(lineStart2, false, false, false);
                a2 = c22Var.a(lineStart2 + 1, true, true, false);
            } else {
                z2 = z4;
                if (isRtlCharAt) {
                    a3 = c22Var.a(lineStart2, false, false, true);
                    a2 = c22Var.a(lineStart2 + 1, true, true, true);
                } else {
                    a2 = c22Var.a(lineStart2, false, false, false);
                    a3 = c22Var.a(lineStart2 + 1, true, true, false);
                }
                f = a3;
            }
            fArr[i6] = a2;
            fArr[i6 + 1] = f;
            i6 += 2;
            lineStart2++;
            z4 = z2;
            z3 = false;
        }
        Layout layout3 = (Layout) sk2Var.b;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd2 = layout3.getLineEnd(i);
        int g = sk2Var.g(lineStart3, false);
        int h = sk2Var.h(g);
        int i7 = lineStart3 - h;
        int i8 = lineEnd2 - h;
        Bidi d2 = sk2Var.d(g);
        if (d2 == null || (createLineBidi = d2.createLineBidi(i7, i8)) == null) {
            rk2VarArr = new rk2[]{new rk2(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = createLineBidi.getRunCount();
            rk2VarArr = new rk2[runCount];
            int i9 = 0;
            while (i9 < runCount) {
                int i10 = runCount;
                rk2VarArr[i9] = new rk2(createLineBidi.getRunStart(i9) + lineStart3, createLineBidi.getRunLimit(i9) + lineStart3, createLineBidi.getRunLevel(i9) % 2 == 1);
                i9++;
                runCount = i10;
            }
        }
        u82 w82Var = z ? new w82(0, rk2VarArr.length - 1, 1) : new u82(rk2VarArr.length - 1, 0, -1);
        int i11 = w82Var.o;
        int i12 = w82Var.p;
        int i13 = w82Var.q;
        if ((i13 <= 0 || i11 > i12) && (i13 >= 0 || i12 > i11)) {
            return -1;
        }
        while (true) {
            rk2 rk2Var = rk2VarArr[i11];
            boolean z5 = rk2Var.c;
            int i14 = rk2Var.a;
            int i15 = rk2Var.b;
            float f2 = z5 ? fArr[((i15 - 1) - lineStart) * 2] : fArr[(i14 - lineStart) * 2];
            float a4 = z5 ? a(i14, lineStart, fArr) : a(i15 - 1, lineStart, fArr);
            float f3 = rectF.left;
            int i16 = i13;
            if (z) {
                if (a4 >= f3) {
                    float f4 = rectF.right;
                    if (f2 <= f4) {
                        if ((z5 || f3 > f2) && (!z5 || f4 < a4)) {
                            int i17 = i15;
                            int i18 = i14;
                            while (true) {
                                i3 = i17;
                                if (i17 - i18 <= 1) {
                                    break;
                                }
                                int i19 = (i3 + i18) / 2;
                                float f5 = fArr[(i19 - lineStart) * 2];
                                if ((z5 || f5 <= rectF.left) && (!z5 || f5 >= rectF.right)) {
                                    i17 = i3;
                                    i18 = i19;
                                } else {
                                    i17 = i19;
                                }
                            }
                            i4 = z5 ? i3 : i18;
                        } else {
                            i4 = i14;
                        }
                        int u2 = c23Var.u(i4);
                        if (u2 != -1 && (A = c23Var.A(u2)) < i15) {
                            if (A >= i14) {
                                i14 = A;
                            }
                            if (u2 > i15) {
                                u2 = i15;
                            }
                            rk2VarArr2 = rk2VarArr;
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i20 = u2;
                            while (true) {
                                rectF2.left = z5 ? fArr[((i20 - 1) - lineStart) * 2] : fArr[(i14 - lineStart) * 2];
                                rectF2.right = z5 ? a(i14, lineStart, fArr) : a(i20 - 1, lineStart, fArr);
                                if (!((Boolean) pw2Var.f(rectF2, rectF)).booleanValue()) {
                                    i14 = c23Var.v(i14);
                                    if (i14 == -1 || i14 >= i15) {
                                        break;
                                    }
                                    i20 = c23Var.u(i14);
                                    if (i20 > i15) {
                                        i20 = i15;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i14 = -1;
                        }
                    }
                }
                rk2VarArr2 = rk2VarArr;
                i14 = -1;
            } else {
                rk2VarArr2 = rk2VarArr;
                if (a4 >= f3) {
                    float f6 = rectF.right;
                    if (f2 <= f6) {
                        if ((z5 || f6 < a4) && (!z5 || f3 > f2)) {
                            int i21 = i15;
                            int i22 = i14;
                            while (i21 - i22 > 1) {
                                int i23 = (i21 + i22) / 2;
                                float f7 = fArr[(i23 - lineStart) * 2];
                                int i24 = i21;
                                if ((z5 || f7 <= rectF.right) && (!z5 || f7 >= rectF.left)) {
                                    i21 = i24;
                                    i22 = i23;
                                } else {
                                    i21 = i23;
                                }
                            }
                            i2 = z5 ? i21 : i22;
                        } else {
                            i2 = i15 - 1;
                        }
                        int A2 = c23Var.A(i2 + 1);
                        if (A2 != -1 && (u = c23Var.u(A2)) > i14) {
                            if (A2 < i14) {
                                A2 = i14;
                            }
                            if (u <= i15) {
                                i15 = u;
                            }
                            RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i25 = A2;
                            while (true) {
                                rectF3.left = z5 ? fArr[((i15 - 1) - lineStart) * 2] : fArr[(i25 - lineStart) * 2];
                                rectF3.right = z5 ? a(i25, lineStart, fArr) : a(i15 - 1, lineStart, fArr);
                                if (!((Boolean) pw2Var.f(rectF3, rectF)).booleanValue()) {
                                    i15 = c23Var.z(i15);
                                    if (i15 == -1 || i15 <= i14) {
                                        break;
                                    }
                                    i25 = c23Var.A(i15);
                                    if (i25 < i14) {
                                        i25 = i14;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
                i15 = -1;
                i14 = i15;
            }
            if (i14 >= 0) {
                return i14;
            }
            if (i11 == i12) {
                return -1;
            }
            i11 += i16;
            i13 = i16;
            rk2VarArr = rk2VarArr2;
        }
    }
}
