package X;

/* JADX INFO: renamed from: X.MMn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4361MMn {
    public AbstractC4252MIb A00;

    public boolean equals(Object obj) {
        return (obj instanceof C4361MMn) && csz.areEqual(this.A00, ((C4361MMn) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("CdsSectionContentStyle(config=", this.A00);
    }
}
