package X;

import com.meta.metaai.psi.model.MetaAIPsiConversationModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7J extends MJ6 {
    public MetaAIPsiConversationModel A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7J) {
                M7J m7j = (M7J) obj;
                if (!csz.areEqual(this.A01, m7j.A01) || !csz.areEqual(this.A00, m7j.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A0A(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", conversation=", 001.A0w("OpenThreadViewUiEffect(userPrompt=", this.A01));
    }
}
