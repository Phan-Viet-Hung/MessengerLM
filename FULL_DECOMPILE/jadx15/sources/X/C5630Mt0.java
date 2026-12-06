package X;

import app.hushmessenger.extension.TonePalette;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5630Mt0 implements NSB {
    public Integer A00;

    @Override // X.NSB
    public MK2 AQv(1PS r4) {
        Integer num;
        LH2 lh2 = new LH2(r4);
        lh2.A00 = "";
        switch (this.A00.intValue()) {
            case 0:
                num = 0Rv.A00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            default:
                num = 0Rv.A0u;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                num = 0Rv.A0C;
                break;
        }
        lh2.A01 = num;
        Integer num2 = 0Rv.A01;
        MK2 mk2 = new MK2();
        mk2.A00 = lh2;
        mk2.A01 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mk2;
    }
}
