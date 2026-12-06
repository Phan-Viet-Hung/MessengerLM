package X;

import java.util.List;

/* JADX INFO: renamed from: X.MOr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4416MOr {
    public Integer A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4416MOr) {
                C4416MOr c4416MOr = (C4416MOr) obj;
                if (!csz.areEqual(this.A01, c4416MOr.A01) || !csz.areEqual(this.A02, c4416MOr.A02) || this.A00 != c4416MOr.A00 || !csz.areEqual(this.A03, c4416MOr.A03) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((002.A06(this.A02, 18k.A0A(this.A01)) + 87020 + this.A00.intValue()) * 31) + 002.A04(this.A03)) * 31;
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A02;
        Integer num = this.A00;
        List list = this.A03;
        StringBuilder sbA0w = 001.A0w("MetaAIArtifactParams(creationSessionId=", str);
        sbA0w.append(", fragmentSessionId=");
        sbA0w.append(str2);
        sbA0w.append(", entryPoint=");
        sbA0w.append(num != null ? "XMA" : "null");
        sbA0w.append(", artifactSections=");
        sbA0w.append(list);
        return 4HX.A0l(", metaAiThreadId=", (String) null, sbA0w);
    }
}
