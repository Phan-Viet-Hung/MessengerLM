package X;

import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KQp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0087KQp implements Hlz {
    public final /* synthetic */ ChannelJoiningBottomSheetDialogFragment A00;

    public C0087KQp(ChannelJoiningBottomSheetDialogFragment channelJoiningBottomSheetDialogFragment) {
        this.A00 = channelJoiningBottomSheetDialogFragment;
    }

    public 1Jx Ac0(1PS r24, MigColorScheme migColorScheme) {
        boolean zA1Q = 18m.A1Q(r24, migColorScheme);
        2JR r10 = 2JR.A05;
        1Rt r4 = 2H1.A0O(2QL.A02(1Rt.A02), Fv8.A0p());
        ChannelJoiningBottomSheetDialogFragment channelJoiningBottomSheetDialogFragment = this.A00;
        ArrayList arrayListA0z = 001.A0z();
        String strA0M = r24.A0M(2132020461);
        arrayListA0z.add(new FzO(new 2LP((1PS) null, (Function0) null, Hju.A02(channelJoiningBottomSheetDialogFragment, 84)), (1Rt) null, B4p.A03, migColorScheme, strA0M, zA1Q, false));
        return new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r10, (5tT) null, (String) null, arrayListA0z, false);
    }
}
