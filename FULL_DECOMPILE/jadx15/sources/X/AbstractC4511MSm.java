package X;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.dsp.core.ColorData;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MSm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4511MSm {
    /* JADX WARN: Code duplicated, block: B:41:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    public static final void A00(65P r17, MN8 mn8, MN8 mn9, CharSequence charSequence, CharSequence charSequence2) {
        int i;
        int i2;
        int i3;
        int i4;
        Button button;
        String string;
        Activity activity;
        String str = null;
        NS1 ns1A00 = AbstractC5253Mkf.A00(r17);
        1f1 r2 = AbstractC5250Mkc.A03(ns1A00);
        ColorData colorDataAYT = AbstractC1652L8t.A00(r2).AYT(3IL.A0W);
        if (colorDataAYT != null) {
            i = colorDataAYT.A01;
            i2 = colorDataAYT.A00;
        } else {
            i = -1;
            i2 = -1;
        }
        ColorData colorDataAYT2 = AbstractC1652L8t.A00(r2).AYT(3IL.A09);
        if (colorDataAYT2 != null) {
            i3 = colorDataAYT2.A01;
            i4 = colorDataAYT2.A00;
        } else {
            i3 = i;
            i4 = i2;
        }
        boolean zDwR = ns1A00.DwR();
        Context contextA05 = Fv3.A05(r17);
        int i5 = i;
        if ((contextA05 instanceof Activity) && (activity = (Activity) contextA05) != null && (activity.isFinishing() || activity.isDestroyed())) {
            return;
        }
        int i6 = R.style.Theme.Material.Light.Dialog.Alert;
        if (zDwR) {
            i6 = R.style.Theme.Material.Dialog.Alert;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(contextA05, i6);
        boolean z = true;
        builder.setCancelable(true);
        if (charSequence != null && (string = charSequence.toString()) != null) {
            Context context = builder.getContext();
            csz.A0a(context);
            int iApplyDimension = (int) TypedValue.applyDimension(1, 24.0f, 7Bs.A0D(context));
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 18.0f, 7Bs.A0D(context));
            TextView textView = new TextView(context, null, R.attr.textAppearanceMedium);
            textView.setText(string);
            textView.setTypeface(L9F.A00(context, "sans-serif-medium", 0));
            textView.setTextColor(zDwR ? -1 : -14277082);
            textView.setPadding(iApplyDimension, iApplyDimension2, iApplyDimension, 0);
            064.A0M(textView, true);
            builder.setCustomTitle(textView);
        }
        String string2 = charSequence2.toString();
        if (string2 != null) {
            builder.setMessage(string2);
        }
        CharSequence charSequence3 = mn8.A01;
        DialogInterface.OnClickListener onClickListener = mn8.A00;
        csz.A0q(charSequence3, 0);
        csz.A0q(onClickListener, 1);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.setPositiveButton(charSequence3, onClickListener);
        if (mn9 != null) {
            CharSequence charSequence4 = mn9.A01;
            DialogInterface.OnClickListener onClickListener2 = mn9.A00;
            str = "default";
            csz.A0q(charSequence4, 0);
            csz.A0q(onClickListener2, 1);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.setNegativeButton(charSequence4, onClickListener2);
        } else {
            z = false;
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.show();
        Button button2 = alertDialogCreate.getButton(-1);
        if (button2 != null) {
            if (i3 == -1 || i4 == -1) {
                if (zDwR) {
                    i = i2;
                }
                i3 = i;
            } else {
                if (zDwR) {
                    i3 = i4;
                }
                if (i3 == -1) {
                    if (zDwR) {
                        i = i2;
                    }
                    i3 = i;
                }
            }
            button2.setTextColor(i3);
        }
        if (!z || (button = alertDialogCreate.getButton(-2)) == null) {
            return;
        }
        if ("cancel".equals(str)) {
            if (zDwR) {
            }
            button.setTextColor(i5);
        } else if (!zDwR) {
            i2 = i5;
        }
        i5 = i2;
        button.setTextColor(i5);
    }
}
