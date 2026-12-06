package com.meta.metaai.aistudio.home.data;

import X.04M;
import X.18k;
import X.1X3;
import X.4NS;
import X.5Bx;
import X.ANM;
import X.C5138Mhd;
import X.C5241MkN;
import X.C5289Mld;
import X.C5335Mmf;
import X.EyS;
import X.MEK;
import X.Vuz;
import X.Yog;
import X.csz;
import app.hushmessenger.extension.TonePalette;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$homeDataFlow$1", f = "AiStudioHomeDataRepository.kt", l = {}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class AiStudioHomeDataRepository$homeDataFlow$1 extends Vuz implements 1X3 {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public int label;
    public final /* synthetic */ C5335Mmf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiStudioHomeDataRepository$homeDataFlow$1(C5335Mmf c5335Mmf, 5Bx r3) {
        super(4, r3);
        this.this$0 = c5335Mmf;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        AiStudioHomeDataRepository$homeDataFlow$1 aiStudioHomeDataRepository$homeDataFlow$1 = new AiStudioHomeDataRepository$homeDataFlow$1(this.this$0, (5Bx) obj4);
        aiStudioHomeDataRepository$homeDataFlow$1.L$0 = obj;
        aiStudioHomeDataRepository$homeDataFlow$1.L$1 = obj2;
        aiStudioHomeDataRepository$homeDataFlow$1.L$2 = obj3;
        return aiStudioHomeDataRepository$homeDataFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        C5241MkN c5241MkN = (C5241MkN) this.L$0;
        C5289Mld c5289Mld = (C5289Mld) this.L$2;
        if (this.label != 0) {
            throw 18k.A0i();
        }
        04M.A01(obj);
        LinkedHashMap linkedHashMapA0A = 4NS.A0A(c5241MkN.A02);
        if (c5289Mld != null && !c5289Mld.A06.isEmpty()) {
            linkedHashMapA0A.put("featured_characters", c5289Mld);
        }
        ANM anmA07 = EyS.A07(linkedHashMapA0A);
        MEK mek = c5241MkN.A00;
        C5138Mhd c5138Mhd = c5241MkN.A01;
        csz.A0o(anmA07);
        return new C5241MkN(mek, c5138Mhd, (Yog) anmA07);
    }
}
