package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFP extends 38y {
    public static final String __redex_internal_original_name = "EndedCallCustomSurveyFragment";
    public long A00;
    public Context A01;
    public View A02;
    public FbUserSession A03;
    public CoC A04;
    public boolean A08;
    public final 19I A09 = ANR.A0R();
    public final 19I A0A = 19h.A00(246678);
    public final Set A0B = 4HW.A18();
    public String A07 = "";
    public String A05 = "";
    public String A06 = "";
    public final 0V3 A0C = C1617L7k.A02(0Rv.A0C, this, 69);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A01(View view, String str, int i) throws 0S4 {
        View viewRequireViewById = view.requireViewById(i);
        Context context = this.A01;
        if (context == null) {
            csz.A0x("darkTheme");
            throw 0S4.createAndThrow();
        }
        Resources resources = context.getResources();
        Context context2 = this.A01;
        if (context2 == null) {
            csz.A0x("darkTheme");
            throw 0S4.createAndThrow();
        }
        viewRequireViewById.setBackground(resources.getDrawable(2132542602, context2.getTheme()));
        viewRequireViewById.setOnClickListener(new ViewOnClickListenerC5440Mpv(viewRequireViewById, this, str, 1));
    }

    public void A1e(Bundle bundle) {
        this.A03 = Fv8.A0E(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        int iA02 = 05s.A02(-1722787050);
        csz.A0q(layoutInflater, 0);
        this.A01 = 1k7.A02(requireContext());
        View viewInflate = layoutInflater.inflate(2132803995, viewGroup, false);
        Context contextRequireContext = requireContext();
        1js r0 = 1js.A06;
        1k9 r6 = 1k7.A02;
        viewInflate.setBackgroundColor(r6.A04(contextRequireContext, r0));
        Drawable drawableA0B = 19I.A07(this.A09).A0B(1i4.A2I, r6.A04(requireContext(), 1js.A09));
        ImageView imageView = (ImageView) viewInflate.findViewById(2131432373);
        if (imageView != null) {
            imageView.setImageDrawable(drawableA0B);
        }
        View viewFindViewById = viewInflate.findViewById(2131432372);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new D3w(this, 3));
            2bF.A01(viewFindViewById);
        }
        A01(viewInflate, "qualified_lead", 2131431257);
        A01(viewInflate, 7Bq.A00(552), 2131431235);
        A01(viewInflate, "appointment_scheduled", 2131427628);
        View viewFindViewById2 = viewInflate.findViewById(2131431711);
        Context context = this.A01;
        if (context == null) {
            csz.A0x("darkTheme");
            throw 0S4.createAndThrow();
        }
        Resources resources = context.getResources();
        Context context2 = this.A01;
        if (context2 == null) {
            csz.A0x("darkTheme");
            throw 0S4.createAndThrow();
        }
        viewFindViewById2.setBackground(resources.getDrawable(2132542823, context2.getTheme()));
        ViewOnClickListenerC5443Mpy.A00(viewFindViewById2, this, 20);
        this.A02 = viewInflate;
        05s.A08(1878666722, iA02);
        return viewInflate;
    }

    public void onDestroy() {
        int iA02 = 05s.A02(-1721021049);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        this.A02 = null;
        05s.A08(-755638987, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        TextView textViewA0K = AbstractC1600L6t.A0K(view, 2131428146);
        Resources resourcesA0A = 7Bs.A0A(this);
        long jA0E = 18k.A0E(this.A00);
        long j = jA0E / 3600;
        long j2 = jA0E - (3600 * j);
        long j3 = j2 / 60;
        long j4 = j2 - (60 * j3);
        String strLocaleSafe = j == 0 ? StringFormatUtil.formatStrLocaleSafe("%d:%02d", Long.valueOf(j3), Long.valueOf(j4)) : StringFormatUtil.formatStrLocaleSafe("%d:%02d:%02d", Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j4));
        csz.A0p(strLocaleSafe);
        textViewA0K.setText(4HW.A0y(resourcesA0A, strLocaleSafe, 2132040229));
        LithoView lithoViewRequireViewById = requireView().requireViewById(2131431187);
        1PS r2 = new 1PS(18l.A08(view), (1uG) null, (1Pk) null);
        2JS r13 = 2JS.A04;
        20X r9 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        LI1 li1 = new LI1(r2);
        li1.A0V(this.A07);
        li1.A0P(ANQ.A00(593));
        EnumC4154MDx enumC4154MDx = EnumC4154MDx.A02;
        csz.A0n(enumC4154MDx);
        li1.A09 = enumC4154MDx;
        ((AbstractC1831LGx) li1).A02 = EnumC4133MDc.SIZE_96.sizeDip;
        LH3.A09(CallerContext.A0A(__redex_internal_original_name), li1, arrayListA0z);
        lithoViewRequireViewById.A11(new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        ViewOnClickListenerC5443Mpy.A00(view.findViewById(2131431172), r2, 19);
        19I.A0H(this.A0A);
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        String str = this.A05;
        String str2 = (String) this.A0C.getValue();
        Long lA1S = Skh.A1S(this.A06);
        csz.A0q(str, 1);
        csz.A0f(str2);
        0K2 r1 = 1Nf.A01(fbUserSession).A5Z(18j.A00(2975));
        if (r1.isSampled()) {
            r1.A9w("page_id", str);
            r1.A9w("local_call_id", str2);
            r1.A8Y("peer_id", lA1S);
            r1.EAs();
        }
        CoC coC = this.A04;
        if (coC != null) {
            BOX.A06(coC.A00, "survey_timeout", 300000L);
        }
    }
}
