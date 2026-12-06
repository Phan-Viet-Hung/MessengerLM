package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.bloks.stdlib.components.bkcomponentscollection.StickyItemsLinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.L7j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1616L7j extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C1616L7j(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        int i;
        boolean zA00;
        boolean z;
        int iA00;
        List list;
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                iA00 = 001.A00(obj);
                list = ((StickyItemsLinearLayoutManager) this.A00).A04;
                zA00 = list.contains(Integer.valueOf(iA00));
                return Boolean.valueOf(zA00);
            case TonePalette.NEUTRAL /* 1 */:
            case 3:
            default:
                iA00 = 001.A00(obj);
                list = ((StickyItemsLinearLayoutManager) this.A00).A05;
                zA00 = list.contains(Integer.valueOf(iA00));
                return Boolean.valueOf(zA00);
            case 4:
                1PO r11 = (1PO) obj;
                csz.A0n(r11);
                Function1 function1 = (Function1) this.A00;
                MotionEvent motionEventA00 = r11.A00;
                if (motionEventA00 == null) {
                    motionEventA00 = r11.A00();
                }
                return function1.invoke(motionEventA00);
            case 5:
                String str = (String) obj;
                csz.A0q(str, 0);
                AxE axE = (AxE) this.A00;
                Context contextRequireContext = axE.A01.requireContext();
                FragmentActivity fragmentActivityRequireActivity = axE.A01.requireActivity();
                FbUserSession fbUserSession = axE.A00;
                MCN mcn = MCN.XMA;
                ThreadKey threadKey = axE.A02;
                AbstractC4958MeS.A01(contextRequireContext, fragmentActivityRequireActivity, new N51(5), new M9G(fbUserSession, null, new C5175MiF(4Sn.A00(threadKey), mcn, new C5164Mi3(60.0f, 1662, false, false), null, null, null, str, null, 514687, false, false, threadKey.A1I())), 18j.A00(620), true);
                return Unit.INSTANCE;
            case 6:
                C0S c0s = (C0S) obj;
                csz.A0n(c0s);
                C6654NPz c6654NPz = new 19T() { // from class: X.NPz
                    public Object get(Object obj2) {
                        return Integer.valueOf(((State) obj2).callState);
                    }
                };
                02k.A05("SubscriptionInitializerV3.selectProperty", 932448892);
                try {
                    02k.A05("SubscriptionInitializerV3.selectProperty", -1915440590);
                    try {
                        05e r4 = c0s.A02;
                        List list2 = (List) AbstractC1603L6w.A0l(r4, State.class);
                        1w2.A05(c6654NPz);
                        list2.add(c6654NPz);
                        05e r2 = c0s.A04;
                        1w2.A05(c6654NPz);
                        r2.put(c6654NPz, (Object) null);
                        02k.A00(-1060234423);
                        02k.A00(990054985);
                        NQ0 nq0 = new 19T() { // from class: X.NQ0
                            public Object get(Object obj2) {
                                return Integer.valueOf(((CallModel) obj2).inCallState);
                            }
                        };
                        02k.A05("SubscriptionInitializerV3.selectProperty", 1019921076);
                        try {
                            02k.A05("SubscriptionInitializerV3.selectProperty", 2078118868);
                            try {
                                AbstractC1603L6w.A18(r2, AbstractC1603L6w.A0l(r4, CallModel.class), nq0, null);
                                02k.A00(444353504);
                                02k.A00(400310567);
                                c0s.A01(new SoN(((M4AScreenTimeSyncAppJob) this.A00).A03, 5));
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                02k.A00(-740207171);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = 1179441242;
                            02k.A00(i);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        02k.A00(647433814);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = -1621995436;
                }
                break;
            case 7:
                try {
                    ((4Fv) this.A00).Ecn();
                    break;
                } catch (Exception e) {
                    0sS.A0I(QJC.A00(62), "Benefit startup completion diagnostic failed", e);
                }
                return Unit.INSTANCE;
            case 8:
                Uqe uqe = (Uqe) obj;
                csz.A0q(uqe, 0);
                zA00 = true;
                if (uqe.A00 == 16) {
                    z = uqe.A01().isClickable() ? false : true;
                }
                if (uqe.A00 == 32 || z) {
                    Arr arr = (DVG) this.A00;
                    View viewA01 = uqe.A01();
                    Arl arl = arr.A00;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    Arl.A04(viewA01, arl, 0, jUptimeMillis, jUptimeMillis);
                } else {
                    zA00 = Uqe.A00(uqe);
                }
                return Boolean.valueOf(zA00);
        }
    }
}
