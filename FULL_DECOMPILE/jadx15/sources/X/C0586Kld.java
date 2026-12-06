package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.sticker.maker.event.StickerMakerMaybeConvertAndSendEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0586Kld extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0586Kld(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        super(1);
        this.$t = i;
        this.A04 = obj4;
        this.A01 = obj2;
        this.A00 = obj;
        this.A03 = obj5;
        this.A05 = z;
        this.A02 = obj3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        VtS vtS;
        Ujp ujp;
        boolean z;
        Iterable iterable;
        2Vu r3;
        String str;
        switch (this.$t) {
            case 0:
                IzS izS = (IzS) this.A04;
                vtS = (VtS) this.A00;
                ujp = izS.A02;
                z = this.A05;
                iterable = (Iterable) this.A02;
                r3 = (2Vu) this.A01;
                str = "EVERYONE";
                r3.A04(new KlI(str, 6));
                ujp.A00(vtS, str, QJb.A1L(iterable), z);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                IzS izS2 = (IzS) this.A04;
                vtS = (VtS) this.A00;
                ujp = izS2.A02;
                z = this.A05;
                iterable = (Iterable) this.A02;
                r3 = (2Vu) this.A01;
                str = "FRIENDS_AND_MUTUAL_GAME_PLAYERS";
                r3.A04(new KlI(str, 6));
                ujp.A00(vtS, str, QJb.A1L(iterable), z);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                IzS izS3 = (IzS) this.A04;
                vtS = (VtS) this.A00;
                ujp = izS3.A02;
                z = this.A05;
                iterable = (Iterable) this.A02;
                r3 = (2Vu) this.A01;
                str = "FRIENDS";
                r3.A04(new KlI(str, 6));
                ujp.A00(vtS, str, QJb.A1L(iterable), z);
                break;
            case 3:
                IzS izS4 = (IzS) this.A04;
                vtS = (VtS) this.A00;
                ujp = izS4.A02;
                z = this.A05;
                iterable = (Iterable) this.A02;
                r3 = (2Vu) this.A01;
                str = "ONLY_ME";
                r3.A04(new KlI(str, 6));
                ujp.A00(vtS, str, QJb.A1L(iterable), z);
                break;
            case 4:
                Iyr iyr = (Iyr) this.A04;
                65P r0 = (65P) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                User user = (User) this.A03;
                InterfaceC0809Kpz interfaceC0809Kpz = iyr.A06;
                boolean z2 = this.A05;
                ThreadSummary threadSummary = (ThreadSummary) this.A02;
                19I r8 = 1EB.A00(Fv3.A05(r0), 115363);
                19I r7 = 1DJ.A01(fbUserSession, 65594);
                interfaceC0809Kpz.EQX(new KW0(fbUserSession, 19H.A00(99359), HqB.A0F(), r7, r8, threadSummary, iyr, user, z2));
                break;
            case 5:
                boolean z3 = this.A05;
                ThreadSummary threadSummary2 = (ThreadSummary) this.A03;
                Ho4 ho4 = (Ho4) this.A01;
                long j = GY1.A06;
                18w r2 = 18w.A00(115930);
                if (threadSummary2 != null && z3) {
                    ((K08) r2.get()).A01(threadSummary2, 0SF.A0b("tda_exposure_", ho4.AzQ()));
                }
                InterfaceC0680Knt interfaceC0680KntBxY = ho4.BxY();
                if (interfaceC0680KntBxY != null) {
                    interfaceC0680KntBxY.ECJ();
                }
                break;
            default:
                Sticker sticker = (Sticker) obj;
                if (sticker == null) {
                    6jT.A03((4nJ) this.A00, (StickerMakerMaybeConvertAndSendEvent) this.A01);
                } else {
                    6jT.A01((FbUserSession) this.A02, (ThreadKey) this.A04, sticker, (4nJ) this.A00, (5Os) this.A03, this.A05);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
