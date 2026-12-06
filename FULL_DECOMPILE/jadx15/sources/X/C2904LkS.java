package X;

import com.meta.metaai.task.core.viewmodel.TaskViewModel;

/* JADX INFO: renamed from: X.LkS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2904LkS extends 1NX {
    public L9P A00;
    public C4816Mc8 A01;
    public TaskViewModel A02;
    public String A03;

    public 1Jx render(2Gk r35) {
        String strA12;
        csz.A0q(r35, 0);
        String strA0I = 2ZT.A0I(r35, 2132029851);
        String str = this.A03;
        if (str == null) {
            C4816Mc8 c4816Mc8 = this.A01;
            if (c4816Mc8 == null || (strA12 = 4HW.A12(c4816Mc8.A04)) == null) {
                strA12 = "";
            }
        } else {
            strA12 = 4HW.A12(str);
        }
        if (strA12.length() > 0) {
            this.A02.A0A(strA12);
        }
        C5175MiF c5175MiF = this.A02.A04;
        C4802Mbt c4802Mbt = c5175MiF.A03.A03;
        L9P l9p = this.A00;
        MGT mgt = MGT.A0k;
        MGW mgw = MGW.A29;
        MGY mgy = c4802Mbt.A00;
        1Rt r11 = AbstractC5346Mmq.A0J(r35, 1Rt.A02, mgw);
        long jA09 = 2J6.A09();
        long jA0G = 2J6.A0G();
        return new C3490Ltu(null, 2QR.A04(Fv8.A0W(Fv6.A0Y(r11, 1S9.A06(jA0G), jA09), jA0G, 2J6.A0M()), C6609NOg.A01(this, 30)), l9p, null, MGY.A07, mgy, c4802Mbt.A01, c4802Mbt.A02, mgt, mgw, C6050Mzy.A0G, C6050Mzy.A0H, null, null, strA0I, strA12, null, null, null, null, 2, !c5175MiF.A0J);
    }
}
