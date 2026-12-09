package defpackage;

import android.view.MotionEvent;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class h77 {
    public static final h77 e;
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    static {
        Object obj = null;
        e = new h77(true, obj, obj, (byte) 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h77(q71 q71Var, int i) {
        this.a = (byte) 5;
        this.d = new jq6();
        this.c = q71Var;
        y57.x();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h77 i(String str) {
        return new h77(false, str, null, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h77 j(String str, Exception exc) {
        return new h77(false, str, exc, 0 == true ? 1 : 0);
    }

    public boolean a(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((q72) this.d).p;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (e44.z(((zs3) obj).a, j)) {
                break;
            }
            i++;
        }
        zs3 zs3Var = (zs3) obj;
        if (zs3Var != null) {
            return zs3Var.h;
        }
        return false;
    }

    public m03 b() {
        return (m03) this.c;
    }

    public pk0 c() {
        eh1 eh1Var = (eh1) this.d;
        int i = eh1Var.b;
        int i2 = eh1Var.c;
        return i < i2 ? pk0.p : i > i2 ? pk0.o : pk0.q;
    }

    public MotionEvent d() {
        return (MotionEvent) ((q72) this.d).q;
    }

    public boolean e() {
        return this.b;
    }

    public void f() {
        if (this.b) {
            ((tu4) this.d).n((aw4) this.c);
        }
    }

    public long g(bv4 bv4Var, long j, boolean z, g24 g24Var) {
        tu4 tu4Var = (tu4) this.d;
        long v = tu4Var.v(bv4Var, j, z, false, g24Var, false, null);
        if (!aw4.a(v, (aw4) this.c)) {
            this.b = false;
        }
        tu4Var.r(aw4.c(v) ? nu1.q : nu1.p);
        return v;
    }

    public String h() {
        return (String) this.c;
    }

    public byte[] k() {
        z06 z06Var;
        ec3 ec3Var;
        t57 t57Var = t57.E;
        q71 q71Var = (q71) this.c;
        ((jq6) this.d).h = false;
        jq6 jq6Var = (jq6) this.d;
        jq6Var.f = Boolean.FALSE;
        q71Var.a = new a47(jq6Var);
        try {
            y57.x();
            ux6 ux6Var = new ux6(q71Var);
            lx5 lx5Var = new lx5((byte) 2);
            t57Var.e(lx5Var);
            HashMap hashMap = new HashMap((HashMap) lx5Var.p);
            HashMap hashMap2 = new HashMap((HashMap) lx5Var.q);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                z06Var = new z06(byteArrayOutputStream, hashMap, hashMap2);
                ec3Var = (ec3) hashMap.get(ux6.class);
            } catch (IOException unused) {
            }
            if (ec3Var == null) {
                throw new c41("No encoder for ".concat(String.valueOf(ux6.class)));
            }
            ec3Var.a(ux6Var, z06Var);
            return byteArrayOutputStream.toByteArray();
        } catch (UnsupportedEncodingException e2) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
        }
    }

    public String toString() {
        switch (this.a) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return "SingleSelectionLayout(isStartHandle=" + this.b + ", crossed=" + c() + ", info=\n\t" + ((eh1) this.d) + ")";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h77(boolean z, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }

    public h77(m03 m03Var, q72 q72Var) {
        this.a = (byte) 1;
        this.c = m03Var;
        this.d = q72Var;
    }

    public h77(b95 b95Var, boolean z, Float f) {
        this.a = (byte) 4;
        this.c = b95Var;
        this.b = z;
        this.d = f;
    }

    public h77(tu4 tu4Var) {
        this.a = (byte) 3;
        this.d = tu4Var;
        this.b = true;
    }
}
