package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.ChannelMember;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KS0 implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    public KS0(Object obj, Object obj2, String str, int i, boolean z) {
        this.$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = obj2;
        this.A03 = z;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        KUY kuy;
        NotificationScope notificationScope;
        String str;
        ChannelMember channelMember;
        Object obj2;
        switch (this.$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null) {
                    return;
                }
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                String str2 = this.A02;
                ThreadKey threadKey = (ThreadKey) this.A01;
                boolean z2 = this.A03;
                0K2 r2 = 1Nf.A00(fbUserSession).A5Z(18j.A00(414));
                if (r2.isSampled()) {
                    r2.A9w("picker_type", "chat_colors_picker");
                    r2.A9w("thread_key", obj2.toString());
                    r2.A9w("nav_source", str2);
                    Fv6.A1A(r2, threadKey.A1G());
                    HqA.A1C(r2, obj2.toString());
                    r2.A7P("is_cutover", Boolean.valueOf(z2));
                    r2.EAs();
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 != null) {
                    Jpl jpl = (Jpl) this.A00;
                    String str3 = this.A02;
                    boolean z3 = this.A03;
                    JoR joR = (JoR) this.A01;
                    6BW r12 = (6BW) mailboxNullable2.value;
                    if (r12 != null) {
                        ArrayList arrayListA0z = 001.A0z();
                        LinkedHashSet linkedHashSetA18 = 4HW.A18();
                        ArrayList<JVt> arrayListA0z2 = 001.A0z();
                        int iA04 = 18k.A04(r12);
                        int iA05 = 0;
                        while (iA05 < iA04) {
                            JVt jVt = new JVt();
                            String string = r12.resultSet.getString(iA05, 0);
                            if (string == null) {
                                throw 001.A0P();
                            }
                            jVt.A0A = string;
                            String strA00 = 6BW.A00(r12, iA05);
                            if (strA00 == null) {
                                throw 001.A0P();
                            }
                            jVt.A08 = strA00;
                            String strA0n = ANS.A0n(r12, iA05);
                            if (strA0n == null) {
                                throw 001.A0P();
                            }
                            jVt.A09 = strA0n;
                            jVt.A0B = 6BW.A01(r12, iA05);
                            jVt.A01 = r12.resultSet.getInteger(iA05, 4);
                            String strA02 = 6BW.A02(r12, iA05);
                            if (strA02 == null) {
                                throw 001.A0P();
                            }
                            jVt.A07 = strA02;
                            jVt.A04 = r12.resultSet.getNullableBoolean(iA05, 6);
                            jVt.A03 = r12.resultSet.getNullableBoolean(iA05, 7);
                            jVt.A06 = r12.resultSet.getNullableBoolean(iA05, 8);
                            String string2 = r12.resultSet.getString(iA05, 9);
                            if (string2 == null) {
                                throw 001.A0P();
                            }
                            jVt.A0C = string2;
                            jVt.A00 = r12.resultSet.getInteger(iA05, 10);
                            jVt.A0D = r12.resultSet.getString(iA05, 11);
                            jVt.A0E = r12.resultSet.getString(iA05, 12);
                            jVt.A0F = r12.resultSet.getString(iA05, 13);
                            jVt.A05 = r12.resultSet.getNullableBoolean(iA05, 14);
                            jVt.A02 = r12.resultSet.getNullableBoolean(iA05, 15);
                            iA05 = 7Bs.A05(jVt, arrayListA0z2, iA05);
                        }
                        for (JVt jVt2 : arrayListA0z2) {
                            String str4 = jVt2.A0A;
                            boolean zA0o = 002.A0o(str4.length());
                            String str5 = jVt2.A08;
                            if (str5.length() != 0) {
                                if (zA0o) {
                                    HashSet hashSetA13 = 001.A13();
                                    Boolean bool = jVt2.A02;
                                    Member member = new Member((6Wi) null, (1BH) null, (Integer) null, (Long) null, (String) null, "", str5, "", "", (String) null, "", "", hashSetA13, 0, 0L, 0L, 0L, 0L, bool != null ? bool.booleanValue() : false, false, false, false, false, false, false, false, false, false);
                                    String str6 = jVt2.A07;
                                    Boolean bool2 = jVt2.A04;
                                    boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : true;
                                    Boolean bool3 = jVt2.A03;
                                    channelMember = new ChannelMember(member, (Iph) null, (Boolean) null, str6, false, zBooleanValue, bool3 != null ? bool3.booleanValue() : true, true);
                                } else if (linkedHashSetA18.add(str4)) {
                                    int iOrdinal = ((2hO) joR.A02.DRE()).A00(jVt2.A01).ordinal();
                                    if (iOrdinal == 1 || iOrdinal == 8) {
                                        long j = Long.parseLong(str4);
                                        String str7 = jVt2.A07;
                                        String str8 = jVt2.A09;
                                        String str9 = jVt2.A0B;
                                        csz.A0i(str7);
                                        csz.A0k(str8);
                                        Iph iph = new Iph();
                                        iph.A02 = null;
                                        iph.A03 = null;
                                        iph.A00 = j;
                                        iph.A01 = null;
                                        iph.A09 = str5;
                                        iph.A08 = str7;
                                        iph.A07 = null;
                                        iph.A05 = str8;
                                        iph.A04 = null;
                                        iph.A06 = str9;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        channelMember = new ChannelMember((Member) null, iph, (Boolean) null, "", true, false, false, false);
                                    } else {
                                        HashSet hashSetA14 = 001.A13();
                                        long j2 = Long.parseLong(str4);
                                        String str10 = jVt2.A09;
                                        2nh.A06(str10, "profilePicUrl");
                                        Boolean bool4 = jVt2.A03;
                                        Member member2 = new Member((6Wi) null, (1BH) null, (Integer) null, (Long) null, (String) null, "", str5, "", str10, jVt2.A0D, "", "", hashSetA14, 0, 0L, 0L, j2, 0L, 4HX.A1Z(jVt2.A02), false, false, false, false, false, bool4 != null ? bool4.booleanValue() : true, false, false, false);
                                        String str11 = jVt2.A07;
                                        Boolean bool5 = jVt2.A04;
                                        boolean zBooleanValue2 = bool5 != null ? bool5.booleanValue() : true;
                                        boolean zBooleanValue3 = bool4 != null ? bool4.booleanValue() : true;
                                        Boolean bool6 = jVt2.A05;
                                        channelMember = new ChannelMember(member2, (Iph) null, Boolean.valueOf(bool6 != null ? bool6.booleanValue() : false), str11, false, zBooleanValue2, zBooleanValue3, false);
                                    }
                                }
                                arrayListA0z.add(channelMember);
                            }
                        }
                        jpl.A00(str3, arrayListA0z, z3);
                        return;
                    }
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, new JoN(), 0, 1, (NotificationScope) null, "RetriveDataRequiredForURLServerLookup", new KUY(this, this.A02, 1, this.A03));
                return;
            case 3:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "StickerSearchStatusQuery", new KUY(this, this.A02, 4, this.A03));
                return;
            case 4:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "TamMessageDebugDetails", new KUY(this, this.A02, 5, this.A03));
                return;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                kuy = new KUY(this, this.A02, 6, this.A03);
                notificationScope = null;
                str = "DeleteThenInsertUserPrefBool";
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                kuy = new KUY(this, this.A02, 7, this.A03);
                notificationScope = null;
                str = "OptimisticDeleteThenInsertUserPrefBool";
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, notificationScope, str, kuy);
    }
}
