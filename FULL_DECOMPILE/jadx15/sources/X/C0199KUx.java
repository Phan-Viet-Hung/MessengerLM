package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.magicwords.mca.MailboxMagicWordsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: renamed from: X.KUx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0199KUx implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C0199KUx(Object obj, Object obj2, Object obj3, String str, int i, long j) {
        this.$t = i;
        this.A00 = j;
        this.A04 = str;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        long j;
        Object obj;
        Object obj2;
        Object obj3;
        int i;
        switch (this.$t) {
            case 0:
                j = this.A00;
                obj = this.A03;
                obj2 = this.A02;
                obj3 = this.A04;
                i = 100;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                j = this.A00;
                obj = this.A02;
                obj2 = this.A03;
                obj3 = this.A04;
                i = 101;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                j = this.A00;
                obj = this.A03;
                obj2 = this.A02;
                obj3 = this.A04;
                i = 102;
                break;
            case 3:
                j = this.A00;
                obj = this.A04;
                obj2 = this.A02;
                obj3 = this.A03;
                i = 132;
                break;
            default:
                return MailboxMagicWordsJNI.dispatchDasmOJOOOOO(0, this.A00, this.A02, this.A03, this.A04, (Object) null, sqliteHolder);
        }
        return MailboxCommunityJNI.dispatchDasmOJOOOO(i, j, obj, obj2, obj3, sqliteHolder);
    }
}
