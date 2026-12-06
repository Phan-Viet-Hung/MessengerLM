package X;

import java.util.List;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MkX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5247MkX {
    public MDR A00;
    public C5132MhW A01;
    public MPC A02;
    public Long A03;
    public String A04;
    public List A05;
    public List A06;
    public Set A07;
    public Set A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public C5247MkX() {
        QJa qJa = QJa.A00;
        QJZ qjz = QJZ.A00;
        MDR mdr = MDR.DAILY;
        C5132MhW c5132MhW = new C5132MhW(mdr, null, null, qjz);
        this.A05 = qJa;
        this.A07 = qjz;
        this.A00 = mdr;
        this.A08 = qjz;
        this.A03 = null;
        this.A04 = "";
        this.A0A = false;
        this.A0C = false;
        this.A0B = false;
        this.A0D = false;
        this.A0G = false;
        this.A0H = false;
        this.A06 = qJa;
        this.A02 = null;
        this.A01 = c5132MhW;
        this.A0F = false;
        this.A0E = false;
        this.A09 = false;
        this.A0I = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ C5247MkX A00(C5247MkX c5247MkX, List list, List list2, Set set, int i, boolean z, boolean z2, boolean z3) {
        List list3 = list;
        List list4 = list2;
        Set set2 = set;
        boolean z4 = z;
        boolean z5 = z2;
        boolean z6 = z3;
        if ((i & 1) != 0) {
            list3 = c5247MkX.A05;
        }
        if ((i & 2) != 0) {
            set2 = c5247MkX.A07;
        }
        MDR mdr = c5247MkX.A00;
        Set set3 = c5247MkX.A08;
        Long l = c5247MkX.A03;
        String str = c5247MkX.A04;
        if ((i & 64) != 0) {
            z4 = c5247MkX.A0A;
        }
        if ((i & 128) != 0) {
            z5 = c5247MkX.A0C;
        }
        if ((i & 256) != 0) {
            z6 = c5247MkX.A0B;
        }
        boolean z7 = c5247MkX.A0D;
        boolean z8 = c5247MkX.A0G;
        boolean z9 = c5247MkX.A0H;
        if ((i & 4096) != 0) {
            list4 = c5247MkX.A06;
        }
        MPC mpc = c5247MkX.A02;
        C5132MhW c5132MhW = c5247MkX.A01;
        boolean z10 = c5247MkX.A0F;
        boolean z11 = c5247MkX.A0E;
        boolean z12 = c5247MkX.A09;
        boolean z13 = c5247MkX.A0I;
        18n.A1B(list3, set2, mdr, set3);
        csz.A0i(str);
        AbstractC1602L6v.A1N(list4, 12, c5132MhW);
        C5247MkX c5247MkX2 = new C5247MkX();
        c5247MkX2.A05 = list3;
        c5247MkX2.A07 = set2;
        c5247MkX2.A00 = mdr;
        c5247MkX2.A08 = set3;
        c5247MkX2.A03 = l;
        c5247MkX2.A04 = str;
        c5247MkX2.A0A = z4;
        c5247MkX2.A0C = z5;
        c5247MkX2.A0B = z6;
        c5247MkX2.A0D = z7;
        c5247MkX2.A0G = z8;
        c5247MkX2.A0H = z9;
        c5247MkX2.A06 = list4;
        c5247MkX2.A02 = mpc;
        c5247MkX2.A01 = c5132MhW;
        c5247MkX2.A0F = z10;
        c5247MkX2.A0E = z11;
        c5247MkX2.A09 = z12;
        c5247MkX2.A0I = z13;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5247MkX2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5247MkX) {
                C5247MkX c5247MkX = (C5247MkX) obj;
                if (!csz.areEqual(this.A05, c5247MkX.A05) || !csz.areEqual(this.A07, c5247MkX.A07) || this.A00 != c5247MkX.A00 || !csz.areEqual(this.A08, c5247MkX.A08) || !csz.areEqual(this.A03, c5247MkX.A03) || !csz.areEqual(this.A04, c5247MkX.A04) || this.A0A != c5247MkX.A0A || this.A0C != c5247MkX.A0C || this.A0B != c5247MkX.A0B || this.A0D != c5247MkX.A0D || this.A0G != c5247MkX.A0G || this.A0H != c5247MkX.A0H || !csz.areEqual(this.A06, c5247MkX.A06) || !csz.areEqual(this.A02, c5247MkX.A02) || !csz.areEqual(this.A01, c5247MkX.A01) || this.A0F != c5247MkX.A0F || this.A0E != c5247MkX.A0E || this.A09 != c5247MkX.A09 || this.A0I != c5247MkX.A0I) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0I, 2n6.A03(this.A09, 2n6.A03(this.A0E, 2n6.A03(this.A0F, 002.A05(this.A01, (002.A05(this.A06, 2n6.A03(this.A0H, 2n6.A03(this.A0G, 2n6.A03(this.A0D, 2n6.A03(this.A0B, 2n6.A03(this.A0C, 2n6.A03(this.A0A, 002.A06(this.A04, (002.A05(this.A08, 002.A05(this.A00, 002.A05(this.A07, 18k.A07(this.A05)))) + 002.A04(this.A03)) * 31)))))))) + 18l.A04(this.A02)) * 31)))));
    }

    public String toString() {
        List list = this.A05;
        Set set = this.A07;
        MDR mdr = this.A00;
        Set set2 = this.A08;
        Long l = this.A03;
        String str = this.A04;
        boolean z = this.A0A;
        boolean z2 = this.A0C;
        boolean z3 = this.A0B;
        boolean z4 = this.A0D;
        boolean z5 = this.A0G;
        boolean z6 = this.A0H;
        List list2 = this.A06;
        MPC mpc = this.A02;
        C5132MhW c5132MhW = this.A01;
        boolean z7 = this.A0F;
        boolean z8 = this.A0E;
        boolean z9 = this.A09;
        boolean z10 = this.A0I;
        StringBuilder sbA0t = 001.A0t(list, "TopicSubscriptionsUiState(availableTopics=");
        sbA0t.append(", selectedTopicIds=");
        sbA0t.append(set);
        sbA0t.append(", cadence=");
        sbA0t.append(mdr);
        sbA0t.append(", selectedWeekdays=");
        sbA0t.append(set2);
        sbA0t.append(", deliveryTime=");
        sbA0t.append(l);
        sbA0t.append(", customTopicText=");
        sbA0t.append(str);
        sbA0t.append(", isLoading=");
        sbA0t.append(z);
        sbA0t.append(", isLoadingTrending=");
        sbA0t.append(z2);
        sbA0t.append(", isLoadingInferred=");
        sbA0t.append(z3);
        sbA0t.append(", isSaving=");
        sbA0t.append(z4);
        sbA0t.append(", showAddTopicDialog=");
        sbA0t.append(z5);
        sbA0t.append(", showCadenceDialog=");
        sbA0t.append(z6);
        sbA0t.append(", existingSubscriptions=");
        sbA0t.append(list2);
        sbA0t.append(", editingSubscription=");
        sbA0t.append(mpc);
        sbA0t.append(", editingSchedule=");
        sbA0t.append(c5132MhW);
        sbA0t.append(", isUpdatingSubscription=");
        sbA0t.append(z7);
        sbA0t.append(", isUnsubscribing=");
        sbA0t.append(z8);
        sbA0t.append(", isDigestExpanded=");
        sbA0t.append(z9);
        return 7Bt.A0w(", showSelectTopics=", sbA0t, z10);
    }
}
