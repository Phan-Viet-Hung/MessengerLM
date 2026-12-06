package X;

import com.facebook.messaging.reels.dal.MsysUnreadReelsLoader;
import com.facebook.messaging.reels.dal.MsysUnreadReelsLoader$startLoad$1$onCompletion$1;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* JADX INFO: renamed from: X.KRg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0104KRg implements MailboxCallback {
    public final /* synthetic */ MsysUnreadReelsLoader A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public C0104KRg(MsysUnreadReelsLoader msysUnreadReelsLoader, boolean z, boolean z2) {
        this.A00 = msysUnreadReelsLoader;
        this.A02 = z;
        this.A01 = z2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        csz.A0q(mailboxNullable, 0);
        J6q j6q = (J6q) mailboxNullable.value;
        MsysUnreadReelsLoader msysUnreadReelsLoader = this.A00;
        Jb5.A00(msysUnreadReelsLoader.A00, 0Rv.A01, j6q != null ? Integer.valueOf(18k.A04(j6q)) : null);
        if (j6q != null && 18k.A04(j6q) != 0) {
            1G9.A07(new MsysUnreadReelsLoader$startLoad$1$onCompletion$1(j6q, msysUnreadReelsLoader, null, this.A02, this.A01), 1EX.A08());
            return;
        }
        3jn r2 = msysUnreadReelsLoader.A05;
        if (r2 != null) {
            r2.A00(new UnreadReelsViewerModel(QJa.A00, false));
        }
    }
}
