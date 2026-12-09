package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.Character;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uh {
    public final /* synthetic */ byte a = 1;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public uh(CharSequence charSequence, int i, Locale locale) {
        this.d = charSequence;
        if (charSequence.length() < 0) {
            i72.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            i72.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = Math.max(0, -50);
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new n50(charSequence, i));
    }

    public static Handler d() {
        return new Handler(Looper.getMainLooper());
    }

    public void a(final int i) {
        d().post(new Runnable() { // from class: b24
            @Override // java.lang.Runnable
            public final void run() {
                uh.this.m(i);
            }
        });
    }

    public void b(Typeface typeface) {
        d().post(new h7(this, typeface, (byte) 9));
    }

    public void c(int i) {
        int i2 = this.b;
        int i3 = this.c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder s = ru3.s("Invalid offset: ", i, ". Valid range is [", i2, " , ");
        s.append(i3);
        s.append("]");
        i72.a(s.toString());
    }

    public int e() {
        eh1 eh1Var = (eh1) this.e;
        String str = (String) this.d;
        if (eh1Var == null) {
            return str.length();
        }
        return (eh1Var.b - eh1Var.b()) + (str.length() - (this.c - this.b));
    }

    public boolean f(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!w21.d()) {
                    return false;
                }
                w21 a = w21.a();
                if (a.c() != 1 || a.b(charSequence, i3) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean g(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return ro6.c(Character.codePointBefore((CharSequence) this.d, i));
    }

    public boolean h(int i) {
        c(i);
        if (!((BreakIterator) this.e).isBoundary(i)) {
            return false;
        }
        if (j(i) && j(i - 1) && j(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.d).length() - 1 || !(i(i) || i(i + 1));
    }

    public boolean i(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = i - 1;
        Character.UnicodeBlock of = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (x92.j(of, unicodeBlock) && x92.j(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return x92.j(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && x92.j(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    public boolean j(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!w21.d()) {
                return false;
            }
            w21 a = w21.a();
            if (a.c() != 1 || a.b(charSequence, i) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean k(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        return ro6.c(Character.codePointAt((CharSequence) this.d, i));
    }

    public int l(int i) {
        c(i);
        int following = ((BreakIterator) this.e).following(i);
        return (j(following + (-1)) && j(following) && !i(following)) ? l(following) : following;
    }

    public void n(Typeface typeface) {
        int i = this.b;
        if (i != -1) {
            typeface = zh.a(typeface, i, (this.c & 2) != 0);
        }
        ai aiVar = (ai) this.e;
        WeakReference weakReference = (WeakReference) this.d;
        if (aiVar.m) {
            aiVar.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                int i2 = v75.a;
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                int i3 = aiVar.j;
                if (isAttachedToWindow) {
                    textView.post(new vh(textView, typeface, i3));
                } else {
                    textView.setTypeface(typeface, i3);
                }
            }
        }
    }

    public int o(int i) {
        c(i);
        int preceding = ((BreakIterator) this.e).preceding(i);
        return (j(preceding) && f(preceding) && !i(preceding)) ? o(preceding) : preceding;
    }

    public void p(int i, int i2, String str) {
        if (i > i2) {
            i72.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            i72.a("start must be non-negative, but was " + i);
        }
        eh1 eh1Var = (eh1) this.e;
        if (eh1Var == null) {
            int max = Math.max(255, str.length() + 128);
            char[] cArr = new char[max];
            int min = Math.min(i, 64);
            int min2 = Math.min(((String) this.d).length() - i2, 64);
            String str2 = (String) this.d;
            int i3 = i - min;
            str2.getClass();
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.d;
            int i4 = max - min2;
            int i5 = min2 + i2;
            str3.getClass();
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, min);
            int length = str.length() + min;
            eh1 eh1Var2 = new eh1();
            eh1Var2.b = max;
            eh1Var2.e = cArr;
            eh1Var2.c = length;
            eh1Var2.d = i4;
            this.e = eh1Var2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > eh1Var.b - eh1Var.b()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            p(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > eh1Var.b()) {
            int b = length2 - eh1Var.b();
            int i9 = eh1Var.b;
            do {
                i9 *= 2;
            } while (i9 - eh1Var.b < b);
            char[] cArr2 = new char[i9];
            System.arraycopy((char[]) eh1Var.e, 0, cArr2, 0, eh1Var.c);
            int i10 = eh1Var.b;
            int i11 = eh1Var.d;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            System.arraycopy((char[]) eh1Var.e, i11, cArr2, i13, (i12 + i11) - i11);
            eh1Var.e = cArr2;
            eh1Var.b = i9;
            eh1Var.d = i13;
        }
        int i14 = eh1Var.c;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) eh1Var.e;
            System.arraycopy(cArr3, i8, cArr3, eh1Var.d - i15, i15);
            eh1Var.c = i7;
            eh1Var.d -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int b2 = eh1Var.b() + i7;
            int b3 = eh1Var.b() + i8;
            int i16 = eh1Var.d;
            int i17 = b2 - i16;
            char[] cArr4 = (char[]) eh1Var.e;
            System.arraycopy(cArr4, i16, cArr4, eh1Var.c, i17);
            i7 = eh1Var.c + i17;
            eh1Var.c = i7;
            eh1Var.d = b3;
        } else {
            eh1Var.d = eh1Var.b() + i8;
            eh1Var.c = i7;
        }
        str.getChars(0, str.length(), (char[]) eh1Var.e, i7);
        eh1Var.c = str.length() + eh1Var.c;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                eh1 eh1Var = (eh1) this.e;
                String str = (String) this.d;
                if (eh1Var == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.b);
                sb.append((char[]) eh1Var.e, 0, eh1Var.c);
                char[] cArr = (char[]) eh1Var.e;
                int i = eh1Var.d;
                sb.append(cArr, i, eh1Var.b - i);
                String str2 = (String) this.d;
                sb.append((CharSequence) str2, this.c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ uh() {
    }

    public uh(ai aiVar, int i, int i2, WeakReference weakReference) {
        this.e = aiVar;
        this.b = i;
        this.c = i2;
        this.d = weakReference;
    }

    public void m(int i) {
    }
}
