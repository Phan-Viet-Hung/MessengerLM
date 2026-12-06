package X;

import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M94 extends AbstractC6053N0b {
    public InterfaceC6707NSb A00;
    public ContextualTaskParams A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M94) {
                M94 m94 = (M94) obj;
                if (!csz.areEqual(this.A00, m94.A00) || !csz.areEqual(this.A01, m94.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", params=", 001.A0t(this.A00, "MessagingResponseConsumptionCardArgs(foaUserSession="));
    }
}
