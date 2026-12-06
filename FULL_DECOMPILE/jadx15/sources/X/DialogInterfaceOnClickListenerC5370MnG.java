package X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.MnG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnClickListenerC5370MnG implements DialogInterface.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 3FW A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ 19I A03;
    public final /* synthetic */ NSG A04;
    public final /* synthetic */ User A05;
    public final /* synthetic */ String A06;

    public DialogInterfaceOnClickListenerC5370MnG(3FW r1, FbUserSession fbUserSession, 19I r3, NSG nsg, User user, String str, int i) {
        this.A02 = fbUserSession;
        this.A05 = user;
        this.A00 = i;
        this.A01 = r1;
        this.A06 = str;
        this.A04 = nsg;
        this.A03 = r3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        InterfaceC6737NTf interfaceC6737NTf;
        Jqc jqc = (Jqc) 19I.A0F(this.A03);
        FbUserSession fbUserSession = this.A02;
        String str = this.A05.A18;
        csz.A0a(str);
        jqc.A01(this.A01, fbUserSession, str, this.A06, "cancel", this.A00);
        NSG nsg = this.A04;
        if (nsg == null || (interfaceC6737NTf = ((C5764MvA) nsg).A00.A0A) == null) {
            return;
        }
        interfaceC6737NTf.ELz();
    }
}
