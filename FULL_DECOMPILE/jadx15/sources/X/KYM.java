package X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.ui.media.attachments.model.MediaResource;
import java.io.File;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYM implements 655 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    public KYM(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, boolean z) {
        this.$t = i2;
        this.A03 = obj4;
        this.A04 = obj3;
        this.A01 = obj;
        this.A00 = i;
        this.A02 = obj2;
        this.A05 = z;
    }

    public void Edf(Throwable th) {
        if (this.$t == 0) {
            csz.A0n(th);
        } else {
            csz.A0n(th);
            0sS.A0N(Yor.A00(98), th, "Failed to get transfer video to local uri");
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.$t != 0) {
            File file = (File) obj;
            csz.A0n(file);
            Uri uriFromFile = Uri.fromFile(file);
            if (uriFromFile != null) {
                Comparator comparator = MediaResource.A1K;
                AOU aou = new AOU();
                aou.A02((MediaResource) this.A03);
                aou.A0H = uriFromFile;
                ((bhN) this.A04).A02((FbUserSession) this.A01, (bD7) this.A02, (Message) null, new MediaResource(aou), this.A00, this.A05);
                return;
            }
            return;
        }
        Ino ino = (Ino) obj;
        csz.A0n(ino);
        Function1 function1 = (Function1) this.A02;
        boolean z = ino.A01;
        18l.A1V(z, function1);
        K5y k5y = (K5y) this.A04;
        if (!z) {
            k5y.A0A();
            return;
        }
        long j = ino.A00;
        int i = this.A00;
        Object obj2 = this.A03;
        Object obj3 = this.A01;
        boolean z2 = this.A05;
        k5y.A04 = j;
        FbUserSession fbUserSession = k5y.A0A;
        if (z2) {
            k5y.A0D(fbUserSession, new Kl0(i, 5, obj3, obj2, k5y));
            k5y.A09().A03(k5y.A0I.A01);
        } else {
            k5y.A0E(fbUserSession, new Kl0(i, 6, obj3, obj2, k5y));
            k5y.A09().A02(k5y.A0I.A01);
        }
        k5y.A01++;
    }
}
