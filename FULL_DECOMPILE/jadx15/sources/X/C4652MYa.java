package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MYa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4652MYa {
    public Boolean A00;
    public Function1 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    /* JADX WARN: Code duplicated, block: B:8:0x000d  */
    public static final void A00(C4652MYa c4652MYa) {
        boolean z;
        if (c4652MYa.A04 && c4652MYa.A02) {
            z = c4652MYa.A03;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf.equals(c4652MYa.A00)) {
            return;
        }
        c4652MYa.A00 = boolValueOf;
        c4652MYa.A01.invoke(boolValueOf);
    }
}
