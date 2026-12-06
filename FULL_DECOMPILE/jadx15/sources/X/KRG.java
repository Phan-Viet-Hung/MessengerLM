package X;

import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRG implements InterfaceC0700KoD {
    public final /* synthetic */ MenuDialogFragment A00;
    public final /* synthetic */ MenuDialogParams A01;

    public KRG(MenuDialogFragment menuDialogFragment, MenuDialogParams menuDialogParams) {
        this.A00 = menuDialogFragment;
        this.A01 = menuDialogParams;
    }

    @Override // X.InterfaceC0700KoD
    public void Ek8(int i, boolean z) {
        MenuDialogFragment.A05(this.A00, this.A01, i);
    }
}
