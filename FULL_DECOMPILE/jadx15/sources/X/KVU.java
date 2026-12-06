package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.aibots.mca.MailboxAIBotsJNI;
import com.facebook.businessrtcsettings.mca.MailboxBusinessRTCSettingsJNI;
import com.facebook.callhistory.mca.MailboxCallHistoryJNI;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.inthreadbanner.mca.MailboxInThreadBannerJNI;
import com.facebook.messagecounts.mca.MailboxMessageCountsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.pinnedthreads.mca.MailboxPinnedThreadsJNI;
import com.facebook.scheduledsend.mca.MailboxScheduledSendJNI;
import com.facebook.shim.mca.MailboxShimJNI;
import com.facebook.threadbans.mca.MailboxThreadBansJNI;
import com.facebook.threadlist.mca.MailboxThreadListJNI;
import com.facebook.threadsubscriptions.mca.MailboxThreadSubscriptionsJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVU implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final Object A02;

    public KVU(KSM ksm, int i, long j, long j2) {
        this.$t = i;
        if (8 - i != 0) {
            this.A01 = j;
            this.A00 = j2;
        } else {
            this.A00 = j;
            this.A01 = j2;
        }
        this.A02 = ksm;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object j8b;
        switch (this.$t) {
            case 0:
                return MailboxAIBotsJNI.dispatchDasmOJJOO(2, this.A00, this.A01, (Object) null, sqliteHolder);
            case TonePalette.NEUTRAL /* 1 */:
                return MailboxAIBotsJNI.dispatchDasmOJJOO(3, this.A00, this.A01, (Object) null, sqliteHolder);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MailboxBusinessRTCSettingsJNI.dispatchDasmOJJO(2, this.A00, this.A01, sqliteHolder);
            case 3:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxCallHistoryJNI.dispatchCqlOJJO(14, this.A01, this.A00, sqliteHolder);
                if (cQLResultSet != null) {
                    j8b = new J70(cQLResultSet);
                }
                return Fv3.A0l(j8b);
            case 4:
                return MailboxCommunityJNI.dispatchDasmOJJO(8, this.A00, this.A01, sqliteHolder);
            case 5:
                return MailboxCommunityJNI.dispatchDasmOIJJO(9, 1, this.A00, this.A01, sqliteHolder);
            case 6:
                return MailboxCommunityJNI.dispatchDasmOJJOO(27, this.A01, this.A00, "msgr_search_fetch_community_join_flow_data", sqliteHolder);
            case 7:
                return MailboxCommunityJNI.dispatchDasmOJJO(45, this.A00, this.A01, sqliteHolder);
            case 8:
                return MailboxCommunityJNI.dispatchDasmOJJO(54, this.A00, this.A01, sqliteHolder);
            case 9:
                j8b = MailboxCommunityJNI.dispatchDasmOJJO(66, this.A00, this.A01, sqliteHolder);
                return Fv3.A0l(j8b);
            case 10:
                return MailboxCommunityJNI.dispatchDasmOJJO(72, this.A01, this.A00, sqliteHolder);
            case 11:
                return MailboxCommunityJNI.dispatchDasmOJJOOO(114, this.A00, this.A01, (Object) null, (Object) null, sqliteHolder);
            case 12:
                return MailboxCommunityJNI.dispatchDasmOJJO(117, this.A00, this.A01, sqliteHolder);
            case 13:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJJO(27, this.A00, this.A01, sqliteHolder);
                if (cQLResultSet2 != null) {
                    j8b = new J7D(cQLResultSet2);
                }
                return Fv3.A0l(j8b);
            case 14:
                return MailboxCommunityJNI.dispatchCqlOJJO(52, this.A00, this.A01, sqliteHolder);
            case 15:
                return MailboxInThreadBannerJNI.dispatchDasmOJJOZ(3, this.A00, this.A01, sqliteHolder, false);
            case 16:
                j8b = MailboxMessageCountsJNI.dispatchCqlOJJO(0, this.A00, this.A01, sqliteHolder);
                return Fv3.A0l(j8b);
            case 17:
                return MailboxPinnedThreadsJNI.dispatchDasmOJJO(0, this.A01, this.A00, sqliteHolder);
            case 18:
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxScheduledSendJNI.dispatchCqlOJJO(2, this.A00, this.A01, sqliteHolder);
                if (cQLResultSet3 != null) {
                    j8b = new J8m(cQLResultSet3);
                }
                return Fv3.A0l(j8b);
            case 19:
                j8b = MailboxShimJNI.dispatchCqlOJJO(10, this.A01, this.A00, sqliteHolder);
                return Fv3.A0l(j8b);
            case 20:
                return MailboxThreadBansJNI.dispatchDasmOJJO(0, this.A01, this.A00, sqliteHolder);
            case 21:
                return MailboxThreadBansJNI.dispatchDasmOJJO(2, this.A01, this.A00, sqliteHolder);
            case 22:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxThreadListJNI.dispatchCqlOJJO(3, this.A01, this.A00, sqliteHolder);
                if (cQLResultSet4 != null) {
                    j8b = new J8b(cQLResultSet4);
                }
                return Fv3.A0l(j8b);
            default:
                j8b = MailboxThreadSubscriptionsJNI.dispatchDasmOJJJJJO(0, 0L, this.A01, this.A00, 1L, 1L, sqliteHolder);
                return Fv3.A0l(j8b);
        }
        j8b = null;
        return Fv3.A0l(j8b);
    }

    public KVU(long j, int i, long j2, Object obj) {
        this.$t = i;
        this.A01 = j;
        this.A00 = j2;
        this.A02 = obj;
    }

    public KVU(C0118KRu c0118KRu, int i, long j, long j2) {
        this.$t = i;
        switch (i) {
            case 9:
            case 14:
                this.A00 = j;
                this.A01 = j2;
                break;
            default:
                this.A01 = j;
                this.A00 = j2;
                break;
        }
        this.A02 = c0118KRu;
    }

    public KVU(KUN kun, int i, long j, long j2) {
        this.$t = i;
        switch (i) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
            case 5:
            case 7:
            case 11:
            case 12:
            case 13:
            case 18:
                this.A00 = j;
                this.A01 = j2;
                break;
            case 3:
            case 6:
            case 8:
            case 9:
            case 10:
            case 14:
            case 15:
            case 16:
            case 17:
            default:
                this.A01 = j;
                this.A00 = j2;
                break;
        }
        this.A02 = kun;
    }
}
