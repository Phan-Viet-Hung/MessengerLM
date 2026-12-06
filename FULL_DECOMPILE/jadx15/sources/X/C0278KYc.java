package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.KYc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0278KYc implements NT7 {
    public final int $t;

    public C0278KYc(int i) {
        this.$t = i;
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
        if (2 - this.$t == 0) {
            0sS.A0H("OpaliteEventHandler", "DEP prompt sheet failed", th);
        }
    }

    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        switch (this.$t) {
            case 0:
                csz.A0n(obj);
                if (obj instanceof C6160N4o) {
                    2P6 r0 = Aui.A0B;
                    Auj.A01();
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(obj);
                0sS.A0E("OpaliteEventHandler", 002.A0N("DEP prompt sheet result: ", obj));
                break;
        }
    }
}
