package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBv extends FrameLayout {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Drawable A05;
    public CallerContext A06;
    public C5174MiE A07;
    public ComponentTree A08;
    public 5nA A09;
    public LithoView A0A;
    public CharSequence A0B;
    public Integer A0C;
    public Integer A0D;
    public Integer A0E;
    public String A0F;

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i;
        csz.A0q(canvas, 0);
        super.dispatchDraw(canvas);
        5OY r7 = this.A05;
        if (r7 != null) {
            Context context = getContext();
            if (r7.getBounds().isEmpty() && context != null) {
                float f = this.A0D == 0Rv.A0C ? 15.0f : 18.0f;
                int left = getLeft();
                int top = getTop();
                int right = getRight();
                int bottom = getBottom();
                int iA00 = 0AL.A00(context, 14.0f);
                int iA01 = 0AL.A00(context, f) + 1;
                boolean zA1W = 001.A1W(this.A0E, 0Rv.A0N);
                int i2 = right - left;
                int i3 = bottom - top;
                int intrinsicWidth = r7.getIntrinsicWidth();
                int intrinsicHeight = r7.getIntrinsicHeight();
                Integer num = this.A0D;
                int iIntValue = num.intValue();
                if (iIntValue != 2) {
                    i = this.A01;
                    if (iIntValue != 0) {
                        i = (i + intrinsicWidth) - i2;
                    }
                } else {
                    i = i2 / 2;
                }
                int i4 = i - iA00;
                int i5 = (zA1W ? i3 - intrinsicHeight : 0) + iA01;
                if (this.A0C == 0Rv.A00) {
                    i4 -= this.A00;
                }
                if (num == 0Rv.A01) {
                    r7 = 5OY.A00(r7);
                }
                if (!zA1W) {
                    r7 = new 5OY(r7, true, false);
                }
                r7.setBounds(i4, i5, intrinsicWidth + i4, intrinsicHeight + i5);
            }
            r7.draw(canvas);
            this.A05 = r7;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(87691973);
        super.onAttachedToWindow();
        post(new N8B(this));
        05s.A0C(107723866, iA06);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        1PS r7 = this.A0A.A0B;
        C5174MiE c5174MiEA00 = this.A07;
        if (c5174MiEA00 == null) {
            c5174MiEA00 = C5174MiE.A00();
        }
        CallerContext callerContext = this.A06;
        if (callerContext == null) {
            callerContext = CallerContext.A08;
        }
        CharSequence charSequence = this.A0B;
        float fA00 = AbstractC4861Mcs.A00(69D.A1K, r7);
        ComponentTree componentTree = this.A08;
        1Rt r3 = 2QL.A03(1Rt.A02);
        long jA0T = 2J6.A0T();
        1Rt r2 = 2Jv.A07(2H1.A0s(r3, 1S9.A06(2J6.A0W()), 1S9.A06(jA0T), 1S9.A06(2J6.A0Z())), charSequence);
        String strA0i = this.A0F;
        if (strA0i == null) {
            strA0i = 18l.A0i(r7.A04(), 2132022447);
        }
        1Rt r11 = 2Jv.A06(r2, strA0i);
        ArrayList arrayListA0z = 001.A0z();
        if (charSequence != null) {
            C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r7);
            c1826LGsA0I.A06 = charSequence;
            c1826LGsA0I.A03 = MEL.BODY3_LINK;
            C5224Mk3.A00(c5174MiEA00, this.A04);
            c1826LGsA0I.A04 = c5174MiEA00.A01();
            c1826LGsA0I.A0X(2J8.A08, fA00);
            c1826LGsA0I.A0X(2J8.A0A, fA00);
            2J8 r1 = 2J8.A04;
            if (this.A09 != null && !1Pi.A00(18l.A08(this))) {
                fA00 = 0.0f;
            }
            c1826LGsA0I.A0X(r1, fA00);
            c1826LGsA0I.AAd(2JS.A04);
            LH3.A09(callerContext, c1826LGsA0I, arrayListA0z);
        }
        if (this.A09 != null && !1Pi.A00(18l.A08(this))) {
            5T1 r4 = AbstractC4916Mdl.A00(r7);
            r4.A0Z(40.0f);
            C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(r7);
            c1843LHwA0F.A0X(ady.A76);
            c1843LHwA0F.A0Z(EnumC4250MHz.OUTLINE);
            c1843LHwA0F.A0Y(EnumC4248MHx.SIZE_16);
            ((AbstractC1828LGu) c1843LHwA0F).A00 = this.A03;
            c1843LHwA0F.A0H(40.0f);
            c1843LHwA0F.A0G(40.0f);
            c1843LHwA0F.A0L(2J8.A03, 8.0f);
            r4.A27(c1843LHwA0F.A0D(callerContext));
            r4.A1I(this.A09);
            String strA0i2 = this.A0F;
            if (strA0i2 == null) {
                strA0i2 = 18l.A0i(r7.A04(), 2132022447);
            }
            r4.A1m(strA0i2);
            r4.A1y(true);
            arrayListA0z.add(r4.A22());
        }
        componentTree.A0U(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (this.A02 != i) {
            this.A02 = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY);
            Drawable drawable = this.A05;
            if (drawable != null) {
                drawable.setColorFilter(porterDuffColorFilter);
            }
            this.A0A.getBackground().setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void setTextColor(int i) {
        if (this.A04 != i) {
            this.A04 = i;
            requestLayout();
            invalidate();
        }
    }
}
