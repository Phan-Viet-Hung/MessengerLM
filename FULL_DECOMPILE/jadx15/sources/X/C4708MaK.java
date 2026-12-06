package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MaK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4708MaK {
    public final /* synthetic */ LDY A00;

    public C4708MaK(LDY ldy) {
        this.A00 = ldy;
    }

    public void A00(String str) {
        Object value;
        LDY ldy = this.A00;
        long j = LDY.A0w;
        Yoq yoq = ldy.A0c;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, null, null, null, null, null, null, null, null, null, str, null, null, null, null, 0, -33, 2047, false, false, false, false, false, false, false, false, false, false)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(String str, List list, boolean z) {
        LDY ldy;
        Yoq yoq;
        Object value;
        Ju4 ju4;
        int i;
        Object value2;
        Object value3;
        MOB mob;
        if (list == null || str == null) {
            ldy = this.A00;
            long j = LDY.A0w;
            yoq = ldy.A0c;
            do {
                value = yoq.getValue();
                ju4 = null;
                i = 0;
            } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -1, 1999, false, false, false, false, false, false, false, false, false, false)));
            if (list == null) {
                return;
            }
        } else {
            ldy = this.A00;
            long j2 = LDY.A0w;
            yoq = ldy.A0c;
            do {
                value3 = yoq.getValue();
                mob = new MOB();
                mob.A00 = str;
                mob.A01 = list;
                mob.A02 = z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                ju4 = null;
                i = 0;
            } while (!yoq.AYl(value3, C5338Mmi.A00(null, null, mob, null, null, null, null, null, null, (C5338Mmi) value3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -1, 1999, false, false, false, false, false, false, false, false, false, false)));
        }
        if (list.isEmpty()) {
            return;
        }
        do {
            value2 = yoq.getValue();
        } while (!yoq.AYl(value2, C5338Mmi.A00(ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, (C5338Mmi) value2, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ldy.A00.getString(2132029718), ju4, ju4, ju4, ju4, ju4, i, -9, 2047, i, i, i, i, i, i, i, i, i, i)));
    }
}
