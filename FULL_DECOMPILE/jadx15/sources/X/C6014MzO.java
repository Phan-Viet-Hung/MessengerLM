package X;

import java.util.Arrays;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MzO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6014MzO implements Scd {
    public Rnq A00;
    public static final List A02 = Arrays.asList(R5Q.A04, R5Q.A03, R5Q.A05, R5Q.A07, R5Q.A06, null);
    public static final List A01 = Arrays.asList(15L, 60L, 180L, 360L, 720L, 1440L);

    public Object Bj6(long j) {
        List listA03;
        try {
            listA03 = this.A00.A03(j);
        } catch (Exception e) {
            0sS.A0H("[MSGR_CASPER][HISTORY]", "Failed to read session history", e);
            listA03 = QJa.A00;
        }
        MMU mmu = new MMU();
        mmu.A00 = j;
        mmu.A01 = listA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5805Mvp c5805Mvp = new C5805Mvp();
        c5805Mvp.A00 = mmu;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5805Mvp;
    }
}
