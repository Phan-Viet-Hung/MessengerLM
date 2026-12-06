package X;

import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.StoryPreviewPopupActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NC6 implements Runnable {
    public static final String __redex_internal_original_name = "StoryPreviewPopupActivity$buildMenuWithPlugin$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FrameLayout A02;
    public final /* synthetic */ 19I A03;
    public final /* synthetic */ Oht A04;
    public final /* synthetic */ StoryPreviewPopupActivity A05;
    public final /* synthetic */ List A06;

    public NC6(View view, FrameLayout frameLayout, 19I r3, Oht oht, StoryPreviewPopupActivity storyPreviewPopupActivity, List list, float f) {
        this.A01 = view;
        this.A00 = f;
        this.A05 = storyPreviewPopupActivity;
        this.A02 = frameLayout;
        this.A06 = list;
        this.A03 = r3;
        this.A04 = oht;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:22:0x00cb  */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        int iA04;
        View view = this.A01;
        int bottom = view.getBottom() - view.getPaddingBottom();
        int left = view.getLeft();
        float f = this.A00;
        int i = (int) (6.0f * f);
        float f2 = 12.0f * f;
        int i2 = (int) (8.0f * f);
        int i3 = (int) (20.0f * f);
        int i4 = (int) (16.0f * f);
        int i5 = (int) (f * 200.0f);
        StoryPreviewPopupActivity storyPreviewPopupActivity = this.A05;
        int i6 = i + bottom;
        int i7 = (7Bs.A0D(storyPreviewPopupActivity).heightPixels - i6) - i4;
        if (i7 < 0) {
            i7 = 0;
        }
        LinearLayout linearLayout = new LinearLayout(storyPreviewPopupActivity);
        List<PBb> list = this.A06;
        19I r0 = this.A03;
        Oht oht = this.A04;
        linearLayout.setOrientation(1);
        linearLayout.setMinimumWidth(i5);
        if (storyPreviewPopupActivity.A05 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        if (18k.A1Y(1B2.A06(), 72344124191161577L)) {
            View lithoView = new LithoView(new 1PS(storyPreviewPopupActivity, (1uG) null, (1Pk) null), (AttributeSet) null);
            String string = storyPreviewPopupActivity.getString(2132019350);
            MigColorScheme migColorSchemeA0W = ANS.A0W(storyPreviewPopupActivity.A0F);
            C2675Lgl c2675Lgl = new C2675Lgl();
            c2675Lgl.A01 = string;
            c2675Lgl.A00 = migColorSchemeA0W;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            20b r1 = ComponentTree.A01(storyPreviewPopupActivity, storyPreviewPopupActivity);
            r1.A04 = c2675Lgl;
            AbstractC1600L6t.A1S(r1, lithoView);
            AbstractC1601L6u.A1I(lithoView, -1, -2);
            linearLayout.addView(lithoView);
        }
        for (PBb pBb : list) {
            1i4 r2 = pBb.A00();
            if (r2 != 1i4.A4A) {
                try {
                    iA04 = 19I.A07(r0).A04(r2);
                    if (iA04 == 0) {
                        iA04 = 2132476478;
                    }
                } catch (IllegalArgumentException e) {
                    0sS.A0O("StoryPreviewPopupActivity", e, "Icon not available in SIZE_32; falling back to default icon");
                }
            } else {
                iA04 = 2132476478;
            }
            String str = pBb.A02;
            NnV nnV = new NnV(53, pBb, oht, storyPreviewPopupActivity);
            LinearLayout linearLayoutA0G = AbstractC1601L6u.A0G(storyPreviewPopupActivity, 0);
            linearLayoutA0G.setGravity(16);
            linearLayoutA0G.setPadding(i3, i2, i3, i2);
            AbstractC1601L6u.A1I(linearLayoutA0G, -1, -2);
            TextView textView = new TextView(storyPreviewPopupActivity);
            textView.setText(str);
            0MK r3 = storyPreviewPopupActivity.A0F.A00;
            AbstractC1601L6u.A1L(textView, HqA.A0V(r3));
            textView.setTextSize(1, 16.0f);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            AbstractC1601L6u.A1J(textView, 0, -2);
            linearLayoutA0G.addView(textView);
            ImageView imageView = new ImageView(storyPreviewPopupActivity);
            imageView.setImageResource(iA04);
            imageView.setColorFilter(HqA.A0V(r3).ChD());
            imageView.setImportantForAccessibility(2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i4);
            layoutParams.setMarginStart(i3);
            imageView.setLayoutParams(layoutParams);
            linearLayoutA0G.addView(imageView);
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(-3355444);
            csz.A0a(colorStateListValueOf);
            ShapeDrawable shapeDrawableA0O = AbstractC1602L6v.A0O();
            AbstractC1600L6t.A1M(shapeDrawableA0O, -1);
            linearLayoutA0G.setBackground(new RippleDrawable(colorStateListValueOf, null, shapeDrawableA0O));
            linearLayoutA0G.setClickable(true);
            linearLayoutA0G.setFocusable(true);
            ViewOnClickListenerC5443Mpy.A00(linearLayoutA0G, nnV, 13);
            linearLayout.addView(linearLayoutA0G);
        }
        ScrollView scrollView = new ScrollView(storyPreviewPopupActivity);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, i7);
        layoutParams2.gravity = 8388659;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i6;
        layoutParams2.setMarginStart(left);
        scrollView.setLayoutParams(layoutParams2);
        Dhh.A14(scrollView, ANS.A0W(storyPreviewPopupActivity.A0F).BEe());
        scrollView.setClipToOutline(true);
        scrollView.setOutlineProvider(new C1719LBl(f2, 1));
        scrollView.setClickable(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(linearLayout);
        storyPreviewPopupActivity.A03 = scrollView;
        this.A02.addView(scrollView);
        View view2 = storyPreviewPopupActivity.A03;
        if (view2 != null) {
            view2.post(new NAJ(storyPreviewPopupActivity, i7));
        }
    }
}
