package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messenger.casper.integration.MsgrMetaCasper;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L77 extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L77(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                826 r2 = (826) this.A00;
                18l.A1N(r2.A05);
                return new 82C(r2.A02, r2.A01);
            case TonePalette.NEUTRAL /* 1 */:
                7HR r0 = 1Y8.A0A("IMPLEMENTATION");
                2Gk r3 = (2Gk) this.A00;
                return r3.A0D.A0B.getDrawable(r0.A01.BuO(7HS.A1Y));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle == null) {
                    throw 001.A0Q("args == null in RootCallFragment");
                }
                String string = bundle.getString("localCallId");
                if (string == null) {
                    throw 001.A0Q("LOCAL_CALL_ID not present in arguments");
                }
                return string;
            case 3:
                Rnq rnq = (Rnq) ((MsgrMetaCasper) this.A00).A0F.getValue();
                csz.A0n(rnq);
                C6014MzO c6014MzO = new C6014MzO();
                c6014MzO.A00 = rnq;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c6014MzO;
            default:
                return C6559NMh.A00(this.A00, 36);
        }
    }
}
