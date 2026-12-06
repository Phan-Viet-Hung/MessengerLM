package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LcO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2457LcO extends DataClassSuper {
    public final String A00;
    public final String A01;

    public C2457LcO(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2457LcO) {
                C2457LcO c2457LcO = (C2457LcO) obj;
                if (!csz.areEqual(this.A00, c2457LcO.A00) || !csz.areEqual(this.A01, c2457LcO.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A0A(this.A00));
    }
}
