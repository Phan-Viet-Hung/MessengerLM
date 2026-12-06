package X;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: renamed from: X.MTw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4545MTw {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final AlertDialog A00(Context context, int i, boolean z) throws 0Up {
        float fA00 = 18m.A00(context);
        int i2 = (int) (8.0f * fA00);
        int i3 = (int) (16.0f * fA00);
        6wt r2 = AbstractC1600L6t.A0r();
        boolean zA00 = MEJ.Default.A00();
        Number numberA10 = AbstractC1602L6v.A10(r2);
        int iAYS = r2.AYS(MGY.A2d, zA00);
        ProgressBar progressBar = new ProgressBar(context);
        progressBar.setIndeterminate(true);
        progressBar.setPadding(i2, i2, i2, i2);
        TextView textView = new TextView(context);
        textView.setText(context.getString(i));
        textView.setPadding(i2, i2, i2, i2);
        textView.setTextColor(iAYS);
        LinearLayout linearLayoutA0G = AbstractC1601L6u.A0G(context, 0);
        linearLayoutA0G.setGravity(16);
        linearLayoutA0G.setPadding(i3, i3, i3, i3);
        linearLayoutA0G.addView(progressBar);
        linearLayoutA0G.addView(textView);
        AlertDialog alertDialogCreate = AbstractC1603L6w.A09(context, numberA10).setView(linearLayoutA0G).setCancelable(z).create();
        alertDialogCreate.setCanceledOnTouchOutside(z);
        return alertDialogCreate;
    }
}
