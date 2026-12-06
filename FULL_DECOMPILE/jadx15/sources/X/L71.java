package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rp.platform.metaai.rsys.repository.BaseMetaAiVoiceSessionStatusRepository;
import com.facebook.rp.platform.metaai.rsys.repository.BaseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L71 extends Vuz implements Function3 {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L71(int i, 5Bx r3) {
        super(3, r3);
        this.$t = i;
    }

    @NeverInline
    public static Object A00(L71 l71, Scg scg, Sen sen) {
        l71.A01 = null;
        l71.A02 = null;
        l71.A00 = 1;
        return 1wa.A02(l71, scg, sen);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        5Bx r5 = (5Bx) obj3;
        switch (this.$t) {
            case 0:
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            default:
                i = 8;
                break;
        }
        L71 l71 = new L71(i, r5);
        l71.A01 = obj;
        l71.A02 = obj2;
        return l71.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        1HI r2;
        Object objA02;
        Fuk fukBLH;
        Scg scg;
        Scg scg2;
        Scg scg3;
        Fuk fuk;
        Fuk fuk2;
        Fuk fuk3;
        Fuk fukBLH2;
        Fuk fukBLH3;
        int i = this.$t;
        Sen sen = (Sen) this.A01;
        switch (i) {
            case 0:
                Object obj2 = this.A02;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r1 = (1ww) obj2;
                    if (r1 == null || (fukBLH2 = r1.BLH()) == null) {
                        fukBLH2 = new 39e((Object) null);
                    }
                    objA02 = A00(this, fukBLH2, sen);
                    if (objA02 == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                Object obj3 = this.A02;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r3 = (1ww) obj3;
                    if (r3 == null || (fuk3 = ((MLW) ((MetaAiRsysSdkRealTimeSession) r3).A0V.getValue()).A04) == null) {
                        fuk3 = new 39e((Object) null);
                    }
                    objA02 = A00(this, fuk3, sen);
                    if (objA02 == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Object obj4 = this.A02;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r4 = (1ww) obj4;
                    if (r4 == null || (fuk2 = ((C4342MLn) ((MetaAiRsysSdkRealTimeSession) r4).A0U.getValue()).A08) == null) {
                        fuk2 = new 39e((Object) null);
                    }
                    objA02 = A00(this, fuk2, sen);
                    if (objA02 == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
            case 3:
                Object obj5 = this.A02;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r5 = (1ww) obj5;
                    if (r5 == null || (fuk = ((C4342MLn) ((MetaAiRsysSdkRealTimeSession) r5).A0U.getValue()).A07) == null) {
                        fuk = new 39e((Object) null);
                    }
                    objA02 = A00(this, fuk, sen);
                    if (objA02 == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
            case 4:
                Object obj6 = this.A02;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r6 = (1ww) obj6;
                    if (r6 == null || (scg3 = (Scg) ((MetaAiRsysSdkRealTimeSession) r6).A0S.getValue()) == null) {
                        scg3 = new 39e((Object) null);
                    }
                    objA02 = A00(this, scg3, sen);
                    if (objA02 == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
            case 5:
                Object obj7 = this.A02;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r7 = (1ww) obj7;
                    if (r7 == null || (scg2 = (Scg) ((MetaAiRsysSdkRealTimeSession) r7).A0W.getValue()) == null) {
                        scg2 = new 39e((Object) null);
                    }
                    objA02 = A00(this, scg2, sen);
                    if (objA02 == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
            case 6:
                Object obj8 = this.A02;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r8 = (1ww) obj8;
                    fvd fvdVar = (r8 == null || (scg = (Scg) ((MetaAiRsysSdkRealTimeSession) r8).A0S.getValue()) == null) ? new 39e((Object) null) : new fvd(scg, 0);
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = 1;
                    objA02 = 1wa.A02(this, fvdVar, sen);
                    if (objA02 == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
            case 7:
                Object obj9 = this.A02;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r9 = (1ww) obj9;
                    1wH r0 = (r9 == null || (fukBLH = r9.BLH()) == null) ? new 39e((Object) null) : 1wG.A01(new BaseMetaAiVoiceSessionStatusRepository.timerFlow.1.1((5Bx) null), fukBLH);
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = 1;
                    objA02 = 1wa.A02(this, r0, sen);
                    if (objA02 == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
            default:
                Object obj10 = this.A02;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r10 = (1ww) obj10;
                    1wH r11 = (r10 == null || (fukBLH3 = r10.BLH()) == null) ? new 39e((Object) null) : 1wG.A01(new BaseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1(r10, null), fukBLH3);
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = 1;
                    objA02 = 1wa.A02(this, r11, sen);
                    if (objA02 == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
        }
        04M.A01(obj);
        return Unit.INSTANCE;
    }
}
