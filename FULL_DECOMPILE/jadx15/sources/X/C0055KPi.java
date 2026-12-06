package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember.BlockMemberFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.List;

/* JADX INFO: renamed from: X.KPi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0055KPi implements InterfaceC0805Kpv {
    public final /* synthetic */ long A00;
    public final /* synthetic */ KOW A01;
    public final /* synthetic */ List A02;

    public C0055KPi(KOW kow, List list, long j) {
        this.A01 = kow;
        this.A02 = list;
        this.A00 = j;
    }

    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) {
        KOW kow = this.A01;
        BFC bfc = kow.A0B;
        List list = this.A02;
        long j = this.A00;
        FbUserSession fbUserSession = kow.A02;
        csz.A0f(fbUserSession);
        KOW kow2 = bfc.A03;
        if (kow2 != null) {
            if (list.size() == 1) {
                UserKey userKey = ((User) list.get(0)).A0p;
                ((2Sn) 19I.A0F(kow2.A07)).A00(kow2.A00, kow2.A02, userKey).A03(new KKW(kow2, 4));
            } else {
                BlockMemberFragment blockMemberFragmentA05 = BlockMemberFragment.A05(18k.A0S(kow2.A08), JGJ.A0E);
                blockMemberFragmentA05.A1L(kow2.A01, "BlockMemberFragment");
                blockMemberFragmentA05.A06 = new JjA(kow2);
            }
            kow2.dismiss();
            JGz jGz = bfc.A01;
            Context context = bfc.A00;
            if (jGz == null || context == null) {
                return;
            }
            1DJ.A06(fbUserSession, 115237);
            K63.A07(jGz, fbUserSession, JGJ.A0E, String.valueOf(j));
        }
    }
}
