package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nk6 {
    public static final j61[] k = {hi3.a};
    public static final av6 l = av6.v;
    public final Context d;
    public final sp4 e;
    public final w57 f;
    public final mz6 g;
    public boolean i;
    public e67 j;
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final ij3 a = new ij3();
    public boolean h = true;

    public nk6(w43 w43Var, sp4 sp4Var, w57 w57Var, mz6 mz6Var) {
        o35.u(w43Var, "MlKitContext can not be null");
        this.d = w43Var.b();
        this.e = sp4Var;
        this.f = w57Var;
        this.g = mz6Var;
    }

    public final t67 a(final Executor executor, Callable callable, final tz5 tz5Var) {
        o35.A(this.b.get() > 0);
        if (((t67) tz5Var.p).i()) {
            t67 t67Var = new t67();
            t67Var.o();
            return t67Var;
        }
        final tz5 tz5Var2 = new tz5((byte) 3);
        final ms4 ms4Var = new ms4((tz5) tz5Var2.p);
        this.a.a(new du6(this, tz5Var, tz5Var2, callable, ms4Var), new Executor() { // from class: kt6
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e) {
                    if (((t67) tz5Var.p).i()) {
                        tz5Var2.i();
                    } else {
                        ms4Var.a.n(e);
                    }
                    throw e;
                }
            }
        });
        return ms4Var.a;
    }

    public final synchronized void b() {
        i67 g67Var;
        t67 b;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Context context = this.d;
            j61[] j61VarArr = k;
            byte b2 = 1;
            if (!hi3.a(context, j61VarArr)) {
                if (!this.i) {
                    Context context2 = this.d;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new lx6(j61VarArr, (byte) 0));
                    o35.m("APIs must not be empty.", !arrayList.isEmpty());
                    en5 en5Var = new en5(context2, en5.k, ah.a, gt1.c);
                    jh b3 = jh.b(arrayList, true);
                    if (b3.o.isEmpty()) {
                        b = dh6.h(new p53(0, false));
                    } else {
                        ls4 b4 = ls4.b();
                        b4.a = new j61[]{xh6.a};
                        b4.b = true;
                        b4.c = (short) 27304;
                        b4.d = new cn5(en5Var, b3, b2);
                        b = en5Var.b(0, b4.a());
                    }
                    b.b(av6.E);
                    this.i = true;
                }
                d(nx6.q, elapsedRealtime);
                throw new x43(14, "Waiting for the subject segmentation optional module to be downloaded. Please wait.");
            }
            try {
                e67 e67Var = this.j;
                if (e67Var == null) {
                    IBinder b5 = z11.c(this.d, z11.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                    int i = h67.d;
                    if (b5 == null) {
                        g67Var = null;
                    } else {
                        IInterface queryLocalInterface = b5.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                        g67Var = queryLocalInterface instanceof i67 ? (i67) queryLocalInterface : new g67(b5, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 2);
                    }
                    e67Var = ((g67) g67Var).M(new jc3(this.d), new m67(this.e.a, false, false, false, false));
                    this.j = e67Var;
                }
                try {
                    e67Var.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(e67Var.f);
                    e67Var.K(obtain, 1);
                    d(nx6.p, elapsedRealtime);
                } catch (RemoteException e) {
                    d(nx6.r, elapsedRealtime);
                    throw new x43("Failed to init module subject segmenter", e);
                }
            } catch (Exception e2) {
                d(nx6.t, elapsedRealtime);
                throw new x43("Failed to load subject segmentation module", e2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final qp4 c(p72 p72Var) {
        nk6 nk6Var;
        p72 p72Var2;
        k67 M;
        FloatBuffer floatBuffer;
        synchronized (this) {
            try {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    e67 e67Var = this.j;
                    o35.t(e67Var);
                    z57 z57Var = new z57(-1, p72Var.b, p72Var.c, 0, SystemClock.elapsedRealtime());
                    Bitmap bitmap = p72Var.a;
                    o35.t(bitmap);
                    try {
                        M = e67Var.M(new jc3(bitmap), z57Var);
                        new ArrayList();
                        nk6Var = this;
                        p72Var2 = p72Var;
                    } catch (RemoteException e) {
                        e = e;
                        nk6Var = this;
                        p72Var2 = p72Var;
                    }
                    try {
                        nk6Var.e(nx6.p, elapsedRealtime, this.h, p72Var2, M);
                        nk6Var.h = false;
                        float[] fArr = M.p;
                        if (fArr == null) {
                            floatBuffer = null;
                        } else {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                            floatBuffer = allocate;
                        }
                        qp4 qp4Var = new qp4(floatBuffer);
                        return qp4Var;
                    } catch (RemoteException e2) {
                        e = e2;
                        RemoteException remoteException = e;
                        nk6Var.e(nx6.s, elapsedRealtime, nk6Var.h, p72Var2, null);
                        throw new x43("Failed to run thin subject segmenter.", remoteException);
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
        throw th;
    }

    public final void d(nx6 nx6Var, long j) {
        this.f.b(new c13(this, nx6Var, j), px6.M4);
    }

    public final void e(final nx6 nx6Var, long j, final boolean z, final p72 p72Var, final k67 k67Var) {
        final long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new v57() { // from class: ab6
            @Override // defpackage.v57
            public final h77 zza() {
                nk6 nk6Var = nk6.this;
                long j2 = elapsedRealtime;
                nx6 nx6Var2 = nx6Var;
                boolean z2 = z;
                p72 p72Var2 = p72Var;
                k67 k67Var2 = k67Var;
                sk2 sk2Var = new sk2();
                au6 au6Var = new au6((byte) 1);
                au6Var.p = Long.valueOf(j2 & Long.MAX_VALUE);
                au6Var.q = nx6Var2;
                au6Var.r = Boolean.valueOf(z2);
                sk2Var.b = new rw6(au6Var);
                nk6.l.getClass();
                Bitmap bitmap = p72Var2.a;
                o35.t(bitmap);
                int allocationByteCount = bitmap.getAllocationByteCount();
                lx5 lx5Var = new lx5((byte) 6);
                lx5Var.p = dw6.p;
                lx5Var.q = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
                sk2Var.a = new hw6(lx5Var);
                sk2Var.c = nk6Var.e.a();
                if (k67Var2 != null) {
                    List list = k67Var2.r;
                    yw5 yw5Var = gx5.s;
                    Object[] array = list.toArray();
                    int length = array.length;
                    jm4.g(length, array);
                    sk2Var.e = gx5.i(length, array);
                    List<j67> list2 = k67Var2.o;
                    if (!list2.isEmpty()) {
                        Object[] objArr = new Object[4];
                        int i = 0;
                        for (j67 j67Var : list2) {
                            m40 m40Var = new m40();
                            m40Var.p = Integer.valueOf(j67Var.q & Integer.MAX_VALUE);
                            m40Var.q = Integer.valueOf(j67Var.r & Integer.MAX_VALUE);
                            m40Var.o = Integer.valueOf(j67Var.s & Integer.MAX_VALUE);
                            m40Var.r = Integer.valueOf(j67Var.t & Integer.MAX_VALUE);
                            t37 t37Var = new t37(m40Var);
                            int i2 = i + 1;
                            int length2 = objArr.length;
                            if (length2 < i2) {
                                int i3 = length2 + (length2 >> 1) + 1;
                                if (i3 < i2) {
                                    int highestOneBit = Integer.highestOneBit(i);
                                    i3 = highestOneBit + highestOneBit;
                                }
                                if (i3 < 0) {
                                    i3 = Integer.MAX_VALUE;
                                }
                                objArr = Arrays.copyOf(objArr, i3);
                            }
                            objArr[i] = t37Var;
                            i = i2;
                        }
                        sk2Var.d = gx5.i(i, objArr);
                    }
                }
                q71 q71Var = new q71();
                q71Var.c = fx6.p;
                q71Var.f = new y27(sk2Var);
                return new h77(q71Var, 0);
            }
        }, px6.N4);
        ki0 ki0Var = new ki0((byte) 24, false);
        ki0Var.r = this.e.a();
        ki0Var.p = nx6Var;
        ki0Var.q = Boolean.valueOf(z);
        h56 h56Var = new h56(ki0Var);
        px6 px6Var = px6.p;
        x06.a(1, new ed6(this.f, h56Var, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        mz6 mz6Var = this.g;
        short s = nx6Var.o;
        synchronized (mz6Var) {
            AtomicLong atomicLong = (AtomicLong) mz6Var.q;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() != -1 && elapsedRealtime2 - ((AtomicLong) mz6Var.q).get() <= 1800000) {
                return;
            }
            ((en5) mz6Var.p).d(new qs4(0, Arrays.asList(new p43(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).b(new c15(mz6Var, elapsedRealtime2, (byte) 3));
        }
    }
}
