package X;

import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LkT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2905LkT extends 1NX {
    public 1Rt A00;
    public C4816Mc8 A01;
    public TaskViewModel A02;
    public Integer A03;

    public 1Jx render(2Gk r22) {
        csz.A0q(r22, 0);
        1Rt r4 = this.A00;
        2JR r9 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        long j = C3531Lua.A07;
        String strA0I = 2ZT.A0I(r22, 2132029859);
        C4816Mc8 c4816Mc8 = this.A01;
        arrayListA0z.add(new C3531Lua(7HS.A0y, strA0I, 2ZT.A0I(r22, c4816Mc8 != null ? c4816Mc8.A01.displayNameRes : 2132029861), C6568NMq.A01(r22, this, 67), false, false));
        return AbstractC1600L6t.A0c(new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r9, (5tT) null, (String) null, arrayListA0z, false), 1Rt.A02, AbstractC1601L6u.A0m(), C6607NOe.A02(54), null);
    }
}
