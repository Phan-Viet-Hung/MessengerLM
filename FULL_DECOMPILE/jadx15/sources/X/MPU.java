package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPU {
    public C4853Mck A00;
    public C4853Mck A01;
    public List A02;
    public List A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPU) {
                MPU mpu = (MPU) obj;
                if (!csz.areEqual(this.A01, mpu.A01) || !csz.areEqual(this.A04, mpu.A04) || !csz.areEqual(this.A02, mpu.A02) || !csz.areEqual(this.A00, mpu.A00) || !csz.areEqual(this.A03, mpu.A03) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A03, (002.A05(this.A02, 002.A05(this.A04, 18k.A07(this.A01))) + 002.A04(this.A00)) * 31);
    }

    public String toString() {
        C4853Mck c4853Mck = this.A01;
        List list = this.A04;
        List list2 = this.A02;
        C4853Mck c4853Mck2 = this.A00;
        List list3 = this.A03;
        StringBuilder sbA0t = 001.A0t(c4853Mck, "QuizQuestionModel(question=");
        sbA0t.append(", options=");
        sbA0t.append(list);
        sbA0t.append(", correctIndices=");
        sbA0t.append(list2);
        sbA0t.append(", explanation=");
        sbA0t.append(c4853Mck2);
        sbA0t.append(", hints=");
        sbA0t.append(list3);
        return 4HX.A0l(", concept=", (String) null, sbA0t);
    }
}
