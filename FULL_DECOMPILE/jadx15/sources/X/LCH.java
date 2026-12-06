package X;

import android.content.Context;
import android.text.Html;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.iorg.common.upsell.ui.UpsellDialogButton;
import com.facebook.iorg.common.upsell.ui.UpsellDialogContentView;
import com.facebook.iorg.common.upsell.ui.UpsellDialogExtraTitleBarView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCH extends LinearLayout {
    public ViewGroup A00;
    public LinearLayout A01;
    public ProgressBar A02;
    public TextView A03;
    public TextView A04;
    public TextView A05;
    public UpsellDialogButton A06;
    public UpsellDialogButton A07;
    public UpsellDialogButton A08;
    public UpsellDialogContentView A09;
    public UpsellDialogExtraTitleBarView A0A;

    public LCH(Context context) {
        super(context);
        AbstractC1601L6u.A0F(this).inflate(2132805255, this);
        this.A02 = (ProgressBar) findViewById(2131432485);
        this.A05 = AbstractC1600L6t.A0K(this, 2131432480);
        this.A00 = (ViewGroup) findViewById(2131428559);
        this.A04 = AbstractC1600L6t.A0K(this, 2131432479);
        this.A03 = AbstractC1600L6t.A0K(this, 2131432478);
        this.A09 = (UpsellDialogContentView) findViewById(2131432476);
        this.A0A = (UpsellDialogExtraTitleBarView) findViewById(2131432477);
        AbstractC1601L6u.A1I(this, -1, -2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00da  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:42:0x010b  */
    /* JADX WARN: Code duplicated, block: B:44:0x010e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    /* JADX WARN: Code duplicated, block: B:49:0x011a  */
    /* JADX WARN: Code duplicated, block: B:58:0x013b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0159  */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:64:0x019b  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01af  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0218  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003b  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x010b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0117, please report this as an issue */
    public static void A00(Spannable spannable, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, LCH lch, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, boolean z, boolean z2) {
        UpsellDialogExtraTitleBarView upsellDialogExtraTitleBarView;
        UpsellDialogContentView upsellDialogContentView;
        boolean z3;
        boolean z4;
        boolean z5;
        String str12;
        TextView textView;
        TextView textView2;
        lch.A02.setVisibility(8);
        if (i == 0) {
            if (!1S7.A07(str11)) {
                upsellDialogExtraTitleBarView = lch.A0A;
                upsellDialogExtraTitleBarView.A00.getLayoutParams().height = (int) upsellDialogExtraTitleBarView.getResources().getDimension(2132410379);
                upsellDialogExtraTitleBarView.A01.getClass();
                View view = upsellDialogExtraTitleBarView.A00;
                csz.A0o(view);
                csz.A0f(str11);
                SqZ.A02(09E.A04(str11), view, AbstractC1601L6u.A0L(2Qt.A07, new 2Qr(2Qp.A0i)), C5545Mrc.A00);
            }
            if (!1S7.A07(str10)) {
                textView2 = lch.A05;
                textView2.setText(str10);
                textView2.setContentDescription(str10);
                if (z2) {
                    textView2.setTextColor(MaterialYouTheme.getColor(lch.getContext(), 2132345688));
                }
                textView2.setVisibility(0);
            }
            if (!1S7.A07(str6)) {
                textView = lch.A04;
                if (spannable != null) {
                    textView.setText(spannable);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                } else {
                    textView.setText(str6);
                }
                textView.setContentDescription(str6);
                textView.setVisibility(0);
                if (1S7.A07(str10)) {
                    textView.setPadding(textView.getPaddingLeft(), lch.getResources().getDimensionPixelSize(2132410388), textView.getPaddingRight(), textView.getPaddingBottom());
                }
            }
            upsellDialogContentView = lch.A09;
            if (1S7.A07(str) || !1S7.A07(str2)) {
                if (!1S7.A07(str2)) {
                    upsellDialogContentView.A01.setText(str2);
                    upsellDialogContentView.A01.setContentDescription(str2);
                    upsellDialogContentView.A01.setVisibility(0);
                }
                if (!1S7.A07(str3)) {
                    upsellDialogContentView.A02.setText(str3);
                    upsellDialogContentView.A02.setContentDescription(str3);
                }
                upsellDialogContentView.A03.setText(str);
                upsellDialogContentView.A03.setContentDescription(str);
                upsellDialogContentView.setVisibility(0);
            }
            if (!1S7.A07(str4)) {
                TextView textView3 = upsellDialogContentView.A00;
                str12 = str4;
                if (str4 == null) {
                    str12 = "";
                }
                textView3.setText(Html.fromHtml(str12));
                upsellDialogContentView.A00.setContentDescription(str4);
                upsellDialogContentView.A00.setVisibility(0);
            }
            if (!1S7.A08(str5)) {
                TextView textView4 = lch.A03;
                textView4.setText(str5);
                textView4.setVisibility(0);
            }
            if (!1S7.A07(str7)) {
                z3 = onClickListener != null;
            }
            if (!1S7.A07(str8)) {
                z4 = onClickListener2 != null;
            }
            z5 = 1S7.A07(str9) && onClickListener3 != null;
            if (!z3 || z4 || z5) {
                LinearLayout linearLayout = (LinearLayout) lch.requireViewById(2131432468);
                lch.A01 = linearLayout;
                linearLayout.setVisibility(0);
                if (z) {
                    lch.A01.setOrientation(0);
                    View view2 = (UpsellDialogButton) lch.findViewById(2131432487);
                    lch.A07 = view2;
                    lch.A01.removeView(view2);
                    lch.A01.addView((View) lch.A07, 0);
                }
                if (z3) {
                    UpsellDialogButton upsellDialogButtonRequireViewById = lch.requireViewById(2131432484);
                    lch.A06 = upsellDialogButtonRequireViewById;
                    upsellDialogButtonRequireViewById.A01.setText(str7);
                    lch.A06.setContentDescription(str7);
                    lch.A06.setOnClickListener(onClickListener);
                    lch.A06.setVisibility(0);
                }
                if (z4) {
                    UpsellDialogButton upsellDialogButtonRequireViewById2 = lch.requireViewById(2131432487);
                    lch.A07 = upsellDialogButtonRequireViewById2;
                    upsellDialogButtonRequireViewById2.A01.setText(str8);
                    lch.A07.setContentDescription(str8);
                    lch.A07.setOnClickListener(onClickListener2);
                    lch.A07.setVisibility(0);
                    if (z) {
                        lch.A07.setTextColor(MaterialYouTheme.getColor(lch.getContext(), 2132345138));
                    }
                }
                if (z5) {
                    if (!z) {
                        throw 001.A0Q("Should not have 3 horizontal buttons");
                    }
                    UpsellDialogButton upsellDialogButtonRequireViewById3 = lch.requireViewById(2131432488);
                    lch.A08 = upsellDialogButtonRequireViewById3;
                    upsellDialogButtonRequireViewById3.A01.setText(str9);
                    lch.A08.setContentDescription(str9);
                    lch.A08.setOnClickListener(onClickListener3);
                    lch.A08.setVisibility(0);
                }
            }
            return;
        }
        upsellDialogExtraTitleBarView = lch.A0A;
        upsellDialogExtraTitleBarView.A01.getClass();
        View view3 = upsellDialogExtraTitleBarView.A00;
        csz.A0o(view3);
        8f4 r2 = 8f3.A04;
        2Qr r0 = new 2Qr(2Qp.A0i);
        r0.A03(i);
        r0.A01(i);
        SqZ.A07(view3, Fv3.A0I(r0), r2, C5545Mrc.A00);
        upsellDialogExtraTitleBarView.setVisibility(0);
        if (!1S7.A07(str10)) {
            textView2 = lch.A05;
            textView2.setText(str10);
            textView2.setContentDescription(str10);
            if (z2) {
                textView2.setTextColor(MaterialYouTheme.getColor(lch.getContext(), 2132345688));
            }
            textView2.setVisibility(0);
        }
        if (!1S7.A07(str6)) {
            textView = lch.A04;
            if (spannable != null) {
                textView.setText(spannable);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            } else {
                textView.setText(str6);
            }
            textView.setContentDescription(str6);
            textView.setVisibility(0);
            if (1S7.A07(str10)) {
                textView.setPadding(textView.getPaddingLeft(), lch.getResources().getDimensionPixelSize(2132410388), textView.getPaddingRight(), textView.getPaddingBottom());
            }
        }
        upsellDialogContentView = lch.A09;
        if (1S7.A07(str)) {
            if (!1S7.A07(str2)) {
                upsellDialogContentView.A01.setText(str2);
                upsellDialogContentView.A01.setContentDescription(str2);
                upsellDialogContentView.A01.setVisibility(0);
            }
            if (!1S7.A07(str3)) {
                upsellDialogContentView.A02.setText(str3);
                upsellDialogContentView.A02.setContentDescription(str3);
            }
            upsellDialogContentView.A03.setText(str);
            upsellDialogContentView.A03.setContentDescription(str);
            upsellDialogContentView.setVisibility(0);
        } else {
            if (!1S7.A07(str2)) {
                upsellDialogContentView.A01.setText(str2);
                upsellDialogContentView.A01.setContentDescription(str2);
                upsellDialogContentView.A01.setVisibility(0);
            }
            if (!1S7.A07(str3)) {
                upsellDialogContentView.A02.setText(str3);
                upsellDialogContentView.A02.setContentDescription(str3);
            }
            upsellDialogContentView.A03.setText(str);
            upsellDialogContentView.A03.setContentDescription(str);
            upsellDialogContentView.setVisibility(0);
        }
        if (!1S7.A07(str4)) {
            TextView textView5 = upsellDialogContentView.A00;
            str12 = str4;
            if (str4 == null) {
                str12 = "";
            }
            textView5.setText(Html.fromHtml(str12));
            upsellDialogContentView.A00.setContentDescription(str4);
            upsellDialogContentView.A00.setVisibility(0);
        }
        if (!1S7.A08(str5)) {
            TextView textView6 = lch.A03;
            textView6.setText(str5);
            textView6.setVisibility(0);
        }
        if (!1S7.A07(str7)) {
            if (onClickListener != null) {
            }
        }
        if (!1S7.A07(str8)) {
            if (onClickListener2 != null) {
            }
        }
        if (1S7.A07(str9)) {
        }
        if (z3) {
        }
        LinearLayout linearLayout2 = (LinearLayout) lch.requireViewById(2131432468);
        lch.A01 = linearLayout2;
        linearLayout2.setVisibility(0);
        if (z) {
            lch.A01.setOrientation(0);
            View view4 = (UpsellDialogButton) lch.findViewById(2131432487);
            lch.A07 = view4;
            lch.A01.removeView(view4);
            lch.A01.addView((View) lch.A07, 0);
        }
        if (z3) {
            UpsellDialogButton upsellDialogButtonRequireViewById4 = lch.requireViewById(2131432484);
            lch.A06 = upsellDialogButtonRequireViewById4;
            upsellDialogButtonRequireViewById4.A01.setText(str7);
            lch.A06.setContentDescription(str7);
            lch.A06.setOnClickListener(onClickListener);
            lch.A06.setVisibility(0);
        }
        if (z4) {
            UpsellDialogButton upsellDialogButtonRequireViewById5 = lch.requireViewById(2131432487);
            lch.A07 = upsellDialogButtonRequireViewById5;
            upsellDialogButtonRequireViewById5.A01.setText(str8);
            lch.A07.setContentDescription(str8);
            lch.A07.setOnClickListener(onClickListener2);
            lch.A07.setVisibility(0);
            if (z) {
                lch.A07.setTextColor(MaterialYouTheme.getColor(lch.getContext(), 2132345138));
            }
        }
        if (z5) {
            if (!z) {
                throw 001.A0Q("Should not have 3 horizontal buttons");
            }
            UpsellDialogButton upsellDialogButtonRequireViewById6 = lch.requireViewById(2131432488);
            lch.A08 = upsellDialogButtonRequireViewById6;
            upsellDialogButtonRequireViewById6.A01.setText(str9);
            lch.A08.setContentDescription(str9);
            lch.A08.setOnClickListener(onClickListener3);
            lch.A08.setVisibility(0);
        }
    }

    public static void A01(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, LCH lch, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        A00(null, onClickListener, onClickListener2, onClickListener3, lch, null, null, null, null, null, str, str2, str3, str4, str5, str6, 0, z, false);
    }

    public static void A02(View.OnClickListener onClickListener, LCH lch, String str, String str2, String str3, String str4) {
        A00(null, onClickListener, null, null, lch, null, null, null, null, null, str, str2, null, null, str3, str4, 0, false, false);
    }
}
