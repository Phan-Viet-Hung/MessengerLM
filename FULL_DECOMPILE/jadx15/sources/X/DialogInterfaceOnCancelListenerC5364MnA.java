package X;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MnA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnCancelListenerC5364MnA implements DialogInterface.OnCancelListener {
    public final /* synthetic */ Function1 A00;
    public final /* synthetic */ boolean A01;

    public DialogInterfaceOnCancelListenerC5364MnA(boolean z, Function1 function1) {
        this.A00 = function1;
        this.A01 = z;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.A00.invoke(this.A01 ? M6H.A00 : M6Q.A00);
    }
}
