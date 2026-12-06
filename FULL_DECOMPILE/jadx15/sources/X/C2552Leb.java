package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Leb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2552Leb extends DataClassSuper implements Hpu {
    public Avf A00;
    public Long A01;
    public Long A02;
    public String A03;

    public Avf Aue() {
        return this.A00;
    }

    public /* synthetic */ int Csz() {
        return JcY.A00(this);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2552Leb) {
                C2552Leb c2552Leb = (C2552Leb) obj;
                if (!csz.areEqual(this.A02, c2552Leb.A02) || !csz.areEqual(this.A01, c2552Leb.A01) || this.A00 != c2552Leb.A00 || !csz.areEqual(this.A03, c2552Leb.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public /* bridge */ /* synthetic */ CharSequence getText() {
        return this.A03;
    }

    public int hashCode() {
        return 4HW.A08(this.A03, 002.A05(this.A00, ((002.A04(this.A02) * 31) + 18l.A04(this.A01)) * 31));
    }
}
