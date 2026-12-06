package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.gadget.data.model.PetAction;

/* JADX INFO: renamed from: X.LcH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2450LcH extends DataClassSuper {
    public PetAction A00;
    public Integer A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2450LcH) {
                C2450LcH c2450LcH = (C2450LcH) obj;
                if (this.A00 != c2450LcH.A00 || !csz.areEqual(this.A02, c2450LcH.A02) || this.A03 != c2450LcH.A03 || !csz.areEqual(this.A01, c2450LcH.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A03, 002.A06(this.A02, 18k.A07(this.A00))) + 002.A04(this.A01);
    }

    public String toString() {
        PetAction petAction = this.A00;
        String str = this.A02;
        boolean z = this.A03;
        Integer num = this.A01;
        StringBuilder sbA0t = 001.A0t(petAction, "GadgetPetQuickMenuModel(careAction=");
        sbA0t.append(", petName=");
        sbA0t.append(str);
        sbA0t.append(", isCareEnabled=");
        sbA0t.append(z);
        return 18n.A0U(num, ", careBlockedLabelRes=", sbA0t);
    }
}
