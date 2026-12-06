package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6179N5j implements InterfaceC7007Nbc {
    public Long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return this.A01;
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
            if (obj instanceof C6179N5j) {
                C6179N5j c6179N5j = (C6179N5j) obj;
                if (!csz.areEqual(this.A05, c6179N5j.A05) || !csz.areEqual(this.A06, c6179N5j.A06) || !csz.areEqual(this.A04, c6179N5j.A04) || !csz.areEqual(this.A02, c6179N5j.A02) || !csz.areEqual(this.A03, c6179N5j.A03) || !csz.areEqual(this.A00, c6179N5j.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((18k.A0A(this.A05) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A06;
        String str3 = this.A04;
        String str4 = this.A02;
        String str5 = this.A03;
        Long l = this.A00;
        StringBuilder sbA0v = 001.A0v("ScheduledTaskSectionContent(taskId=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        AbstractC1604L6x.A13(", subtitle=", str3, str4, sbA0v);
        sbA0v.append(", status=");
        sbA0v.append(str5);
        return 18n.A0U(l, ", version=", sbA0v);
    }
}
