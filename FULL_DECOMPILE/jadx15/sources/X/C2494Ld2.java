package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ld2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2494Ld2 extends DataClassSuper {
    public List A01 = QJa.A00;
    public String A00 = null;

    public C2494Ld2() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2494Ld2) {
                C2494Ld2 c2494Ld2 = (C2494Ld2) obj;
                if (!csz.areEqual(this.A01, c2494Ld2.A01) || !csz.areEqual(this.A00, c2494Ld2.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + 18o.A03(this.A00);
    }

    public String toString() {
        return 4HX.A0l(", selectedActivityId=", this.A00, 001.A0t(this.A01, "StatusActivityPickerUiModel(activities="));
    }
}
