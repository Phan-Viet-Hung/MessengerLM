package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mjo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5212Mjo {
    public final MJK A00;
    public final MJL A01;

    public C5212Mjo(MJK mjk, MJL mjl) {
        this.A00 = mjk;
        this.A01 = mjl;
    }

    public static void A00(MJL mjl, Function1 function1) {
        function1.invoke(new 04J(new C5212Mjo(C4041M9m.A00, mjl)));
    }

    public C5212Mjo() {
        this(C4041M9m.A00, MA6.A00);
    }
}
