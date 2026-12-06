package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.hosting.screens.MSGAppScreenConfig;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.adscontextprovider.adminmessage.AdDetailsAdminMessageCta;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ImmutableMultimap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;

/* JADX INFO: renamed from: X.KRk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0108KRk implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final String A01;

    public C0108KRk(String str, Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        UqZ uqZ;
        int i;
        int i2;
        String strA00;
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment;
        switch (this.$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                6BW r7 = (6BW) mailboxNullable.value;
                if (r7 != null) {
                    ArrayList<JVl> arrayListA0z = 001.A0z();
                    int iA04 = 18k.A04(r7);
                    int iA05 = 0;
                    while (iA05 < iA04) {
                        JVl jVl = new JVl();
                        jVl.A02 = HqC.A0B(r7, iA05);
                        String strA01 = 6BW.A00(r7, iA05);
                        if (strA01 == null) {
                            throw 001.A0P();
                        }
                        jVl.A03 = strA01;
                        jVl.A01 = r7.resultSet.getLong(iA05, 2);
                        String strA02 = 6BW.A01(r7, iA05);
                        if (strA02 == null) {
                            throw 001.A0P();
                        }
                        jVl.A04 = strA02;
                        jVl.A00 = r7.resultSet.getInteger(iA05, 4);
                        jVl.A05 = r7.resultSet.getBoolean(iA05, 5);
                        iA05 = 7Bs.A05(jVl, arrayListA0z, iA05);
                    }
                    if (!arrayListA0z.isEmpty()) {
                        AwW awW = new AwW();
                        UlY ulY = (UlY) this.A00;
                        ThreadSummary threadSummary = ulY.A08.A00.A0f;
                        for (JVl jVl2 : arrayListA0z) {
                            awW.A03(new Reaction(jVl2.A04, 2og.A00(Integer.valueOf(jVl2.A00))), ulY.A01(threadSummary, jVl2.A01, jVl2.A05));
                        }
                        ulY.A07.A02(arrayListA0z.size(), "success", false, false, -1, false);
                        ImmutableMultimap immutableMultimapA00 = awW.A00();
                        csz.A0a(immutableMultimapA00);
                        if (immutableMultimapA00.isEmpty()) {
                            return;
                        }
                        String str = ulY.A0B;
                        String str2 = this.A01;
                        if (csz.areEqual(str, str2)) {
                            ulY.A0A = immutableMultimapA00;
                            ulY.A01.post(new RunnableC0360Kbh(ulY, immutableMultimapA00, str2));
                            return;
                        }
                        return;
                    }
                }
                UlY ulY2 = (UlY) this.A00;
                String str3 = this.A01;
                if (mailboxNullable.value == null) {
                    0sS.A0F(4HV.A00(456), "Reaction load returned null result");
                    uqZ = ulY2.A07;
                    i = -1;
                    i2 = 0;
                    strA00 = 000.A00(606);
                } else {
                    uqZ = ulY2.A07;
                    i = -1;
                    i2 = 0;
                    strA00 = "empty";
                }
                uqZ.A02(i2, strA00, i2, i2, i, i2);
                if (csz.areEqual(ulY2.A0B, str3)) {
                    ulY2.A0A = null;
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                if (!001.A1V(obj)) {
                    throw 001.A0X(0SF.A0o(this.A01, "AdvancedCrypto", 4HW.A10((ThreadKey) this.A00)));
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Long nullableLong = ((6BW) obj).resultSet.getNullableLong(0, 11);
                AdDetailsAdminMessageCta adDetailsAdminMessageCta = (AdDetailsAdminMessageCta) this.A00;
                FbUserSession fbUserSession = adDetailsAdminMessageCta.A01;
                String str4 = this.A01;
                String strValueOf = String.valueOf(nullableLong);
                csz.A0n(fbUserSession);
                csz.A0o(str4);
                0K2 r3 = 1Nf.A00(fbUserSession).A5Z("messenger_business_ctm_admin_text_click");
                if (r3.isSampled()) {
                    18k.A1M(r3, ANQ.A00(703));
                    HxK hxK = new HxK();
                    hxK.A07("thread_id", str4);
                    hxK.A07("ad_id", strValueOf);
                    18o.A0I(r3, hxK, fbUserSession);
                }
                if (nullableLong != null) {
                    Context context = adDetailsAdminMessageCta.A00;
                    QML.A00(context);
                    MSGAppScreenConfig mSGAppScreenConfig = new MSGAppScreenConfig(new QOK());
                    HashMap mapA12 = 001.A12();
                    HashMap mapA13 = 001.A12();
                    HashMap mapA14 = 001.A12();
                    new BitSet(0);
                    ThreadKey threadKey = adDetailsAdminMessageCta.A03;
                    mapA12.put("consumer_id", 4HW.A11(threadKey));
                    mapA12.put("business_id", HqA.A0j(threadKey));
                    mapA12.put("ad_id", nullableLong);
                    Jca.A00(context, mSGAppScreenConfig, mapA14, mapA13, mapA12);
                    return;
                }
                return;
            default:
                if (((990) obj).A00 == 0) {
                    Bx2 bx2 = Bx2.A00;
                    channelNotificationGroupInviteFragment = (ChannelNotificationGroupInviteFragment) this.A00;
                    bx2.A0V(((BaseMigBottomSheetDialogFragment) channelNotificationGroupInviteFragment).fbUserSession, "public_chats:direct_invite_accept_notification", (String) null, (String) null, InterfaceC0811Kq1.A00(channelNotificationGroupInviteFragment.A05, ChannelNotificationGroupInviteFragment.A06, 0));
                    channelNotificationGroupInviteFragment.A29(this.A01);
                } else {
                    channelNotificationGroupInviteFragment = (BaseGroupInviteLinkJoinFragment) this.A00;
                    channelNotificationGroupInviteFragment.A1P();
                    InterfaceC0787Kpc interfaceC0787Kpc = ((BaseGroupInviteLinkJoinFragment) channelNotificationGroupInviteFragment).A01;
                    if (interfaceC0787Kpc != null) {
                        interfaceC0787Kpc.Ftx(2132024554);
                    }
                }
                5v9[] r0 = ChannelNotificationGroupInviteFragment.A06;
                Xy7 xy7 = ((BaseGroupInviteLinkJoinFragment) channelNotificationGroupInviteFragment).A00;
                if (xy7 != null) {
                    xy7.Fxb();
                    return;
                }
                return;
        }
    }
}
