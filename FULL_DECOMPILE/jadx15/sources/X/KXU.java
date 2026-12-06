package X;

import com.facebook.msys.mca.MailboxNullable;
import com.google.common.base.Function;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXU implements Function {
    public static final KXU A00 = new KXU();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        6BW r0 = mailboxNullable != null ? (6BW) mailboxNullable.value : null;
        boolean z = true;
        if (r0 != null && r0.resultSet.getBoolean(0, 15)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
