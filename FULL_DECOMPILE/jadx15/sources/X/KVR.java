package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.sharedalbum.mca.MailboxSharedAlbumJNI;
import com.facebook.shim.mca.MailboxShimJNI;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVR implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public KVR(KSM ksm, List list, int i, long j, long j2) {
        this.$t = i;
        if (3 - i != 0) {
            this.A00 = j;
            this.A01 = j2;
        } else {
            this.A01 = j;
            this.A00 = j2;
        }
        this.A03 = list;
        this.A02 = ksm;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        long j;
        long j2;
        Object obj;
        int i;
        Object objDispatchDasmOJJOOO;
        switch (this.$t) {
            case 0:
                j = this.A00;
                j2 = this.A01;
                obj = this.A03;
                i = 88;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                j = this.A00;
                j2 = this.A01;
                obj = this.A03;
                i = 90;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                j = this.A00;
                j2 = this.A01;
                obj = this.A03;
                i = 3;
                break;
            case 3:
                return MailboxSharedAlbumJNI.dispatchDasmOJJOO(1, this.A01, this.A00, this.A03, sqliteHolder);
            case 4:
                objDispatchDasmOJJOOO = MailboxSharedAlbumJNI.dispatchDasmOJJOOO(6, this.A00, this.A01, "", this.A03, sqliteHolder);
                return Fv3.A0l(objDispatchDasmOJJOOO);
            default:
                objDispatchDasmOJJOOO = MailboxShimJNI.dispatchCqlOIJJJJOOOOOZZZ(66, 0, this.A00, this.A01, 0L, 0L, this.A03, (Object) null, (Object) null, (Object) null, sqliteHolder, false, false, false);
                return Fv3.A0l(objDispatchDasmOJJOOO);
        }
        return MailboxCommunityJNI.dispatchDasmOJJOO(i, j, j2, obj, sqliteHolder);
    }

    public KVR(int i, long j, long j2, Object obj, Object obj2) {
        this.$t = i;
        this.A00 = j;
        this.A01 = j2;
        this.A03 = obj2;
        this.A02 = obj;
    }
}
