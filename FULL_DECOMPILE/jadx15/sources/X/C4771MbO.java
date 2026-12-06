package X;

/* JADX INFO: renamed from: X.MbO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4771MbO {
    public final String A00;
    public final String A01;
    public final fum A02;

    public C4771MbO(String str, String str2, fum fumVar) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = fumVar;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4771MbO) {
                C4771MbO c4771MbO = (C4771MbO) obj;
                if (!this.A01.equals(c4771MbO.A01) || !this.A00.equals(c4771MbO.A00) || !this.A02.equals(c4771MbO.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A06(this.A00, 18k.A0A(this.A01)));
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A00;
        fum fumVar = this.A02;
        StringBuilder sbA0w = 001.A0w("ReservedUniformDeclaration(name=", str);
        sbA0w.append(", declaration=");
        sbA0w.append(str2);
        return 18n.A0U(fumVar, ", shouldEmit=", sbA0w);
    }
}
