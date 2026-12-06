package X;

import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kl2 extends Vuw implements Function0 {
    public final /* synthetic */ long $channelId;
    public final /* synthetic */ long $communityId;
    public final /* synthetic */ Function0 $dismissBottomSheet;
    public final /* synthetic */ CommunityMessagingInviteLinkData $inviteData;
    public final /* synthetic */ 990 $joinResult;
    public final /* synthetic */ K4q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kl2(K4q k4q, CommunityMessagingInviteLinkData communityMessagingInviteLinkData, 990 r4, Function0 function0, long j, long j2) {
        super(0);
        this.$inviteData = communityMessagingInviteLinkData;
        this.this$0 = k4q;
        this.$channelId = j;
        this.$communityId = j2;
        this.$joinResult = r4;
        this.$dismissBottomSheet = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        String strValueOf;
        long j;
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData = this.$inviteData;
        int iOrdinal = communityMessagingInviteLinkData.A03.ordinal();
        if (iOrdinal != 3 && iOrdinal != 4) {
            strValueOf = communityMessagingInviteLinkData.A0G;
            if (strValueOf == null) {
                j = this.$communityId;
                strValueOf = String.valueOf(j);
            }
        } else if (communityMessagingInviteLinkData.A0A == null || !18k.A1Y(18k.A0Y(((558) 19I.A0F(this.this$0.A06)).A01), 36321700903666910L)) {
            strValueOf = this.$inviteData.A0I;
            csz.A0p(strValueOf);
        } else {
            j = this.$channelId;
            strValueOf = String.valueOf(j);
        }
        K4q k4q = this.this$0;
        Function1 function1 = k4q.A0D;
        C0600Klr c0600Klr = new C0600Klr(6, this.$inviteData, k4q, this.$dismissBottomSheet, this.$joinResult);
        csz.A0o(function1);
        ((J6I) 1DJ.A06(k4q.A03, 99782)).A01(new Hr9(30, c0600Klr, function1, k4q), strValueOf);
        return Unit.INSTANCE;
    }
}
