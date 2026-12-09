package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.graphics.Bitmap;
import android.view.textclassifier.TextClassification;
import com.siddastic.launcher.pin.PinShortcutActivity;
import com.siddastic.launcher.pin.PinWidgetActivity;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qq3 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ qq3(uv4 uv4Var, qg qgVar, od odVar) {
        this.o = (byte) 13;
        this.p = qgVar;
        this.q = odVar;
    }

    @Override // defpackage.zf1
    public final Object a() {
        LauncherApps.PinItemRequest x;
        long j;
        long j2;
        rv4 d;
        vp2 vp2Var;
        rg rgVar;
        float floatValue;
        ne0 ne0Var = null;
        switch (this.o) {
            case u42.s /* 0 */:
                PinShortcutActivity pinShortcutActivity = (PinShortcutActivity) this.p;
                yq3 yq3Var = (yq3) this.q;
                int i = PinShortcutActivity.O;
                ki0 ki0Var = pinShortcutActivity.M;
                if (ki0Var == null) {
                    x92.g0("requests");
                    throw null;
                }
                Intent intent = pinShortcutActivity.getIntent();
                intent.getClass();
                try {
                    x = ki0Var.x(intent);
                } catch (IllegalStateException unused) {
                }
                if (x != null) {
                    if (x.accept()) {
                        kp0.M(n63.w(pinShortcutActivity), null, new gy1((Object) pinShortcutActivity, (Object) yq3Var, ne0Var, (byte) 21), 3);
                        return t45.a;
                    }
                }
                pinShortcutActivity.finish();
                return t45.a;
            case 1:
                PinWidgetActivity pinWidgetActivity = (PinWidgetActivity) this.p;
                ic5 ic5Var = (ic5) this.q;
                f44 f44Var = pinWidgetActivity.R;
                if (f44Var == null) {
                    x92.g0("adder");
                    throw null;
                }
                if (((cc5) f44Var.q) == null) {
                    ld5 ld5Var = ic5Var.c;
                    q12 q12Var = pinWidgetActivity.Q;
                    if (q12Var == null) {
                        x92.g0("viewport");
                        throw null;
                    }
                    r40 r40Var = q12Var.b;
                    y02 y02Var = pinWidgetActivity.N;
                    if (y02Var == null) {
                        x92.g0("home");
                        throw null;
                    }
                    jk4 jk4Var = eo6.c(ld5Var, r40Var, (cu1) y02Var.q.o.getValue()).a;
                    f44 f44Var2 = pinWidgetActivity.R;
                    if (f44Var2 == null) {
                        x92.g0("adder");
                        throw null;
                    }
                    q12 q12Var2 = pinWidgetActivity.Q;
                    if (q12Var2 == null) {
                        x92.g0("viewport");
                        throw null;
                    }
                    pinWidgetActivity.o(f44Var2.h(ic5Var, jk4Var, q12Var2.a, null));
                }
                return t45.a;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ux5.q((Context) this.p, ((hu3) this.q).a.concat(".preferences_pb"));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                iz3 iz3Var = (iz3) this.p;
                String str = (String) this.q;
                Matcher matcher = iz3Var.o.matcher(str);
                matcher.getClass();
                return n16.a(matcher, str);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((bg1) this.p).k((wd4) this.q);
                return t45.a;
            case 5:
                ((bg1) this.p).k((af1) this.q);
                return t45.a;
            case 6:
                ((bg1) ((nu) this.p).i).k(((l61) this.q).a);
                return t45.a;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((bg1) ((nu) this.p).d).k((ze1) this.q);
                return t45.a;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((bg1) ((nu) this.p).c).k((xd4) this.q);
                return t45.a;
            case 9:
                ((bg1) ((nu) this.p).g).k((String) this.q);
                return t45.a;
            case 10:
                Context context = (Context) this.p;
                TextClassification textClassification = (TextClassification) this.q;
                String text = textClassification.getText();
                mh6.b(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                return t45.a;
            case 11:
                kp0.M((ai0) this.p, null, new ej(this.q, ne0Var, (byte) 19), 1);
                return t45.a;
            case w17.c /* 12 */:
                tu4 tu4Var = (tu4) this.p;
                long j3 = ((b92) ((w83) this.q).getValue()).a;
                qc3 g = tu4Var.g();
                long j4 = 9205357640488583168L;
                if (g != null) {
                    long j5 = g.a;
                    rg k = tu4Var.k();
                    if (k != null && k.p.length() != 0) {
                        lu1 lu1Var = (lu1) tu4Var.q.getValue();
                        int i2 = lu1Var == null ? -1 : vu4.a[lu1Var.ordinal()];
                        if (i2 != -1) {
                            if (i2 == 1 || i2 == 2) {
                                j = 4294967295L;
                                long j6 = tu4Var.l().b;
                                int i3 = aw4.c;
                                j2 = j6 >> 32;
                            } else {
                                if (i2 != 3) {
                                    g24.c();
                                    return null;
                                }
                                j = 4294967295L;
                                long j7 = tu4Var.l().b;
                                int i4 = aw4.c;
                                j2 = j7 & 4294967295L;
                            }
                            int i5 = (int) j2;
                            vp2 vp2Var2 = tu4Var.d;
                            if (vp2Var2 != null && (d = vp2Var2.d()) != null && (vp2Var = tu4Var.d) != null && (rgVar = vp2Var.a.a) != null) {
                                tu4Var.b.a(i5);
                                int y = b33.y(i5, 0, rgVar.p.length());
                                float intBitsToFloat = Float.intBitsToFloat((int) (d.d(j5) >> 32));
                                qv4 qv4Var = d.a;
                                r63 r63Var = qv4Var.b;
                                int d2 = r63Var.d(y);
                                float f = qv4Var.f(d2);
                                float g2 = qv4Var.g(d2);
                                float x2 = b33.x(intBitsToFloat, Math.min(f, g2), Math.max(f, g2));
                                if (b92.a(j3, 0L) || Math.abs(intBitsToFloat - x2) <= ((int) (j3 >> 32)) / 2) {
                                    float f2 = r63Var.f(d2);
                                    j4 = (Float.floatToRawIntBits(x2) << 32) | (Float.floatToRawIntBits(((r63Var.b(d2) - f2) / 2.0f) + f2) & j);
                                }
                            }
                        }
                    }
                }
                return new qc3(j4);
            case 13:
                qg qgVar = (qg) this.p;
                od odVar = (od) this.q;
                hs2 hs2Var = (hs2) qgVar.a;
                if (hs2Var instanceof gs2) {
                    try {
                        odVar.a(((gs2) hs2Var).a);
                    } catch (IllegalArgumentException unused2) {
                    }
                }
                return t45.a;
            case 14:
                ((bg1) this.p).k((l40) this.q);
                return t45.a;
            case ho4.e /* 15 */:
                ((bg1) this.p).k((vy4) this.q);
                return t45.a;
            case 16:
                s85 s85Var = (s85) this.p;
                h77 h77Var = (h77) this.q;
                Float f3 = (Float) h77Var.d;
                uj4 uj4Var = s85Var.e;
                b95 b95Var = (b95) h77Var.c;
                boolean z = h77Var.b;
                LinkedHashSet linkedHashSet = s85Var.m;
                if (z) {
                    linkedHashSet.add(b95Var);
                    if (f3 != null) {
                        uj4Var.put(b95Var, Float.valueOf(f3.floatValue()));
                    }
                } else if (linkedHashSet.remove(b95Var) && f3 != null) {
                    uj4Var.put(b95Var, Float.valueOf(f3.floatValue()));
                }
                return t45.a;
            case 17:
                ((bg1) this.p).k((ra5) this.q);
                return t45.a;
            case 18:
                ((bg1) this.p).k((d20) this.q);
                return t45.a;
            case 19:
                la5 la5Var = (la5) this.p;
                kb5 kb5Var = (kb5) this.q;
                vj3 A = la5Var.a.A();
                if (A == null) {
                    return new ma5(z95.r);
                }
                if (!la5Var.c.q()) {
                    return new ma5(z95.o);
                }
                try {
                    Bitmap i6 = la5Var.i(A);
                    try {
                        String str2 = A.a;
                        bb5 bb5Var = A.b;
                        if (kb5Var == kb5.r) {
                            kb5Var = kb5.p;
                        }
                        return la5Var.h(str2, bb5Var, i6, kb5Var);
                    } finally {
                        i6.recycle();
                    }
                } catch (IOException unused3) {
                    return new ma5(z95.q);
                }
            case 20:
                return Integer.valueOf(((pm3) this.p).h() < 1.0f ? ((tl3) this.q).o() : -1);
            case 21:
                b32 b32Var = (b32) this.p;
                String str3 = (String) this.q;
                if (b32Var != null) {
                    b32Var.a(str3, false);
                }
                return t45.a;
            case 22:
                re reVar = (re) this.p;
                zf1 zf1Var = (zf1) ((w83) this.q).getValue();
                if (zf1Var != null) {
                    float floatValue2 = ((Number) reVar.d()).floatValue();
                    float floatValue3 = ((Number) zf1Var.a()).floatValue();
                    t11 t11Var = ng3.a;
                    floatValue = Math.min(floatValue2, (float) Math.sqrt(b33.x((floatValue3 - 0.14f) / 0.86f, 0.0f, 1.0f)));
                } else {
                    floatValue = ((Number) reVar.d()).floatValue();
                }
                return Float.valueOf(floatValue);
            case 23:
                ((gd5) this.p).d.k((jk4) this.q);
                return Boolean.TRUE;
            default:
                gd5 gd5Var = (gd5) this.p;
                w83 w83Var = (w83) this.q;
                t11 t11Var2 = fl5.a;
                jk4 jk4Var2 = (jk4) w83Var.getValue();
                if (jk4Var2 != null) {
                    if (jk4Var2.equals(gd5Var.b)) {
                        jk4Var2 = null;
                    }
                    if (jk4Var2 != null) {
                        gd5Var.d.k(jk4Var2);
                    }
                }
                w83Var.setValue(null);
                return t45.a;
        }
    }

    public /* synthetic */ qq3(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }
}
