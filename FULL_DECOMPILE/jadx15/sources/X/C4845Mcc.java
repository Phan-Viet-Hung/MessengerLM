package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mcc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4845Mcc {
    public long A00;
    public long A01;
    public MCH A02;
    public C4410MOl A03;
    public MDP A04;
    public Integer A05;
    public Long A06;
    public Long A07;
    public Long A08;
    public Long A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public List A0I;
    public List A0J;
    public boolean A0K;
    public boolean A0L;

    public static /* synthetic */ C4845Mcc A00(C4410MOl c4410MOl, C4845Mcc c4845Mcc, MDP mdp, Long l, int i, boolean z) {
        MDP mdp2 = mdp;
        Long l2 = l;
        String str = c4845Mcc.A0E;
        String str2 = c4845Mcc.A0H;
        String str3 = c4845Mcc.A0C;
        String str4 = c4845Mcc.A0F;
        long j = c4845Mcc.A00;
        String str5 = c4845Mcc.A0A;
        Long l3 = c4845Mcc.A09;
        Integer num = c4845Mcc.A05;
        String str6 = c4845Mcc.A0B;
        boolean z2 = c4845Mcc.A0K;
        String str7 = c4845Mcc.A0G;
        List list = c4845Mcc.A0I;
        List list2 = c4845Mcc.A0J;
        MCH mch = c4845Mcc.A02;
        Long l4 = c4845Mcc.A08;
        Long l5 = c4845Mcc.A06;
        String str8 = c4845Mcc.A0D;
        long j2 = c4845Mcc.A01;
        if ((i & 262144) != 0) {
            c4410MOl = c4845Mcc.A03;
        }
        if ((i & 524288) != 0) {
            mdp2 = c4845Mcc.A04;
        }
        if ((i & 1048576) != 0) {
            l2 = c4845Mcc.A07;
        }
        18m.A1A(str, str2, str3);
        Dhi.A1A(list, list2);
        csz.A0q(mch, 13);
        csz.A0q(mdp2, 19);
        C4845Mcc c4845Mcc2 = new C4845Mcc();
        c4845Mcc2.A0E = str;
        c4845Mcc2.A0H = str2;
        c4845Mcc2.A0C = str3;
        c4845Mcc2.A0F = str4;
        c4845Mcc2.A00 = j;
        c4845Mcc2.A0A = str5;
        c4845Mcc2.A09 = l3;
        c4845Mcc2.A05 = num;
        c4845Mcc2.A0B = str6;
        c4845Mcc2.A0K = z2;
        c4845Mcc2.A0G = str7;
        c4845Mcc2.A0I = list;
        c4845Mcc2.A0J = list2;
        c4845Mcc2.A02 = mch;
        c4845Mcc2.A08 = l4;
        c4845Mcc2.A06 = l5;
        c4845Mcc2.A0D = str8;
        c4845Mcc2.A01 = j2;
        c4845Mcc2.A03 = c4410MOl;
        c4845Mcc2.A04 = mdp2;
        c4845Mcc2.A07 = l2;
        c4845Mcc2.A0L = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4845Mcc2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4845Mcc) {
                C4845Mcc c4845Mcc = (C4845Mcc) obj;
                if (!csz.areEqual(this.A0E, c4845Mcc.A0E) || !csz.areEqual(this.A0H, c4845Mcc.A0H) || !csz.areEqual(this.A0C, c4845Mcc.A0C) || !csz.areEqual(this.A0F, c4845Mcc.A0F) || this.A00 != c4845Mcc.A00 || !csz.areEqual(this.A0A, c4845Mcc.A0A) || !csz.areEqual(this.A09, c4845Mcc.A09) || !csz.areEqual(this.A05, c4845Mcc.A05) || !csz.areEqual(this.A0B, c4845Mcc.A0B) || this.A0K != c4845Mcc.A0K || !csz.areEqual(this.A0G, c4845Mcc.A0G) || !csz.areEqual(this.A0I, c4845Mcc.A0I) || !csz.areEqual(this.A0J, c4845Mcc.A0J) || this.A02 != c4845Mcc.A02 || !csz.areEqual(this.A08, c4845Mcc.A08) || !csz.areEqual(this.A06, c4845Mcc.A06) || !csz.areEqual(this.A0D, c4845Mcc.A0D) || this.A01 != c4845Mcc.A01 || !csz.areEqual(this.A03, c4845Mcc.A03) || this.A04 != c4845Mcc.A04 || !csz.areEqual(this.A07, c4845Mcc.A07) || this.A0L != c4845Mcc.A0L) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0L, (002.A05(this.A04, (002.A02(this.A01, (((((002.A05(this.A02, 002.A05(this.A0J, 002.A05(this.A0I, (2n6.A03(this.A0K, (((((((002.A02(this.A00, (002.A06(this.A0C, 002.A06(this.A0H, 18k.A0A(this.A0E))) + 18o.A03(this.A0F)) * 31) + 18o.A03(this.A0A)) * 31) + 002.A04(this.A09)) * 31) + 002.A04(this.A05)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A0G)) * 31))) + 002.A04(this.A08)) * 31) + 002.A04(this.A06)) * 31) + 18o.A03(this.A0D)) * 31) + 002.A04(this.A03)) * 31) + 18l.A04(this.A07)) * 31);
    }

    public String toString() {
        String str = this.A0E;
        String str2 = this.A0H;
        String str3 = this.A0C;
        String str4 = this.A0F;
        long j = this.A00;
        String str5 = this.A0A;
        Long l = this.A09;
        Integer num = this.A05;
        String str6 = this.A0B;
        boolean z = this.A0K;
        String str7 = this.A0G;
        List list = this.A0I;
        List list2 = this.A0J;
        MCH mch = this.A02;
        Long l2 = this.A08;
        Long l3 = this.A06;
        String str8 = this.A0D;
        long j2 = this.A01;
        C4410MOl c4410MOl = this.A03;
        MDP mdp = this.A04;
        Long l4 = this.A07;
        boolean z2 = this.A0L;
        StringBuilder sbA0v = 001.A0v("ArenaSheetMarket(id=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        AbstractC1604L6x.A14(", description=", str3, str4, sbA0v);
        sbA0v.append(", endTimeSeconds=");
        sbA0v.append(j);
        sbA0v.append(", categoryIconUrl=");
        sbA0v.append(str5);
        sbA0v.append(", totalVolume=");
        sbA0v.append(l);
        sbA0v.append(", picksCount=");
        sbA0v.append(num);
        sbA0v.append(", categoryPath=");
        sbA0v.append(str6);
        sbA0v.append(", isClosed=");
        sbA0v.append(z);
        sbA0v.append(", resolutionNote=");
        sbA0v.append(str7);
        sbA0v.append(", outcomes=");
        sbA0v.append(list);
        sbA0v.append(", takes=");
        sbA0v.append(list2);
        sbA0v.append(", status=");
        sbA0v.append(mch);
        sbA0v.append(", startTimeSeconds=");
        sbA0v.append(l2);
        sbA0v.append(", closeTimeSeconds=");
        sbA0v.append(l3);
        sbA0v.append(", externalProvider=");
        sbA0v.append(str8);
        sbA0v.append(", historyObservedAtSeconds=");
        sbA0v.append(j2);
        sbA0v.append(", priceHistory=");
        sbA0v.append(c4410MOl);
        sbA0v.append(", selectedHistoryRange=");
        sbA0v.append(mdp);
        sbA0v.append(", historySpanSeconds=");
        sbA0v.append(l4);
        return 7Bt.A0w(", isHistoryLoading=", sbA0v, z2);
    }
}
