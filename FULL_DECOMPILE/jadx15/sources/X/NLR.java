package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.feature.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.fbpay.w3c.CardDetails;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLR extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLR(int i, int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.$t = i3;
        this.A02 = obj3;
        this.A01 = i;
        this.A00 = i2;
        this.A05 = obj;
        this.A04 = obj2;
        this.A03 = obj4;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                elX.A02((dKu) this.A05, (EnumC4215MGl) this.A04, (emx) this.A02, (CardDetails) this.A03, this.A01, this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((7HC) this.A02).A0E();
                OPY.A0E((OPY) this.A05, (gmV) this.A03, (User) this.A04, this.A00, this.A01);
                break;
            default:
                Gbi gbi = (Gbi) this.A05;
                MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) this.A04;
                int i = this.A00;
                Gbi.A04((2np) this.A03, gbi, messengerExternalMediaResource, (List) this.A02, i, this.A01);
                break;
        }
        return Unit.INSTANCE;
    }
}
