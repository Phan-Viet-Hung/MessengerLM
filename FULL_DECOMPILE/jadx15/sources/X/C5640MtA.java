package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MtA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5640MtA implements SbI {
    public final int $t;
    public final Object A00;

    public C5640MtA(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public final void Dt9(Throwable th) {
        Function1 function1;
        Object objA0L;
        Object value;
        C4737Map c4737Map;
        switch (this.$t) {
            case 0:
                csz.A0n(th);
                function1 = (Function1) this.A00;
                objA0L = th.getMessage();
                if (objA0L == null) {
                    objA0L = "Missing error message";
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                function1 = (Function1) this.A00;
                objA0L = 001.A0Q("Failed to trigger null state nudge");
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(th);
                0sS.A0N("MessengerAltTextDescriptionComponent", th, "Alt text mutation failed");
                Fv3.A1W(this.A00);
                return;
            case 3:
                function1 = (Function1) this.A00;
                objA0L = 001.A0L();
                break;
            case 4:
                csz.A0n(th);
                th.getMessage();
                return;
            case 5:
                csz.A0n(th);
                C4357MMh c4357MMh = (C4357MMh) this.A00;
                Yoq yoq = c4357MMh.A07;
                S0H s0h = c4357MMh.A02;
                csz.A0n(s0h);
                KHP khp = new KHP();
                khp.A00 = s0h;
                khp.A01 = th;
                AbstractC1602L6v.A1P(yoq, khp);
                return;
            case 6:
                csz.A0n(th);
                5jS r2 = (5jS) this.A00;
                C4016M8n c4016M8n = new C4016M8n();
                c4016M8n.A00 = th;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r2.G1D(M4F.A00(c4016M8n));
                r2.AXm((Throwable) null);
                return;
            default:
                csz.A0q(th, 0);
                Yoq yoq2 = ((LD6) this.A00).A02;
                do {
                    value = yoq2.getValue();
                    String message = th.getMessage();
                    if (message == null) {
                        message = "Unknown error occurred";
                    }
                    c4737Map = new C4737Map();
                    c4737Map.A00 = message;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!yoq2.AYl(value, c4737Map));
                return;
        }
        function1.invoke(objA0L);
    }
}
