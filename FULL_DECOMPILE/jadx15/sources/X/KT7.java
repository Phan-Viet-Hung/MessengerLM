package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.CommunityNewBadgeStatus;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KT7 implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ InterfaceC0644KnJ A04;
    public final /* synthetic */ K64 A05;
    public final /* synthetic */ Executor A06;
    public final /* synthetic */ boolean A07;

    public KT7(Context context, FbUserSession fbUserSession, InterfaceC0644KnJ interfaceC0644KnJ, K64 k64, Executor executor, long j, long j2, boolean z) {
        this.A07 = z;
        this.A05 = k64;
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = executor;
        this.A04 = interfaceC0644KnJ;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:19:0x00c1  */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        csz.A0q(mailboxNullable, 0);
        6BW r3 = (6BW) mailboxNullable.value;
        Community community = null;
        if (r3 != null) {
            long j = this.A01;
            long j2 = this.A00;
            if (18k.A04(r3) > 0) {
                long jA0C = ANS.A0C(r3, 0);
                long j3 = r3.resultSet.getLong(0, 0);
                if (jA0C == j && (j2 == 0 || j3 == j2)) {
                    HashSet hashSetA13 = 001.A13();
                    String strValueOf = String.valueOf(j3);
                    String strValueOf2 = String.valueOf(jA0C);
                    String strA0n = ANS.A0n(r3, 0);
                    if (strA0n == null) {
                        throw 001.A0P();
                    }
                    boolean zA1Z = 4HX.A1Z(r3.resultSet.getNullableBoolean(0, 14));
                    community = new Community((3WF) null, CommunityMessagingCommunityType.A00(r3.resultSet.getNullableInteger(0, 41)), (2i2) null, (CommunityMessagingFbGroupType) null, (2i4) null, (CommunityNewBadgeStatus) null, (MemberRequestApprovalSetting) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (Long) null, "", (String) null, strValueOf2, strValueOf, (String) null, strA0n, "", (String) null, hashSetA13, 0, 0, 0, 0, 0, r3.resultSet.getInteger(0, 30), 0, 0, 0, 0, 0, 0, 0, 0L, 0L, -1L, 0L, 0L, zA1Z, 4HX.A1Z(r3.resultSet.getNullableBoolean(0, 52)));
                } else if (this.A07) {
                    K64 k64 = this.A05;
                    FbUserSession fbUserSession = this.A03;
                    Context context = this.A02;
                    long j4 = this.A01;
                    long j5 = this.A00;
                    K64.A03(context, fbUserSession, this.A04, k64, this.A06, j4, j5);
                    return;
                }
            } else if (this.A07) {
                K64 k65 = this.A05;
                FbUserSession fbUserSession2 = this.A03;
                Context context2 = this.A02;
                long j6 = this.A01;
                long j7 = this.A00;
                K64.A03(context2, fbUserSession2, this.A04, k65, this.A06, j6, j7);
                return;
            }
        } else if (this.A07) {
            K64 k66 = this.A05;
            FbUserSession fbUserSession3 = this.A03;
            Context context3 = this.A02;
            long j8 = this.A01;
            long j9 = this.A00;
            K64.A03(context3, fbUserSession3, this.A04, k66, this.A06, j8, j9);
            return;
        }
        this.A04.F28(community);
    }
}
