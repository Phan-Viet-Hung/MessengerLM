package X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQB {
    public M7D A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public List A08;
    public Function1 A09;
    public Function1 A0A;
    public boolean A0B;
    public boolean A0C;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQB) {
                MQB mqb = (MQB) obj;
                if (!csz.areEqual(this.A00, mqb.A00) || this.A01 != mqb.A01 || !csz.areEqual(this.A06, mqb.A06) || this.A0B != mqb.A0B || this.A0C != mqb.A0C || !csz.areEqual(this.A04, mqb.A04) || !csz.areEqual(this.A05, mqb.A05) || !csz.areEqual(this.A0A, mqb.A0A) || !csz.areEqual(this.A09, mqb.A09) || !csz.areEqual(this.A08, mqb.A08) || !csz.areEqual(this.A07, mqb.A07) || !csz.areEqual(this.A03, mqb.A03) || !csz.areEqual(this.A02, mqb.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, 002.A06(this.A03, 002.A05(this.A07, (002.A05(this.A09, 002.A05(this.A0A, 002.A06(this.A05, 002.A06(this.A04, 2n6.A03(this.A0C, 2n6.A03(this.A0B, 002.A06(this.A06, (18k.A07(this.A00) + 2375953 + this.A01.intValue()) * 31))))))) + 002.A04(this.A08)) * 31)));
    }

    public String toString() {
        M7D m7d = this.A00;
        Integer num = this.A01;
        String str = this.A06;
        boolean z = this.A0B;
        boolean z2 = this.A0C;
        String str2 = this.A04;
        String str3 = this.A05;
        Function1 function1 = this.A0A;
        Function1 function2 = this.A09;
        List list = this.A08;
        List list2 = this.A07;
        String str4 = this.A03;
        String str5 = this.A02;
        StringBuilder sbA0t = 001.A0t(m7d, "AiMediaParams(image=");
        sbA0t.append(", surface=");
        sbA0t.append(num != null ? "MSGR" : "null");
        AbstractC1604L6x.A1P(sbA0t, str);
        AbstractC1604L6x.A1V(sbA0t, z);
        sbA0t.append(", isGroup=");
        sbA0t.append(z2);
        AbstractC1604L6x.A1B(str2, str3, sbA0t);
        sbA0t.append(", onSendToChatTapped=");
        sbA0t.append(function1);
        sbA0t.append(", onDownloadImageTapped=");
        sbA0t.append(function2);
        sbA0t.append(", messagesList=");
        sbA0t.append(list);
        sbA0t.append(", allImages=");
        sbA0t.append(list2);
        sbA0t.append(", creationSessionId=");
        sbA0t.append(str4);
        return 4HX.A0l(", bottomSheetSessionId=", str5, sbA0t);
    }
}
