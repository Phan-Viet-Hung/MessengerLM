package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2I implements NRK {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N2I) && csz.areEqual(this.A00, ((N2I) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18k.A0x("EditSuggestionButtonClicked(suggestionPrompt=", this.A00);
    }
}
