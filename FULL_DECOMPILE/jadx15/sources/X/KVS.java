package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.aibots.mca.MailboxAIBotsJNI;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.mediacdnurlmapping.mca.MailboxMediaCdnUrlMappingJNI;
import com.facebook.messagelist.mca.MailboxMessageListJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.shim.mca.MailboxShimJNI;
import com.facebook.socialpromotedthreads.mca.MailboxSocialPromotedThreadsJNI;
import com.facebook.translation.mca.MailboxTranslationJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVS implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public KVS(ezc ezcVar, String str, String str2, int i, long j) {
        this.$t = i;
        this.A00 = j;
        switch (i) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 4:
                this.A02 = str;
                this.A03 = str2;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            default:
                this.A03 = str;
                this.A02 = str2;
                break;
        }
        this.A01 = ezcVar;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object objDispatchCqlOJOOO;
        int i = this.$t;
        long j = this.A00;
        switch (i) {
            case 0:
                return MailboxAIBotsJNI.dispatchCqlOJOOO(5, j, this.A02, this.A03, sqliteHolder);
            case TonePalette.NEUTRAL /* 1 */:
                return MailboxCommunityJNI.dispatchDasmOJOOO(106, j, this.A02, this.A03, sqliteHolder);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MailboxMediaCdnUrlMappingJNI.dispatchCqlOJOOO(1, j, this.A03, this.A02, sqliteHolder);
            case 3:
                return MailboxMessageListJNI.dispatchCqlOJOOO(44, j, this.A02, this.A03, sqliteHolder);
            case 4:
                objDispatchCqlOJOOO = MailboxShimJNI.dispatchCqlOJOOO(0, j, this.A02, this.A03, sqliteHolder);
                break;
            case 5:
                objDispatchCqlOJOOO = MailboxSocialPromotedThreadsJNI.dispatchCqlOJOOO(26, j, this.A02, this.A03, sqliteHolder);
                break;
            case 6:
                return MailboxTranslationJNI.dispatchDasmOJOOO(0, j, this.A02, this.A03, sqliteHolder);
            default:
                return MailboxTranslationJNI.dispatchDasmOJOOO(1, j, this.A02, this.A03, sqliteHolder);
        }
        return Fv3.A0l(objDispatchCqlOJOOO);
    }

    public KVS(Object obj, String str, String str2, int i, long j) {
        this.$t = i;
        this.A00 = j;
        this.A02 = str;
        this.A03 = str2;
        this.A01 = obj;
    }
}
