package X;

import java.util.List;

/* JADX INFO: renamed from: X.MbW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4779MbW {
    public final String A00;
    public final String A01;
    public final List A02;

    public C4779MbW(String str, List list, String str2) {
        csz.A0n(str);
        csz.A0o(list);
        this.A01 = str;
        this.A02 = list;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4779MbW) {
                C4779MbW c4779MbW = (C4779MbW) obj;
                if (!this.A01.equals(c4779MbW.A01) || !this.A02.equals(c4779MbW.A02) || !csz.areEqual(this.A00, c4779MbW.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A02, 18k.A0A(this.A01)) + 18o.A03(this.A00);
    }

    public String toString() {
        String str = this.A01;
        List list = this.A02;
        String str2 = this.A00;
        StringBuilder sbA0w = 001.A0w("ImaginePresetsIntentsResult(prompt=", str);
        sbA0w.append(", attachments=");
        sbA0w.append(list);
        return 4HX.A0l(", presetId=", str2, sbA0w);
    }
}
