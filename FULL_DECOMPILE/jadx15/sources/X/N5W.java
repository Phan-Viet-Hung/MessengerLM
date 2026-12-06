package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5W implements InterfaceC7007Nbc {
    public String A00;
    public String A01;
    public List A02;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "quiz";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        List<MPU> list = this.A02;
        ArrayList arrayListA0z = 001.A0z();
        for (MPU mpu : list) {
            List listA00 = mpu.A01.A00();
            List list2 = mpu.A04;
            ArrayList arrayListA0z2 = 001.A0z();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                QJc.A1p(((C4853Mck) it.next()).A00(), arrayListA0z2);
            }
            ArrayList arrayListA1D = QJb.A1D(arrayListA0z2, listA00);
            C4853Mck c4853Mck = mpu.A00;
            ArrayList arrayListA1D2 = QJb.A1D(c4853Mck != null ? c4853Mck.A00() : QJa.A00, arrayListA1D);
            List list3 = mpu.A03;
            ArrayList arrayListA0z3 = 001.A0z();
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                QJc.A1p(((C4853Mck) it2.next()).A00(), arrayListA0z3);
            }
            QJc.A1p(QJb.A1D(arrayListA0z3, arrayListA1D2), arrayListA0z);
        }
        if (!(arrayListA0z instanceof Collection) || !arrayListA0z.isEmpty()) {
            Iterator it3 = arrayListA0z.iterator();
            while (it3.hasNext()) {
                if (C5240MkM.A01(it3)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N5W) {
                N5W n5w = (N5W) obj;
                if (!csz.areEqual(this.A01, n5w.A01) || !csz.areEqual(this.A00, n5w.A00) || !csz.areEqual(this.A02, n5w.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, ((18o.A03(this.A01) * 31) + 4HW.A07(this.A00)) * 31);
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A00;
        List list = this.A02;
        StringBuilder sbA0w = 001.A0w("QuizSectionContent(title=", str);
        sbA0w.append(", subject=");
        sbA0w.append(str2);
        return 18n.A0U(list, ", questions=", sbA0w);
    }
}
