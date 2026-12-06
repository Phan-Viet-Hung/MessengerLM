package X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0585Klc extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0585Klc(FbUserSession fbUserSession, 7Nd r3, 1WX r4, int i, int i2, long j, long j2) {
        super(1);
        this.$t = i2;
        this.A05 = r3;
        this.A04 = r4;
        this.A02 = j;
        this.A03 = fbUserSession;
        this.A01 = j2;
        this.A00 = i;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        String str2;
        int i = this.$t;
        boolean zA1V = 001.A1V(obj);
        if (i != 0) {
            if (zA1V) {
                7Nd.A00((7Nd) this.A05).A0B((1WX) this.A04, this.A02);
            } else {
                str = "ActiveStatusUnpause";
                str2 = "Scheduled FB4A unpause was not confirmed by the server";
                0sS.A0F(str, str2);
                7Nd r1 = (7Nd) this.A05;
                7Nd.A02((FbUserSession) this.A03, r1, this.A00, this.A02, this.A01);
            }
        } else if (zA1V) {
            7Nd.A00((7Nd) this.A05).A0B((1WX) this.A04, this.A02);
        } else {
            str = "ActiveStatusUnpause";
            str2 = "Scheduled Messenger unpause was not confirmed by the server";
            0sS.A0F(str, str2);
            7Nd r2 = (7Nd) this.A05;
            7Nd.A02((FbUserSession) this.A03, r2, this.A00, this.A02, this.A01);
        }
        return Unit.INSTANCE;
    }
}
