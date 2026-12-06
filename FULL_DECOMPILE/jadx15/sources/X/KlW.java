package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlW extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlW(int i, int i2, Object obj, Object obj2, boolean z) {
        super(1);
        this.$t = i2;
        this.A02 = obj2;
        this.A01 = obj;
        this.A03 = z;
        this.A00 = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:26:0x0093 A[PHI: r0
      0x0093: PHI (r0v27 java.lang.Boolean) = (r0v25 java.lang.Boolean), (r0v30 java.lang.Boolean) binds: [B:29:0x00ad, B:25:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        2Vu r3;
        int i;
        int i2;
        InterfaceC0700KoD interfaceC0700KoD;
        Boolean bool;
        int iIntValue;
        switch (this.$t) {
            case 0:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue = bool2.booleanValue();
                Jsr jsr = (Jsr) this.A01;
                String strA0j = 18m.A0j(((IzI) this.A02).A02);
                int i3 = this.A00;
                boolean zA0o = this.A03;
                if (zBooleanValue) {
                    ConcurrentHashMap concurrentHashMap = jsr.A02;
                    if (i3 > 18n.A01((Number) concurrentHashMap.get(strA0j))) {
                        18l.A1R(strA0j, jsr.A03, zA0o);
                        001.A1H(strA0j, concurrentHashMap, i3);
                    }
                }
                Number number = (Number) jsr.A09.get(strA0j);
                if (number != null && i3 == number.intValue()) {
                    jsr.A06.put(strA0j, bool2);
                }
                ConcurrentHashMap concurrentHashMap2 = jsr.A07;
                Number number2 = (Number) concurrentHashMap2.get(strA0j);
                if (number2 != null && (iIntValue = number2.intValue() - 1) > 0) {
                    001.A1H(strA0j, concurrentHashMap2, iIntValue);
                } else {
                    concurrentHashMap2.remove(strA0j);
                    if (csz.A1A(jsr.A06.get(strA0j))) {
                        bool = (Boolean) jsr.A05.get(strA0j);
                        if (bool != null) {
                            zA0o = bool.booleanValue();
                        }
                    } else {
                        bool = (Boolean) jsr.A03.get(strA0j);
                        if (bool == null) {
                            zA0o = 002.A0o(zA0o ? 1 : 0);
                        } else {
                            zA0o = bool.booleanValue();
                        }
                    }
                    ConcurrentHashMap concurrentHashMap3 = jsr.A08;
                    Boolean boolValueOf = Boolean.valueOf(zA0o);
                    concurrentHashMap3.put(strA0j, boolValueOf);
                    Jsr.A00(jsr, boolValueOf, strA0j);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1R7 r7 = (1R7) obj;
                csz.A0q(r7, 0);
                IyX iyX = (IyX) this.A02;
                float f = IyX.A08;
                int iOrdinal = iyX.A02.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        r3 = (2Vu) this.A01;
                        i = this.A00;
                        i2 = 7;
                    } else if (iOrdinal != 0) {
                        throw 18k.A1A();
                    }
                    interfaceC0700KoD = iyX.A01;
                    if (interfaceC0700KoD != null) {
                        interfaceC0700KoD.Ek8(this.A00, !this.A03);
                    }
                    View viewA00 = r7.A00();
                    viewA00.postDelayed(new RunnableC0318KZr(viewA00), 150L);
                } else {
                    r3 = (2Vu) this.A01;
                    i = this.A00;
                    i2 = 6;
                }
                r3.A04(new Fw3(i, i2));
                interfaceC0700KoD = iyX.A01;
                if (interfaceC0700KoD != null) {
                    interfaceC0700KoD.Ek8(this.A00, !this.A03);
                }
                View viewA01 = r7.A00();
                viewA01.postDelayed(new RunnableC0318KZr(viewA01), 150L);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Fv3.A1Z((Function1) (this.A03 ? this.A01 : this.A02), this.A00);
                break;
            default:
                TiH tiH = (TiH) this.A02;
                tiH.A07.A04((SrO) this.A01, this.A00, this.A03, tiH.A08.A1t());
                break;
        }
        return Unit.INSTANCE;
    }
}
