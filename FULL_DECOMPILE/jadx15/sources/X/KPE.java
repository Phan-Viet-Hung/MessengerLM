package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPE implements InterfaceC0754Kp5 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ KNJ A02;
    public final /* synthetic */ I0i A03;
    public final /* synthetic */ User A04;
    public final /* synthetic */ boolean A05;

    public KPE(Context context, FbUserSession fbUserSession, KNJ knj, I0i i0i, User user, boolean z) {
        this.A03 = i0i;
        this.A00 = context;
        this.A04 = user;
        this.A01 = fbUserSession;
        this.A05 = z;
        this.A02 = knj;
    }

    @Override // X.InterfaceC0754Kp5
    public void F53(ServiceException serviceException) {
        I0i i0i = this.A03;
        i0i.A0J = false;
        Context context = i0i.A01;
        if (context != null) {
            if (!this.A05 || (i0i.isAdded() && ((Fragment) i0i).mView != null)) {
                ANR.A17(context, 2132021640, 0);
                I0i.A07(i0i, this.A04, 0Rv.A0C);
            }
        }
    }

    @Override // X.InterfaceC0754Kp5
    public void FA4() {
        I0i i0i = this.A03;
        i0i.A0J = false;
        19I.A0F(i0i.A0Q);
        JVn jVnA01 = K2z.A01(this.A00, I0i.A04(i0i), "profile_in_messenger_thread_action", this.A04.A18);
        jVnA01.A02 = "remove_from_group";
        jVnA01.A00();
        if (!this.A05 || (i0i.isAdded() && ((Fragment) i0i).mView != null)) {
            I0i.A07(i0i, I0i.A03(i0i), 0Rv.A0C);
            this.A02.EZf("remove_group_exit");
        }
    }
}
