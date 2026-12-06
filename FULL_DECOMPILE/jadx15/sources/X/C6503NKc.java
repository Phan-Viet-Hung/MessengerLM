package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.status.data.model.StatusElementType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6503NKc extends Vuw implements Function0 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6503NKc(int i) {
        super(0);
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return "translationY";
            case TonePalette.NEUTRAL /* 1 */:
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return StatusElementType.A00.getValue();
            default:
                return null;
        }
    }
}
