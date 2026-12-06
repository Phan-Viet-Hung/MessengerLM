package X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.N7k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6232N7k implements NTR {
    public Function0 A00;
    public final Scg A01;
    public final Yoq A02;

    public C6232N7k() {
        3Bf r1 = Dhh.A0z(false);
        this.A02 = r1;
        this.A01 = Dhg.A10((5Jf) null, r1);
    }

    @Override // X.NTR
    public void EbV(0R4 r2) {
        Function0 function0 = this.A00;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.NTR
    public void Ewo(0R4 r4) {
        Object value;
        csz.A0n(r4);
        if (r4.A00.A07() == 8) {
            Yoq yoq = this.A02;
            do {
                value = yoq.getValue();
            } while (!yoq.AYl(value, Fv3.A0t(001.A1V(value))));
        }
    }

    @Override // X.NTR
    public /* synthetic */ void Exy(0OP r1, List list) {
    }

    @Override // X.NTR
    public /* synthetic */ void F75(0Rr r1, 0R4 r2) {
    }
}
