package X;

import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2957LlJ extends 1NX {
    public 1Rt A00;
    public C4414MOp A01;
    public MB0 A02;
    public List A03;
    public Function1 A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r10) throws 0Up {
        Object objPrevious;
        1Jx c2875Ljz;
        csz.A0q(r10, 0);
        r10.A09(-1604268533, 0);
        try {
            List listA13 = Fv7.A13(r10, C1618L7l.A04(this, 12), new Object[]{this.A03});
            r10.A09(-1604268532, 0);
            Object value = Fv5.A0H(r10, C1618L7l.A04(listA13, 13)).getValue();
            fu1 fu1Var = AbstractC5272Mky.A01;
            ListIterator listIteratorA0x = 18l.A0x(listA13);
            do {
                if (!listIteratorA0x.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIteratorA0x.previous();
            } while (((MPK) objPrevious).A00 != 0Rv.A01);
            MPK mpk = (MPK) objPrevious;
            boolean z = !csz.areEqual(mpk != null ? mpk.A01 : null, value);
            int iOrdinal = this.A02.ordinal();
            if (iOrdinal == 0) {
                C4414MOp c4414MOp = this.A01;
                1Rt r0 = this.A00;
                csz.A0q(c4414MOp, 1);
                csz.A0g(r0);
                c2875Ljz = new C2875Ljz();
                c2875Ljz.A02 = listA13;
                c2875Ljz.A01 = c4414MOp;
                c2875Ljz.A03 = z;
                c2875Ljz.A00 = r0;
            } else {
                if (iOrdinal != 1) {
                    throw 18k.A1A();
                }
                C4414MOp c4414MOp2 = this.A01;
                Function1 function1 = this.A04;
                1Rt r1 = this.A00;
                csz.A0q(c4414MOp2, 1);
                csz.A0h(r1);
                c2875Ljz = new C2958LlK();
                c2875Ljz.A02 = listA13;
                c2875Ljz.A01 = c4414MOp2;
                c2875Ljz.A04 = z;
                c2875Ljz.A03 = function1;
                c2875Ljz.A00 = r1;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2875Ljz;
        } catch (Throwable th) {
            r10.A07();
            throw th;
        }
    }
}
