package defpackage;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class jl6 {
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        r1 = r11 - r19.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
    
        defpackage.kp.w("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0059, code lost:
    
        r1 = r19.a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005f, code lost:
    
        r1 = r9 - r19.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0066, code lost:
    
        r1 = r19.b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
    
        defpackage.kp.w("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0098, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(defpackage.vy3 r18, defpackage.vy3 r19, defpackage.vy3 r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = b(r3, r2, r0)
            float r5 = r2.b
            float r6 = r2.d
            float r7 = r2.a
            float r2 = r2.c
            float r8 = r0.d
            float r9 = r0.b
            float r10 = r0.c
            float r11 = r0.a
            r12 = 0
            if (r4 != 0) goto L9c
            boolean r0 = b(r3, r1, r0)
            if (r0 != 0) goto L27
            goto L9c
        L27:
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L36
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L36:
            if (r3 != r15) goto L3d
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L98
            goto L4a
        L3d:
            if (r3 != r14) goto L44
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L44:
            if (r3 != r13) goto L99
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L98
        L4a:
            if (r3 != r0) goto L4d
            goto L4f
        L4d:
            if (r3 != r15) goto L50
        L4f:
            return r18
        L50:
            if (r3 != r0) goto L57
            float r1 = r1.c
            float r1 = r11 - r1
            goto L69
        L57:
            if (r3 != r15) goto L5d
            float r1 = r1.a
            float r1 = r1 - r10
            goto L69
        L5d:
            if (r3 != r14) goto L64
            float r1 = r1.d
            float r1 = r9 - r1
            goto L69
        L64:
            if (r3 != r13) goto L94
            float r1 = r1.b
            float r1 = r1 - r8
        L69:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L71
            r1 = r16
        L71:
            if (r3 != r0) goto L75
            float r11 = r11 - r7
            goto L83
        L75:
            if (r3 != r15) goto L7a
            float r11 = r2 - r10
            goto L83
        L7a:
            if (r3 != r14) goto L7f
            float r11 = r9 - r5
            goto L83
        L7f:
            if (r3 != r13) goto L90
            float r11 = r6 - r8
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r11 = r0
        L8a:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r18
        L8f:
            return r12
        L90:
            defpackage.kp.w(r4)
            return r12
        L94:
            defpackage.kp.w(r4)
            return r12
        L98:
            return r18
        L99:
            defpackage.kp.w(r4)
        L9c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl6.a(vy3, vy3, vy3, int):boolean");
    }

    public static final boolean b(int i, vy3 vy3Var, vy3 vy3Var2) {
        if (i == 3 || i == 4) {
            return vy3Var.d > vy3Var2.b && vy3Var.b < vy3Var2.d;
        }
        if (i == 5 || i == 6) {
            return vy3Var.c > vy3Var2.a && vy3Var.a < vy3Var2.c;
        }
        kp.w("This function should only be used for 2-D focus search");
        return false;
    }

    public static final void c(zc1 zc1Var, z83 z83Var) {
        if (!zc1Var.o.B) {
            h72.b("visitChildren called on an unattached node");
        }
        z83 z83Var2 = new z83(new f53[16]);
        f53 f53Var = zc1Var.o;
        f53 f53Var2 = f53Var.t;
        if (f53Var2 == null) {
            x92.h(z83Var2, f53Var);
        } else {
            z83Var2.b(f53Var2);
        }
        while (true) {
            int i = z83Var2.q;
            if (i == 0) {
                return;
            }
            f53 f53Var3 = (f53) z83Var2.k(i - 1);
            if ((f53Var3.r & 1024) == 0) {
                x92.h(z83Var2, f53Var3);
            } else {
                while (true) {
                    if (f53Var3 == null) {
                        break;
                    }
                    if ((f53Var3.q & 1024) != 0) {
                        z83 z83Var3 = null;
                        while (f53Var3 != null) {
                            if (f53Var3 instanceof zc1) {
                                zc1 zc1Var2 = (zc1) f53Var3;
                                if (zc1Var2.B && !x92.X(zc1Var2).e0) {
                                    if (zc1Var2.g1().a) {
                                        z83Var.b(zc1Var2);
                                    } else {
                                        c(zc1Var2, z83Var);
                                    }
                                }
                            } else if ((f53Var3.q & 1024) != 0 && (f53Var3 instanceof gr0)) {
                                int i2 = 0;
                                for (f53 f53Var4 = ((gr0) f53Var3).D; f53Var4 != null; f53Var4 = f53Var4.t) {
                                    if ((f53Var4.q & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            f53Var3 = f53Var4;
                                        } else {
                                            if (z83Var3 == null) {
                                                z83Var3 = new z83(new f53[16]);
                                            }
                                            if (f53Var3 != null) {
                                                z83Var3.b(f53Var3);
                                                f53Var3 = null;
                                            }
                                            z83Var3.b(f53Var4);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            f53Var3 = x92.O(z83Var3);
                        }
                    } else {
                        f53Var3 = f53Var3.t;
                    }
                }
            }
        }
    }

    public static final zc1 d(z83 z83Var, vy3 vy3Var, int i) {
        vy3 j;
        zc1 zc1Var = null;
        if (i == 3) {
            j = vy3Var.j((vy3Var.c - vy3Var.a) + 1.0f, 0.0f);
        } else if (i == 4) {
            j = vy3Var.j(-((vy3Var.c - vy3Var.a) + 1.0f), 0.0f);
        } else if (i == 5) {
            j = vy3Var.j(0.0f, (vy3Var.d - vy3Var.b) + 1.0f);
        } else {
            if (i != 6) {
                kp.w("This function should only be used for 2-D focus search");
                return null;
            }
            j = vy3Var.j(0.0f, -((vy3Var.d - vy3Var.b) + 1.0f));
        }
        Object[] objArr = z83Var.o;
        int i2 = z83Var.q;
        for (int i3 = 0; i3 < i2; i3++) {
            zc1 zc1Var2 = (zc1) objArr[i3];
            if (dy6.f(zc1Var2)) {
                vy3 c = dy6.c(zc1Var2);
                if (h(c, j, vy3Var, i)) {
                    zc1Var = zc1Var2;
                    j = c;
                }
            }
        }
        return zc1Var;
    }

    public static final boolean e(zc1 zc1Var, int i, bg1 bg1Var) {
        vy3 vy3Var;
        z83 z83Var = new z83(new zc1[16]);
        c(zc1Var, z83Var);
        int i2 = z83Var.q;
        if (i2 <= 1) {
            zc1 zc1Var2 = (zc1) (i2 == 0 ? null : z83Var.o[0]);
            if (zc1Var2 != null) {
                return ((Boolean) bg1Var.k(zc1Var2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                vy3 c = dy6.c(zc1Var);
                float f = c.a;
                float f2 = c.b;
                vy3Var = new vy3(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    kp.w("This function should only be used for 2-D focus search");
                    return false;
                }
                vy3 c2 = dy6.c(zc1Var);
                float f3 = c2.c;
                float f4 = c2.d;
                vy3Var = new vy3(f3, f4, f3, f4);
            }
            zc1 d = d(z83Var, vy3Var, i);
            if (d != null) {
                return ((Boolean) bg1Var.k(d)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean f(int i, rd rdVar, zc1 zc1Var, vy3 vy3Var) {
        if (k(i, rdVar, zc1Var, vy3Var)) {
            return true;
        }
        Boolean bool = (Boolean) wo6.b(zc1Var, i, new yl0(((mc1) ((n6) x92.Y(zc1Var)).getFocusOwner()).f(), zc1Var, vy3Var, i, rdVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static List g(Intent intent) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Uri data = intent.getData();
        if (data != null) {
            linkedHashSet.add(data);
        }
        ClipData clipData = intent.getClipData();
        if (clipData == null && linkedHashSet.isEmpty()) {
            return s31.o;
        }
        if (clipData != null) {
            int itemCount = clipData.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                Uri uri = clipData.getItemAt(i).getUri();
                if (uri != null) {
                    linkedHashSet.add(uri);
                }
            }
        }
        return new ArrayList(linkedHashSet);
    }

    public static final boolean h(vy3 vy3Var, vy3 vy3Var2, vy3 vy3Var3, int i) {
        if (!i(i, vy3Var, vy3Var3)) {
            return false;
        }
        if (i(i, vy3Var2, vy3Var3) && !a(vy3Var3, vy3Var, vy3Var2, i)) {
            return !a(vy3Var3, vy3Var2, vy3Var, i) && j(i, vy3Var3, vy3Var) < j(i, vy3Var3, vy3Var2);
        }
        return true;
    }

    public static final boolean i(int i, vy3 vy3Var, vy3 vy3Var2) {
        if (i == 3) {
            float f = vy3Var2.c;
            float f2 = vy3Var2.a;
            float f3 = vy3Var.c;
            return (f > f3 || f2 >= f3) && f2 > vy3Var.a;
        }
        if (i == 4) {
            float f4 = vy3Var2.a;
            float f5 = vy3Var2.c;
            float f6 = vy3Var.a;
            return (f4 < f6 || f5 <= f6) && f5 < vy3Var.c;
        }
        if (i == 5) {
            float f7 = vy3Var2.d;
            float f8 = vy3Var2.b;
            float f9 = vy3Var.d;
            return (f7 > f9 || f8 >= f9) && f8 > vy3Var.b;
        }
        if (i != 6) {
            kp.w("This function should only be used for 2-D focus search");
            return false;
        }
        float f10 = vy3Var2.b;
        float f11 = vy3Var2.d;
        float f12 = vy3Var.b;
        return (f10 < f12 || f11 <= f12) && f11 < vy3Var.d;
    }

    public static final long j(int i, vy3 vy3Var, vy3 vy3Var2) {
        float f;
        float f2;
        float b;
        float f3;
        float f4;
        if (i == 3) {
            f = vy3Var.a;
            f2 = vy3Var2.c;
        } else if (i == 4) {
            f = vy3Var2.a;
            f2 = vy3Var.c;
        } else if (i == 5) {
            f = vy3Var.b;
            f2 = vy3Var2.d;
        } else {
            if (i != 6) {
                kp.w("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = vy3Var2.b;
            f2 = vy3Var.d;
        }
        float f5 = f - f2;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        long j = (long) f5;
        if (i == 3 || i == 4) {
            float f6 = vy3Var.b;
            b = ru3.b(vy3Var.d, f6, 2.0f, f6);
            f3 = vy3Var2.b;
            f4 = vy3Var2.d;
        } else {
            if (i != 5 && i != 6) {
                kp.w("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f7 = vy3Var.a;
            b = ru3.b(vy3Var.c, f7, 2.0f, f7);
            f3 = vy3Var2.a;
            f4 = vy3Var2.c;
        }
        long j2 = (long) (b - (((f4 - f3) / 2.0f) + f3));
        return (j2 * j2) + (13 * j * j);
    }

    public static final boolean k(int i, rd rdVar, zc1 zc1Var, vy3 vy3Var) {
        zc1 d;
        z83 z83Var = new z83(new zc1[16]);
        if (!zc1Var.o.B) {
            h72.b("visitChildren called on an unattached node");
        }
        z83 z83Var2 = new z83(new f53[16]);
        f53 f53Var = zc1Var.o;
        f53 f53Var2 = f53Var.t;
        if (f53Var2 == null) {
            x92.h(z83Var2, f53Var);
        } else {
            z83Var2.b(f53Var2);
        }
        while (true) {
            int i2 = z83Var2.q;
            if (i2 == 0) {
                break;
            }
            f53 f53Var3 = (f53) z83Var2.k(i2 - 1);
            if ((f53Var3.r & 1024) == 0) {
                x92.h(z83Var2, f53Var3);
            } else {
                while (true) {
                    if (f53Var3 == null) {
                        break;
                    }
                    if ((f53Var3.q & 1024) != 0) {
                        z83 z83Var3 = null;
                        while (f53Var3 != null) {
                            if (f53Var3 instanceof zc1) {
                                zc1 zc1Var2 = (zc1) f53Var3;
                                if (zc1Var2.B) {
                                    z83Var.b(zc1Var2);
                                }
                            } else if ((f53Var3.q & 1024) != 0 && (f53Var3 instanceof gr0)) {
                                int i3 = 0;
                                for (f53 f53Var4 = ((gr0) f53Var3).D; f53Var4 != null; f53Var4 = f53Var4.t) {
                                    if ((f53Var4.q & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            f53Var3 = f53Var4;
                                        } else {
                                            if (z83Var3 == null) {
                                                z83Var3 = new z83(new f53[16]);
                                            }
                                            if (f53Var3 != null) {
                                                z83Var3.b(f53Var3);
                                                f53Var3 = null;
                                            }
                                            z83Var3.b(f53Var4);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            f53Var3 = x92.O(z83Var3);
                        }
                    } else {
                        f53Var3 = f53Var3.t;
                    }
                }
            }
        }
        while (z83Var.q != 0 && (d = d(z83Var, vy3Var, i)) != null) {
            if (d.g1().a) {
                return ((Boolean) rdVar.k(d)).booleanValue();
            }
            if (f(i, rdVar, d, vy3Var)) {
                return true;
            }
            z83Var.j(d);
        }
        return false;
    }

    public static final Boolean l(int i, rd rdVar, zc1 zc1Var, vy3 vy3Var) {
        int ordinal = zc1Var.j1().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                zc1 e = dy6.e(zc1Var);
                if (e == null) {
                    kp.w("ActiveParent must have a focusedChild");
                    return null;
                }
                int ordinal2 = e.j1().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        Boolean l = l(i, rdVar, e, vy3Var);
                        if (!x92.j(l, Boolean.FALSE)) {
                            return l;
                        }
                        if (vy3Var == null) {
                            if (e.j1() != uc1.p) {
                                kp.w("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            zc1 b = dy6.b(e);
                            if (b == null) {
                                kp.w("ActiveParent must have a focusedChild");
                                return null;
                            }
                            vy3Var = dy6.c(b);
                        }
                        return Boolean.valueOf(f(i, rdVar, zc1Var, vy3Var));
                    }
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            g24.c();
                            return null;
                        }
                        kp.w("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (vy3Var == null) {
                    vy3Var = dy6.c(e);
                }
                return Boolean.valueOf(f(i, rdVar, zc1Var, vy3Var));
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return zc1Var.g1().a ? (Boolean) rdVar.k(zc1Var) : vy3Var == null ? Boolean.valueOf(e(zc1Var, i, rdVar)) : Boolean.valueOf(k(i, rdVar, zc1Var, vy3Var));
                }
                g24.c();
                return null;
            }
        }
        return Boolean.valueOf(e(zc1Var, i, rdVar));
    }
}
