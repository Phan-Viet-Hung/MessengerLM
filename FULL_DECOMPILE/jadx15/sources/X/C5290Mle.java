package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mle, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5290Mle {
    public int A00;
    public MDR A01;
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public boolean A06;

    public C5290Mle() {
        MDR mdr = MDR.DAILY;
        this.A05 = "";
        this.A04 = "📣";
        this.A01 = mdr;
        this.A02 = null;
        this.A03 = null;
        this.A06 = false;
        this.A00 = 2132039769;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C5290Mle A00(MDR mdr, Long l, Long l2, String str, String str2, int i, boolean z) {
        18m.A1A(str, str2, mdr);
        C5290Mle c5290Mle = new C5290Mle();
        c5290Mle.A05 = str;
        c5290Mle.A04 = str2;
        c5290Mle.A01 = mdr;
        c5290Mle.A02 = l;
        c5290Mle.A03 = l2;
        c5290Mle.A06 = z;
        c5290Mle.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5290Mle;
    }

    public static String A01(LDC ldc) {
        return ((C5290Mle) ldc.A06.getValue()).A01.name();
    }

    public static boolean A02(C5290Mle c5290Mle, Object obj, Yoq yoq) {
        return yoq.AYl(obj, A00(c5290Mle.A01, c5290Mle.A02, c5290Mle.A03, c5290Mle.A05, c5290Mle.A04, c5290Mle.A00, false));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5290Mle) {
                C5290Mle c5290Mle = (C5290Mle) obj;
                if (!csz.areEqual(this.A05, c5290Mle.A05) || !csz.areEqual(this.A04, c5290Mle.A04) || this.A01 != c5290Mle.A01 || !csz.areEqual(this.A02, c5290Mle.A02) || !csz.areEqual(this.A03, c5290Mle.A03) || this.A06 != c5290Mle.A06 || this.A00 != c5290Mle.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A06, (((002.A05(this.A01, 002.A06(this.A04, 18k.A0A(this.A05))) + 002.A04(this.A02)) * 31) + 18l.A04(this.A03)) * 31) + this.A00;
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A04;
        MDR mdr = this.A01;
        Long l = this.A02;
        Long l2 = this.A03;
        boolean z = this.A06;
        int i = this.A00;
        StringBuilder sbA0w = 001.A0w("EditTopicUiState(topicName=", str);
        sbA0w.append(", selectedEmoji=");
        sbA0w.append(str2);
        sbA0w.append(", cadence=");
        sbA0w.append(mdr);
        sbA0w.append(", deliveryTime=");
        sbA0w.append(l);
        sbA0w.append(", startDateTime=");
        sbA0w.append(l2);
        sbA0w.append(", isSaving=");
        sbA0w.append(z);
        return AbstractC1604L6x.A0j(", loadingMessageRes=", sbA0w, i);
    }
}
