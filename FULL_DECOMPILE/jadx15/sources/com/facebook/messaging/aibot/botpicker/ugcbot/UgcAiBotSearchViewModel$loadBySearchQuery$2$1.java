package com.facebook.messaging.aibot.botpicker.ugcbot;

import X.001;
import X.04M;
import X.18k;
import X.1F2;
import X.1HI;
import X.1fT;
import X.1wI;
import X.1wL;
import X.1wR;
import X.1wa;
import X.5Bx;
import X.5FY;
import X.9IY;
import X.C1741LCm;
import X.C2505LdG;
import X.C6451NHy;
import X.Fv2;
import X.Fv5;
import X.MM7;
import X.NIB;
import X.QJa;
import X.Scg;
import X.Vuz;
import X.csz;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.aibot.botpicker.ugcbot.UgcAiBotSearchViewModel$loadBySearchQuery$2$1", f = "UgcAiBotSearchViewModel.kt", l = {205, 207}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class UgcAiBotSearchViewModel$loadBySearchQuery$2$1 extends Vuz implements Function1 {
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ String $query;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C1741LCm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgcAiBotSearchViewModel$loadBySearchQuery$2$1(LifecycleOwner lifecycleOwner, C1741LCm c1741LCm, String str, 5Bx r5) {
        super(1, r5);
        this.$query = str;
        this.this$0 = c1741LCm;
        this.$lifecycleOwner = lifecycleOwner;
    }

    public final 5Bx create(5Bx r5) {
        String str = this.$query;
        return new UgcAiBotSearchViewModel$loadBySearchQuery$2$1(this.$lifecycleOwner, this.this$0, str, r5);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return create((5Bx) obj).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        1HI r3 = 1HI.A02;
        int i = this.label;
        String strA00 = Fv2.A00(3);
        if (i != 0) {
            if (i == 1) {
                04M.A01(obj);
                throw 001.A0Q(strA00);
            }
            if (i != 2) {
                throw 18k.A0i();
            }
            04M.A01(obj);
            throw 001.A0Q(strA00);
        }
        04M.A01(obj);
        int length = this.$query.length();
        C1741LCm c1741LCm = this.this$0;
        MM7 mm7 = c1741LCm.A03;
        Context applicationContext = c1741LCm.A00.getApplicationContext();
        if (length == 0) {
            csz.A0a(applicationContext);
            1fT r2 = mm7.A00(applicationContext, this.$lifecycleOwner);
            NIB nibA02 = NIB.A02(this.this$0, null, 8);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (1wa.A00(this, nibA02, r2) == r3) {
                return r3;
            }
            throw 001.A0Q(strA00);
        }
        csz.A0a(applicationContext);
        String str = this.this$0.A05;
        LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
        csz.A0q(str, 1);
        csz.A0q(lifecycleOwner, 2);
        Scg scgA01 = 9IY.A01(new 1wR(new C6451NHy(applicationContext, mm7, str, null, 0)), 2000L);
        1F2 r5 = Fv5.A17(lifecycleOwner);
        5FY r4 = 1wI.A01;
        QJa qJa = QJa.A00;
        1fT r6 = 1wL.A02(new C2505LdG(qJa, qJa, true, false), r5, scgA01, r4);
        NIB nibA03 = NIB.A02(this.this$0, null, 10);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (1wa.A00(this, nibA03, r6) == r3) {
            return r3;
        }
        throw 001.A0Q(strA00);
    }
}
