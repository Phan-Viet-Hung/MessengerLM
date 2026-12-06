package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Lbu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2433Lbu extends DataClassSuper {
    public ThreadKey A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2433Lbu) {
                C2433Lbu c2433Lbu = (C2433Lbu) obj;
                if (!csz.areEqual(this.A02, c2433Lbu.A02) || !csz.areEqual(this.A00, c2433Lbu.A00) || !csz.areEqual(this.A04, c2433Lbu.A04) || !csz.areEqual(this.A03, c2433Lbu.A03) || !csz.areEqual(this.A01, c2433Lbu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A03, 002.A06(this.A04, 002.A05(this.A00, 18k.A0A(this.A02)))) + 002.A04(this.A01);
    }
}
