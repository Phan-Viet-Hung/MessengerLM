package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KT8 implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ InterfaceC0644KnJ A04;
    public final /* synthetic */ K64 A05;
    public final /* synthetic */ Executor A06;
    public final /* synthetic */ AtomicBoolean A07;

    public KT8(Context context, FbUserSession fbUserSession, InterfaceC0644KnJ interfaceC0644KnJ, K64 k64, Executor executor, AtomicBoolean atomicBoolean, long j, long j2) {
        this.A07 = atomicBoolean;
        this.A05 = k64;
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = executor;
        this.A04 = interfaceC0644KnJ;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        990 r11 = (990) obj;
        if (this.A07.compareAndSet(false, true)) {
            int i = r11.A00;
            if (i != 0) {
                if (i == 1) {
                    this.A04.F28(null);
                    return;
                } else if (i != 2) {
                    return;
                }
            }
            K64 k64 = this.A05;
            FbUserSession fbUserSession = this.A03;
            Context context = this.A02;
            long j = this.A01;
            long j2 = this.A00;
            K64.A04(context, fbUserSession, this.A04, k64, this.A06, j, j2, false);
        }
    }
}
