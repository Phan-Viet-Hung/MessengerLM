package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.resources.ui.FbProgressBar;
import com.facebook.resources.ui.FbTextView;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCZ extends NestedScrollView {
    public View A00;
    public FrameLayout A01;
    public LEK A02;
    public FbUserSession A03;
    public 19I A04;
    public LithoView A05;
    public 62i A06;
    public NSH A07;
    public C2372Lav A08;
    public C4707MaJ A09;
    public C5992Myz A0A;
    public FbProgressBar A0B;
    public FbTextView A0C;
    public InterfaceC6738NTg A0D;
    public C5112MhC A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    public static final void A00(LCZ lcz) {
        int iA09;
        19I.A0H(lcz.A04);
        if (lcz.A03 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        ?? A1X = 18k.A1Y(1B2.A06(), 72342238700644816L) ? 2 : HqD.A1X(1B2.A09(), 36320618571907262L);
        19I.A0H(lcz.A04);
        if (lcz.A03 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (MobileConfigUnsafeContext.A09(72342238700644816L)) {
            19I.A0H(lcz.A04);
            if (lcz.A03 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            iA09 = 18k.A09(1B2.A06(), 72623713679443703L);
        } else {
            iA09 = 3;
        }
        C2372Lav c2372Lav = lcz.A08;
        LithoView lithoView = lcz.A05;
        FbUserSession fbUserSession = lcz.A03;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        C5112MhC c5112MhC = lcz.A0E;
        NIU niuA14 = AbstractC1600L6t.A14(lcz, 37);
        NKY nky = new NKY(lcz);
        InterfaceC6738NTg interfaceC6738NTg = lcz.A0D;
        if (interfaceC6738NTg == null) {
            csz.A0x("metaAIIntentsLogger");
            throw 0S4.createAndThrow();
        }
        L81 l81A0K = L81.A0K(new NPP(12, L75.A04(55), null, interfaceC6738NTg, fbUserSession), lcz, 5);
        62i r14 = lcz.A06;
        LEK lek = lcz.A02;
        boolean z = lcz.A0J;
        C1629L7w c1629L7wA03 = C1629L7w.A03(lcz, 150);
        boolean z2 = lcz.A0G;
        NIY niyA13 = AbstractC1600L6t.A13(lcz, 7);
        boolean z3 = lcz.A0K;
        NIU niuA15 = AbstractC1600L6t.A14(lcz, 38);
        C6569NMr c6569NMrA03 = C6569NMr.A03(c2372Lav, lcz, 123);
        csz.A0o(c5112MhC);
        csz.A0i(r14);
        csz.A0j(lek);
        C3178Los c3178Los = new C3178Los();
        c3178Los.A03 = fbUserSession;
        c3178Los.A07 = c5112MhC;
        c3178Los.A08 = niuA14;
        c3178Los.A0E = nky;
        c3178Los.A0D = l81A0K;
        c3178Los.A04 = r14;
        c3178Los.A02 = lek;
        c3178Los.A06 = interfaceC6738NTg;
        c3178Los.A0G = z;
        c3178Los.A00 = A1X;
        c3178Los.A01 = iA09;
        c3178Los.A09 = c1629L7wA03;
        c3178Los.A0F = z2;
        c3178Los.A05 = c2372Lav;
        c3178Los.A0C = niyA13;
        c3178Los.A0H = z3;
        c3178Los.A0B = niuA15;
        c3178Los.A0A = c6569NMrA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A12(c3178Los);
    }

    public final void A0P(boolean z) {
        if (this.A0L) {
            FbProgressBar fbProgressBar = this.A0B;
            if (fbProgressBar != null) {
                fbProgressBar.setVisibility(z ? 8 : 0);
            }
            boolean zA01 = this.A09.A01();
            FbTextView fbTextView = this.A0C;
            if (zA01) {
                fbTextView.setVisibility(8);
            } else {
                fbTextView.setVisibility(0);
                fbTextView.setText(z ? 2132038901 : 2132038902);
            }
        }
    }

    public void onAttachedToWindow() {
        int iA06 = 05s.A06(-306317582);
        super.onAttachedToWindow();
        8C3.A02(this.A0A);
        05s.A0C(-652257879, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-1193143662);
        super/*android.view.ViewGroup*/.onDetachedFromWindow();
        F8L(this, 1);
        F8L(this, 0);
        8C3.A03(this.A0A);
        05s.A0C(-1326062714, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int iA06 = 05s.A06(-1657318436);
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 <= 0) {
            i5 = -1548994974;
        } else {
            post(new NAK(this, i2));
            i5 = -1933056633;
        }
        05s.A0C(i5, iA06);
    }
}
