package X;

import android.os.Handler;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import com.facebook.xapp.messaging.composer.text.event.SendTextEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NO6 extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final Object A0A;
    public final Object A0B;
    public final String A0C;
    public final String A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO6(Handler handler, 2Gk r3, 2np r4, 2np r5, 2np r6, 2np r7, 2Vu r8, 2Vu r9, C3615Lvw c3615Lvw, MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction, 5Dx r12, String str, String str2, List list, int i) {
        super(1);
        this.$t = i;
        if (i != 0) {
            this.A01 = r12;
            this.A00 = r8;
            this.A0B = r4;
            this.A09 = r5;
            this.A03 = c3615Lvw;
            this.A0A = r9;
        } else {
            this.A00 = r8;
            this.A0B = r4;
            this.A09 = r5;
            this.A03 = c3615Lvw;
            this.A0A = r9;
            this.A01 = r12;
        }
        this.A02 = r3;
        this.A0D = str;
        this.A08 = msgrQuicksnapArchiveReaction;
        this.A0C = str2;
        this.A04 = list;
        this.A07 = r6;
        this.A05 = r7;
        this.A06 = handler;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String string;
        if (this.$t != 0) {
            AQK aqk = (AQK) obj;
            csz.A0n(aqk);
            SendTextEvent sendTextEventA00 = aqk.A00();
            if (sendTextEventA00 instanceof SendTextEvent) {
                2Vu r9 = (2Vu) this.A00;
                2np r5 = (2np) this.A0B;
                2np r6 = (2np) this.A09;
                C3615Lvw c3615Lvw = (C3615Lvw) this.A03;
                2Vu r10 = (2Vu) this.A0A;
                5Dx r13 = (5Dx) this.A01;
                2Gk r4 = (2Gk) this.A02;
                String str = this.A0D;
                MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction = (MsgrQuicksnapArchiveReaction) this.A08;
                String str2 = this.A0C;
                List list = (List) this.A04;
                2np r7 = (2np) this.A07;
                2np r8 = (2np) this.A05;
                Handler handler = (Handler) this.A06;
                CharSequence charSequence = sendTextEventA00.A01;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = r13.getText().toString();
                }
                C3615Lvw.A05(handler, r4, r5, r6, r7, r8, r9, r10, c3615Lvw, msgrQuicksnapArchiveReaction, r13, str, str2, string, list, true);
            }
        } else {
            String str3 = (String) obj;
            csz.A0q(str3, 0);
            2Vu r11 = (2Vu) this.A00;
            2np r2 = (2np) this.A0B;
            2np r3 = (2np) this.A09;
            C3615Lvw c3615Lvw2 = (C3615Lvw) this.A03;
            2Vu r12 = (2Vu) this.A0A;
            5Dx r14 = (5Dx) this.A01;
            2Gk r1 = (2Gk) this.A02;
            String str4 = this.A0D;
            C3615Lvw.A05((Handler) this.A06, r1, r2, r3, (2np) this.A07, (2np) this.A05, r11, r12, c3615Lvw2, (MsgrQuicksnapArchiveReaction) this.A08, r14, str4, this.A0C, str3, (List) this.A04, false);
        }
        return Unit.INSTANCE;
    }
}
