package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Lof, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3165Lof extends 1NX {
    public int A00;
    public int A01;
    public 1PX A02;
    public H2J A03;
    public 9B0 A04;
    public MigColorScheme A05;
    public List A06;
    public List A07;
    public List A08;
    public Function0 A09;
    public Function1 A0A;
    public fum A0B;
    public Function3 A0C;
    public 1X4 A0D;

    public 1Jx render(2Gk r18) {
        csz.A0q(r18, 0);
        List list = this.A07;
        if (list.size() != this.A06.size() + 1) {
            throw 001.A0O("expandedItemWidthsPx must include the search item plus one width per action");
        }
        if (this.A08.size() != list.size()) {
            throw 001.A0O("itemMotionValues must match expandedItemWidthsPx");
        }
        H2J h2j = this.A03;
        Function3 function3 = this.A0C;
        return AP1.A00(r18, 2H1.A09(Fv3.A0T(), 2J6.A0C()), h2j, this.A04, C1612L7f.A03(this, 5), function3, 1, 0, AbstractC1600L6t.A0D(), false, false, false);
    }
}
