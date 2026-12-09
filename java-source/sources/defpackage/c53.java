package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class c53 implements qh0, lj4, vi4, pa0, mp, pp, be0, cw3, sg4 {
    public final /* synthetic */ byte o;
    public static final /* synthetic */ c53 p = new c53(1);
    public static final l3 q = new l3(12);
    public static final eb0 r = new eb0(2);
    public static final eb0 s = new eb0(3);
    public static final eb0 t = new eb0(4);
    public static final eb0 u = new eb0(5);
    public static final j1 v = new j1(12);
    public static final c53 w = new c53(2);
    public static final /* synthetic */ c53 x = new c53(3);
    public static final c53 y = new c53(4);
    public static final c53 z = new c53(6);
    public static final c53 A = new c53(7);
    public static final /* synthetic */ c53 B = new c53(8);
    public static final /* synthetic */ c53 C = new c53(9);
    public static final /* synthetic */ c53 D = new c53(10);

    public /* synthetic */ c53(byte b) {
        this.o = b;
    }

    public static void d(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i5;
        int i20 = (i19 * 2) + 1;
        int i21 = i19 + 1;
        int i22 = i21 * i21;
        int[] iArr3 = new int[i20];
        int i23 = i2 - 1;
        int i24 = 0;
        int i25 = 0;
        while (i25 < i) {
            int i26 = i25 * i3;
            int i27 = -i19;
            int i28 = i20;
            if (i27 <= i19) {
                i7 = i24;
                i8 = i7;
                i9 = i8;
                i10 = i9;
                i11 = i10;
                i12 = i11;
                i13 = i12;
                i14 = i13;
                i15 = i14;
                i16 = i15;
                i17 = i16;
                i18 = i17;
                while (true) {
                    int i29 = iArr[(Math.min(i23, Math.max(i27, i24)) * i4) + i26];
                    iArr3[i27 + i19] = i29;
                    int abs = i21 - Math.abs(i27);
                    int i30 = i29 >>> 24;
                    i7 = (i30 * abs) + i7;
                    int i31 = (i29 >> 16) & 255;
                    i8 = (i31 * abs) + i8;
                    i6 = i21;
                    int i32 = (i29 >> 8) & 255;
                    i9 = (i32 * abs) + i9;
                    int i33 = i29 & 255;
                    i10 = (abs * i33) + i10;
                    if (i27 > 0) {
                        i15 += i30;
                        i16 += i31;
                        i17 += i32;
                        i18 += i33;
                    } else {
                        i11 += i30;
                        i12 += i31;
                        i13 += i32;
                        i14 += i33;
                    }
                    if (i27 == i19) {
                        break;
                    }
                    i27++;
                    i21 = i6;
                    i24 = 0;
                }
            } else {
                i6 = i21;
                i7 = 0;
                i8 = 0;
                i9 = 0;
                i10 = 0;
                i11 = 0;
                i12 = 0;
                i13 = 0;
                i14 = 0;
                i15 = 0;
                i16 = 0;
                i17 = 0;
                i18 = 0;
            }
            if (i23 >= 0) {
                int i34 = i19;
                int i35 = 0;
                while (true) {
                    iArr2[(i35 * i4) + i26] = ((i7 / i22) << 24) | ((i8 / i22) << 16) | ((i9 / i22) << 8) | (i10 / i22);
                    int i36 = i8 - i12;
                    int i37 = i9 - i13;
                    int i38 = i10 - i14;
                    int i39 = ((i34 - i19) + i28) % i28;
                    int i40 = iArr3[i39];
                    int i41 = i12 - ((i40 >> 16) & 255);
                    int i42 = i13 - ((i40 >> 8) & 255);
                    int i43 = i14 - (i40 & 255);
                    int i44 = iArr[(Math.min(i35 + i5 + 1, i23) * i4) + i26];
                    iArr3[i39] = i44;
                    int i45 = i15 + (i44 >>> 24);
                    int i46 = i16 + ((i44 >> 16) & 255);
                    int i47 = i17 + ((i44 >> 8) & 255);
                    int i48 = i18 + (i44 & 255);
                    i7 = (i7 - i11) + i45;
                    i8 = i36 + i46;
                    i9 = i37 + i47;
                    i10 = i38 + i48;
                    int i49 = (i34 + 1) % i28;
                    int i50 = iArr3[i49];
                    int i51 = i50 >>> 24;
                    i11 = (i11 - (i40 >>> 24)) + i51;
                    int i52 = (i50 >> 16) & 255;
                    i12 = i41 + i52;
                    int i53 = (i50 >> 8) & 255;
                    i13 = i42 + i53;
                    int i54 = i50 & 255;
                    i14 = i43 + i54;
                    i15 = i45 - i51;
                    i16 = i46 - i52;
                    i17 = i47 - i53;
                    i18 = i48 - i54;
                    if (i35 != i23) {
                        i35++;
                        i19 = i5;
                        i34 = i49;
                    }
                }
            }
            i25++;
            i19 = i5;
            i20 = i28;
            i21 = i6;
            i24 = 0;
        }
    }

    public static lb5 f(Bitmap bitmap, float f, long j, boolean z2) {
        Bitmap bitmap2;
        Bitmap l;
        Object k24Var;
        bitmap.getClass();
        long q2 = q(j);
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            bitmap2 = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            bitmap2.getClass();
        } else {
            bitmap2 = bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, (int) (q2 >> 32), (int) (q2 & 4294967295L), true);
        createScaledBitmap.getClass();
        w82 F = w70.F(ui1.a);
        ArrayList arrayList = new ArrayList(w70.s(F, 10));
        Iterator it = F.iterator();
        while (true) {
            v82 v82Var = (v82) it;
            if (!v82Var.q) {
                break;
            }
            float f2 = (((ey0) ui1.a.get(v82Var.nextInt())).o * f) / 4.0f;
            if (!z2 || Build.VERSION.SDK_INT < 31) {
                l = l(createScaledBitmap, b33.W(f2));
            } else {
                try {
                    k24Var = m(createScaledBitmap, f2);
                } catch (Throwable th) {
                    k24Var = new k24(th);
                }
                if (l24.a(k24Var) != null) {
                    k24Var = l(createScaledBitmap, b33.W(f2));
                }
                l = (Bitmap) k24Var;
            }
            arrayList.add(new z8(l));
        }
        int max = (int) (((Math.max(1, (int) ((((int) (j & 4294967295L)) * 32) / Math.max(1, (int) (j >> 32)))) & 4294967295L) | 137438953472L) & 4294967295L);
        Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(createScaledBitmap, 32, max, true);
        createScaledBitmap2.getClass();
        int i = 32 * max;
        int[] iArr = new int[i];
        createScaledBitmap2.getPixels(iArr, 0, 32, 0, 0, 32, max);
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            float O = kp0.O((i3 >> 16) & 255);
            fArr[i2] = (kp0.O(i3 & 255) * 0.0722f) + (kp0.O((i3 >> 8) & 255) * 0.7152f) + (O * 0.2126f);
        }
        return new lb5(arrayList, j, new d13(32, max, fArr), null);
    }

    public static lb5 g(Bitmap bitmap, float f, boolean z2) {
        return f(bitmap, f, (bitmap.getHeight() & 4294967295L) | (bitmap.getWidth() << 32), z2);
    }

    public static Bitmap l(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        int i3 = height;
        bitmap.getPixels(iArr, 0, width, 0, 0, width, i3);
        if (i >= 1 && width >= 1 && i3 >= 1) {
            int[] iArr2 = new int[i2];
            d(iArr, iArr2, i3, width, width, 1, i);
            iArr = iArr;
            i3 = i3;
            d(iArr2, iArr, width, i3, 1, width, i);
            width = width;
        }
        Bitmap createBitmap = Bitmap.createBitmap(iArr, width, i3, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        return createBitmap;
    }

    public static Bitmap m(Bitmap bitmap, float f) {
        RenderEffect createBlurEffect;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        ImageReader newInstance = ImageReader.newInstance(width, height, 1, 1, 515L);
        newInstance.getClass();
        RenderNode renderNode = new RenderNode("glass-pre-blur");
        HardwareRenderer hardwareRenderer = new HardwareRenderer();
        try {
            renderNode.setPosition(0, 0, width, height);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            createBlurEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP);
            renderNode.setRenderEffect(createBlurEffect);
            RecordingCanvas beginRecording = renderNode.beginRecording();
            beginRecording.getClass();
            beginRecording.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            renderNode.endRecording();
            hardwareRenderer.setSurface(newInstance.getSurface());
            hardwareRenderer.setContentRoot(renderNode);
            hardwareRenderer.createRenderRequest().setWaitForPresent(true).syncAndDraw();
            Image acquireNextImage = newInstance.acquireNextImage();
            if (acquireNextImage == null) {
                throw new IllegalStateException("the pre-blur render produced no frame");
            }
            try {
                Image.Plane plane = acquireNextImage.getPlanes()[0];
                int rowStride = plane.getRowStride() / plane.getPixelStride();
                Bitmap createBitmap = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                createBitmap.getClass();
                createBitmap.copyPixelsFromBuffer(plane.getBuffer());
                if (rowStride != width) {
                    createBitmap = Bitmap.createBitmap(createBitmap, 0, 0, width, height);
                    createBitmap.getClass();
                }
                b33.u(acquireNextImage, null);
                hardwareRenderer.destroy();
                renderNode.discardDisplayList();
                newInstance.close();
                return createBitmap;
            } finally {
            }
        } catch (Throwable th) {
            hardwareRenderer.destroy();
            renderNode.discardDisplayList();
            newInstance.close();
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02b2, code lost:
    
        if (r7.isEmpty() == false) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x023c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList n(java.util.LinkedHashMap r26, java.lang.String r27, long r28) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c53.n(java.util.LinkedHashMap, java.lang.String, long):java.util.ArrayList");
    }

    public static List o(gz1 gz1Var, String str, long j, int i, p40 p40Var) {
        hz1 hz1Var = new hz1(gz1Var.getId(), str, j, i, "app", null, null, null, null, null, gz1Var.a().a, gz1Var.a().b, null, null, null, p40Var != null ? Integer.valueOf(p40Var.a) : null, p40Var != null ? Integer.valueOf(p40Var.b) : null);
        if (gz1Var instanceof tk) {
            uk ukVar = ((tk) gz1Var).b;
            return w70.Q(hz1.a(hz1Var, null, ukVar.a, ukVar.b, Long.valueOf(ukVar.c), null, null, null, null, null, 130847));
        }
        if (gz1Var instanceof m61) {
            return w70.Q(hz1.a(hz1Var, "feature", null, null, null, null, ((m61) gz1Var).c().name(), null, null, null, 130543));
        }
        if (gz1Var instanceof wg4) {
            wg4 wg4Var = (wg4) gz1Var;
            xg4 xg4Var = wg4Var.b;
            return w70.Q(hz1.a(hz1Var, "shortcut", xg4Var.b(), null, Long.valueOf(xg4Var.c()), xg4Var.a(), wg4Var.c, null, null, null, 130127));
        }
        if (gz1Var instanceof jc5) {
            jc5 jc5Var = (jc5) gz1Var;
            fd5 fd5Var = jc5Var.c;
            String b = fd5Var.b();
            String a = fd5Var.a();
            Long valueOf = Long.valueOf(fd5Var.c());
            Integer valueOf2 = Integer.valueOf(jc5Var.b);
            dc5 dc5Var = jc5Var.e;
            return w70.Q(hz1.a(hz1Var, "widget", b, a, valueOf, null, null, valueOf2, null, dc5Var != null ? dc5Var.name() : null, 110351));
        }
        if (gz1Var instanceof tq1) {
            tq1 tq1Var = (tq1) gz1Var;
            String name = tq1Var.b.name();
            String str2 = tq1Var.d;
            dc5 dc5Var2 = tq1Var.e;
            return w70.Q(hz1.a(hz1Var, "glassWidget", null, null, null, null, name, null, str2, dc5Var2 != null ? dc5Var2.name() : null, 105967));
        }
        int i2 = 0;
        if (gz1Var instanceof pd5) {
            pd5 pd5Var = (pd5) gz1Var;
            String valueOf3 = String.valueOf(pd5Var.d);
            dc5 dc5Var3 = pd5Var.e;
            List Q = w70.Q(hz1.a(hz1Var, "stack", null, null, null, null, null, null, valueOf3, dc5Var3 != null ? dc5Var3.name() : null, 106479));
            List list = pd5Var.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    w70.g0();
                    throw null;
                }
                a80.k0(arrayList, o((qm4) obj, "stack", pd5Var.a, i2, null));
                i2 = i3;
            }
            return v70.F0(Q, arrayList);
        }
        if (!(gz1Var instanceof id1)) {
            kp.r();
            return null;
        }
        id1 id1Var = (id1) gz1Var;
        List Q2 = w70.Q(hz1.a(hz1Var, "folder", null, null, null, null, id1Var.b, null, null, null, 130543));
        List list2 = id1Var.c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                w70.g0();
                throw null;
            }
            a80.k0(arrayList2, o((ne2) obj2, "folder", id1Var.a, i2, null));
            i2 = i4;
        }
        return v70.F0(Q2, arrayList2);
    }

    public static long q(long j) {
        return (Math.max(1, ((int) (j & 4294967295L)) / 4) & 4294967295L) | (Math.max(1, ((int) (j >> 32)) / 4) << 32);
    }

    @Override // defpackage.lj4
    public boolean a(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.mp, defpackage.pp
    public float b() {
        return 0.0f;
    }

    @Override // defpackage.sg4
    public ha1 c(up4 up4Var) {
        return new zm(qg4.o, (byte) 2);
    }

    @Override // defpackage.be0
    public long e(long j, long j2) {
        if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            long floatToRawIntBits = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
            int i = t64.a;
            return floatToRawIntBits;
        }
        float m = or4.m(j, j2);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(m) << 32) | (Float.floatToRawIntBits(m) & 4294967295L);
        int i2 = t64.a;
        return floatToRawIntBits2;
    }

    @Override // defpackage.mp
    public void i(tu0 tu0Var, int i, int[] iArr, pk2 pk2Var, int[] iArr2) {
        if (pk2Var == pk2.o) {
            x92.N(i, iArr, iArr2, false);
        } else {
            x92.N(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.pp
    public void k(tu0 tu0Var, int i, int[] iArr, int[] iArr2) {
        x92.N(i, iArr, iArr2, false);
    }

    @Override // defpackage.vi4
    public int p(int i, int i2, int i3, int i4) {
        return 0;
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        switch (this.o) {
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new a53();
            case 9:
                s60 s60Var = new s60();
                ReferenceQueue referenceQueue = s60Var.a;
                Set set = s60Var.b;
                set.add(new z26(s60Var, referenceQueue, set));
                Thread thread = new Thread(new m30((Object) referenceQueue, (Object) set, (byte) 8), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return s60Var;
            default:
                return new l04(shVar.d(za6.class));
        }
    }

    public String toString() {
        switch (this.o) {
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return "NeverEqualPolicy";
            case 6:
                return "Start";
            case w17.c /* 12 */:
                return "Arrangement#SpaceEvenly";
            case 14:
                return "CompositionErrorContext";
            case 21:
                return "SharingStarted.Eagerly";
            case 23:
                int hashCode = hashCode();
                or4.i(16);
                String num = Integer.toString(hashCode, 16);
                num.getClass();
                return ru3.p("CreationExtras.Key@", num, "<", fz3.a(Application.class).c(), ">");
            default:
                return super.toString();
        }
    }

    @Override // defpackage.cw3
    public void j(int i, Object obj) {
    }

    @Override // defpackage.cw3
    public void h() {
    }
}
