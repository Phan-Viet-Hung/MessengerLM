package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;
import com.facebook.messaging.sharedimage.SharedMedia;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.KOm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0033KOm implements InterfaceC0683Knw {
    public final /* synthetic */ ThreadSettingsSharedContentRow A00;
    public final /* synthetic */ List A01;

    public C0033KOm(ThreadSettingsSharedContentRow threadSettingsSharedContentRow, List list) {
        this.A00 = threadSettingsSharedContentRow;
        this.A01 = list;
    }

    @Override // X.InterfaceC0683Knw
    public final void EoO(SharedMedia sharedMedia, int i) {
        ThreadSettingsSharedContentRow threadSettingsSharedContentRow = this.A00;
        ThreadSettingsSharedContentRow.A01(threadSettingsSharedContentRow, sharedMedia, i);
        FbUserSession fbUserSession = threadSettingsSharedContentRow.A02;
        6bA.A00(threadSettingsSharedContentRow.A00, threadSettingsSharedContentRow.A01, fbUserSession, (773) null, threadSettingsSharedContentRow.A08, (ThreadSummary) null, 6VB.A04, sharedMedia, HqA.A0c(this.A01), "thread_setting_gallery", (Function1) null, 0, true, false, false, false);
    }
}
