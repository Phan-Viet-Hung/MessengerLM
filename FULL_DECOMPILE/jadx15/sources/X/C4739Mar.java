package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4739Mar {
    public List A00 = QJa.A00;

    public C4739Mar() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4739Mar) && csz.areEqual(this.A00, ((C4739Mar) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("WriteWithAIFetchPromptSuggestionsResponse(result=", this.A00);
    }
}
