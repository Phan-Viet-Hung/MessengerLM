package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6174N5e implements InterfaceC7007Nbc {
    public String A00;
    public List A01;
    public List A02;
    public List A03;
    public List A04;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "calendar_widget";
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
            if (obj instanceof C6174N5e) {
                C6174N5e c6174N5e = (C6174N5e) obj;
                if (!csz.areEqual(this.A00, c6174N5e.A00) || !csz.areEqual(this.A02, c6174N5e.A02) || !csz.areEqual(this.A04, c6174N5e.A04) || !csz.areEqual(this.A01, c6174N5e.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 002.A05(this.A04, 002.A05(this.A02, 18k.A0A(this.A00))));
    }

    public String toString() {
        String str = this.A00;
        List list = this.A02;
        List list2 = this.A04;
        List list3 = this.A01;
        StringBuilder sbA0w = 001.A0w("CalendarWidgetSectionContent(headerTitle=", str);
        sbA0w.append(", headerImageUris=");
        sbA0w.append(list);
        sbA0w.append(", sections=");
        sbA0w.append(list2);
        return 18n.A0U(list3, ", ctas=", sbA0w);
    }
}
