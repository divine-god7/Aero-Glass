package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class c92 {
    public int a;
    public Object b;

    public c92() {
        this.b = new int[10];
    }

    public static void a(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = x92.p(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    public void b(kf1 kf1Var, int i, int i2) {
        ((f33) this.b).q(new gq4(kf1Var), i, i2);
    }

    public int c(int i) {
        int i2 = this.a - 1;
        return i2 >= 0 ? ((int[]) this.b)[i2] : i;
    }

    public int d() {
        int[] iArr = (int[]) this.b;
        int i = this.a - 1;
        this.a = i;
        return iArr[i];
    }

    public void e(int i) {
        int[] iArr = (int[]) this.b;
        if (this.a >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            this.b = iArr;
        }
        int i2 = this.a;
        this.a = i2 + 1;
        iArr[i2] = i;
    }

    public c92(f33 f33Var, int i) {
        this.b = f33Var;
        this.a = i;
    }
}
