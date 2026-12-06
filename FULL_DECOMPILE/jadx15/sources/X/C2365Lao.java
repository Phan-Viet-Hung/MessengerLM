package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2365Lao extends DataClassSuper {
    public CharSequence A00;
    public CharSequence A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2365Lao) {
                C2365Lao c2365Lao = (C2365Lao) obj;
                if (!csz.areEqual(this.A01, c2365Lao.A01) || !csz.areEqual(this.A00, c2365Lao.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A07(this.A01));
    }
}
