package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5161Mi0 {
    public final int A00;
    public final 7HS A01;
    public final MGY A02;
    public final MGY A03;
    public final MGW A04;
    public final MGX A05;
    public final MGV A06;
    public final CharSequence A07;
    public final Integer A08;
    public final Function1 A09;

    public C5161Mi0(7HS r1, MGY mgy, MGY mgy2, MGW mgw, MGX mgx, MGV mgv, CharSequence charSequence, Integer num, Function1 function1, int i) {
        csz.A0o(r1);
        csz.A0h(num);
        this.A00 = i;
        this.A01 = r1;
        this.A03 = mgy;
        this.A02 = mgy2;
        this.A08 = num;
        this.A06 = mgv;
        this.A07 = charSequence;
        this.A09 = function1;
        this.A04 = mgw;
        this.A05 = mgx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5161Mi0) {
                C5161Mi0 c5161Mi0 = (C5161Mi0) obj;
                if (this.A00 != c5161Mi0.A00 || this.A01 != c5161Mi0.A01 || this.A03 != c5161Mi0.A03 || this.A02 != c5161Mi0.A02 || this.A08 != c5161Mi0.A08 || !csz.areEqual(this.A07, c5161Mi0.A07) || !this.A09.equals(c5161Mi0.A09) || this.A04 != c5161Mi0.A04 || this.A05 != c5161Mi0.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A09, (002.A05(this.A06, (((002.A05(this.A03, 002.A05(this.A01, this.A00 * 31)) + 002.A04(this.A02)) * 31) + AbstractC4959MeT.A00(this.A08)) * 31) + 002.A04(this.A07)) * 31) + 002.A04(this.A04)) * 31) + 18l.A04(this.A05);
    }

    public String toString() {
        int i = this.A00;
        7HS r10 = this.A01;
        MGY mgy = this.A03;
        MGY mgy2 = this.A02;
        Integer num = this.A08;
        MGV mgv = this.A06;
        CharSequence charSequence = this.A07;
        Function1 function1 = this.A09;
        MGW mgw = this.A04;
        MGX mgx = this.A05;
        StringBuilder sbA0s = 001.A0s(i, "MetaAiNavigationButtonConfig(buttonAccessAbilityLabelResId=");
        sbA0s.append(", buttonIconName=");
        sbA0s.append(r10);
        sbA0s.append(", iconTintColor=");
        sbA0s.append(mgy);
        sbA0s.append(", iconButtonBackgroundColor=");
        sbA0s.append(mgy2);
        sbA0s.append(", buttonType=");
        sbA0s.append(AbstractC4959MeT.A01(num));
        sbA0s.append(", textType=");
        sbA0s.append(mgv);
        sbA0s.append(", buttonText=");
        sbA0s.append((Object) charSequence);
        AbstractC1604L6x.A1J(sbA0s, function1);
        sbA0s.append(", navigationButtonSize=");
        sbA0s.append(mgw);
        return 18n.A0U(mgx, ", navigationButtonPadding=", sbA0s);
    }

    public C5161Mi0() {
        this(7HS.A11, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6607NOe.A01(), 2132029188);
    }
}
