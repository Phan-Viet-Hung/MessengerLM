package X;

import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.CommunityNewBadgeStatus;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.KTi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0158KTi implements MailboxCallback {
    public Function1 A00;
    public final 19I A01 = 19H.A00(21);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void onCompletion(MailboxNullable mailboxNullable) throws 0S4 {
        ImmutableList immutableListOf;
        List listA0D;
        Long l;
        csz.A0q(mailboxNullable, 0);
        6BW r6 = (6BW) mailboxNullable.value;
        if (r6 == null) {
            Function1 function1 = this.A00;
            if (function1 != null) {
                function1.invoke((Object) null);
                return;
            } else {
                csz.A0x("resultReceiver");
                throw 0S4.createAndThrow();
            }
        }
        Object objA02 = null;
        r6.resultSet.getCount();
        ArrayList<JVw> arrayListA0z = 001.A0z();
        int iA04 = 18k.A04(r6);
        int iA05 = 0;
        while (iA05 < iA04) {
            JVw jVw = new JVw();
            jVw.A06 = r6.resultSet.getLong(iA05, 0);
            jVw.A05 = ANS.A0C(r6, iA05);
            String strA0n = ANS.A0n(r6, iA05);
            if (strA0n == null) {
                throw 001.A0P();
            }
            jVw.A0u = strA0n;
            jVw.A07 = r6.resultSet.getLong(iA05, 3);
            jVw.A0v = HqC.A15(r6, iA05);
            jVw.A0w = 6BW.A02(r6, iA05);
            jVw.A0j = r6.resultSet.getNullableLong(iA05, 6);
            jVw.A0e = r6.resultSet.getNullableLong(iA05, 7);
            jVw.A0X = r6.resultSet.getNullableLong(iA05, 8);
            jVw.A02 = r6.resultSet.getLong(iA05, 9);
            jVw.A0R = r6.resultSet.getNullableInteger(iA05, 10);
            jVw.A09 = r6.resultSet.getNullableBoolean(iA05, 11);
            jVw.A0l = r6.resultSet.getNullableLong(iA05, 12);
            jVw.A08 = r6.resultSet.getLong(iA05, 13);
            jVw.A0C = r6.resultSet.getNullableBoolean(iA05, 14);
            jVw.A0A = r6.resultSet.getNullableBoolean(iA05, 15);
            jVw.A0t = r6.resultSet.getString(iA05, 16);
            jVw.A0J = r6.resultSet.getNullableInteger(iA05, 17);
            jVw.A0M = r6.resultSet.getNullableInteger(iA05, 18);
            jVw.A0B = r6.resultSet.getNullableBoolean(iA05, 19);
            jVw.A0V = r6.resultSet.getNullableLong(iA05, 20);
            jVw.A0W = r6.resultSet.getNullableLong(iA05, 21);
            jVw.A0K = r6.resultSet.getNullableInteger(iA05, 22);
            jVw.A0r = r6.resultSet.getString(iA05, 23);
            jVw.A0m = r6.resultSet.getNullableLong(iA05, 24);
            jVw.A0E = r6.resultSet.getNullableBoolean(iA05, 25);
            jVw.A0a = r6.resultSet.getNullableLong(iA05, 26);
            jVw.A0Z = r6.resultSet.getNullableLong(iA05, 27);
            jVw.A0c = r6.resultSet.getNullableLong(iA05, 28);
            jVw.A01 = r6.resultSet.getLong(iA05, 29);
            jVw.A00 = r6.resultSet.getInteger(iA05, 30);
            jVw.A0i = r6.resultSet.getNullableLong(iA05, 31);
            jVw.A0s = r6.resultSet.getString(iA05, 32);
            jVw.A0Y = r6.resultSet.getNullableLong(iA05, 33);
            jVw.A0x = r6.resultSet.getString(iA05, 34);
            jVw.A0O = r6.resultSet.getNullableInteger(iA05, 35);
            jVw.A0P = r6.resultSet.getNullableInteger(iA05, 36);
            jVw.A03 = r6.resultSet.getLong(iA05, 37);
            jVw.A04 = r6.resultSet.getLong(iA05, 38);
            jVw.A0d = r6.resultSet.getNullableLong(iA05, 39);
            jVw.A0L = r6.resultSet.getNullableInteger(iA05, 40);
            jVw.A0H = r6.resultSet.getNullableInteger(iA05, 41);
            jVw.A0G = r6.resultSet.getNullableInteger(iA05, 42);
            jVw.A0k = r6.resultSet.getNullableLong(iA05, 43);
            jVw.A0F = r6.resultSet.getNullableInteger(iA05, 44);
            jVw.A0h = r6.resultSet.getNullableLong(iA05, 45);
            jVw.A0S = r6.resultSet.getNullableInteger(iA05, 46);
            jVw.A0p = r6.resultSet.getString(iA05, 47);
            jVw.A0q = r6.resultSet.getString(iA05, 48);
            jVw.A0b = r6.resultSet.getNullableLong(iA05, 49);
            jVw.A0T = r6.resultSet.getNullableInteger(iA05, 50);
            jVw.A0g = r6.resultSet.getNullableLong(iA05, 51);
            jVw.A0D = r6.resultSet.getNullableBoolean(iA05, 52);
            jVw.A0U = r6.resultSet.getNullableInteger(iA05, 53);
            jVw.A0I = r6.resultSet.getNullableInteger(iA05, 54);
            jVw.A0f = r6.resultSet.getNullableLong(iA05, 55);
            jVw.A0o = r6.resultSet.getString(iA05, 56);
            jVw.A0n = r6.resultSet.getString(iA05, 57);
            jVw.A0Q = r6.resultSet.getNullableInteger(iA05, 58);
            jVw.A0N = r6.resultSet.getNullableInteger(iA05, 59);
            iA05 = 7Bs.A05(jVw, arrayListA0z, iA05);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        for (JVw jVw2 : arrayListA0z) {
            long j = jVw2.A06;
            boolean zA1Z = 4HX.A1Z(jVw2.A0C);
            long j2 = jVw2.A08;
            boolean z = !zA1Z;
            int i = jVw2.A00;
            Integer num = jVw2.A0I;
            int iIntValue = 0;
            if (z && 2sH.A00(Integer.valueOf(i)) == 2sH.A04 && num != null) {
                iIntValue = num.intValue();
            }
            Integer num2 = jVw2.A0U;
            int iIntValue2 = 0;
            if (z && 2sH.A00(Integer.valueOf(i)) == 2sH.A04 && num2 != null) {
                iIntValue2 = num2.intValue();
            }
            int i2 = iIntValue2 + iIntValue;
            String str = jVw2.A0u;
            int i3 = (int) jVw2.A07;
            int i4 = (int) jVw2.A01;
            Integer num3 = jVw2.A0J;
            int iIntValue3 = num3 != null ? num3.intValue() : 2i2.A04.value;
            Integer num4 = jVw2.A0T;
            String str2 = jVw2.A0s;
            Long l2 = jVw2.A0i;
            int iLongValue = l2 != null ? (int) l2.longValue() : 0;
            String str3 = jVw2.A0x;
            Long l3 = jVw2.A0Y;
            int iLongValue2 = l3 != null ? (int) l3.longValue() : 0;
            if (objA02 == null) {
                objA02 = 195.A02(147515);
            }
            int iLongValue3 = (!((5TW) objA02).E1f() || (l = jVw2.A0f) == null) ? 0 : (int) l.longValue();
            int iA01 = 18n.A01(jVw2.A0N);
            String str4 = jVw2.A0n;
            if (str4 == null || (listA0D = 39F.A0D(str4, ",", 0)) == null) {
                immutableListOf = ImmutableList.of();
            } else {
                ImmutableList.Builder builder2 = ImmutableList.builder();
                Iterator it = listA0D.iterator();
                while (it.hasNext()) {
                    Long lA1S = Skh.A1S(39F.A0B(it));
                    if (lA1S != null) {
                        builder2.add(lA1S);
                    }
                }
                immutableListOf = 393.A00(builder2);
            }
            int size = immutableListOf.size() + 18n.A01(jVw2.A0Q);
            Integer numA00 = Bmc.A00(jVw2.A0L);
            Integer numA01 = JXD.A00(jVw2.A0F);
            Long l4 = jVw2.A0h;
            int iLongValue4 = l4 != null ? (int) l4.longValue() : 0;
            Integer numA02 = JXC.A00(jVw2.A0S);
            Long l5 = jVw2.A0g;
            int iLongValue5 = l5 != null ? (int) l5.longValue() : 0;
            HashSet hashSetA13 = 001.A13();
            String strValueOf = String.valueOf(j);
            String strValueOf2 = String.valueOf(jVw2.A05);
            2nh.A06(str, "name");
            String strA09 = ((0AM) 19I.A0F(this.A01)).A09(jVw2.A0j, String.valueOf(jVw2.A0v), String.valueOf(jVw2.A0w));
            if (strA09 == null) {
                strA09 = "";
            }
            String str5 = jVw2.A0t;
            2i2 r24 = 2i2.A00(Integer.valueOf(iIntValue3));
            2i4 r26 = 2i4.A00(num4);
            Long l6 = jVw2.A0m;
            int iLongValue6 = l6 != null ? (int) l6.longValue() : -1;
            Long l7 = jVw2.A0c;
            String str6 = jVw2.A0r;
            String str7 = str6 != null ? str6 : "";
            long jA05 = 18n.A05(jVw2.A0d);
            MemberRequestApprovalSetting memberRequestApprovalSetting = (MemberRequestApprovalSetting) MemberRequestApprovalSetting.A00.get(jVw2.A0O);
            if (memberRequestApprovalSetting == null) {
                memberRequestApprovalSetting = MemberRequestApprovalSetting.A03;
            }
            HashSet hashSetA0o = 4HX.A0o("memberRequestApprovalSetting", hashSetA13, hashSetA13);
            CommunityNewBadgeStatus communityNewBadgeStatus = (CommunityNewBadgeStatus) CommunityNewBadgeStatus.A00.get(jVw2.A0P);
            if (communityNewBadgeStatus == null) {
                communityNewBadgeStatus = CommunityNewBadgeStatus.A03;
            }
            HashSet hashSetA14 = Fv8.A13(18j.A00(754), hashSetA0o);
            String strA00 = 18j.A00(825);
            2nh.A06(numA00, strA00);
            HashSet hashSetA15 = Fv8.A13(strA00, hashSetA14);
            3WF r22 = (3WF) 3WF.A00.get(jVw2.A0G);
            if (r22 == null) {
                r22 = 3WF.A03;
            }
            HashSet hashSetA16 = Fv8.A13(18j.A00(752), hashSetA15);
            long jA0A = 4HX.A0A(jVw2.A0k);
            2nh.A06(numA01, "attachEventToChatPermission");
            HashSet hashSetA17 = Fv8.A13("attachEventToChatPermission", hashSetA16);
            2nh.A06(numA02, "pauseStatus");
            builder.add(new Community(r22, CommunityMessagingCommunityType.A00(jVw2.A0H), r24, (CommunityMessagingFbGroupType) null, r26, communityNewBadgeStatus, memberRequestApprovalSetting, (Boolean) null, (Boolean) null, numA01, numA00, numA02, l7, (Long) null, str7, str2, strValueOf2, strValueOf, str5, str, strA09, str3, Fv8.A13("pauseStatus", hashSetA17), i4, size, iLongValue2, iIntValue, iLongValue6, i, iA01, i3, iLongValue3, iLongValue5, iLongValue4, iLongValue, i2, jA05, j2, jA0A, 0L, 0L, zA1Z, 4HX.A1Z(jVw2.A0D)));
        }
        ImmutableList immutableListA00 = 393.A00(builder);
        Function1 function2 = this.A00;
        if (function2 == null) {
            csz.A0x("resultReceiver");
            throw 0S4.createAndThrow();
        }
        function2.invoke(immutableListA00);
    }
}
