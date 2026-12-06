package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LcD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2446LcD extends DataClassSuper {
    public Integer A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2446LcD) {
                C2446LcD c2446LcD = (C2446LcD) obj;
                if (!csz.A11() || !csz.areEqual(this.A01, c2446LcD.A01) || !csz.areEqual(this.A00, c2446LcD.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + 18l.A04(this.A00);
    }

    public String toString() {
        List list = this.A01;
        Integer num = this.A00;
        StringBuilder sbA0w = 001.A0w("MetaAISidechatNullStateData(header=", (String) null);
        sbA0w.append(", summary=");
        sbA0w.append((String) null);
        sbA0w.append(", suggestedPrompts=");
        sbA0w.append(list);
        return 18n.A0U(num, ", error=", sbA0w);
    }
}
