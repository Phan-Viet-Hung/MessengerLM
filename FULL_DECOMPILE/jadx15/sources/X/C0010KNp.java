package X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: renamed from: X.KNp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0010KNp implements Q6u {
    public final int $t;
    public final Object A00;

    public C0010KNp(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ void Emw(Object obj, boolean z) throws 0S4 {
        if (this.$t != 0) {
            if (z) {
                return;
            }
            Jom jom = (Jom) this.A00;
            if (jom.A0C) {
                return;
            }
            I0N i0n = jom.A08;
            4Zi r2 = jom.A02;
            csz.A0n(r2);
            I0N.A01(r2, i0n, ImmutableList.of(), true);
            return;
        }
        if (z) {
            return;
        }
        I0b i0b = (I0b) this.A00;
        if (i0b.A03) {
            return;
        }
        Jrt jrt = (Jrt) 19I.A0F(i0b.A09);
        FbUserSession fbUserSession = i0b.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        jrt.A00(i0b.A06, fbUserSession, (List) null, true);
    }
}
