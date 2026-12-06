package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Llg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2980Llg extends 1NX {
    public C4735Man A00;
    public List A01;
    public Function0 A02;
    public C5309Mm7 A03;
    public NTK A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r22) throws 0S4 {
        csz.A0q(r22, 0);
        r22.A09(994536191, 0);
        try {
            2Vk.A01(r22, new Fvk(146), 1OA.A00);
            r22.A07();
            List list = this.A01;
            list.size();
            20X r4 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                1Jx r0 = this.A04.Fzc(r22.A0D.A0B, this.A02, ((C5307Mm5) obj).A00, this.A03, i, 0, 0, false, false, true, false, false);
                if (r0 != null) {
                    arrayListA0z.add(r0);
                }
                i = i2;
            }
            return Fv5.A0d(r4, arrayListA0z, false);
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
