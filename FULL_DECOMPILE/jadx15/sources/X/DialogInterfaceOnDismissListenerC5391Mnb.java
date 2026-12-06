package X;

import android.app.Dialog;
import android.content.DialogInterface;
import app.hushmessenger.extension.TonePalette;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptActivity;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptIntentHandlerActivity;

/* JADX INFO: renamed from: X.Mnb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnDismissListenerC5391Mnb implements DialogInterface.OnDismissListener {
    public final int $t;
    public final Object A00;

    public DialogInterfaceOnDismissListenerC5391Mnb(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws 0S4 {
        switch (this.$t) {
            case 0:
                ((Runnable) this.A00).run();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                AbstractC5262Mko.A02((Dialog) this.A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AttachReceiptActivity.A1I((AttachReceiptActivity) this.A00);
                break;
            case 3:
                AttachReceiptIntentHandlerActivity.A1H((AttachReceiptIntentHandlerActivity) this.A00);
                break;
            case 4:
                ((C5079Mgc) this.A00).A02.invoke(M6J.A00);
                break;
            case 5:
                ((M8M) this.A00).A00 = false;
                break;
            default:
                4HW.A1R(this.A00);
                break;
        }
    }
}
