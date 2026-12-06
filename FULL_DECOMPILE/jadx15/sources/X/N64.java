package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N64 implements InterfaceC7007Nbc {
    public final Integer A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final List A04 = QJa.A00;

    public N64(Integer num, Integer num2, Integer num3, String str) {
        this.A03 = str;
        this.A00 = num;
        this.A02 = num2;
        this.A01 = num3;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "planner_step_snippet";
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
            if (obj instanceof N64) {
                N64 n64 = (N64) obj;
                if (!csz.areEqual(this.A03, n64.A03) || !csz.areEqual(this.A00, n64.A00) || !csz.areEqual(this.A02, n64.A02) || this.A01 != n64.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = ((((18o.A03(this.A03) * 31) + 002.A04(this.A00)) * 31) + 18l.A04(this.A02)) * 31;
        Integer num = this.A01;
        return iA03 + 4HX.A06(num, AbstractC4537MTo.A00(num));
    }

    public String toString() {
        String str = this.A03;
        Integer num = this.A00;
        Integer num2 = this.A02;
        Integer num3 = this.A01;
        StringBuilder sbA0w = 001.A0w("AiPlannerStepSnippetSectionContent(header=", str);
        sbA0w.append(", currentStep=");
        sbA0w.append(num);
        sbA0w.append(", totalSteps=");
        sbA0w.append(num2);
        sbA0w.append(", status=");
        return AbstractC1602L6v.A16(AbstractC4537MTo.A00(num3), sbA0w);
    }
}
