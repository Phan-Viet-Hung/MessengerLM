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
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.L8m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1645L8m extends 38y {
    public static final String __redex_internal_original_name = "EndedCallSurveyFragment";
    public long A00;
    public FbUserSession A01;
    public BOc A02;
    public Snm A03;
    public DZk A04;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public BOl A0A;
    public final 19I A0F = ANR.A0R();
    public final 19I A0B = 19h.A00(246104);
    public final 19I A0E = 19H.A00(163914);
    public final 19I A0C = 19H.A00(65799);
    public final 19I A0G = 19h.A00(247299);
    public final 19I A0D = 19h.A00(114708);
    public String A05 = "";
    public String A06 = "";

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A01(View view, int i) throws 0S4 {
        View viewRequireViewById = view.requireViewById(2131432625);
        ImageView imageView = (ImageView) view.requireViewById(i == 5 ? 2131432282 : 2131432280);
        imageView.setBackgroundResource(2132541662);
        FbUserSessionImpl fbUserSessionImpl = this.A01;
        if (fbUserSessionImpl == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (fbUserSessionImpl.A03 || !18k.A1Y(1B2.A06(), 72340061153006451L)) {
            imageView.setImageResource(19I.A07(this.A0F).A04(1i4.A4J));
            if (i == 1) {
                imageView.setRotation(180.0f);
            }
        } else {
            imageView.setImageResource(19I.A07(this.A0F).A06(i == 5 ? 1i4.A3w : 1i4.A3v, 1zw.A07, 0Rv.A00));
        }
        imageView.setOnClickListener(new ept(i, 1, view, viewRequireViewById, this));
    }

    public void onAttach(Context context) {
        csz.A0n(context);
        super.onAttach(context);
        this.A04 = ClR.A00(context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        Resources resources;
        int iA02 = 05s.A02(378924614);
        csz.A0q(layoutInflater, 0);
        this.A01 = Fv8.A0E(this);
        19I.A0H(this.A0B);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
        } else {
            this.A0A = new BOl(fbUserSession);
            FbUserSession fbUserSession2 = this.A01;
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
            } else {
                this.A03 = (Snm) 1DJ.A06(fbUserSession2, 180828);
                View viewInflate = layoutInflater.inflate(2132803999, viewGroup, false);
                BOl bOl = this.A0A;
                if (bOl == null) {
                    csz.A0x("callSurveyHelper");
                } else {
                    String string = requireArguments().getString("localCallId");
                    if (string == null) {
                        IllegalStateException illegalStateExceptionA0P = 001.A0P();
                        05s.A08(-1642015136, iA02);
                        throw illegalStateExceptionA0P;
                    }
                    Snm snm = this.A03;
                    bOl.A02 = null;
                    bOl.A04 = string;
                    bOl.A01 = snm;
                    BOl.A00(bOl);
                    viewInflate.setBackgroundColor(-16777216);
                    0R3.A00(viewInflate, new RunnableC6350NBz(viewInflate, viewInflate, (TextView) viewInflate.findViewById(2131431171), (TextView) viewInflate.findViewById(2131431172), this, viewInflate.getResources().getDimensionPixelSize(2132410382)));
                    Drawable drawableA0B = 19I.A07(this.A0F).A0B(1i4.A2I, -1);
                    ImageView imageView = (ImageView) viewInflate.findViewById(2131432373);
                    if (imageView != null) {
                        imageView.setImageDrawable(drawableA0B);
                    }
                    View viewFindViewById = viewInflate.findViewById(2131432372);
                    if (viewFindViewById != null) {
                        ViewOnClickListenerC5443Mpy.A00(viewFindViewById, this, 18);
                        2bF.A01(viewFindViewById);
                        Context context = getContext();
                        viewFindViewById.setContentDescription((context == null || (resources = context.getResources()) == null) ? null : resources.getString(2132021021));
                    }
                    ((8on) 19I.A0F(this.A0C)).A00.markerPoint(887560851, "rating_displayed");
                    BOc bOc = this.A02;
                    if (bOc != null) {
                        BOX.A06(bOc.A00, "survey_timeout", 300000L);
                    }
                    A01(viewInflate, 5);
                    A01(viewInflate, 1);
                    BOl bOl2 = this.A0A;
                    if (bOl2 != null) {
                        if (bOl2.A03 != null) {
                            C4613MWm c4613MWm = (C4613MWm) 19I.A0F(bOl2.A06);
                            String str = bOl2.A04;
                            if (str == null) {
                                csz.A0x("localCallId");
                            } else {
                                String strValueOf = String.valueOf(bOl2.A03);
                                long j = bOl2.A00;
                                0K2 r5 = ((MML) 19I.A0F(c4613MWm.A00)).A00.A5Z(18j.A00(2353));
                                if (r5.isSampled()) {
                                    r5.A9w("local_call_id", str);
                                    r5.A9w("shared_call_id", strValueOf);
                                    r5.A8Y("peer_id", Long.valueOf(j));
                                    r5.A8Y("rating_style", 1L);
                                    r5.EAs();
                                }
                            }
                        }
                        05s.A08(1569172794, iA02);
                        return viewInflate;
                    }
                    csz.A0x("callSurveyHelper");
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1947323712);
        ((8on) 19I.A0F(this.A0C)).A00.markerPoint(887560851, "rating_dismissed");
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        05s.A08(-1471770556, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        2IP r0;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        1PS r8 = new 1PS(18l.A08(view), (1uG) null, (1Pk) null);
        view.findViewById(2131428147).setAccessibilityHeading(true);
        view.findViewById(2131431291).setAccessibilityHeading(true);
        View viewFindViewById = view.findViewById(2131431172);
        064.A0F(viewFindViewById, new Vwa(4));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC5437Mps(r8, this, 3));
        TextView textViewA0K = AbstractC1600L6t.A0K(view, 2131428146);
        Resources resources = view.getResources();
        long jA0E = 18k.A0E(this.A00);
        long j = jA0E / 3600;
        long j2 = jA0E - (3600 * j);
        long j3 = j2 / 60;
        long j4 = j2 - (60 * j3);
        String strLocaleSafe = j == 0 ? StringFormatUtil.formatStrLocaleSafe("%d:%02d", Long.valueOf(j3), Long.valueOf(j4)) : StringFormatUtil.formatStrLocaleSafe("%d:%02d:%02d", Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j4));
        csz.A0p(strLocaleSafe);
        textViewA0K.setText(4HW.A0y(resources, strLocaleSafe, 2132040229));
        LithoView lithoViewRequireViewById = view.requireViewById(2131431187);
        20b r4 = new 20b(r8);
        r4.A07 = new 4o0(getViewLifecycleOwner());
        ComponentTree componentTreeA00 = r4.A00();
        lithoViewRequireViewById.A13(componentTreeA00);
        Bde bdeA00 = Bbp.A00((4IG) 4IE.A01((InterfaceC6707NSb) null, this.A05, false).getState());
        if (bdeA00 instanceof Bde) {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            VuZ vuZA0e = ((1zk) 1DJ.A06(fbUserSession, 65611)).A0e(bdeA00.A00, true);
            20X r7 = 1Rt.A02;
            1Rt r21 = 20Y.A0c(r7, true);
            2JS r25 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            FbUserSession fbUserSession2 = this.A01;
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            MigColorScheme migColorSchemeA0W = ANS.A0W(this.A0D);
            2sW r10 = 2sV.A00;
            1Rt r9 = 2Jv.A07(r7, r8.A0B.getResources().getString(2132023309));
            2sY r13 = 2sY.A05;
            2sZ r11 = 2sZ.A02;
            arrayListA0z.add(new 2sa(fbUserSession2, (5nA) null, r9, r10, r11, r11, r13, migColorSchemeA0W, vuZA0e, (ImmutableList) null, (CharSequence) null, (String) null, (String) null, false));
            r0 = new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, r25, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } else {
            LI1 li1 = new LI1(r8);
            li1.A0V(this.A06);
            li1.A0P(r8.A0B.getResources().getString(2132023309));
            EnumC4154MDx enumC4154MDx = EnumC4154MDx.A02;
            csz.A0n(enumC4154MDx);
            li1.A09 = enumC4154MDx;
            ((AbstractC1831LGx) li1).A02 = EnumC4133MDc.SIZE_96.sizeDip;
            r0 = new 2IP(20Y.A0c(1Rt.A02, true), (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, ANS.A0v(li1.A0D(CallerContext.A0A(__redex_internal_original_name))), false);
        }
        componentTreeA00.A0V(r0);
    }
}
