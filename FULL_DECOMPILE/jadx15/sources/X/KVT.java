package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.photobucket.mca.MailboxPhotoBucketJNI;
import com.facebook.pinnedthreads.mca.MailboxPinnedThreadsJNI;
import com.facebook.publicchats.mca.MailboxPublicChatsJNI;
import com.facebook.sharedalbum.mca.MailboxSharedAlbumJNI;
import com.facebook.socialpromotedthreads.mca.MailboxSocialPromotedThreadsJNI;
import com.facebook.threadlist.mca.MailboxThreadListJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVT implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final String A03;

    public KVT(KSO kso, String str, int i, long j, long j2) {
        this.$t = i;
        if (1 - i != 0) {
            this.A00 = j;
            this.A01 = j2;
        } else {
            this.A01 = j;
            this.A00 = j2;
        }
        this.A03 = str;
        this.A02 = kso;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        J8a j8n;
        switch (this.$t) {
            case 0:
                return MailboxCommunityJNI.dispatchDasmOJJOO(43, this.A01, this.A00, this.A03, sqliteHolder);
            case TonePalette.NEUTRAL /* 1 */:
                return MailboxCommunityJNI.dispatchDasmOJJOO(112, this.A01, this.A00, this.A03, sqliteHolder);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MailboxPhotoBucketJNI.dispatchCqlOJJOO(8, this.A01, this.A00, this.A03, sqliteHolder);
            case 3:
                return MailboxPinnedThreadsJNI.dispatchDasmOJJOO(2, this.A01, this.A00, this.A03, sqliteHolder);
            case 4:
                return MailboxPublicChatsJNI.dispatchDasmOJJOO(9, this.A00, this.A01, this.A03, sqliteHolder);
            case 5:
                return MailboxPublicChatsJNI.dispatchDasmOJJOO(0, this.A00, this.A01, this.A03, sqliteHolder);
            case 6:
                return MailboxSharedAlbumJNI.dispatchDasmOJJOO(5, this.A01, this.A00, this.A03, sqliteHolder);
            case 7:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxSocialPromotedThreadsJNI.dispatchCqlOJJOO(20, this.A01, this.A00, this.A03, sqliteHolder);
                if (cQLResultSet != null) {
                    j8n = new J8n(cQLResultSet);
                }
                return Fv3.A0l(j8n);
            default:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxThreadListJNI.dispatchCqlOJJOO(2, this.A01, this.A00, this.A03, sqliteHolder);
                if (cQLResultSet2 != null) {
                    j8n = new J8a(cQLResultSet2);
                }
                return Fv3.A0l(j8n);
        }
        j8n = null;
        return Fv3.A0l(j8n);
    }

    public KVT(Object obj, String str, int i, long j, long j2) {
        this.$t = i;
        this.A01 = j;
        this.A00 = j2;
        this.A03 = str;
        this.A02 = obj;
    }

    public KVT(VFG vfg, String str, int i, long j, long j2) {
        this.$t = i;
        if (3 - i != 0) {
            this.A00 = j;
            this.A01 = j2;
        } else {
            this.A01 = j;
            this.A00 = j2;
        }
        this.A03 = str;
        this.A02 = vfg;
    }
}
