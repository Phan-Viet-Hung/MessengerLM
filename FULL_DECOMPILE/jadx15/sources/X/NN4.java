package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN4 extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN4(int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.A00 = i;
        this.A01 = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                java.util.Map map = (java.util.Map) obj;
                csz.A0n(map);
                String str = this.A01;
                return !map.containsKey(str) ? 4NS.A0K(map, 4HX.A0v(str, this.A00)) : map;
            case TonePalette.NEUTRAL /* 1 */:
                MetaAiVoiceStateApi metaAiVoiceStateApiA0b = AbstractC1603L6w.A0b(obj);
                if (metaAiVoiceStateApiA0b != null) {
                    metaAiVoiceStateApiA0b.sendUserContextUpdate(this.A01, this.A00);
                }
                break;
            default:
                MetaAiVoiceStateApi metaAiVoiceStateApiA0b2 = AbstractC1603L6w.A0b(obj);
                if (metaAiVoiceStateApiA0b2 != null) {
                    metaAiVoiceStateApiA0b2.sendEventWithAttachment(this.A00, this.A01);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
