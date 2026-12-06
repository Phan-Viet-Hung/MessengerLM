package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6192N5w implements InterfaceC7007Nbc {
    public final String A00;
    public final List A01;
    public final List A02 = QJa.A00;

    public C6192N5w(String str, List list) {
        this.A00 = str;
        this.A01 = list;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "planner";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6192N5w) {
                C6192N5w c6192N5w = (C6192N5w) obj;
                if (!this.A00.equals(c6192N5w.A00) || !csz.areEqual(this.A01, c6192N5w.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", steps=", 001.A0w("AiPlannerSectionContent(responseId=", this.A00));
    }
}
