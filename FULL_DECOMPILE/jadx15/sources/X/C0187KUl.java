package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.cutover.mca.MailboxCutoverJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.sticker.mca.MailboxStickerJNI;

/* JADX INFO: renamed from: X.KUl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0187KUl implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    public C0187KUl(KSQ ksq, String str, int i, long j, boolean z) {
        this.$t = i;
        this.A00 = j;
        this.A02 = str;
        this.A03 = z;
        this.A01 = ksq;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.$t;
        long j = this.A00;
        String str = this.A02;
        switch (i) {
            case 0:
                return MailboxCommunityJNI.dispatchDasmOJOOZ(63, j, str, sqliteHolder, this.A03);
            case TonePalette.NEUTRAL /* 1 */:
                return MailboxCutoverJNI.dispatchCqlOJOOZ(10, j, str, sqliteHolder, this.A03);
            default:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxStickerJNI.dispatchCqlOJOOZZZ(6, j, str, sqliteHolder, false, false, this.A03);
                return Fv3.A0l(cQLResultSet == null ? null : new OUt(cQLResultSet));
        }
    }
}
