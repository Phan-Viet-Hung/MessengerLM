package X;

/* JADX INFO: renamed from: X.M9u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4049M9u extends MA0 {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4049M9u) && csz.areEqual(this.A00, ((C4049M9u) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18k.A0x("VoiceCardPermissionSelected(selectedItem=", this.A00);
    }
}
