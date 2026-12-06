package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.accountinformation.mca.MailboxAccountInformationJNI;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.profilesheet.mca.MailboxProfileSheetJNI;

/* JADX INFO: renamed from: X.KUi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0184KUi implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final long A02;
    public final Object A03;

    public C0184KUi(KUP kup, int i, long j, long j2, long j3) {
        this.$t = i;
        this.A00 = j;
        switch (i) {
            case 0:
            case 3:
                this.A01 = j2;
                this.A02 = j3;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                this.A02 = j2;
                this.A01 = j3;
                break;
        }
        this.A03 = kup;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        switch (this.$t) {
            case 0:
                return MailboxAccountInformationJNI.dispatchCqlOJJJO(1, this.A00, this.A01, this.A02, sqliteHolder);
            case TonePalette.NEUTRAL /* 1 */:
                return MailboxCommunityJNI.dispatchDasmOJJJO(38, this.A00, this.A02, this.A01, sqliteHolder);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MailboxCommunityJNI.dispatchDasmOIJJJO(74, 0, this.A00, this.A02, this.A01, sqliteHolder);
            default:
                return MailboxProfileSheetJNI.dispatchDasmOJJJO(0, this.A00, this.A01, this.A02, sqliteHolder);
        }
    }
}
