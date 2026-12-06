package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.fds.FDSButtonGroup;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class M2A extends Wfl {
    public static final String __redex_internal_original_name = "NewXMDSPhotoReviewFragment";

    public static final void A01(View view, View view2, ImageView imageView, M2A m2a) {
        Context context;
        Drawable drawable;
        if (((Fragment) m2a).mView != view || (context = m2a.getContext()) == null || (drawable = imageView.getDrawable()) == null || view.getWidth() == 0 || view2.getWidth() == 0 || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        String strA00 = 4HV.A00(0);
        csz.A0t(layoutParams, strA00);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int width = (int) (((view2.getWidth() - marginLayoutParams.getMarginStart()) - marginLayoutParams.getMarginEnd()) / (drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()));
        ((ViewGroup.LayoutParams) marginLayoutParams).height = width;
        imageView.setLayoutParams(marginLayoutParams);
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr);
        view2.getLocationInWindow(iArr2);
        int iA00 = (((int) Xfh.A00(context, 2130971498)) + ((((view.getWidth() * 4) / 3) - width) / 2)) - ((int) (18m.A00(context) * 42.0f));
        int i = iArr2[1] - iArr[1];
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        csz.A0t(layoutParams2, strA00);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        int i2 = (marginLayoutParams2.topMargin + iA00) - i;
        if (i2 < 0) {
            i2 = 0;
        }
        marginLayoutParams2.topMargin = i2;
        view2.setLayoutParams(marginLayoutParams2);
    }

    public void A02(ImageView imageView) {
        View view;
        View view2 = ((Fragment) this).mView;
        if (view2 != null) {
            Object parent = imageView.getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null) {
                return;
            }
            if (view2.getWidth() == 0 || view.getWidth() == 0) {
                0R3.A00(view2, new RunnableC6342NBr(view2, view2, view, imageView, this));
            } else {
                A01(view2, view, imageView, this);
            }
        }
    }

    public boolean A03() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:16:0x012f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0276  */
    public void onViewCreated(View view, Bundle bundle) throws 0Up {
        MN7 mn7;
        1Jx c3237Lpp;
        MN7 mn8;
        boolean z;
        Wr8 wr8A00;
        int iOrdinal;
        int i;
        boolean z2;
        boolean z3;
        2IP c3237Lpp2;
        csz.A0q(view, 0);
        super/*X.Wft*/.onViewCreated(view, bundle);
        int iA02 = Xfh.A02(requireContext(), 2130971540);
        int iA03 = Xfh.A02(requireContext(), 2130971548);
        int iA04 = Xfh.A02(requireContext(), 2130971538);
        AbstractC1600L6t.A0K(view, 2131432428).setTextColor(iA02);
        AbstractC1600L6t.A0K(view, 2131432425).setTextColor(iA03);
        AbstractC1600L6t.A0K(view, 2131432426).setTextColor(iA03);
        AbstractC1600L6t.A0K(view, 2131432431).setTextColor(iA02);
        AbstractC1600L6t.A0K(view, 2131432430).setTextColor(iA02);
        ((ImageView) view.findViewById(2131429830)).setColorFilter(iA04);
        view.findViewById(2131429848).setVisibility(8);
        float fA01 = Xfh.A01(requireContext(), 2130971522, 2132410382);
        int iA01 = (int) Xfh.A01(requireContext(), 2130971523, 2132410381);
        ImageView imageView = (ImageView) view.findViewById(2131429847);
        imageView.setClipToOutline(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        csz.A0t(layoutParams, 4HV.A00(0));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        ((ViewGroup.LayoutParams) marginLayoutParams).width = -1;
        marginLayoutParams.setMarginStart(iA01);
        marginLayoutParams.setMarginEnd(iA01);
        Resources resources = view.getResources();
        marginLayoutParams.bottomMargin = resources.getDimensionPixelSize(2132410628);
        imageView.setLayoutParams(marginLayoutParams);
        imageView.setOutlineProvider(new C1719LBl(fA01, 3));
        TextView textViewA0K = AbstractC1600L6t.A0K(view, 2131432428);
        TextView textViewA0K2 = AbstractC1600L6t.A0K(view, 2131432425);
        View viewFindViewById = view.findViewById(2131432426);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null && (wr8A00 = 081.A00(bundle2, Wr8.class, "capture_stage")) != null && (iOrdinal = wr8A00.ordinal()) != -1) {
            if (iOrdinal == 0) {
                i = 2132017442;
            } else {
                if (iOrdinal != 1) {
                    throw 18k.A1A();
                }
                i = 2132017440;
            }
            textViewA0K.setText(i);
            textViewA0K2.setText(2132017441);
            csz.A0p(viewFindViewById);
            viewFindViewById.setVisibility(8);
            if (textViewA0K.getVisibility() == 0) {
                CharSequence text = textViewA0K.getText();
                csz.A0a(text);
                z2 = QJX.A19(text) ? false : true;
            }
            if (textViewA0K2.getVisibility() == 0) {
                CharSequence text2 = textViewA0K2.getText();
                csz.A0a(text2);
                z3 = QJX.A19(text2) ? false : true;
            }
            if (z2 || z3) {
                ViewParent parent = textViewA0K.getParent();
                csz.A0t(parent, 7Bq.A00(0));
                ViewGroup viewGroup = (ViewGroup) parent;
                int iIndexOfChild = viewGroup.indexOfChild(textViewA0K);
                textViewA0K.setVisibility(8);
                textViewA0K2.setVisibility(8);
                long dimension = ((long) ((int) resources.getDimension(2132410368))) | 9221401712017801216L;
                long dimension2 = ((long) ((int) resources.getDimension(2132410382))) | 9221401712017801216L;
                long dimension3 = ((long) ((int) resources.getDimension(2132410368))) | 9221401712017801216L;
                CharSequence text3 = textViewA0K.getText();
                CharSequence charSequence = null;
                if (z2) {
                    charSequence = text3;
                }
                CharSequence text4 = textViewA0K2.getText();
                CharSequence charSequence2 = null;
                if (z3) {
                    charSequence2 = text4;
                }
                if (this instanceof Wfk) {
                    1Rt r36 = Fv3.A0T();
                    ArrayList arrayListA0z = 001.A0z();
                    Integer num = 0Rv.A00;
                    arrayListA0z.add(new LHX(Layout.Alignment.ALIGN_CENTER, 1js.A1h, 1js.A2C, null, (L78) AbstractC1610L7d.A05(L78.A00, 1S9.A06(dimension3)), charSequence2 != null ? new C5072MgU(charSequence2, null) : null, charSequence != null ? C5078Mgb.A00(charSequence, null, num) : null, null, MBF.ON_SURFACE, null, null, null, num, num, false, true));
                    c3237Lpp2 = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                } else {
                    c3237Lpp2 = new C3237Lpp(1f1.A02, new NNF(charSequence, charSequence2, dimension2, dimension, dimension3));
                }
                1PS r1 = new 1PS(requireContext(), (1uG) null, (1Pk) null);
                LithoView lithoView = new LithoView(r1, (AttributeSet) null);
                20b r0 = new 20b(r1);
                r0.A04 = c3237Lpp2;
                AbstractC1600L6t.A1S(r0, lithoView);
                viewGroup.addView((View) lithoView, iIndexOfChild, new ViewGroup.LayoutParams(-1, -2));
            }
        }
        TextView textViewA0K3 = AbstractC1600L6t.A0K(view, 2131428078);
        TextView textViewA0K4 = AbstractC1600L6t.A0K(view, 2131428079);
        ViewParent parent2 = textViewA0K3.getParent();
        csz.A0t(parent2, 7Bq.A00(0));
        ViewGroup viewGroup2 = (ViewGroup) parent2;
        int iIndexOfChild2 = viewGroup2.indexOfChild(textViewA0K3);
        boolean zA0o = 002.A0o(textViewA0K3.getVisibility());
        csz.A0p(textViewA0K4);
        boolean z4 = textViewA0K4.getVisibility() == 0;
        if (zA0o || z4) {
            textViewA0K3.setVisibility(8);
            textViewA0K4.setVisibility(8);
            MN7 mn9 = null;
            if (zA0o) {
                CharSequence text5 = textViewA0K3.getText();
                csz.A0a(text5);
                L7G l7gA03 = L7G.A03(textViewA0K3, 44);
                mn7 = new MN7();
                mn7.A00 = text5;
                mn7.A01 = l7gA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                mn7 = null;
            }
            if (z4) {
                CharSequence text6 = textViewA0K4.getText();
                csz.A0a(text6);
                L7G l7gA04 = L7G.A03(textViewA0K4, 44);
                mn9 = new MN7();
                mn9.A00 = text6;
                mn9.A01 = l7gA04;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (this instanceof Wfk) {
                if (mn7 != null) {
                    mn8 = mn7;
                    z = true;
                } else {
                    if (mn9 == null) {
                        throw 001.A0P();
                    }
                    mn8 = mn9;
                    z = false;
                }
                C2497Ld8 c2497Ld8A00 = C2497Ld8.A00(z ? 0Rv.A00 : 0Rv.A0Y, mn8.A00.toString(), C6611NOi.A03(mn8, 162), true, false);
                C2497Ld8 c2497Ld8A01 = null;
                if (mn9 != null && mn7 != null) {
                    c2497Ld8A01 = C2497Ld8.A00(0Rv.A0Y, mn9.A00.toString(), C6611NOi.A03(mn9, 162), true, false);
                }
                Integer num2 = 0Rv.A01;
                c3237Lpp = new FDSButtonGroup(c2497Ld8A00, c2497Ld8A01, null, num2, 0Rv.A00, num2);
            } else {
                c3237Lpp = new C3237Lpp(1f1.A02, C6615NOm.A04(mn7, mn9, 5));
            }
            1PS r2 = new 1PS(requireContext(), (1uG) null, (1Pk) null);
            LithoView lithoView2 = new LithoView(r2, (AttributeSet) null);
            20b r3 = new 20b(r2);
            r3.A04 = c3237Lpp;
            AbstractC1600L6t.A1S(r3, lithoView2);
            viewGroup2.addView((View) lithoView2, iIndexOfChild2, new ViewGroup.LayoutParams(-1, -2));
        }
    }
}
