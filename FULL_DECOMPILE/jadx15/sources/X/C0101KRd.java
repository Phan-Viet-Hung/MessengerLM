package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* JADX INFO: renamed from: X.KRd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0101KRd implements 60H {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C0101KRd(int i, long j, Object obj, Object obj2) {
        this.$t = i;
        this.A02 = obj2;
        this.A00 = j;
        this.A01 = obj;
    }

    public final void F8S(Set set) {
        switch (this.$t) {
            case 0:
                if (set.contains("trending_communities")) {
                    K1Y k1y = (K1Y) this.A02;
                    SettableFuture settableFutureA00 = K1Y.A00((FbUserSession) this.A01, this.A00);
                    19I.A0I(k1y.A02, k1y.A03, settableFutureA00);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0q(set, 0);
                if (set.contains("get_community_member")) {
                    K21 k21 = (K21) this.A02;
                    long j = this.A00;
                    int i = k21.A00;
                    Object obj = this.A01;
                    30y r5 = HqC.A0I(k21.A05);
                    Hr9 hr9 = new Hr9(23, obj, this, k21);
                    5He r0 = 18k.A0a(r5, 0);
                    MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r0, hr9);
                    if (!r0.Faj(new KUV(r5, mailboxFutureImplA05, i, 3, j))) {
                        mailboxFutureImplA05.cancel(false);
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (set.contains("get_channel_creation_status_by_task_id")) {
                    ((Jrn) this.A02).A00((FbUserSession) this.A01, this.A00);
                }
                break;
            default:
                csz.A0n(set);
                if (set.contains(Fv2.A00(292))) {
                    Object obj2 = this.A02;
                    InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A01;
                    HqC.A0J(interfaceC6707NSb).A0B(new Hr9(24, interfaceC6707NSb, this, obj2), this.A00);
                }
                break;
        }
    }

    public /* synthetic */ void F8T(Set set, java.util.Map map) {
    }
}
