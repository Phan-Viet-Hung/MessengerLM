package X;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.widget.TextView;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9M extends DataClassSuper {
    public final Rect A00;
    public final Typeface A01;
    public final TextView.OnEditorActionListener A02;
    public final T1E A03;
    public final T1F A04;
    public final L9N A05;
    public final L9S A06;
    public final L9L A07;
    public final CharSequence A08;
    public final CharSequence A09;
    public final Float A0A;
    public final Float A0B;
    public final Float A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final Integer A0H;
    public final Integer A0I;
    public final Integer A0J;
    public final Integer A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final Function0 A0O;
    public final Function0 A0P;
    public final Function0 A0Q;
    public final fum A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;

    public L9M(Rect rect, Typeface typeface, TextView.OnEditorActionListener onEditorActionListener, T1E t1e, T1F t1f, L9N l9n, L9S l9s, L9L l9l, CharSequence charSequence, CharSequence charSequence2, Float f, Float f2, Float f3, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, String str, String str2, String str3, Function0 function0, Function0 function1, Function0 function2, fum fumVar, boolean z, boolean z2, boolean z3, boolean z4) {
        csz.A0n(charSequence);
        this.A09 = charSequence;
        this.A07 = l9l;
        this.A0J = num;
        this.A0K = num2;
        this.A0C = f;
        this.A08 = charSequence2;
        this.A0H = num3;
        this.A0G = num4;
        this.A0F = num5;
        this.A00 = rect;
        this.A06 = l9s;
        this.A0B = f2;
        this.A0A = f3;
        this.A0D = num6;
        this.A0E = num7;
        this.A04 = t1f;
        this.A05 = l9n;
        this.A03 = t1e;
        this.A0T = z;
        this.A0I = num8;
        this.A0L = str;
        this.A0S = z2;
        this.A0V = z3;
        this.A01 = typeface;
        this.A0O = function0;
        this.A0P = function1;
        this.A02 = onEditorActionListener;
        this.A0R = fumVar;
        this.A0U = z4;
        this.A0N = str2;
        this.A0Q = function2;
        this.A0M = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof L9M) {
                L9M l9m = (L9M) obj;
                if (!csz.areEqual(this.A09, l9m.A09) || !csz.areEqual(this.A07, l9m.A07) || !csz.areEqual(this.A0J, l9m.A0J) || !csz.areEqual(this.A0K, l9m.A0K) || !csz.areEqual(this.A0C, l9m.A0C) || !csz.areEqual(this.A08, l9m.A08) || !csz.areEqual(this.A0H, l9m.A0H) || !csz.areEqual(this.A0G, l9m.A0G) || !csz.areEqual(this.A0F, l9m.A0F) || !csz.areEqual(this.A00, l9m.A00) || !csz.areEqual(this.A06, l9m.A06) || !csz.areEqual(this.A0B, l9m.A0B) || !csz.areEqual(this.A0A, l9m.A0A) || !csz.areEqual(this.A0D, l9m.A0D) || !csz.areEqual(this.A0E, l9m.A0E) || this.A04 != l9m.A04 || this.A05 != l9m.A05 || this.A03 != l9m.A03 || this.A0T != l9m.A0T || !csz.areEqual(this.A0I, l9m.A0I) || !csz.areEqual(this.A0L, l9m.A0L) || this.A0S != l9m.A0S || this.A0V != l9m.A0V || !csz.areEqual(this.A01, l9m.A01) || !csz.areEqual(this.A0O, l9m.A0O) || !csz.areEqual(this.A0P, l9m.A0P) || !csz.areEqual(this.A02, l9m.A02) || !csz.areEqual(this.A0R, l9m.A0R) || this.A0U != l9m.A0U || !csz.areEqual(this.A0N, l9m.A0N) || !csz.areEqual(this.A0Q, l9m.A0Q) || !csz.A11() || !csz.areEqual(this.A0M, l9m.A0M)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1600L6t.A06((2n6.A03(this.A0U, (((((((((2n6.A03(this.A0V, 2n6.A03(this.A0S, (((2n6.A03(this.A0T, 002.A05(this.A03, (((((((((((((((((((((((((((((((18k.A07(this.A09) + 002.A04(this.A07)) * 31) + 002.A04(this.A0J)) * 31) + 002.A04(this.A0K)) * 31) + 002.A04(this.A0C)) * 31) + 002.A04(this.A08)) * 31) + 002.A04(this.A0H)) * 31) + 002.A04(this.A0G)) * 31) + 002.A04(this.A0F)) * 31) + 002.A04(this.A00)) * 31) + 002.A04(this.A06)) * 31) + 002.A04(this.A0B)) * 31) + 002.A04(this.A0A)) * 31) + 002.A04(this.A0D)) * 31) + 002.A04(this.A0E)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A05)) * 31)) + 002.A04(this.A0I)) * 31) + 18o.A03(this.A0L)) * 31)) + 002.A04(this.A01)) * 31) + 002.A04(this.A0O)) * 31) + 002.A04(this.A0P)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A0R)) * 31) + 18o.A03(this.A0N)) * 31, 002.A04(this.A0Q)) + 4HW.A07(this.A0M);
    }
}
