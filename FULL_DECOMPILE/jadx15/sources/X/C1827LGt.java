package X;

import android.R;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.google.common.collect.ImmutableList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1827LGt extends LH3 {
    public static final int[] A0C = {R.attr.state_pressed, R.attr.state_enabled};
    public int A00;
    public C5224Mk3 A01;
    public EnumC4090MBk A02;
    public ME4 A03;
    public MD3 A04;
    public MD4 A05;
    public LI4 A06;
    public 5nA A07;
    public ImmutableList A08;
    public CharSequence A09;
    public Integer A0A;
    public boolean A0B;

    private final void A00(C4439MPo c4439MPo, 3DF r5) {
        if (r5 == null || !this.A0B) {
            return;
        }
        9A6 r2 = 9A6.A00();
        r2.setShape(1);
        r2.setColor(c4439MPo.A00(1js.A16));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(A0C, r2);
        stateListDrawable.setEnterFadeDuration(0);
        stateListDrawable.setExitFadeDuration(100);
        r5.A1E(stateListDrawable);
    }

    private final void A01(LI7 li7, 3DF r5) {
        CharSequence charSequence = li7.A02;
        if (this.A0B) {
            r5.A1I(this.A07);
            r5.A1o(this.A07 == null ? "android.widget.ImageView" : "android.widget.Button");
            2J8 r1 = 2J8.A02;
            ME4 me4 = this.A03;
            int i = 34 - (me4 != null ? me4.sizeDip : 0);
            r5.A1c(r1, i > 0 ? i / 2 : 0);
            CharSequence charSequence2 = this.A09;
            if (charSequence2 != null || charSequence == null) {
                charSequence = charSequence2;
            }
            r5.A1m(charSequence);
        }
    }

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        Integer num;
        2pS r8;
        boolean z;
        C2344LaT c2344LaT;
        1Jx r0;
        9A6 la7;
        csz.A0n(c4439MPo);
        ImmutableList immutableList = this.A08;
        3DF r5 = null;
        if (immutableList == null || this.A00 <= 0 || immutableList.isEmpty() || (num = this.A0A) == null || num.intValue() <= 0) {
            return null;
        }
        ME4 me4 = this.A03;
        if (me4 == null) {
            throw 001.A0Q("Required value was null.");
        }
        C4697Ma5 c4697Ma5A02 = c4439MPo.A02();
        C5224Mk3 c5224Mk3 = this.A01;
        if (c5224Mk3 != null) {
            c4697Ma5A02.A01 = c5224Mk3;
        }
        C4439MPo c4439MPoA00 = c4697Ma5A02.A00();
        1PS r9 = super.A02;
        5T1 r7 = AbstractC4916Mdl.A01(r9, "FDSFacepile");
        ((2Ik) r7).A08 = true;
        ((2Ik) r7).A04 = 2JR.A05;
        r7.A0R(0.0f);
        r7.A1q("FDSFacepile");
        int size = immutableList.size();
        Integer num2 = this.A0A;
        if (num2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        int iMin = Math.min(size, num2.intValue());
        long jA04 = Fv3.A04(me4.size.sizeDip);
        1PW r11 = super.A03;
        int iA08 = AbstractC1600L6t.A08(r11, 1, jA04);
        float fA00 = AbstractC4861Mcs.A00(this.A0B ? 69D.A0V : 69D.A0U, r9);
        int iA09 = AbstractC1600L6t.A08(r11, 1, Fv3.A03((fA00 - 3.0f) * (-1.0f)));
        int i = iMin - 1;
        for (int i2 = i; -1 < i2; i2--) {
            boolean zA0q = 002.A0q(i2, i);
            boolean zA01 = 1tf.A01(r9.A0B);
            if (this.A0B && i2 != 0 && this.A05 == MD4.A03) {
                z = true;
                c2344LaT = new C2344LaT();
                c2344LaT.A01 = iA08;
                c2344LaT.A00 = iA09;
                c2344LaT.A02 = zA01;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                z = false;
                c2344LaT = null;
            }
            LI0 li0 = ((C4278MJb) immutableList.get(i2)).A00;
            EnumC4154MDx enumC4154MDx = EnumC4154MDx.A02;
            csz.A0n(enumC4154MDx);
            li0.A09 = enumC4154MDx;
            EnumC4133MDc enumC4133MDc = me4.size;
            if (enumC4133MDc == null) {
                ((AbstractC5347Mmr) li0).A00 = true;
            } else {
                ((AbstractC1831LGx) li0).A02 = enumC4133MDc.sizeDip;
            }
            li0.A0G = true;
            li0.A0B = c2344LaT;
            if (zA0q && this.A00 > iMin) {
                C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(r9);
                c1843LHwA0F.A0X(ady.A8J);
                c1843LHwA0F.A0V();
                c1843LHwA0F.A0Y(me4.overflowIconSize);
                ((AbstractC1828LGu) c1843LHwA0F).A00 = c4439MPoA00.A00(1js.A1g);
                c1843LHwA0F.A0O(2ZX.A02);
                ME4 me5 = this.A03;
                if (me5 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                c1843LHwA0F.A0H(me5.sizeDip);
                ME4 me6 = this.A03;
                if (me6 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                c1843LHwA0F.A0G(me6.sizeDip);
                LH3.A08(c1843LHwA0F).A07();
                3DF r15 = c1843LHwA0F.ASx(c4439MPoA00);
                if (r15 != null) {
                    if (z) {
                        int iA00 = c4439MPoA00.A00(1js.A1F);
                        la7 = new LA7();
                        la7.A02 = iA08;
                        la7.A00 = iA09;
                        la7.A01 = iA00;
                        la7.A05 = zA01;
                        Paint paintA0F = AbstractC1600L6t.A0F(1);
                        paintA0F.setColor(iA00);
                        la7.A03 = paintA0F;
                        la7.A04 = AbstractC1600L6t.A0G();
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        la7 = 9A6.A00();
                        la7.setColor(c4439MPoA00.A00(1js.A1F));
                        la7.setShape(1);
                    }
                    r15.A1D((Drawable) la7);
                    r15.A22();
                    r0 = r15.A22();
                } else {
                    r0 = null;
                }
                li0.A0C = r0;
                li0.A0S("FDSFacepileOverflow");
                li0.A0A = null;
                if (!this.A0B) {
                    5nA r13 = this.A07;
                    CharSequence charSequence = this.A09;
                    li0.A0D = r13;
                    if (r13 != null) {
                        if (charSequence == null) {
                            ((AbstractC5347Mmr) li0).A00 = true;
                            charSequence = null;
                        }
                        li0.A0P(charSequence);
                    }
                }
            }
            if (this.A0B) {
                GradientDrawable gradientDrawableA00 = 9A6.A00();
                gradientDrawableA00.setShape(1);
                gradientDrawableA00.setColor(c4439MPoA00.A01(c4439MPoA00.A01));
                5T1 r14 = new 5T1(r9, "FDSFacepilePhoto");
                r14.A0k(-2.0f);
                r14.A0h(-2.0f);
                r14.A0m(zA0q ? -2.0f : fA00 - 2.0f);
                LH3.A08(li0).A07();
                li0.A0L(2J8.A02, 2.0f);
                3DF r1 = li0.ASx(c4439MPoA00);
                A00(c4439MPoA00, r1);
                r14.A26(r1);
                r14.A0Q(0.0f);
                r14.A0R(0.0f);
                r14.A07();
                ME4 me7 = this.A03;
                if (me7 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                r14.A0f(me7.sizeDip + 4);
                ME4 me8 = this.A03;
                if (me8 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                r14.A0S(me8.sizeDip + 4);
                if (this.A05 == MD4.A03) {
                    gradientDrawableA00 = null;
                }
                r14.A1D(gradientDrawableA00);
                r7.A27(r14.A22());
            } else {
                2J8 r16 = 2J8.A04;
                float f = fA00;
                if (zA0q) {
                    f = 0.0f;
                }
                li0.A0L(r16, f);
                3DF r2 = li0.ASx(c4439MPoA00);
                A00(c4439MPoA00, r2);
                r7.A26(r2);
            }
        }
        LI7 li7 = new LI7(this.A06);
        CharSequence charSequence2 = li7.A02;
        if (charSequence2 == null) {
            A01(li7, r7);
            return r7;
        }
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        c5174MiEA00.A02(this.A05.usageColor);
        li7.A00(c5174MiEA00);
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r9);
        c1826LGsA0I.A06 = charSequence2;
        c1826LGsA0I.A03 = AbstractC5179MiO.A00(this.A02);
        c1826LGsA0I.A04 = c5174MiEA00.A01();
        AbstractC5347Mmr.A0T(c1826LGsA0I, this.A0B ? 2 : 0);
        LH3.A08(c1826LGsA0I).A07();
        MD3 md3 = this.A04;
        if (md3 == MD3.A03) {
            c1826LGsA0I.A0X(2J8.A09, AbstractC4861Mcs.A00(md3.spacingToken, r9));
            3DF r3 = c1826LGsA0I.ASx(c4439MPoA00);
            r8 = 2pQ.A01(r9, "FDSFacepileWithText");
            r8.A26(r7);
            2J8 r4 = 2J8.A02;
            int i3 = 34 - me4.sizeDip;
            r8.A1c(r4, i3 > 0 ? i3 / 2 : 0);
            if (r3 != null) {
                r3.A1I(this.A07);
                r5 = r3;
            }
            r8.A26(r5);
        } else {
            c1826LGsA0I.A0X(2J8.A08, AbstractC4861Mcs.A00(md3.spacingToken, r9));
            3DF r6 = c1826LGsA0I.ASx(c4439MPoA00);
            r8 = AbstractC4916Mdl.A01(r9, "FDSFacepileWithText");
            ((2Ik) r8).A03 = 2JS.A04;
            r8.A26(r7);
            2J8 r10 = 2J8.A02;
            int i4 = 34 - me4.sizeDip;
            r8.A1c(r10, i4 > 0 ? i4 / 2 : 0);
            if (r6 != null) {
                r6.A1I(this.A07);
                r5 = r6;
            }
            r8.A26(r5);
        }
        A01(li7, r8);
        return r8;
    }

    @Override // X.LH3
    public /* bridge */ /* synthetic */ void A0P(CharSequence charSequence) {
        this.A09 = charSequence;
    }
}
