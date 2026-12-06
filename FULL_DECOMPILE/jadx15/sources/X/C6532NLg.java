package X;

import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NLg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6532NLg extends Vuw implements Function0 {
    public final /* synthetic */ SpannableString $content;
    public final /* synthetic */ Function0 $dismissToast;
    public final /* synthetic */ View $parentView;
    public final /* synthetic */ 2Vu $popupWindow;
    public final /* synthetic */ boolean $showPopup;
    public final /* synthetic */ 2Gk $this_usePopupWindow;
    public final /* synthetic */ int $gravity = 48;
    public final /* synthetic */ int $positionX = 0;
    public final /* synthetic */ int $positionY = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6532NLg(SpannableString spannableString, View view, 2Gk r5, 2Vu r6, Function0 function0, boolean z) {
        super(0);
        this.$showPopup = z;
        this.$this_usePopupWindow = r5;
        this.$content = spannableString;
        this.$popupWindow = r6;
        this.$parentView = view;
        this.$dismissToast = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$showPopup) {
            View lithoView = new LithoView(this.$this_usePopupWindow.A0D, (AttributeSet) null);
            SpannableString spannableString = this.$content;
            C6556NMe c6556NMeA02 = C6556NMe.A02(this.$dismissToast, 103);
            csz.A0n(spannableString);
            C2720LhU c2720LhU = new C2720LhU();
            c2720LhU.A00 = spannableString;
            c2720LhU.A01 = c6556NMeA02;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c2720LhU);
            ((PopupWindow) this.$popupWindow.getValue()).setContentView(lithoView);
            PopupWindow popupWindow = (PopupWindow) this.$popupWindow.getValue();
            View view = this.$parentView;
            popupWindow.setWidth(view != null ? view.getWidth() : 0);
            View view2 = this.$parentView;
            if (view2 != null) {
                ((PopupWindow) this.$popupWindow.getValue()).showAtLocation(view2, this.$gravity, this.$positionX, this.$positionY);
            }
        }
        return Fv3.A0K(C6556NMe.A02(this.$popupWindow, 104));
    }
}
