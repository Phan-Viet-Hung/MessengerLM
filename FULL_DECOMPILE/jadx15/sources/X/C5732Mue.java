package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.List;

/* JADX INFO: renamed from: X.Mue, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5732Mue implements 75R {
    public final /* synthetic */ int A00;
    public final /* synthetic */ CallerContext A01;
    public final /* synthetic */ C5172MiB A02;
    public final /* synthetic */ MQS A03;
    public final /* synthetic */ RrW A04;
    public final /* synthetic */ 1PS A05;
    public final /* synthetic */ 1Pz A06;
    public final /* synthetic */ 5nu A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ List A0A;
    public final /* synthetic */ List A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;

    public C5732Mue(CallerContext callerContext, C5172MiB c5172MiB, MQS mqs, RrW rrW, 1PS r5, 1Pz r6, 5nu r7, String str, String str2, List list, List list2, int i, boolean z, boolean z2) {
        this.A07 = r7;
        this.A03 = mqs;
        this.A0D = z;
        this.A0A = list;
        this.A01 = callerContext;
        this.A02 = c5172MiB;
        this.A05 = r5;
        this.A0C = z2;
        this.A00 = i;
        this.A08 = str;
        this.A0B = list2;
        this.A09 = str2;
        this.A04 = rrW;
        this.A06 = r6;
    }

    public final 3DI AeA(2Ae r8) {
        csz.A0q(r8, 0);
        C3816LzD c3816LzD = new C3816LzD();
        c3816LzD.A09 = this.A07;
        c3816LzD.A03 = this.A03;
        c3816LzD.A0D = this.A0D;
        c3816LzD.A0B = this.A0A;
        c3816LzD.A01 = this.A01;
        c3816LzD.A02 = this.A02;
        1PS r6 = this.A05;
        c3816LzD.A06 = r6.A0B(C3763LyM.class, "FDSMultiSelectPatternRootComponent", 1005540015);
        c3816LzD.A05 = r6.A0B(C3763LyM.class, "FDSMultiSelectPatternRootComponent", -734744813);
        c3816LzD.A0C = this.A0C;
        c3816LzD.A00 = this.A00;
        c3816LzD.A0A = this.A08;
        List list = this.A0B;
        String str = this.A09;
        C3763LyM.A05(str, list);
        c3816LzD.A04 = this.A04;
        c3816LzD.A07 = r6.A0C(C3763LyM.class, "FDSMultiSelectPatternRootComponent", new Object[]{str, list}, 609316320);
        c3816LzD.A08 = this.A06;
        return c3816LzD;
    }
}
