package X;

import com.facebook.messaging.groups.threadactions.AdminActionDialogFragment;

/* JADX INFO: renamed from: X.KOc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0023KOc implements Q82 {
    public final /* synthetic */ AdminActionDialogFragment A00;

    public C0023KOc(AdminActionDialogFragment adminActionDialogFragment) {
        this.A00 = adminActionDialogFragment;
    }

    public void EdK() {
        InterfaceC0777KpS interfaceC0777KpS = this.A00.A02;
        if (interfaceC0777KpS != null) {
            interfaceC0777KpS.EdK();
        }
    }

    public void F95() {
        InterfaceC0777KpS interfaceC0777KpS = this.A00.A02;
        if (interfaceC0777KpS != null) {
            interfaceC0777KpS.onSuccess();
        }
    }
}
