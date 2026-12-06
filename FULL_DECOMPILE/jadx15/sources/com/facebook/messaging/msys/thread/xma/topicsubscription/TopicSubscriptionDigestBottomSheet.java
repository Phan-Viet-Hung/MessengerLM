package com.facebook.messaging.msys.thread.xma.topicsubscription;

import X.001;
import X.002;
import X.05s;
import X.09E;
import X.0Uz;
import X.0V3;
import X.0sS;
import X.18m;
import X.19I;
import X.19h;
import X.1Jx;
import X.1PS;
import X.1Rt;
import X.1gz;
import X.1i4;
import X.1zx;
import X.2QF;
import X.2Qp;
import X.2Qr;
import X.4uo;
import X.7HZ;
import X.8f6;
import X.ANR;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1604L6x;
import X.C1629L7w;
import X.C2420Lbh;
import X.C5227Mk6;
import X.C5303Mly;
import X.Dhh;
import X.Fv2;
import X.Fv3;
import X.Fv4;
import X.Fv5;
import X.Fv7;
import X.Gsf;
import X.HIl;
import X.HL3;
import X.Hlz;
import X.HqA;
import X.InterfaceC6707NSb;
import X.J4g;
import X.MRY;
import X.Rsv;
import X.SqZ;
import X.ViewOnClickListenerC5438Mpt;
import X.ViewOnClickListenerC5443Mpy;
import X.csz;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class TopicSubscriptionDigestBottomSheet extends MigBottomSheetDialogFragment {
    public ViewFlipper A00;
    public Capabilities A01;
    public boolean A02;
    public final 19I A03 = 19h.A00(115068);
    public final 19I A04 = 19h.A00(66204);
    public final 19I A05 = ANR.A0R();
    public final 19I A06 = 19h.A00(98973);
    public final 0V3 A07 = 0Uz.A01(C1629L7w.A03(this, 159));

    public static final C5227Mk6 A03(TopicSubscriptionDigestBottomSheet topicSubscriptionDigestBottomSheet) {
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) topicSubscriptionDigestBottomSheet).fbUserSession;
        if (!(fbUserSession instanceof InterfaceC6707NSb) || fbUserSession == null) {
            return null;
        }
        0V3 r1 = topicSubscriptionDigestBottomSheet.A07;
        ThreadKey threadKeyA0S = HqA.A0S(r1);
        String strA0j = threadKeyA0S != null ? 18m.A0j(threadKeyA0S) : null;
        ThreadKey threadKeyA0S2 = HqA.A0S(r1);
        return new C5227Mk6(7HZ.A0w, fbUserSession, strA0j, threadKeyA0S2 != null ? threadKeyA0S2.A1G() : false);
    }

    public static final String A05(TopicSubscriptionDigestBottomSheet topicSubscriptionDigestBottomSheet) {
        Bundle bundle = ((Fragment) topicSubscriptionDigestBottomSheet).mArguments;
        if (bundle != null) {
            long j = bundle.getLong("subscription_id", 0L);
            if (Long.valueOf(j).longValue() != 0) {
                return String.valueOf(j);
            }
        }
        return null;
    }

    public static final void A06(TopicSubscriptionDigestBottomSheet topicSubscriptionDigestBottomSheet) {
        ViewFlipper viewFlipper = topicSubscriptionDigestBottomSheet.A00;
        if (viewFlipper == null || viewFlipper.getDisplayedChild() == 0) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(2, -1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        translateAnimation.setDuration(250L);
        viewFlipper.setInAnimation(translateAnimation);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(2, 0.0f, 2, 1.0f, 2, 0.0f, 2, 0.0f);
        translateAnimation2.setDuration(250L);
        viewFlipper.setOutAnimation(translateAnimation2);
        viewFlipper.setDisplayedChild(0);
        topicSubscriptionDigestBottomSheet.A24().setVisibility(0);
        topicSubscriptionDigestBottomSheet.A02 = false;
    }

    public Gsf A1p() {
        return new J4g();
    }

    public Hlz A1q(1PS r3) {
        return new HL3(this, 8);
    }

    public 1Jx A23(1PS r3) {
        return Fv7.A0d(1Rt.A02, 001.A0z());
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-1236403610);
        super/*X.551*/.onDestroyView();
        this.A00 = null;
        this.A02 = false;
        this.A01 = null;
        05s.A08(1854137560, iA02);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01a1  */
    public void onViewCreated(View view, Bundle bundle) {
        String strValueOf;
        String string;
        ViewGroup viewGroup;
        String host;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        ThreadKey threadKeyA0S = HqA.A0S(this.A07);
        if (threadKeyA0S != null) {
            ((4uo) 19I.A0F(this.A06)).A02(((BaseMigBottomSheetDialogFragment) this).fbUserSession, CallerContext.A0A("TopicSubscriptionDigestBottomSheet"), threadKeyA0S).A03(new HIl(this, 3));
        }
        Context context = getContext();
        if (context != null) {
            MigColorScheme migColorSchemeA1r = A1r();
            Bundle bundle2 = ((Fragment) this).mArguments;
            String string2 = bundle2 != null ? bundle2.getString("digest_data") : null;
            Bundle bundle3 = ((Fragment) this).mArguments;
            int size = MRY.A00(bundle3 != null ? bundle3.getString("sources_json") : null).size();
            Bundle bundle4 = ((Fragment) this).mArguments;
            if (bundle4 != null) {
                long j = bundle4.getLong("subscription_id", 0L);
                if (Long.valueOf(j).longValue() != 0) {
                    strValueOf = String.valueOf(j);
                } else {
                    strValueOf = null;
                }
            } else {
                strValueOf = null;
            }
            C5227Mk6 c5227Mk6A03 = A03(this);
            if (c5227Mk6A03 != null) {
                C5227Mk6.A00(c5227Mk6A03, Boolean.valueOf(002.A0p(size)), Integer.valueOf(size), null, strValueOf, null, 130, 1);
            }
            2QF r25 = 2QF.A0B;
            int iFZ9 = migColorSchemeA1r.FZ9(r25);
            2QF r22 = 2QF.A0D;
            int iFZ10 = migColorSchemeA1r.FZ9(r22);
            int iFZ11 = migColorSchemeA1r.FZ9(1gz.A0D);
            LinearLayout linearLayoutA0G = AbstractC1601L6u.A0G(context, 1);
            linearLayoutA0G.setPadding(AbstractC1604L6x.A05(this, 24), AbstractC1604L6x.A05(this, 16), AbstractC1604L6x.A05(this, 24), AbstractC1604L6x.A05(this, 24));
            Bundle bundle5 = ((Fragment) this).mArguments;
            String string3 = bundle5 != null ? bundle5.getString(Fv2.A00(16)) : null;
            if (string3 == null) {
                string3 = "";
            }
            Bundle bundle6 = ((Fragment) this).mArguments;
            if (bundle6 == null || (string = bundle6.getString("topic_emoji")) == null) {
                string = "";
            }
            if (string3.length() > 0 || string.length() > 0) {
                LinearLayout linearLayoutA0G2 = AbstractC1601L6u.A0G(context, 0);
                linearLayoutA0G2.setGravity(16);
                AbstractC1601L6u.A1I(linearLayoutA0G2, -1, -2);
                linearLayoutA0G2.setPadding(0, 0, 0, AbstractC1604L6x.A05(this, 16));
                if (string.length() > 0) {
                    int iA05 = AbstractC1604L6x.A05(this, 40);
                    TextView textView = new TextView(context);
                    textView.setText(string);
                    textView.setTextSize(20.0f);
                    textView.setGravity(17);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA05, iA05);
                    layoutParams.setMarginEnd(AbstractC1604L6x.A05(this, 12));
                    textView.setLayoutParams(layoutParams);
                    GradientDrawable gradientDrawableA08 = Fv4.A08(1);
                    gradientDrawableA08.setColor(iFZ11);
                    textView.setBackground(gradientDrawableA08);
                    linearLayoutA0G2.addView(textView);
                }
                LinearLayout linearLayoutA0G3 = AbstractC1601L6u.A0G(context, 1);
                AbstractC1601L6u.A1J(linearLayoutA0G3, 0, -2);
                TextView textView2 = new TextView(context);
                textView2.setText(string3);
                textView2.setTextSize(16.0f);
                AbstractC1600L6t.A1P(textView2, 1);
                textView2.setTextColor(iFZ9);
                linearLayoutA0G3.addView(textView2);
                TextView textView3 = new TextView(context);
                textView3.setText(2132039749);
                textView3.setTextSize(13.0f);
                textView3.setTextColor(iFZ10);
                linearLayoutA0G3.addView(textView3);
                linearLayoutA0G2.addView(linearLayoutA0G3);
                linearLayoutA0G.addView(linearLayoutA0G2);
            }
            ScrollView scrollView = new ScrollView(context);
            AbstractC1601L6u.A1J(scrollView, -1, 0);
            TextView textView4 = new TextView(context);
            CharSequence charSequence = string2 != null ? string2 : "";
            Context context2 = getContext();
            if (context2 != null) {
                try {
                    SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence);
                    C5303Mly.A02(spannableStringBuilderA0A, new C5303Mly(context2, null, null, null, null, null, null, -1, -1, -1, -1, false, false, false, false, false, false, false, false, false, true, false));
                    charSequence = spannableStringBuilderA0A;
                } catch (Exception e) {
                    0sS.A0I("TopicSubscriptionDigestBottomSheet", "Failed to format digest content", e);
                }
            }
            textView4.setText(charSequence);
            textView4.setTextSize(16.0f);
            textView4.setLineSpacing(8.0f, 1.0f);
            textView4.setTextColor(iFZ9);
            textView4.setPadding(0, 0, 0, AbstractC1604L6x.A05(this, 12));
            scrollView.addView(textView4);
            linearLayoutA0G.addView(scrollView);
            Bundle bundle7 = ((Fragment) this).mArguments;
            List<C2420Lbh> listA00 = MRY.A00(bundle7 != null ? bundle7.getString("sources_json") : null);
            if (!listA00.isEmpty()) {
                LinearLayout linearLayoutA0G4 = AbstractC1601L6u.A0G(context, 0);
                linearLayoutA0G4.setGravity(16);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, AbstractC1604L6x.A05(this, 36));
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = AbstractC1604L6x.A05(this, 12);
                linearLayoutA0G4.setLayoutParams(layoutParams2);
                linearLayoutA0G4.setPadding(AbstractC1604L6x.A05(this, 8), 0, AbstractC1604L6x.A05(this, 14), 0);
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                gradientDrawableA09.setCornerRadius(AbstractC1604L6x.A05(this, 18));
                1gz r20 = 1gz.A0H;
                Fv4.A0x(gradientDrawableA09, r20, migColorSchemeA1r);
                gradientDrawableA09.setStroke(AbstractC1604L6x.A05(this, 1), migColorSchemeA1r.FZ9(1gz.A0A));
                linearLayoutA0G4.setBackground(gradientDrawableA09);
                linearLayoutA0G4.setClickable(true);
                linearLayoutA0G4.setFocusable(true);
                ViewOnClickListenerC5443Mpy.A00(linearLayoutA0G4, this, 17);
                int iMin = Math.min(listA00.size(), 3);
                if (iMin > 0) {
                    int iA06 = AbstractC1604L6x.A05(this, 20);
                    int iA07 = AbstractC1604L6x.A05(this, 6);
                    int iFZ12 = migColorSchemeA1r.FZ9(1gz.A04);
                    int[] iArr = {iFZ12, iFZ12, iFZ12};
                    int i = iA06 - iA07;
                    FrameLayout frameLayout = new FrameLayout(context);
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(((iMin - 1) * i) + iA06, iA06);
                    layoutParams3.setMarginEnd(AbstractC1604L6x.A05(this, 6));
                    frameLayout.setLayoutParams(layoutParams3);
                    int i2 = 0;
                    do {
                        String str = ((C2420Lbh) listA00.get(i2)).A00;
                        int i3 = i2 * i;
                        if (str == null || str.length() == 0) {
                            int i4 = iArr[i2 % 3];
                            View view2 = new View(context);
                            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iA06, iA06);
                            layoutParams4.setMarginStart(i3);
                            view2.setLayoutParams(layoutParams4);
                            GradientDrawable gradientDrawableA010 = Fv4.A08(1);
                            gradientDrawableA010.setColor(i4);
                            gradientDrawableA010.setStroke(AbstractC1604L6x.A05(this, 2), migColorSchemeA1r.FZ9(r20));
                            view2.setBackground(gradientDrawableA010);
                            view2.setElevation(iMin - i2);
                            frameLayout.addView(view2);
                        } else {
                            ImageView imageView = new ImageView(context);
                            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iA06, iA06);
                            layoutParams5.setMarginStart(i3);
                            imageView.setLayoutParams(layoutParams5);
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            imageView.setElevation(iMin - i2);
                            GradientDrawable gradientDrawableA011 = Fv4.A08(1);
                            gradientDrawableA011.setColor(iArr[i2 % 3]);
                            imageView.setBackground(gradientDrawableA011);
                            2Qp r6 = Fv3.A0J(new 2Qr(2Qp.A0i), 8f6.A05);
                            Uri uriA04 = null;
                            try {
                                uriA04 = 09E.A04(str);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            SqZ.A02(uriA04, imageView, r6, "TopicSubscriptionDigestBottomSheet");
                            frameLayout.addView(imageView);
                        }
                        i2++;
                    } while (i2 < iMin);
                    linearLayoutA0G4.addView(frameLayout);
                }
                TextView textView5 = new TextView(context);
                textView5.setText(2132039748);
                textView5.setTextSize(13.0f);
                AbstractC1600L6t.A1P(textView5, 1);
                textView5.setTextColor(migColorSchemeA1r.FZ9(r25));
                linearLayoutA0G4.addView(textView5);
                linearLayoutA0G.addView(linearLayoutA0G4);
            }
            ViewFlipper viewFlipper = new ViewFlipper(context);
            viewFlipper.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            viewFlipper.addView(linearLayoutA0G);
            if (!listA00.isEmpty()) {
                int iFZ13 = migColorSchemeA1r.FZ9(r25);
                int iFZ14 = migColorSchemeA1r.FZ9(r22);
                LinearLayout linearLayoutA0G5 = AbstractC1601L6u.A0G(context, 1);
                linearLayoutA0G5.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                LinearLayout linearLayout = new LinearLayout(context);
                int i5 = 0;
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.setPadding(AbstractC1604L6x.A05(this, 8), AbstractC1604L6x.A05(this, 12), AbstractC1604L6x.A05(this, 16), AbstractC1604L6x.A05(this, 12));
                1zx r14 = 19I.A07(this.A05);
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageDrawable(Fv5.A08(1i4.A0j, r14, migColorSchemeA1r));
                int iA08 = AbstractC1604L6x.A05(this, 40);
                imageView2.setLayoutParams(new LinearLayout.LayoutParams(iA08, iA08));
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.setClickable(true);
                imageView2.setFocusable(true);
                imageView2.setContentDescription(context.getString(2132039747));
                ViewOnClickListenerC5443Mpy.A00(imageView2, this, 16);
                linearLayout.addView(imageView2);
                TextView textView6 = new TextView(context);
                textView6.setText(2132039748);
                textView6.setTextSize(18.0f);
                AbstractC1600L6t.A1P(textView6, 1);
                textView6.setTextColor(iFZ13);
                AbstractC1601L6u.A1J(textView6, 0, -2);
                linearLayout.addView(textView6);
                linearLayoutA0G5.addView(linearLayout);
                View view3 = new View(context);
                AbstractC1601L6u.A1I(view3, -1, AbstractC1604L6x.A05(this, 1));
                Dhh.A14(view3, migColorSchemeA1r.FZ9(1gz.A0A));
                linearLayoutA0G5.addView(view3);
                ScrollView scrollView2 = new ScrollView(context);
                AbstractC1601L6u.A1J(scrollView2, -1, 0);
                LinearLayout linearLayoutA0G6 = AbstractC1601L6u.A0G(context, 1);
                linearLayoutA0G6.setPadding(AbstractC1604L6x.A05(this, 16), AbstractC1604L6x.A05(this, 8), AbstractC1604L6x.A05(this, 16), AbstractC1604L6x.A05(this, 16));
                int i6 = 0;
                for (C2420Lbh c2420Lbh : listA00) {
                    i5++;
                    LinearLayout linearLayoutA0G7 = AbstractC1601L6u.A0G(context, 1);
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
                    ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = AbstractC1604L6x.A05(this, 8);
                    linearLayoutA0G7.setLayoutParams(layoutParams6);
                    linearLayoutA0G7.setPadding(AbstractC1604L6x.A05(this, 14), AbstractC1604L6x.A05(this, 12), AbstractC1604L6x.A05(this, 14), AbstractC1604L6x.A05(this, 12));
                    GradientDrawable gradientDrawableA012 = Fv3.A09();
                    gradientDrawableA012.setCornerRadius(AbstractC1604L6x.A05(this, 12));
                    Fv4.A0x(gradientDrawableA012, 1gz.A04, migColorSchemeA1r);
                    linearLayoutA0G7.setBackground(gradientDrawableA012);
                    linearLayoutA0G7.setClickable(true);
                    linearLayoutA0G7.setFocusable(true);
                    linearLayoutA0G7.setOnClickListener(new ViewOnClickListenerC5438Mpt(i6, 0, c2420Lbh, this));
                    TextView textView7 = new TextView(context);
                    textView7.setText(c2420Lbh.A02);
                    textView7.setTextSize(14.0f);
                    AbstractC1600L6t.A1P(textView7, 1);
                    textView7.setTextColor(migColorSchemeA1r.FZ9(2QF.A09));
                    textView7.setMaxLines(2);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView7.setEllipsize(truncateAt);
                    linearLayoutA0G7.addView(textView7);
                    try {
                        String str2 = c2420Lbh.A03;
                        Uri uriA05 = null;
                        try {
                            uriA05 = 09E.A04(str2);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                        if (uriA05 == null || (host = uriA05.getHost()) == null) {
                            host = str2;
                        }
                    } catch (Exception unused3) {
                        host = c2420Lbh.A03;
                    }
                    TextView textView8 = new TextView(context);
                    String str3 = c2420Lbh.A01;
                    if (str3 == null) {
                        str3 = host;
                    }
                    textView8.setText(str3);
                    textView8.setTextSize(12.0f);
                    textView8.setTextColor(iFZ14);
                    textView8.setMaxLines(1);
                    textView8.setEllipsize(truncateAt);
                    textView8.setPadding(0, AbstractC1604L6x.A05(this, 2), 0, 0);
                    linearLayoutA0G7.addView(textView8);
                    linearLayoutA0G6.addView(linearLayoutA0G7);
                    i6 = i5;
                }
                scrollView2.addView(linearLayoutA0G6);
                linearLayoutA0G5.addView(scrollView2);
                viewFlipper.addView(linearLayoutA0G5);
            }
            this.A00 = viewFlipper;
            ViewParent parent = A24().getParent();
            if (!(parent instanceof ViewGroup) || (viewGroup = (ViewGroup) parent) == null) {
                0sS.A0F("TopicSubscriptionDigestBottomSheet", "LithoView parent is null or not a ViewGroup, content not added");
            } else {
                viewGroup.addView(viewFlipper);
            }
            A1C().setOnKeyListener(new Rsv(this, 2));
        }
    }
}
