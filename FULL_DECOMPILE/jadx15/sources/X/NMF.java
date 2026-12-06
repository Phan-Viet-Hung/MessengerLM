package X;

import android.text.style.ForegroundColorSpan;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMF extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMF(C3379Ls7 c3379Ls7) {
        super(0);
        this.$t = 2;
        this.A02 = false;
        this.A00 = 20;
        this.A01 = c3379Ls7;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                if (!this.A02) {
                    return null;
                }
                1kA r0 = (1kA) this.A01;
                int i = this.A00;
                NTL ntl = r0.A00;
                if (!ntl.E2A()) {
                    return ntl.G0G("sub_navigation_bar_create_container_background_cached", new NMB(i, 2));
                }
                9A6 r1 = Fv3.A0Z();
                r1.setColor(i);
                return r1;
            case TonePalette.NEUTRAL /* 1 */:
                dOq doq = (dOq) this.A01;
                MigColorScheme migColorScheme = doq.A07;
                FbUserSession fbUserSession = doq.A02;
                7Hn r3 = doq.A01;
                int i2 = this.A00;
                boolean z = this.A02;
                18m.A1A(migColorScheme, fbUserSession, r3);
                QkX qkX = new QkX();
                qkX.A03 = migColorScheme;
                qkX.A02 = fbUserSession;
                qkX.A01 = r3;
                qkX.A00 = i2;
                qkX.A04 = z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return qkX;
            default:
                if (!this.A02) {
                    return QJa.A00;
                }
                int i3 = this.A00;
                int i4 = 255 / i3;
                C3379Ls7 c3379Ls7 = (C3379Ls7) this.A01;
                ArrayList arrayListA10 = 001.A10(i3);
                int i5 = 0;
                while (i5 < i3) {
                    i5++;
                    arrayListA10.add(new ForegroundColorSpan(1xk.A06(c3379Ls7.A00, i4 * i5)));
                }
                return arrayListA10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMF(Object obj, int i, int i2, boolean z) {
        super(0);
        this.$t = i2;
        this.A02 = z;
        this.A01 = obj;
        this.A00 = i;
    }
}
