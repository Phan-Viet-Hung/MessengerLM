package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.callhistory.mca.MailboxCallHistoryJNI;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.cuckoo.mca.MailboxCuckooJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.shim.mca.MailboxShimJNI;
import com.facebook.stories.mca.MailboxStoriesJNI;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVO implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public KVO(C0123KRz c0123KRz, List list, List list2, int i) {
        this.$t = i;
        if (2 - i != 0) {
            this.A01 = list;
            this.A02 = list2;
        } else {
            this.A02 = list;
            this.A01 = list2;
        }
        this.A00 = c0123KRz;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        switch (this.$t) {
            case 0:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxCallHistoryJNI.dispatchCqlOOOO(7, this.A02, this.A01, sqliteHolder);
                return Fv3.A0l(cQLResultSet == null ? null : new J6z(cQLResultSet));
            case TonePalette.NEUTRAL /* 1 */:
                return MailboxCommunityJNI.dispatchDasmOOOOO(62, (Object) null, this.A01, this.A02, sqliteHolder);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Number number = (Number) ((Object[]) MailboxCuckooJNI.dispatchCqlOOOOO(6, this.A02, this.A01, mailbox, sqliteHolder))[0];
                Jg9 jg9 = new Jg9();
                jg9.A00 = number;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jg9;
            case 3:
                return MailboxShimJNI.dispatchCqlOOOOZ(80, this.A01, this.A02, sqliteHolder, false);
            default:
                return MailboxStoriesJNI.dispatchDasmOIOOO(7, 3, this.A01, this.A02, sqliteHolder);
        }
    }

    public KVO(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }
}
