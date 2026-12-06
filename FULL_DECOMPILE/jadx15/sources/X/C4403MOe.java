package X;

import java.util.List;

/* JADX INFO: renamed from: X.MOe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4403MOe {
    public String A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4403MOe) {
                C4403MOe c4403MOe = (C4403MOe) obj;
                if (!csz.areEqual(this.A00, c4403MOe.A00) || !csz.areEqual(this.A01, c4403MOe.A01) || !csz.areEqual(this.A02, c4403MOe.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, ((18o.A03(this.A00) * 31) + 4HW.A07(this.A01)) * 31);
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A01;
        List list = this.A02;
        StringBuilder sbA0w = 001.A0w("MetaAiConversationStarter(category=", str);
        sbA0w.append(", categoryTitle=");
        sbA0w.append(str2);
        return 18n.A0U(list, ", suggestions=", sbA0w);
    }
}
