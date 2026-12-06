package X;

import android.text.Layout;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: renamed from: X.NBz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6350NBz implements Runnable {
    public static final String __redex_internal_original_name = "EndedCallSurveyFragment$applyCompactPrivacySpacingIfEnabled$$inlined$doOnPreDraw$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ TextView A03;
    public final /* synthetic */ TextView A04;
    public final /* synthetic */ C1645L8m A05;

    public RunnableC6350NBz(View view, View view2, TextView textView, TextView textView2, C1645L8m c1645L8m, int i) {
        this.A01 = view;
        this.A04 = textView;
        this.A03 = textView2;
        this.A02 = view2;
        this.A05 = c1645L8m;
        this.A00 = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:15:0x006c  */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        TextView textView = this.A04;
        Layout layout = textView.getLayout();
        if (layout != null) {
            int height = layout.getHeight();
            TextView textView2 = this.A03;
            Layout layout2 = textView2.getLayout();
            if (layout2 != null) {
                int compoundPaddingTop = textView.getCompoundPaddingTop() + height + textView.getCompoundPaddingBottom() + textView2.getCompoundPaddingTop() + layout2.getHeight() + textView2.getCompoundPaddingBottom();
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                View view = this.A02;
                view.getLocationOnScreen(iArr);
                textView.getLocationOnScreen(iArr2);
                C1645L8m c1645L8m = this.A05;
                int paddingTop = textView.getPaddingTop();
                int i = this.A00;
                if (iArr2[1] + compoundPaddingTop <= iArr[1] + view.getHeight() || paddingTop <= i) {
                    i = paddingTop;
                } else {
                    if (c1645L8m.A01 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    if (!18k.A1Y(1B2.A06(), 72344828569535697L)) {
                        i = paddingTop;
                    }
                }
                if (i != textView.getPaddingTop()) {
                    textView.setPadding(textView.getPaddingLeft(), i, textView.getPaddingRight(), textView.getPaddingBottom());
                }
            }
        }
    }
}
