package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.messages.Message;

/* JADX INFO: renamed from: X.Mz5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5998Mz5 implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5998Mz5(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                csz.A0n(th);
                ANR.A1M(this.A00, th);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(th);
                0sS.A0E("MsgrQuicksnapReactionReplySender", 0SF.A0b("Failed to resolve reaction-reply thread: ", 001.A0d(th)));
                4HW.A1R(this.A00);
                break;
            default:
                csz.A0q(th, 0);
                0sS.A0K(((C5986Myn) this.A01).A06, "Send message failure: %s", new Object[]{th.getMessage()});
                break;
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        InterfaceC6755NUc interfaceC6755NUc;
        InterfaceC6754NUb interfaceC6754NUbDds;
        switch (this.$t) {
            case 0:
                63B r6 = (63B) obj;
                ANR.A1M(this.A01, (r6 == null || (interfaceC6755NUc = (InterfaceC6755NUc) r6.Cue()) == null || (interfaceC6754NUbDds = interfaceC6755NUc.Dds()) == null) ? null : interfaceC6754NUbDds.C0K());
                break;
            case TonePalette.NEUTRAL /* 1 */:
                if (obj != null) {
                    ANR.A1M(this.A01, obj);
                } else {
                    0sS.A0E("MsgrQuicksnapReactionReplySender", "Resolved a null thread for reactor");
                    4HW.A1R(this.A00);
                }
                break;
            default:
                C5986Myn c5986Myn = (C5986Myn) this.A01;
                if (!c5986Myn.A07) {
                    int iA00 = C5986Myn.A00((Message) this.A00, c5986Myn);
                    Ho9 ho9 = c5986Myn.A05;
                    if (ho9 != null) {
                        ho9.F0u(iA00);
                        if (ho9.FsP()) {
                        }
                    }
                    190.A03(213720);
                    AbstractC1600L6t.A1I(c5986Myn.A00, 2132033263);
                } else {
                    001.A07().postDelayed(new RunnableC6258N8l(c5986Myn), 1000L);
                }
                break;
        }
    }
}
