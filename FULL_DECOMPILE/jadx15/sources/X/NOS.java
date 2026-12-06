package X;

import android.view.Choreographer;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudiencePickerRow;
import com.facebook.xapp.messaging.composer.text.event.SendTextEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOS extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOS(C1747LDa c1747LDa, C5333Mmd c5333Mmd, AtomicBoolean atomicBoolean, fum fumVar) {
        super(1);
        this.$t = 2;
        this.A00 = atomicBoolean;
        this.A03 = c1747LDa;
        this.A04 = true;
        this.A02 = fumVar;
        this.A01 = c5333Mmd;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        Object value;
        C5333Mmd c5333Mmd;
        C6012MzM c6012MzM;
        Integer num;
        Integer numValueOf;
        switch (this.$t) {
            case 0:
                AQK aqk = (AQK) obj;
                csz.A0n(aqk);
                ((5nA) this.A00).A00(aqk);
                if ((aqk.A00() instanceof SendTextEvent) && this.A04) {
                    6BR r4 = (6BR) this.A01;
                    if (r4.getText().length() == 0) {
                        2np r3 = (2np) this.A03;
                        if (Fv3.A0u(r3) == null) {
                            Choreographer.FrameCallback rv4 = new Rv4(1, r3, this.A02, r4);
                            r3.A03(rv4);
                            Choreographer.getInstance().postFrameCallback(rv4);
                        }
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                AudiencePickerRow audiencePickerRow = (AudiencePickerRow) obj;
                csz.A0n(audiencePickerRow);
                if (this.A04) {
                    ((QSE) this.A00).A0B(audiencePickerRow, AbstractC1600L6t.A13(this.A03, 23), (Function1) this.A02, (Function1) this.A01);
                }
                break;
            default:
                String str = (String) obj;
                csz.A0q(str, 0);
                if (Dhh.A1Z((AtomicBoolean) this.A00)) {
                    C1747LDa c1747LDa = (C1747LDa) this.A03;
                    c1747LDa.A07 = null;
                    boolean z2 = this.A04;
                    if (z2) {
                        z = c1747LDa.A0W ? false : true;
                    }
                    Yoq yoq = c1747LDa.A0O;
                    C5333Mmd c5333Mmd2 = (C5333Mmd) this.A01;
                    do {
                        value = yoq.getValue();
                        c5333Mmd = (C5333Mmd) value;
                        c6012MzM = C6012MzM.A00;
                        num = z ? 0Rv.A0N : c5333Mmd.A07;
                        Integer num2 = c5333Mmd.A08;
                        if (num2 != null) {
                            int iIntValue = num2.intValue() - c5333Mmd2.A01;
                            if (iIntValue < 0) {
                                iIntValue = 0;
                            }
                            numValueOf = Integer.valueOf(iIntValue);
                        } else {
                            numValueOf = null;
                        }
                    } while (!yoq.AYl(value, C5333Mmd.A01(c5333Mmd, null, c6012MzM, null, null, num, numValueOf, null, "", str, null, 0, 0, 7317)));
                    ((fum) this.A02).invoke(str, (Object) null);
                    if (!z2 || c1747LDa.A0W) {
                        Integer num3 = 0Rv.A0C;
                        c1747LDa.A0M.G1D(C5094Mgu.A00);
                        C1747LDa.A0H(c1747LDa, num3);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOS(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        super(1);
        this.$t = i;
        this.A00 = obj;
        this.A04 = z;
        this.A01 = obj4;
        this.A03 = obj2;
        this.A02 = obj3;
    }
}
