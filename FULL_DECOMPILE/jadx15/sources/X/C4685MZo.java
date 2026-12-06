package X;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.widget.RoundedCornersFrameLayout;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.MZo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4685MZo {
    public static final CallerContext A02 = CallerContext.A0A("MarketplaceBannerBottomSheet");
    public Context A00;
    public WgL A01;

    public final void A00(1Jx r25, int i) {
        Context context = this.A00;
        View lithoView = new LithoView(context, (AttributeSet) null);
        1PS r13 = ((LithoView) lithoView).A0B;
        9A6 r9 = 9A6.A00();
        r9.setShape(0);
        Context context2 = this.A00;
        1js r0 = 1js.A0B;
        1k9 r3 = 1k7.A02;
        r9.setColor(r3.A04(context2, r0));
        r9.setSize(AbstractC4456MQh.A00(context2, 40.0f), AbstractC4456MQh.A00(context2, 4.0f));
        r9.setCornerRadius(AbstractC4456MQh.A00(context2, 2.0f));
        2JS r18 = 2JS.A04;
        20X r2 = 1Rt.A02;
        1Rt r1 = Fv6.A0O(r2, 2J6.A0P());
        69D r12 = 69D.A0f;
        1Rt r8 = 2H1.A0H(r1, AbstractC1603L6w.A0W(4MF.A02(r13), r12));
        9BM r10 = 1Oi.A01(r13);
        2J8 r4 = 2J8.A03;
        r10.A07(r4, r3.A04(this.A00, 1js.A0l));
        r10.A06(r4, 0.5f);
        1Rt r14 = 2QL.A00(r10.A01(), r8);
        ArrayList arrayListA0z = 001.A0z();
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r13);
        String strA0M = AbstractC5347Mmr.A0M(c1826LGsA0I, i);
        if (strA0M != null) {
            c1826LGsA0I.A06 = strA0M;
        }
        c1826LGsA0I.A03 = MEL.HEADLINE3;
        c1826LGsA0I.A0T(true);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        c5174MiEA00.A03(MDF.A02);
        c5174MiEA00.A01 = 1;
        c5174MiEA00.A04 = TextUtils.TruncateAt.END;
        c1826LGsA0I.A04 = c5174MiEA00.A01();
        c1826LGsA0I.A0X(2J8.A0A, 4MF.A02(r13).A04(r12));
        LH3.A09(A02, c1826LGsA0I, arrayListA0z);
        2IP r15 = new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        1Rz r16 = Fv3.A0a();
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        7sT r5 = 1Ry.A03(2J8.A09, 8.0f);
        r5.A00(0.0f);
        r16.A00(new 2Km(r9, scaleType, r5.A00, true));
        r16.A00(r15);
        2IP r11 = new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(r25, r16), false);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        lithoView.setLayoutParams(layoutParams);
        lithoView.A11(r11);
        Dhh.A14(lithoView, r3.A02(context));
        RoundedCornersFrameLayout roundedCornersFrameLayout = new RoundedCornersFrameLayout(context);
        float fA00 = AbstractC4456MQh.A00(context, 16.0f);
        roundedCornersFrameLayout.A0b(fA00, fA00, 0.0f, 0.0f);
        int iA02 = r3.A02(context);
        Paint paint = roundedCornersFrameLayout.A01;
        if (paint != null) {
            paint.setColor(iA02);
        }
        roundedCornersFrameLayout.addView(lithoView, layoutParams);
        WgL wgL = new WgL(this.A00, 0);
        this.A01 = wgL;
        wgL.setContentView(roundedCornersFrameLayout, new ViewGroup.LayoutParams(-1, -2));
        WgL wgL2 = this.A01;
        csz.A0p(wgL2);
        wgL2.show();
    }
}
