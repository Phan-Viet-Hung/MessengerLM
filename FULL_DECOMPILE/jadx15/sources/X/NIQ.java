package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIQ extends Vuz implements 1X4 {
    public final int $t;
    public Object A00;
    public Object A01;
    public boolean A02;
    public boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIQ(int i, 5Bx r3) {
        super(5, r3);
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zA1V;
        NIQ niq;
        boolean zA1V2;
        5Bx r9;
        int i;
        switch (this.$t) {
            case 0:
                boolean zA1V3 = 001.A1V(obj);
                zA1V = 001.A1V(obj4);
                niq = new NIQ(0, (5Bx) obj5);
                niq.A02 = zA1V3;
                niq.A00 = obj2;
                niq.A01 = obj3;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                zA1V2 = 001.A1V(obj3);
                zA1V = 001.A1V(obj4);
                r9 = (5Bx) obj5;
                i = 1;
                niq = new NIQ(i, r9);
                niq.A00 = obj;
                niq.A01 = obj2;
                niq.A02 = zA1V2;
                break;
            default:
                zA1V2 = 001.A1V(obj3);
                zA1V = 001.A1V(obj4);
                r9 = (5Bx) obj5;
                i = 2;
                niq = new NIQ(i, r9);
                niq.A00 = obj;
                niq.A01 = obj2;
                niq.A02 = zA1V2;
                break;
        }
        niq.A03 = zA1V;
        return niq.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                boolean z = this.A02;
                Object obj2 = this.A00;
                Object obj3 = this.A01;
                boolean z2 = this.A03;
                04M.A01(obj);
                if (!z || z2) {
                    return null;
                }
                return 02y.A00(obj2, obj3);
            case TonePalette.NEUTRAL /* 1 */:
                5Ch r4 = (5Ch) this.A00;
                MetaAiVoiceState metaAiVoiceState = (MetaAiVoiceState) this.A01;
                boolean z3 = this.A02;
                boolean z4 = this.A03;
                04M.A01(obj);
                csz.A0n(r4);
                C4418MOt c4418MOt = new C4418MOt();
                c4418MOt.A00 = r4;
                c4418MOt.A01 = metaAiVoiceState;
                c4418MOt.A03 = z3;
                c4418MOt.A02 = z4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4418MOt;
            default:
                5Ch r5 = (5Ch) this.A00;
                MetaAiVoiceState metaAiVoiceState2 = (MetaAiVoiceState) this.A01;
                boolean z5 = this.A02;
                boolean z6 = this.A03;
                04M.A01(obj);
                csz.A0n(r5);
                C4418MOt c4418MOt2 = new C4418MOt();
                c4418MOt2.A00 = r5;
                c4418MOt2.A01 = metaAiVoiceState2;
                c4418MOt2.A03 = z5;
                c4418MOt2.A02 = z6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4418MOt2;
        }
    }
}
