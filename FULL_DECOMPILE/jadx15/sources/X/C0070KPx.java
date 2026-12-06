package X;

import android.view.View;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.KPx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0070KPx implements InterfaceC0805Kpv {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ RankingLoggingItem A03;
    public final /* synthetic */ InterfaceC0796Kpl A04;
    public final /* synthetic */ DataSourceIdentifier A05;
    public final /* synthetic */ OeZ A06;
    public final /* synthetic */ NgE A07;
    public final /* synthetic */ User A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;

    public C0070KPx(RankingLoggingItem rankingLoggingItem, InterfaceC0796Kpl interfaceC0796Kpl, DataSourceIdentifier dataSourceIdentifier, OeZ oeZ, NgE ngE, User user, String str, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A0D = z;
        this.A04 = interfaceC0796Kpl;
        this.A09 = str;
        this.A0C = z2;
        this.A0A = z3;
        this.A0B = z4;
        this.A08 = user;
        this.A00 = i;
        this.A01 = i2;
        this.A06 = oeZ;
        this.A07 = ngE;
        this.A02 = i3;
        this.A05 = dataSourceIdentifier;
        this.A03 = rankingLoggingItem;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        Integer num;
        if (this.A0D) {
            this.A04.Egb(this.A09, this.A0C);
            return;
        }
        if (!this.A0A && !this.A0B) {
            InterfaceC0796Kpl interfaceC0796Kpl = this.A04;
            User user = this.A08;
            int i = this.A00;
            int i2 = this.A01;
            interfaceC0796Kpl.EkT(this.A03, this.A05, this.A06, this.A07, user, i, i2, this.A02);
            return;
        }
        InterfaceC0796Kpl interfaceC0796Kpl2 = this.A04;
        String str = this.A09;
        User user2 = this.A08;
        String str2 = user2.A18;
        if (user2.A03) {
            num = 0Rv.A0C;
        } else if (user2.A0A()) {
            num = 0Rv.A01;
        } else {
            num = !user2.A09() ? 0Rv.A0N : 0Rv.A00;
        }
        interfaceC0796Kpl2.EZO(str, num, str2);
    }
}
