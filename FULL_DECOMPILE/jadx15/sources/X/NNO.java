package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNO extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNO(Object obj, Object obj2, Object obj3, int i, int i2, boolean z) {
        super(1);
        this.$t = i2;
        this.A03 = obj2;
        this.A01 = obj;
        this.A04 = z;
        this.A00 = i;
        this.A02 = obj3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                csz.A0q(obj, 0);
                MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) this.A02;
                String str = msgrQuicksnapArchive.A07;
                String str2 = msgrQuicksnapArchive.A02.A0A;
                Boolean boolValueOf = Boolean.valueOf(this.A04);
                Integer numValueOf = Integer.valueOf(this.A00);
                5TW r12 = (5TW) this.A01;
                Qqh qqh = (Qqh) this.A03;
                long j = Qqh.A0a;
                return new Object[]{obj, str, str2, boolValueOf, numValueOf, r12, qqh.A03, qqh.A0C, qqh.A08, qqh.A02, qqh.A09, Boolean.valueOf(qqh.A0K), Boolean.valueOf(qqh.A0M), qqh.A0G, qqh.A0H, qqh.A0J};
            case TonePalette.NEUTRAL /* 1 */:
                AQK aqk = (AQK) obj;
                csz.A0n(aqk);
                StickerClickEvent stickerClickEventA00 = aqk.A00();
                if (stickerClickEventA00 instanceof StickerClickEvent) {
                    TiH tiH = (TiH) this.A03;
                    UlW ulW = tiH.A07;
                    SrO srO = (SrO) this.A01;
                    U6B u6b = U6B.A03;
                    ThreadKey threadKey = tiH.A08;
                    ulW.A03(u6b, srO, this.A00, threadKey.A12(), this.A04, threadKey.A1t());
                    tiH.A0A.A07(stickerClickEventA00.A03);
                    77w r0 = tiH.A0D;
                    if (r0 != null) {
                        r0.AYJ();
                    }
                }
                ((5Hh) this.A02).Amc(stickerClickEventA00);
                break;
            default:
                View view = (View) obj;
                csz.A0q(view, 0);
                AoM aoMA00 = AoL.A00(C3594Lvb.A07);
                int i = this.A00;
                AbstractC4953MeN.A00(aoMA00, i);
                aoMA00.A05((C4713MaP) this.A02);
                aoMA00.A03();
                C3594Lvb c3594Lvb = (C3594Lvb) this.A03;
                Fxr fxr = c3594Lvb.A03;
                if (fxr != null) {
                    fxr.A00(0, 61, this.A04 ? Fv2.A00(400) : 0SF.A0V("rich_response_media_", i));
                }
                Hf7 hf7 = c3594Lvb.A01;
                Boolean bool = hf7 != null ? false : null;
                Boolean boolA0M = 001.A0M();
                if (boolA0M.equals(bool)) {
                    Fv3.A1Y(this.A01, boolA0M);
                    if (i == 3) {
                        c3594Lvb.A05.size();
                    }
                } else if (hf7 != null) {
                    hf7.A00(view, c3594Lvb.A05, i, this.A04);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
