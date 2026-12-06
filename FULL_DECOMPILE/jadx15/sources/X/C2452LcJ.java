package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.gadget.data.model.PetAction;

/* JADX INFO: renamed from: X.LcJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2452LcJ extends DataClassSuper {
    public int A00;
    public PetAction A01;
    public Integer A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2452LcJ) {
                C2452LcJ c2452LcJ = (C2452LcJ) obj;
                if (this.A01 != c2452LcJ.A01 || this.A00 != c2452LcJ.A00 || this.A03 != c2452LcJ.A03 || !csz.areEqual(this.A02, c2452LcJ.A02) || this.A04 != c2452LcJ.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, (2n6.A03(this.A03, (18k.A07(this.A01) + this.A00) * 31) + 002.A04(this.A02)) * 31);
    }

    public String toString() {
        PetAction petAction = this.A01;
        int i = this.A00;
        boolean z = this.A03;
        Integer num = this.A02;
        boolean z2 = this.A04;
        StringBuilder sbA0t = 001.A0t(petAction, "GadgetPetCareActionState(action=");
        sbA0t.append(", meterValue=");
        sbA0t.append(i);
        sbA0t.append(", isEnabled=");
        sbA0t.append(z);
        sbA0t.append(", blockedLabelRes=");
        sbA0t.append(num);
        return 7Bt.A0w(", showsCheckmark=", sbA0t, z2);
    }
}
