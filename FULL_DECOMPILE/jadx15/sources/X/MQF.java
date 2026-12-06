package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQF {
    public Function0 A00;
    public Function0 A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQF) {
                MQF mqf = (MQF) obj;
                if (!csz.areEqual(this.A07, mqf.A07) || !csz.areEqual(this.A0A, mqf.A0A) || !csz.areEqual(this.A0F, mqf.A0F) || !csz.areEqual(this.A06, mqf.A06) || !csz.areEqual(this.A0B, mqf.A0B) || !csz.areEqual(this.A0G, mqf.A0G) || !csz.areEqual(this.A08, mqf.A08) || !csz.areEqual(this.A04, mqf.A04) || !csz.areEqual(this.A09, mqf.A09) || !csz.areEqual(this.A05, mqf.A05) || !csz.areEqual(this.A0D, mqf.A0D) || !csz.areEqual(this.A0E, mqf.A0E) || !csz.areEqual(this.A03, mqf.A03) || !csz.areEqual(this.A0C, mqf.A0C) || !csz.areEqual(this.A02, mqf.A02) || !csz.areEqual(this.A01, mqf.A01) || !csz.areEqual(this.A00, mqf.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, (002.A05(this.A02, 002.A05(this.A0C, 002.A05(this.A03, 002.A05(this.A0E, 002.A05(this.A0D, 002.A05(this.A05, 002.A05(this.A09, 002.A05(this.A04, 002.A05(this.A08, 002.A05(this.A0G, 002.A05(this.A0B, 002.A05(this.A06, 002.A05(this.A0F, 002.A05(this.A0A, 18k.A07(this.A07))))))))))))))) + 002.A04(this.A01)) * 31);
    }

    public String toString() {
        Function0 function0 = this.A07;
        Function1 function1 = this.A0A;
        Function1 function2 = this.A0F;
        Function0 function3 = this.A06;
        Function1 function4 = this.A0B;
        Function1 function5 = this.A0G;
        Function0 function6 = this.A08;
        Function0 function7 = this.A04;
        Function0 function8 = this.A09;
        Function0 function9 = this.A05;
        Function1 function10 = this.A0D;
        Function1 function11 = this.A0E;
        Function0 function12 = this.A03;
        Function1 function13 = this.A0C;
        Function0 function14 = this.A02;
        Function0 function15 = this.A01;
        Function0 function16 = this.A00;
        StringBuilder sbA0t = 001.A0t(function0, "ArenaFoaPickActions(onRetry=");
        sbA0t.append(", onAddPoints=");
        sbA0t.append(function1);
        sbA0t.append(", onSetPoints=");
        sbA0t.append(function2);
        sbA0t.append(", onOpenCustomAmount=");
        sbA0t.append(function3);
        sbA0t.append(", onCustomAmountChanged=");
        sbA0t.append(function4);
        sbA0t.append(", onTakeChanged=");
        sbA0t.append(function5);
        sbA0t.append(", onSubmit=");
        sbA0t.append(function6);
        sbA0t.append(", onCancelLockIn=");
        sbA0t.append(function7);
        sbA0t.append(", onSubmitTake=");
        sbA0t.append(function8);
        sbA0t.append(", onClose=");
        sbA0t.append(function9);
        sbA0t.append(", onOpenTicketMenu=");
        sbA0t.append(function10);
        sbA0t.append(", onSelectConfidence=");
        sbA0t.append(function11);
        sbA0t.append(", onBackToAmount=");
        sbA0t.append(function12);
        sbA0t.append(", onKeyPress=");
        sbA0t.append(function13);
        sbA0t.append(", onBackNavigation=");
        sbA0t.append(function14);
        sbA0t.append(", onBackFromLockIn=");
        sbA0t.append(function15);
        return 18n.A0U(function16, ", onActivateComposer=", sbA0t);
    }
}
