package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlN extends Vuw implements Function1 {
    public final int $t;
    public final String A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlN(String str, String str2, int i) {
        super(1);
        this.$t = i;
        switch (i) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                this.A00 = str;
                this.A01 = str2;
                break;
            default:
                this.A01 = str;
                this.A00 = str2;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r4
      0x003e: PHI (r4v3 X.KmT) = (r4v2 X.KmT), (r4v5 X.KmT) binds: [B:17:0x003c, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0053, please report this as an issue */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        KmT kmT;
        IrR irR;
        boolean zAreEqual;
        boolean z;
        switch (this.$t) {
            case 0:
                kmT = (KmT) obj;
                csz.A0n(kmT);
                if (kmT instanceof IrR) {
                    irR = (IrR) kmT;
                    if (csz.areEqual(irR.A00, this.A00)) {
                        zAreEqual = csz.areEqual(irR.A01, this.A01);
                        z = zAreEqual;
                    }
                    return Boolean.valueOf(z);
                }
                return Boolean.valueOf(z);
            case TonePalette.NEUTRAL /* 1 */:
                kmT = (KmT) obj;
                csz.A0n(kmT);
                if (kmT instanceof IrR) {
                    irR = (IrR) kmT;
                    if (csz.areEqual(irR.A00, this.A00)) {
                        zAreEqual = csz.areEqual(irR.A01, this.A01);
                        if (zAreEqual) {
                        }
                    }
                    return Boolean.valueOf(z);
                }
                return Boolean.valueOf(z);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                7Zw r4 = (7Zw) obj;
                csz.A0n(r4);
                String str = this.A01;
                csz.A0n(str);
                r4.A05 = str;
                String str2 = this.A00;
                csz.A0n(str2);
                r4.A04 = str2;
                return Unit.INSTANCE;
            default:
                String strA0u = ANR.A0u(obj);
                if (!strA0u.equals(this.A01)) {
                    String str3 = this.A00;
                    if (!strA0u.equals(str3)) {
                        zAreEqual = strA0u.startsWith(0SF.A0b(str3, "#"));
                        if (zAreEqual) {
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
