package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.ui.media.attachments.model.MediaResource;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOL extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final boolean A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOL(Function0 function0) {
        super(1);
        this.$t = 1;
        this.A01 = true;
        this.A02 = false;
        this.A00 = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function0 function0;
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MediaResource mediaResource = (MediaResource) obj;
                csz.A0n(mediaResource);
                bNr bnr = (bNr) this.A00;
                cPD cpd = bnr.A0A;
                if (cpd != null) {
                    cpd.EkP(mediaResource);
                }
                bNr.A07(bnr, !this.A02);
                bMU bmu = bnr.A08;
                if (bmu != null) {
                    if (this.A01 || bmu.A0M.isEmpty()) {
                        bMU.A01(bmu);
                    } else {
                        bMU.A02(bmu);
                    }
                }
                break;
            case 3:
                C3589LvW c3589LvW = (C3589LvW) this.A00;
                c3589LvW.A02.A02.invoke();
                if (this.A01) {
                    function0 = c3589LvW.A02.A03;
                } else {
                    boolean z = this.A02;
                    MQF mqf = c3589LvW.A02;
                    if (z) {
                        function0 = mqf.A01;
                        if (function0 == null) {
                            function0 = mqf.A04;
                        }
                    } else {
                        function0 = mqf.A05;
                    }
                }
                function0.invoke();
                break;
            default:
                if (this.A01 && !this.A02) {
                    function0 = (Function0) this.A00;
                    function0.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOL(Object obj, int i, boolean z, boolean z2) {
        super(1);
        this.$t = i;
        this.A00 = obj;
        this.A02 = z;
        this.A01 = z2;
    }
}
