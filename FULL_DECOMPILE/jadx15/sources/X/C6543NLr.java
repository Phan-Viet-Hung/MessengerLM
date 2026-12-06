package X;

import android.view.animation.AccelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.user.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NLr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6543NLr extends Vuw implements Function0 {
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
    public final boolean A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6543NLr(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, int i, boolean z) {
        super(0);
        this.$t = i;
        this.A09 = obj8;
        this.A06 = obj6;
        this.A08 = obj9;
        this.A07 = obj5;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A0A = z;
        this.A00 = obj7;
        this.A01 = obj4;
        this.A04 = obj;
        this.A05 = obj10;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        2Vu r2;
        boolean zA0M;
        switch (this.$t) {
            case 0:
                boolean z = this.A0A;
                5uy r4 = (5uy) this.A00;
                Float fA0i = ANR.A0i();
                if (z) {
                    7AO r7 = (7AO) this.A02;
                    r4.A02(r7, fA0i, new Hju(this.A06, 6));
                    GZK gzk = (GZK) this.A09;
                    long j = GZK.A0B;
                    if (!gzk.A0A) {
                        5uy r5 = (5uy) this.A08;
                        long j2 = GZK.A0B;
                        1PW r1 = ((2Gk) this.A07).A0D.A0E;
                        csz.A0o(r1);
                        r5.A02(r7, Float.valueOf(-2J6.A00(r1, j2)), (Function1) null);
                    }
                    if (gzk.A03.collapsesOnDismiss) {
                        2np r3 = (2np) this.A05;
                        if (AbstractC1602L6v.A0C(r3) > 0) {
                            5uy r6 = (5uy) this.A04;
                            r6.A03(ANT.A0U(AbstractC1602L6v.A0C(r3)));
                            r6.A02((7AO) this.A03, Fv8.A0o(), (Function1) null);
                            r2 = (2Vu) this.A01;
                            zA0M = 001.A0M();
                        }
                    }
                    return Fv3.A0K(new Fvu(12, r4, this.A08, this.A04));
                }
                r4.A03(7Bs.A0d());
                ((5uy) this.A08).A03(fA0i);
                ((5uy) this.A04).A03(1S9.A06(GZK.A0B));
                r2 = (2Vu) this.A01;
                zA0M = false;
                r2.A02(zA0M);
                return Fv3.A0K(new Fvu(12, r4, this.A08, this.A04));
            case TonePalette.NEUTRAL /* 1 */:
                Function1 function1 = (Function1) this.A08;
                18l.A1V(true, function1);
                ((2Vu) this.A04).A04(new Fvj(49));
                ((2Vu) this.A06).A04(new Fvj(50));
                RecyclerView recyclerViewA00 = ((62i) this.A03).A00();
                XfU xfU = (XfU) this.A07;
                if (xfU != null) {
                    xfU.A06();
                }
                if (recyclerViewA00 == null) {
                    18l.A1V(false, function1);
                } else {
                    AccelerateInterpolator accelerateInterpolator = WZ0.A04;
                    if (recyclerViewA00.canScrollVertically(-1) && recyclerViewA00.getHeight() > 0) {
                        recyclerViewA00.A18(WZ0.A04, 0, -recyclerViewA00.getHeight(), 400);
                    } else {
                        if (!recyclerViewA00.canScrollVertically(-1)) {
                            ((2Vu) this.A01).A04(new Fvj(51));
                            2Vu r8 = (2Vu) this.A00;
                            Object obj = this.A02;
                            C6614NOl.A04(r8, obj, 22);
                            if (this.A0A) {
                                ((2Vu) this.A05).A04(new YUe(obj, 107));
                            }
                        }
                        18l.A1V(false, function1);
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2Vu r9 = (2Vu) this.A06;
                GYu.A03((1PX) this.A02, (1PX) this.A03, (1PX) this.A08, (2np) this.A00, (2np) this.A01, r9, (2Vu) this.A04, this.A07, new G08(this.A05, this.A09, 128), this.A0A);
                break;
            default:
                JUF juf = (JUF) this.A09;
                Note note = ((IqC) this.A06).A00;
                User user = (User) this.A08;
                ThreadKey threadKey = (ThreadKey) this.A07;
                0YG r11 = (0YG) this.A03;
                8eU r12 = (8eU) this.A02;
                boolean z2 = this.A0A;
                P6j p6j = (P6j) this.A00;
                Object obj2 = this.A01;
                Object obj3 = this.A04;
                Function1 function2 = (Function1) this.A05;
                if (!r11.A1W()) {
                    try {
                        ((C5070MgS) 190.A03(131422)).A01(r11, r12, null, threadKey, note, new NoteViewerDataModel(null, r12, null, NavigationTrigger.A01(5zX.A2B, "UniversalSearchResult", (String) null, (String) null, (java.util.Map) null), 1zm.A0V, p6j.A01, z2), null, user, obj2 != null ? new Hqg(27, obj2, juf, r12) : null, obj3 != null ? new VwM(obj3, juf, 125) : null, null, null);
                        if (threadKey != null) {
                            function2.invoke(threadKey);
                        }
                    } catch (IllegalStateException e) {
                        AbstractC1603L6w.A1H(AbstractC1602L6v.A0W(juf.A01), "search_viewer_fragment_transaction_failed", "StatusPogUseCase", e);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
