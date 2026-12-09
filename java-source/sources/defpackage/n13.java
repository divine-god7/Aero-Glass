package defpackage;

import android.R;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class n13 implements td3, ca1, rr5 {
    public static final rh1 p = new rh1(1);
    public Object o;

    public n13(byte b) {
        e43 e43Var;
        switch (b) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this.o = new AtomicInteger(0);
                break;
            case 9:
                this.o = new m03();
                break;
            case 11:
                this.o = ux5.x(Boolean.FALSE);
                break;
            default:
                rw3 rw3Var = rw3.c;
                try {
                    e43Var = (e43) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    e43Var = p;
                }
                e43[] e43VarArr = {rh1.b, e43Var};
                m13 m13Var = new m13();
                m13Var.a = e43VarArr;
                Charset charset = k92.a;
                this.o = m13Var;
                break;
        }
    }

    public static d13 m(File file) {
        DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file), 8192));
        try {
            if (dataInputStream.readInt() != 1280658753) {
                throw new IOException(file + " is not a luminance map");
            }
            int readInt = dataInputStream.readInt();
            int readInt2 = dataInputStream.readInt();
            if (1 > readInt || readInt >= 4097 || 1 > readInt2 || readInt2 >= 4097) {
                throw new IOException(file + " has an invalid size");
            }
            int i = readInt * readInt2;
            float[] fArr = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr[i2] = dataInputStream.readFloat();
            }
            d13 d13Var = new d13(readInt, readInt2, fArr);
            dataInputStream.close();
            return d13Var;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kp0.w(dataInputStream, th);
                throw th2;
            }
        }
    }

    public static void q(File file, d13 d13Var) {
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file), 8192));
        try {
            dataOutputStream.writeInt(1280658753);
            dataOutputStream.writeInt(d13Var.a);
            dataOutputStream.writeInt(d13Var.b);
            float[] fArr = d13Var.c;
            for (float f : Arrays.copyOf(fArr, fArr.length)) {
                dataOutputStream.writeFloat(f);
            }
            dataOutputStream.close();
        } finally {
        }
    }

    public static String u(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return ru3.o(str, " : ", str2);
    }

    @Override // defpackage.ca1
    public long a(float f) {
        w91 w91Var = (w91) this.o;
        float[] fArr = n8.a;
        return ((long) (Math.exp(n8.a(f, w91Var.a * w91Var.b) / (x91.a - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // defpackage.ca1
    public float b() {
        return 0.0f;
    }

    @Override // defpackage.ca1
    public float c(float f, float f2) {
        w91 w91Var = (w91) this.o;
        float[] fArr = n8.a;
        double a = n8.a(f2, w91Var.a * w91Var.b);
        double d = x91.a;
        return (Math.signum(f2) * ((float) (Math.exp((d / (d - 1.0d)) * a) * r0 * r9))) + f;
    }

    @Override // defpackage.ca1
    public float d(float f, long j) {
        return ((w91) this.o).a(f).b(j / 1000000);
    }

    @Override // defpackage.ca1
    public float e(float f, float f2, long j) {
        return ((w91) this.o).a(f2).a(j / 1000000) + f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(defpackage.d50 r5, defpackage.pe0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.mc3
            if (r0 == 0) goto L13
            r0 = r6
            mc3 r0 = (defpackage.mc3) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            mc3 r0 = new mc3
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 == r2) goto L27
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return
        L27:
            defpackage.u42.R(r6)
            defpackage.kp.o()
            return
        L2e:
            defpackage.u42.R(r6)
            java.lang.Object r4 = r4.o
            kn4 r4 = (defpackage.kn4) r4
            r0.t = r2
            r4.b(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n13.f(d50, pe0):void");
    }

    public File g(nw4 nw4Var) {
        File file = new File((File) this.o, nw4Var.a);
        StringBuilder sb = new StringBuilder();
        long j = nw4Var.b;
        sb.append((int) (j >> 32));
        sb.append('x');
        sb.append((int) (j & 4294967295L));
        sb.append("-d");
        sb.append(b33.W(nw4Var.c * 1000.0f));
        sb.append("-b");
        return new File(file, ru3.q(sb, v70.A0(ui1.a, "_", null, null, new n64((byte) 28), 30), "-s4-v1"));
    }

    @Override // defpackage.td3
    public void h(Object obj) {
        ((x30) this.o).h(obj);
    }

    public hn4 i() {
        w21 a = w21.a();
        if (a.c() == 1) {
            return new l52(true);
        }
        tm3 x = ux5.x(Boolean.FALSE);
        a.h(new zp0(x, this));
        return x;
    }

    public void j() {
        View view = (View) this.o;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public h77 k(q72 q72Var, n6 n6Var) {
        long c;
        boolean a;
        long I;
        m03 m03Var = (m03) this.o;
        m03 m03Var2 = new m03(((ArrayList) q72Var.m()).size());
        List m = q72Var.m();
        int size = m.size();
        for (int i = 0; i < size; i++) {
            zs3 zs3Var = (zs3) ((ArrayList) m).get(i);
            ys3 ys3Var = (ys3) m03Var.a(zs3Var.c());
            if (ys3Var == null) {
                a = false;
                c = zs3Var.l();
                I = zs3Var.f();
            } else {
                c = ys3Var.c();
                a = ys3Var.a();
                I = n6Var.I(ys3Var.b());
            }
            m03Var2.c(zs3Var.c(), new xs3(zs3Var.c(), zs3Var.l(), zs3Var.f(), zs3Var.a(), zs3Var.h(), c, I, a, zs3Var.k(), zs3Var.b(), zs3Var.j(), zs3Var.i(), zs3Var.e(), zs3Var.d(), 0));
            if (zs3Var.a()) {
                m03Var.c(zs3Var.c(), new ys3(zs3Var.l(), zs3Var.g(), zs3Var.a()));
            } else {
                m03Var.d(zs3Var.c());
            }
        }
        return new h77(m03Var2, q72Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0055, code lost:
    
        if (r0 == r8) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l(defpackage.pe0 r22) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n13.l(pe0):java.lang.Object");
    }

    public Object n(v40 v40Var, zf1 zf1Var) {
        oh4 oh4Var;
        pb4 pb4Var;
        if (((bn2) this.o) == null) {
            cu3.b("Called runAndWatch on a manager that has been disposed of");
        }
        bn2 bn2Var = (bn2) this.o;
        if ((bn2Var instanceof oh4) && (pb4Var = (oh4Var = (oh4) bn2Var).f) != null && !pb4Var.equals(v40Var)) {
            f73 f73Var = new f73();
            pb4 pb4Var2 = oh4Var.f;
            if (pb4Var2 == null) {
                cu3.b("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
            }
            r83 r83Var = oh4Var.d;
            if (r83Var == null) {
                Object obj = oh4Var.b;
                obj.getClass();
                f73Var.q(pb4Var2, obj);
            } else {
                Object[] objArr = r83Var.b;
                long[] jArr = r83Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    f73Var.q(pb4Var2, objArr[(i << 3) + i3]);
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
            }
            f73Var.b();
            oh4Var.d();
            this.o = f73Var;
        }
        bn2 bn2Var2 = (bn2) this.o;
        bn2Var2.getClass();
        xi4 u = ej4.h().u(bn2Var2.m(v40Var));
        bn2Var2.a(v40Var);
        try {
            xi4 j2 = u.j();
            try {
                Object a = zf1Var.a();
                u.c();
                bn2Var2.b();
                return a;
            } finally {
                xi4.q(j2);
            }
        } catch (Throwable th) {
            u.c();
            throw th;
        }
    }

    public void o() {
        View view;
        View view2 = (View) this.o;
        if (view2 == null) {
            return;
        }
        if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
            view2.requestFocus();
            view = view2;
        } else {
            view = view2.getRootView().findFocus();
        }
        if (view == null) {
            view = view2.getRootView().findViewById(R.id.content);
        }
        if (view == null || !view.hasWindowFocus()) {
            return;
        }
        view.post(new pc(view, (byte) 7));
    }

    public void p(nw4 nw4Var, lb5 lb5Var) {
        File g = g(nw4Var);
        File file = new File(g.getParentFile(), g.getName() + ".tmp" + System.nanoTime());
        try {
            if (!file.mkdirs()) {
                throw new IllegalStateException(("could not create " + file).toString());
            }
            int i = 0;
            for (Object obj : lb5Var.a) {
                int i2 = i + 1;
                if (i < 0) {
                    w70.g0();
                    throw null;
                }
                z8 z8Var = (z8) obj;
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(file, "level" + i + ".png")), 8192);
                try {
                    if (!u42.h(z8Var).compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream)) {
                        throw new IOException("could not encode blur level " + i);
                    }
                    bufferedOutputStream.close();
                    i = i2;
                } finally {
                }
            }
            q(new File(file, "luminance.bin"), lb5Var.c);
            a81.O(g);
            if (file.renameTo(g)) {
                return;
            }
            throw new IOException("could not move textures into " + g);
        } finally {
            a81.O(file);
        }
    }

    public void r(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            Log.d("PlayCore", u((String) this.o, str, objArr));
        }
    }

    public void s(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", u((String) this.o, str, objArr), remoteException);
        }
    }

    public void t(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", u((String) this.o, str, objArr));
        }
    }

    @Override // defpackage.rr5
    public Object zza() {
        return new a06(((o8) ((m04) this.o).p).a);
    }

    public n13(String str) {
        this.o = ru3.n("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
    }

    public n13(tu0 tu0Var) {
        this.o = new w91(rk4.a, tu0Var);
    }

    public /* synthetic */ n13(Object obj) {
        this.o = obj;
    }

    public n13(on0 on0Var, ln0 ln0Var) {
        this.o = on0Var;
    }
}
