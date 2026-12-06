package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X.Mnc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnDismissListenerC5392Mnc implements DialogInterface.OnDismissListener {
    public final /* synthetic */ Uut A00;
    public final /* synthetic */ LG6 A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ WeakReference A03;
    public final /* synthetic */ boolean A04;

    public DialogInterfaceOnDismissListenerC5392Mnc(Uut uut, LG6 lg6, Integer num, WeakReference weakReference, boolean z) {
        this.A03 = weakReference;
        this.A04 = z;
        this.A02 = num;
        this.A00 = uut;
        this.A01 = lg6;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Activity activity;
        Integer num;
        WeakReference weakReference = this.A03;
        if (weakReference != null && this.A04 && (activity = (Activity) weakReference.get()) != null && (num = this.A02) != null) {
            activity.setRequestedOrientation(num.intValue());
        }
        Uut uut = this.A00;
        if (uut != null) {
            uut.A05();
        }
        csz.A0t(dialogInterface, "null cannot be cast to non-null type android.app.Dialog");
        AbstractC5262Mko.A02((Dialog) dialogInterface);
        LG6 lg6 = this.A01;
        int i = LG6.A08;
        DialogInterface.OnDismissListener onDismissListener = lg6.A00;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }
}
