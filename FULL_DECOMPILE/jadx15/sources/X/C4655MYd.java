package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MYd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4655MYd {
    public Function1 A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public Boolean A04;

    /* JADX WARN: Code duplicated, block: B:8:0x000d  */
    public static final void A00(C4655MYd c4655MYd) {
        boolean z;
        if (c4655MYd.A03 && c4655MYd.A01) {
            z = c4655MYd.A02;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf.equals(c4655MYd.A04)) {
            return;
        }
        c4655MYd.A04 = boolValueOf;
        c4655MYd.A00.invoke(boolValueOf);
    }
}
