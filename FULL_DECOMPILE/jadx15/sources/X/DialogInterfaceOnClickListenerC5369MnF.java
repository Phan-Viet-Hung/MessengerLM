package X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.MnF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnClickListenerC5369MnF implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 7jE A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public DialogInterfaceOnClickListenerC5369MnF(Context context, FbUserSession fbUserSession, 7jE r3, String str, String str2, String str3) {
        this.A02 = r3;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = str;
        this.A04 = str2;
        this.A05 = str3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.A02.A00(this.A00, this.A01, this.A03, this.A04, this.A05, true);
    }
}
