package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox2.activenow.upsell.shared.ActiveNowUpsellBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NPd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6632NPd extends Vuw implements Function3 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6632NPd(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(3);
        this.$t = i;
        this.A00 = obj;
        this.A04 = obj3;
        this.A03 = obj2;
        this.A02 = obj4;
        this.A01 = obj5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        FragmentActivity fragmentActivity;
        0YG r2;
        switch (this.$t) {
            case 0:
                View view = (View) obj;
                18m.A1A(view, obj2, obj3);
                if (view.isAttachedToWindow()) {
                    FragmentActivity fragmentActivity2 = (Context) this.A00;
                    if ((fragmentActivity2 instanceof FragmentActivity) && (fragmentActivity = fragmentActivity2) != null && (r2 = fragmentActivity.DCY()) != null) {
                        FbUserSession fbUserSessionA0D = Fv3.A0D(this.A03);
                        YpR.A00((2lG) null, (8eU) null, 2bL.A0Z, 2bM.A06, fbUserSessionA0D);
                        YpR ypR = (YpR) this.A04;
                        ypR.A03(8eU.A03, fbUserSessionA0D);
                        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                        ActiveNowUpsellBottomSheet.A03(r2, new KlA(0, view, fbUserSessionA0D, ypR, this.A02, this.A01, obj2, obj3), new HqZ(fbUserSessionA0D, ypR, 169), new HqM(fbUserSessionA0D, ypR, 0));
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                SpotlightItem spotlightItem = (SpotlightItem) obj;
                int iA00 = 001.A00(obj2);
                int iA0C = Dhh.A0C(obj3, spotlightItem);
                ImagineSuggestion imagineSuggestion = (ImagineSuggestion) QJb.A0y(spotlightItem.A02);
                boolean zA1W = 001.A1W(imagineSuggestion != null ? imagineSuggestion.A03 : null, MC4.MEMU);
                Function1 function1 = ((C3110Lnm) this.A04).A05;
                N21 n21 = new N21();
                n21.A02 = spotlightItem;
                n21.A00 = iA00;
                n21.A01 = iA0C;
                n21.A03 = zA1W;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(n21);
                break;
            default:
                65P r7 = (65P) obj;
                CharSequence charSequence = (CharSequence) obj2;
                1Rt r13 = (1Rt) obj3;
                Fv6.A1X(r7, charSequence, r13);
                return C3614Lvv.A04(r7, (2Vu) this.A01, (2Vu) this.A00, ((1Rt) this.A02).A00(r13), (C3614Lvv) this.A04, charSequence, (Hq6) this.A03, false);
        }
        return Unit.INSTANCE;
    }
}
