package X;

import android.view.View;
import com.facebook.messaging.friending.bottomsheet.FriendRequestReportBlockBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.UserKey;

/* JADX INFO: renamed from: X.KPh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0054KPh implements InterfaceC0805Kpv {
    public final /* synthetic */ FriendRequestReportBlockBottomSheetFragment A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public C0054KPh(FriendRequestReportBlockBottomSheetFragment friendRequestReportBlockBottomSheetFragment, String str, String str2) {
        this.A00 = friendRequestReportBlockBottomSheetFragment;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        FriendRequestReportBlockBottomSheetFragment friendRequestReportBlockBottomSheetFragment = this.A00;
        String str = this.A02;
        String str2 = this.A01;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        UserKey userKeyA0U = 4HW.A0U(str);
        4HX.A0N().A00(friendRequestReportBlockBottomSheetFragment.requireContext(), ((BaseMigBottomSheetDialogFragment) friendRequestReportBlockBottomSheetFragment).fbUserSession, userKeyA0U).A03(new KKX(friendRequestReportBlockBottomSheetFragment, str, str2));
        K4G.A00(2lG.A0M, ((BaseMigBottomSheetDialogFragment) friendRequestReportBlockBottomSheetFragment).fbUserSession, 18l.A0Z(str), (String) null);
        friendRequestReportBlockBottomSheetFragment.A1O();
    }
}
