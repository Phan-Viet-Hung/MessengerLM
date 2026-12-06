package X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.MnH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnClickListenerC5371MnH implements DialogInterface.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 3FW A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ 19I A03;
    public final /* synthetic */ NSG A04;
    public final /* synthetic */ eSf A05;
    public final /* synthetic */ User A06;
    public final /* synthetic */ String A07;

    public DialogInterfaceOnClickListenerC5371MnH(3FW r1, FbUserSession fbUserSession, 19I r3, NSG nsg, eSf esf, User user, String str, int i) {
        this.A02 = fbUserSession;
        this.A06 = user;
        this.A00 = i;
        this.A01 = r1;
        this.A07 = str;
        this.A05 = esf;
        this.A04 = nsg;
        this.A03 = r3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Jqc jqc = (Jqc) 19I.A0F(this.A03);
        FbUserSession fbUserSession = this.A02;
        String str = this.A06.A18;
        csz.A0a(str);
        jqc.A01(this.A01, fbUserSession, str, this.A07, "confirmed", this.A00);
        this.A05.A00();
        NSG nsg = this.A04;
        if (nsg != null) {
            nsg.Ehn();
            InterfaceC6737NTf interfaceC6737NTf = ((C5764MvA) nsg).A00.A0A;
            if (interfaceC6737NTf != null) {
                interfaceC6737NTf.ELz();
            }
        }
    }
}
