package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NPr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6646NPr extends Vuw implements 1X5 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6646NPr(int i, Object obj, Object obj2, Object obj3) {
        super(6);
        this.$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        if (this.$t != 0) {
            ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
            C5110MhA c5110MhA = (C5110MhA) obj2;
            Dhg.A1I(obj3);
            Function0 function0 = (Function0) obj4;
            HqD.A1O(obj5, obj6);
            Fv6.A17(0, imagineGeneratedMedia, c5110MhA, function0);
            C2709LhJ c2709LhJ = (C2709LhJ) this.A02;
            C5213Mjp.A00(c2709LhJ.A01.A03, "topical_result_long_press");
            1PS r3 = ((2Gk) this.A01).A0D;
            C6570NMs c6570NMsA00 = C6570NMs.A00(imagineGeneratedMedia, c2709LhJ, 57);
            C1736LCh c1736LCh = c2709LhJ.A01;
            if (!c1736LCh.A07.A0U || !AbstractC1601L6u.A1Z(imagineGeneratedMedia) || (imagineGeneratedMedia.A01.A00() && !C5340Mmk.A08(c1736LCh.A01))) {
                c6570NMsA00 = null;
            }
            AbstractC5259Mkl.A03(r3, c5110MhA, C6570NMs.A00(imagineGeneratedMedia, c2709LhJ, 58), C6570NMs.A00(imagineGeneratedMedia, c2709LhJ, 59), C6571NMt.A02(this.A00, imagineGeneratedMedia, c2709LhJ, 108), c6570NMsA00, C6570NMs.A00(imagineGeneratedMedia, c2709LhJ, 60), function0, 0, 0, 8388659);
        } else {
            float fA02 = 18k.A02(obj4);
            float fA03 = 18k.A02(obj5);
            csz.A0f(obj3);
            ((RqB) 195.A02(100231)).A04();
            MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A02;
            Roh rohA01 = RrX.A01(msgrQuicksnapViewerFragment);
            if (rohA01 != null) {
                Roh.A01(msgrQuicksnapViewerFragment.A1C, rohA01, Collections.singletonList(obj3), (Function0) this.A01, fA02, fA03, 16);
            }
            msgrQuicksnapViewerFragment.A1u();
            FbUserSession fbUserSession = msgrQuicksnapViewerFragment.A1C;
            7Hn r4 = msgrQuicksnapViewerFragment.A1q();
            QmB qmBA02 = Rrh.A02(msgrQuicksnapViewerFragment);
            csz.A0n(fbUserSession);
            Rq0.A03((R6v) null, r4, R6p.A0D, fbUserSession, qmBA02);
            4HW.A1R(this.A00);
        }
        return Unit.INSTANCE;
    }
}
