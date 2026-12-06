package X;

import android.R;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.patterns.multiselect.FDSMultiSelectPatternBottomSheetDialogFragment;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import com.facebook.payments.checkout.errors.model.CallToAction;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.presence.status.creation.location.impl.StatusLocationPickerFragment;

/* JADX INFO: renamed from: X.Mne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnShowListenerC5394Mne implements DialogInterface.OnShowListener {
    public final int $t;
    public final Object A00;

    public DialogInterfaceOnShowListenerC5394Mne(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        Window window;
        switch (this.$t) {
            case 0:
                if (dialogInterface != null && (window = ((Dialog) dialogInterface).getWindow()) != null) {
                    T4Y t4y = (T4Y) this.A00;
                    window.setBackgroundDrawable(t4y);
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.addUpdateListener(t4y.getAnimatorListener());
                    valueAnimator.setRepeatCount(0);
                    valueAnimator.setDuration(200L);
                    valueAnimator.setFloatValues(0.0f, 1.0f);
                    AbstractC1601L6u.A1C(valueAnimator);
                    0Hq.A00(valueAnimator);
                    break;
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0t(dialogInterface, "null cannot be cast to non-null type androidx.appcompat.app.AlertDialog");
                Vw9 vw9 = (Vw9) dialogInterface;
                View viewFindViewById = vw9.findViewById(2131427551);
                if (viewFindViewById != null) {
                    064.A0F(viewFindViewById, new 5xO());
                }
                Button button = vw9.A00.A0H;
                if (button != null) {
                    TypedArray typedArrayObtainStyledAttributes = ((Vv3) this.A00).A00.A0Q.obtainStyledAttributes(null, new int[]{R.attr.textColor}, 2130968668, 0);
                    csz.A0a(typedArrayObtainStyledAttributes);
                    int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                    typedArrayObtainStyledAttributes.recycle();
                    button.setTextColor(color);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                M2C m2c = ((FDSMultiSelectPatternBottomSheetDialogFragment) this.A00).A00;
                if (m2c != null) {
                    001.A0W(AbstractC4586MVl.A01, m2c.A00);
                }
                break;
            case 3:
                Button button2 = ((Vw9) this.A00).A00.A0H;
                if (button2 != null) {
                    button2.setEnabled(false);
                }
                break;
            case 4:
                PaymentsErrorActionDialog paymentsErrorActionDialog = (PaymentsErrorActionDialog) this.A00;
                paymentsErrorActionDialog.A04.A07(paymentsErrorActionDialog.A05, paymentsErrorActionDialog.A03.A08, "error_flow_step");
                paymentsErrorActionDialog.A04.A03(PaymentsFlowStep.A0d, paymentsErrorActionDialog.A05, paymentsErrorActionDialog.A03.A01());
                Button button3 = paymentsErrorActionDialog.A01.A00.A0H;
                CallToAction callToActionA00 = paymentsErrorActionDialog.A03.A00();
                Context context = paymentsErrorActionDialog.A00;
                1js r5 = 1js.A01;
                1k9 r4 = 1k7.A02;
                button3.setTextColor(r4.A04(context, r5));
                button3.setOnClickListener(new ViewOnClickListenerC5439Mpu(1, paymentsErrorActionDialog, button3, callToActionA00));
                CallToAction callToAction = paymentsErrorActionDialog.A03.A02;
                Button button4 = paymentsErrorActionDialog.A01.A00.A0F;
                button4.setTextColor(r4.A04(paymentsErrorActionDialog.A00, r5));
                button4.setOnClickListener(new ViewOnClickListenerC5439Mpu(2, paymentsErrorActionDialog, button4, callToAction));
                break;
            case 5:
                StatusLocationPickerFragment statusLocationPickerFragment = (StatusLocationPickerFragment) this.A00;
                if (statusLocationPickerFragment.A00 != -1) {
                    Context context2 = statusLocationPickerFragment.getContext();
                    boolean z = false;
                    if (context2 != null && (07q.A00(context2, "android.permission.ACCESS_FINE_LOCATION") == 0 || 07q.A00(context2, "android.permission.ACCESS_COARSE_LOCATION") == 0)) {
                        z = true;
                    }
                    statusLocationPickerFragment.A07 = z;
                    statusLocationPickerFragment.A06 = "";
                    StatusLocationPickerFragment.A07(statusLocationPickerFragment);
                }
                break;
            default:
                4HW.A1R(this.A00);
                break;
        }
    }
}
