package X;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mps, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnClickListenerC5437Mps implements View.OnClickListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public ViewOnClickListenerC5437Mps(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws 0S4 {
        int iA05;
        int i;
        InCallActivity inCallActivity;
        switch (this.$t) {
            case 0:
                iA05 = 05s.A05(-1642194261);
                ((Dialog) this.A00).dismiss();
                ((Runnable) this.A01).run();
                i = -1600792527;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                iA05 = 05s.A05(1892375622);
                ((Dialog) this.A00).dismiss();
                ((Runnable) this.A01).run();
                i = 269068798;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                iA05 = 05s.A05(-1698299714);
                String str = ((ML2) this.A00).A03;
                if (str == null) {
                    str = "";
                }
                Intent intentA0F = 4HW.A0F(09E.A04(str));
                TGx tGx = (TGx) this.A01;
                CallerContext callerContext = TGx.A06;
                0e7.A04(tGx.A01, intentA0F);
                i = 1530061716;
                break;
            case 3:
                iA05 = 05s.A05(372234057);
                C1645L8m c1645L8m = (C1645L8m) this.A01;
                BOc bOc = c1645L8m.A02;
                if (bOc != null && (inCallActivity = bOc.A00.A0L) != null) {
                    inCallActivity.A0B = true;
                }
                19I.A0H(c1645L8m.A0G);
                String strA00 = 18j.A00(6);
                12E r2 = new 12E();
                LruCache lruCache = 09E.A00;
                r2.E8G(((1PS) this.A00).A0B, Uri.parse(strA00));
                i = -1694188508;
                break;
            case 4:
                iA05 = 05s.A05(-1331787069);
                FragmentActivity fragmentActivity = (InterfaceC6659NQe) ((LE1) this.A00).A00;
                R6I r6i = (R6I) this.A01;
                LFR lfr = new LFR();
                Bundle bundleA06 = 001.A06();
                bundleA06.putString("offline_experiment_selected", r6i.name());
                lfr.setArguments(bundleA06);
                08j r1 = HqC.A0F(fragmentActivity);
                r1.A0O(lfr, 2131430701);
                r1.A0X((String) null);
                r1.A06();
                i = 1001507962;
                break;
            case 5:
                iA05 = 05s.A05(1640840437);
                LFG lfg = (LFG) this.A01;
                Rnr rnr = (Rnr) 19I.A0F(lfg.A04);
                if (lfg.A00 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                rnr.A03(MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "see_more");
                ((View) this.A00).setVisibility(8);
                LE2 le2 = lfg.A01;
                if (le2 != null && lfg.A03 != null) {
                    csz.A0p(le2);
                    ImmutableList immutableList = lfg.A03;
                    csz.A0p(immutableList);
                    le2.A04 = immutableList;
                    le2.A07();
                }
                i = -1590227119;
                break;
            case 6:
                iA05 = 05s.A05(242624632);
                Bundle bundle = (Bundle) this.A00;
                bundle.putSerializable("notes_nux_result_action", EnumC4072MAs.Primary);
                09m r3 = (09m) this.A01;
                r3.getParentFragmentManager().A1T("notes_nux_result_key", bundle);
                r3.A1O();
                i = 601732537;
                break;
            default:
                iA05 = 05s.A05(-1615330990);
                ((Function1) this.A00).invoke(((N7F) ((InterfaceC6695NRp) this.A01)).A00);
                i = 112846875;
                break;
        }
        05s.A0B(i, iA05);
    }
}
