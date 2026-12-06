package X;

import android.app.AlertDialog;
import android.content.DialogInterface;

/* JADX INFO: renamed from: X.MnY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnClickListenerC5388MnY implements DialogInterface.OnClickListener {
    public static final DialogInterfaceOnClickListenerC5388MnY A00 = new DialogInterfaceOnClickListenerC5388MnY();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AlertDialog alertDialog = AbstractC4600MVz.A00;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AbstractC4600MVz.A00 = null;
    }
}
