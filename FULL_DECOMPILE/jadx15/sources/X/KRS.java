package X;

import androidx.viewpager2.widget.ViewPager2;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRS implements Hm2 {
    public final int $t;
    public final Object A00;

    public KRS(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void FAv(int i) throws 0S4 {
        EPj ePj;
        switch (this.$t) {
            case 0:
                ((Iu6) this.A00).A03.invoke(JEh.values()[i]);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                I1I i1i = (I1I) this.A00;
                if (i != i1i.A00) {
                    Jri jri = i1i.A02;
                    if (jri == null) {
                        csz.A0x("fontsTabLogger");
                        throw 0S4.createAndThrow();
                    }
                    List list = i1i.A03;
                    if (list == null) {
                        csz.A0x("eligibleTabs");
                        throw 0S4.createAndThrow();
                    }
                    Object obj = list.get(i);
                    csz.A0n(obj);
                    if (obj == JF5.A02 && !18m.A1b(jri.A00) && (ePj = (EPj) jri.A01.invoke()) != null) {
                        ePj.A00();
                    }
                }
                I1I.A04(i1i, i);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((Ixh) this.A00).A05.FAv(i);
                return;
            default:
                MessageRequestsHomeFragment messageRequestsHomeFragment = (MessageRequestsHomeFragment) this.A00;
                1oU r0 = messageRequestsHomeFragment.A05;
                if (r0 == null || !r0.A1x()) {
                    ViewPager2 viewPager2 = messageRequestsHomeFragment.A00;
                    if (viewPager2 != null) {
                        viewPager2.A04(i, false);
                        return;
                    } else {
                        csz.A0x("viewPager");
                        throw 0S4.createAndThrow();
                    }
                }
                return;
        }
    }
}
