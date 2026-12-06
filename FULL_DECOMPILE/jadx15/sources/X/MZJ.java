package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZJ {
    public final 0MK A00 = 18v.A00(65598);

    public final MLJ A00(int i) {
        C2602LfZ c2602LfZ = C2602LfZ.A00;
        long jNow = ((0J1) this.A00.DRE()).now();
        Integer num = 0Rv.A00;
        MLJ mlj = new MLJ();
        mlj.A00 = i;
        mlj.A01 = jNow;
        mlj.A03 = num;
        mlj.A02 = c2602LfZ;
        mlj.A04 = "STORY_REPORTING";
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mlj;
    }
}
