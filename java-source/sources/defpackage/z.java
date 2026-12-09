package defpackage;

import android.graphics.Typeface;
import android.os.Trace;
import java.nio.MappedByteBuffer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class z implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ z(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    private final void a() {
        xf1 xf1Var = (xf1) this.p;
        synchronized (xf1Var.c) {
            xf1Var.e = false;
            if (xf1Var.d == 0 && !xf1Var.f) {
                xf1Var.b.a();
                xf1Var.a();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr;
        int[] iArr2;
        int i = 0;
        switch (this.o) {
            case u42.s /* 0 */:
                ((a0) this.p).b();
                return;
            case 1:
                u6 u6Var = (u6) this.p;
                Trace.beginSection("Compose:semantics:measureAndLayout");
                try {
                    u6Var.r.u(true);
                    Trace.endSection();
                    Trace.beginSection("Compose:semantics:checkForSemanticsChanges");
                    try {
                        u6Var.g();
                        Trace.endSection();
                        u6Var.W = false;
                        return;
                    } finally {
                    }
                } finally {
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                k7 k7Var = (k7) this.p;
                boolean d = k7Var.d();
                n6 n6Var = k7Var.o;
                if (d) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        n6Var.u(true);
                        s73 s73Var = k7Var.x;
                        int[] iArr3 = s73Var.b;
                        long[] jArr = s73Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    int i4 = i;
                                    while (i4 < i3) {
                                        if ((255 & j) < 128) {
                                            int i5 = iArr3[(i2 << 3) + i4];
                                            if (!k7Var.c().a(i5)) {
                                                iArr2 = iArr3;
                                                k7Var.r.add(new rd0(i5, k7Var.w, sd0.p, null));
                                                k7Var.u.c(t45.a);
                                                j >>= 8;
                                                i4++;
                                                iArr3 = iArr2;
                                            }
                                        }
                                        iArr2 = iArr3;
                                        j >>= 8;
                                        i4++;
                                        iArr3 = iArr2;
                                    }
                                    iArr = iArr3;
                                    if (i3 == 8) {
                                    }
                                } else {
                                    iArr = iArr3;
                                }
                                if (i2 != length) {
                                    i2++;
                                    iArr3 = iArr;
                                    i = 0;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        k7Var.h(n6Var.getSemanticsOwner().a(), k7Var.y);
                        Trace.endSection();
                        k7Var.b(k7Var.c());
                        k7Var.m();
                        k7Var.z = false;
                        return;
                    } catch (Throwable th) {
                        throw th;
                    } finally {
                    }
                }
                return;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ke keVar = (ke) this.p;
                try {
                    boolean z = keVar.k;
                    ex3 ex3Var = keVar.a;
                    if (z) {
                        boolean z2 = i22.p;
                        if (!m07.a()) {
                            gn6.c(new je(ex3Var));
                            return;
                        }
                    }
                    ex3Var.startListening();
                    return;
                } catch (RuntimeException e) {
                    if (!gn6.b(e)) {
                        throw e;
                    }
                    return;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ha0 ha0Var = (ha0) this.p;
                Runnable runnable = ha0Var.p;
                if (runnable != null) {
                    runnable.run();
                    ha0Var.p = null;
                    return;
                }
                return;
            case 5:
                zd1 zd1Var = (zd1) this.p;
                synchronized (zd1Var.c) {
                    try {
                        if (zd1Var.g == null) {
                            return;
                        }
                        try {
                            te1 c = zd1Var.c();
                            int i6 = c.f;
                            if (i6 == 2) {
                                synchronized (zd1Var.c) {
                                }
                            }
                            if (i6 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i6 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Typeface a = s35.a(zd1Var.a, new te1[]{c}, 0);
                                MappedByteBuffer e2 = tn4.e(zd1Var.a, c.a);
                                if (e2 == null || a == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                y8 y8Var = new y8(a, x92.P(e2));
                                Trace.endSection();
                                synchronized (zd1Var.c) {
                                    try {
                                        fv6 fv6Var = zd1Var.g;
                                        if (fv6Var != null) {
                                            fv6Var.b(y8Var);
                                        }
                                    } finally {
                                    }
                                }
                                zd1Var.b();
                                return;
                            } catch (Throwable th2) {
                                throw th2;
                            } finally {
                            }
                        } catch (Throwable th3) {
                            synchronized (zd1Var.c) {
                                try {
                                    fv6 fv6Var2 = zd1Var.g;
                                    if (fv6Var2 != null) {
                                        fv6Var2.a(th3);
                                    }
                                    zd1Var.b();
                                    return;
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
            case 6:
                a();
                return;
            default:
                tv3 tv3Var = (tv3) this.p;
                er2 er2Var = tv3Var.t;
                if (tv3Var.p == 0) {
                    tv3Var.q = true;
                    er2Var.d(qq2.ON_PAUSE);
                }
                if (tv3Var.o == 0 && tv3Var.q) {
                    er2Var.d(qq2.ON_STOP);
                    tv3Var.r = true;
                    return;
                }
                return;
        }
    }
}
