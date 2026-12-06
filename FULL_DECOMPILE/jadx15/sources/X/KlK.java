package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlK extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlK(Object obj, Object obj2, int i) {
        super(1);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        boolean z2;
        Function1 function1;
        Function0 function0;
        boolean z3;
        boolean z4;
        4t8 r0;
        Function1 function2;
        try {
            switch (this.$t) {
                case 0:
                    TZm tZm = (TZm) obj;
                    csz.A0q(tZm, 0);
                    C12 c12 = (C12) this.A01;
                    String str = tZm.A02;
                    String str2 = tZm.A01;
                    String str3 = tZm.A00;
                    C2X c2x = C2X.A08;
                    PlayerOrigin playerOrigin = (PlayerOrigin) this.A00;
                    String str4 = playerOrigin.A01;
                    if (str4 == null) {
                        str4 = "";
                    }
                    c12.A02(playerOrigin, c2x, Ajh.A02, C2Y.A0C, str, str2, str3, str4, false, false, true);
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    int iA00 = 001.A00(obj);
                    Jn5 jn5 = (Jn5) this.A00;
                    synchronized (jn5.A00) {
                        z = !jn5.A04;
                        jn5.A04 = true;
                        if (!jn5.A02 || jn5.A01) {
                            z2 = false;
                        } else {
                            z2 = true;
                            jn5.A01 = true;
                        }
                    }
                    if (z && (function1 = ((4t8) this.A01).A08) != null) {
                        Fv3.A1Z(function1, iA00);
                    }
                    if (z2) {
                        function0 = ((4t8) this.A01).A07;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                    break;
                default:
                    Jn5 jn6 = (Jn5) this.A00;
                    synchronized (jn6.A00) {
                        z3 = !jn6.A02;
                        jn6.A02 = true;
                        if (!jn6.A04 || jn6.A01) {
                            z4 = false;
                        } else {
                            z4 = true;
                            jn6.A01 = true;
                        }
                    }
                    if (z3 && (function2 = (r0 = (4t8) this.A01).A0A) != null) {
                        Fv3.A1Z(function2, r0.A02.A00.size());
                    }
                    if (z4) {
                        function0 = ((4t8) this.A01).A07;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                    break;
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            throw th;
        }
    }
}
