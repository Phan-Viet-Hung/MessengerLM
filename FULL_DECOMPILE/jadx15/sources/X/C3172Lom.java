package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lom, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3172Lom extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public 69K A02;
    public C6403NEb A03;
    public N5W A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function1 A0A;
    public Function1 A0B;
    public fum A0C;
    public C5309Mm7 A0D;
    public boolean A0E;

    public 1Jx render(2Gk r9) {
        csz.A0q(r9, 0);
        r9.A09(-246021037, 0);
        try {
            List listA15 = Fv6.A15(r9, C6562NMk.A04(this, 24), new Object[]{this.A04});
            C6403NEb c6403NEb = this.A03;
            if (c6403NEb.A1R || listA15.isEmpty()) {
                return null;
            }
            int iA00 = AbstractC5192Mic.A00(this.A02, listA15);
            return new 2tA(2QR.A04(Fv7.A0W(this.A00), C6607NOe.A02(42)), new C6628NOz(this, AbstractC5346Mmq.A06(r9, MGY.A3K, c6403NEb.A0S), listA15, iA00, 1));
        } catch (Throwable th) {
            r9.A07();
            throw th;
        }
    }
}
