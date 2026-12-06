package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KXp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0265KXp implements 5A6 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C0265KXp(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.Ogc */
    public final ListenableFuture ATt() throws Ogc {
        switch (this.$t) {
            case 0:
                Qum qum = (Qum) this.A01;
                CallerContext callerContext = Qum.A11;
                return ((9BX) 19I.A0F(qum.A0b)).A00(qum.requireContext(), (FbUserSession) this.A00);
            case TonePalette.NEUTRAL /* 1 */:
                return ((2Su) HqA.A0f(this.A00, 65595)).A08((7bS) this.A01);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Hvo hvo = (Hvo) this.A01;
                return hvo.A03.A00(hvo.A02);
            default:
                Function0 function0 = (Function0) this.A00;
                if (function0 != null && !18m.A1b(function0)) {
                    throw new Ogc();
                }
                PdJ pdJ = (PdJ) this.A01;
                return ((Q9M) 19I.A0F(pdJ.A07)).E9n(pdJ.A05);
        }
    }
}
