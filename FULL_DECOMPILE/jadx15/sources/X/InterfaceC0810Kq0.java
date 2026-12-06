package X;

import android.net.Uri;
import android.util.LruCache;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;

/* JADX INFO: renamed from: X.Kq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface InterfaceC0810Kq0 {
    public static final CommunityMessagingInviteLinkData A00;

    static {
        Integer num = 0Rv.A00;
        CommunityMessagingFbGroupType communityMessagingFbGroupType = CommunityMessagingFbGroupType.A03;
        JF0 jf0 = JF0.A03;
        Integer num2 = 0Rv.A01;
        LruCache lruCache = 09E.A00;
        A00 = new CommunityMessagingInviteLinkData(Uri.parse("https://www.facebook.com/images/groups/groups-default-cover-photo-2x.png"), Uri.parse("https://www.facebook.com/images/groups/groups-default-cover-photo-2x.png"), jf0, (2sH) null, communityMessagingFbGroupType, (2hn) null, num, num, num2, 123L, (Long) null, 1234L, (Long) null, (Long) null, "Discussion, questions, feedback and sharing related to pinnacles biking community.", "LOL", "When you join the chat, you'll be able to send messages and receive notifications. If it becomes full and you're inactive, you may have to join again.", "LOL", "To chat in Desert Rides, join Bay Area Biking", 23456, true, false, false, false, false);
    }

    static CommunityMessagingInviteLinkData A00(CommunityMessagingInviteLinkData communityMessagingInviteLinkData, Long l, Long l2) {
        if (l == null || l.longValue() <= 0) {
            return communityMessagingInviteLinkData;
        }
        boolean z = communityMessagingInviteLinkData.A0K;
        boolean z2 = communityMessagingInviteLinkData.A0L;
        Long l3 = communityMessagingInviteLinkData.A0A;
        Uri uri = communityMessagingInviteLinkData.A01;
        Long l4 = communityMessagingInviteLinkData.A0C;
        Uri uri2 = communityMessagingInviteLinkData.A02;
        Integer num = communityMessagingInviteLinkData.A07;
        Integer num2 = communityMessagingInviteLinkData.A08;
        Integer num3 = communityMessagingInviteLinkData.A09;
        String str = communityMessagingInviteLinkData.A0F;
        String str2 = communityMessagingInviteLinkData.A0G;
        CommunityMessagingFbGroupType communityMessagingFbGroupType = communityMessagingInviteLinkData.A05;
        Long l5 = communityMessagingInviteLinkData.A0E;
        2sH r9 = communityMessagingInviteLinkData.A04;
        boolean z3 = communityMessagingInviteLinkData.A0M;
        boolean z4 = communityMessagingInviteLinkData.A0N;
        String str3 = communityMessagingInviteLinkData.A0H;
        String str4 = communityMessagingInviteLinkData.A0I;
        JF0 jf0 = communityMessagingInviteLinkData.A03;
        boolean z5 = communityMessagingInviteLinkData.A0O;
        return new CommunityMessagingInviteLinkData(uri, uri2, jf0, r9, communityMessagingFbGroupType, communityMessagingInviteLinkData.A06, num, num2, num3, l3, l, l4, l2, l5, str, str2, str3, str4, communityMessagingInviteLinkData.A0J, communityMessagingInviteLinkData.A00, z, z2, z3, z4, z5);
    }
}
