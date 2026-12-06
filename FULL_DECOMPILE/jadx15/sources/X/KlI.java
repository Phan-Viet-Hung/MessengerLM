package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.photobucket.data.SavedMoment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlI extends Vuw implements Function1 {
    public final int $t;
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlI(String str, int i) {
        super(1);
        this.$t = i;
        this.A00 = str;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025 A[PHI: r5
      0x0025: PHI (r5v8 X.KmT) = (r5v6 X.KmT), (r5v7 X.KmT), (r5v10 X.KmT) binds: [B:13:0x0023, B:10:0x0019, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003d A[PHI: r5
      0x003d: PHI (r5v3 X.KmT) = (r5v2 X.KmT), (r5v5 X.KmT) binds: [B:19:0x003b, B:16:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA0u;
        String str;
        int i;
        boolean zAreEqual;
        KmT kmT;
        String str2;
        KmT kmT2;
        boolean zAreEqual2;
        switch (this.$t) {
            case 0:
                kmT2 = (KmT) obj;
                csz.A0n(kmT2);
                if (kmT2 instanceof IrS) {
                    str2 = ((IrS) kmT2).A02;
                    zAreEqual2 = csz.areEqual(str2, this.A00);
                    zAreEqual = true;
                    if (!zAreEqual2) {
                        zAreEqual = false;
                    }
                } else {
                    zAreEqual = false;
                }
                return Boolean.valueOf(zAreEqual);
            case TonePalette.NEUTRAL /* 1 */:
                kmT2 = (KmT) obj;
                csz.A0n(kmT2);
                if (kmT2 instanceof IrS) {
                    str2 = ((IrS) kmT2).A02;
                    zAreEqual2 = csz.areEqual(str2, this.A00);
                    zAreEqual = true;
                    if (!zAreEqual2) {
                        zAreEqual = false;
                    }
                } else {
                    zAreEqual = false;
                }
                return Boolean.valueOf(zAreEqual);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                kmT2 = (KmT) obj;
                csz.A0n(kmT2);
                if (kmT2 instanceof IrS) {
                    str2 = ((IrS) kmT2).A02;
                    zAreEqual2 = csz.areEqual(str2, this.A00);
                    zAreEqual = true;
                    if (!zAreEqual2) {
                        zAreEqual = false;
                    }
                } else {
                    zAreEqual = false;
                }
                return Boolean.valueOf(zAreEqual);
            case 3:
                kmT = (KmT) obj;
                csz.A0n(kmT);
                if (kmT instanceof IrP) {
                    str2 = ((IrP) kmT).A00;
                    zAreEqual2 = csz.areEqual(str2, this.A00);
                    zAreEqual = true;
                    if (!zAreEqual2) {
                        zAreEqual = false;
                    }
                } else {
                    zAreEqual = false;
                }
                return Boolean.valueOf(zAreEqual);
            case 4:
                kmT = (KmT) obj;
                csz.A0n(kmT);
                if (kmT instanceof IrP) {
                    str2 = ((IrP) kmT).A00;
                    zAreEqual2 = csz.areEqual(str2, this.A00);
                    zAreEqual = true;
                    if (!zAreEqual2) {
                        zAreEqual = false;
                    }
                } else {
                    zAreEqual = false;
                }
                return Boolean.valueOf(zAreEqual);
            case 5:
            case 6:
            default:
                return this.A00;
            case 7:
                SavedMoment savedMoment = (SavedMoment) obj;
                csz.A0n(savedMoment);
                zAreEqual = csz.areEqual(savedMoment.A03, this.A00);
                return Boolean.valueOf(zAreEqual);
            case 8:
                String str3 = this.A00;
                csz.A0n(str3);
                I0e.A08.put(str3, obj);
                return Unit.INSTANCE;
            case 9:
                strA0u = ANR.A0u(obj);
                str = this.A00;
                i = 1459;
                return 0SF.A0y(7Bq.A00(i), str, "_", strA0u);
            case 10:
                strA0u = ANR.A0u(obj);
                str = this.A00;
                i = 1460;
                return 0SF.A0y(7Bq.A00(i), str, "_", strA0u);
        }
    }
}
