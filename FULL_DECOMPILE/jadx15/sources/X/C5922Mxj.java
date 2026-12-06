package X;

import android.view.View;
import com.meta.metaai.shared.soccerrefresh.SoccerRefreshSource;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mxj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5922Mxj implements 52v {
    public final /* synthetic */ SoccerRefreshSource A00;

    public C5922Mxj(SoccerRefreshSource soccerRefreshSource) {
        this.A00 = soccerRefreshSource;
    }

    public /* synthetic */ 2bA ARi(1RF r6, Object obj, Object obj2) {
        View viewA07 = 18o.A07(r6, obj);
        SoccerRefreshSource soccerRefreshSource = this.A00;
        3CK r1 = 1EX.A01();
        csz.A0a(r1);
        ViewOnAttachStateChangeListenerC5435Mpq viewOnAttachStateChangeListenerC5435Mpq = new ViewOnAttachStateChangeListenerC5435Mpq();
        viewOnAttachStateChangeListenerC5435Mpq.A00 = soccerRefreshSource;
        viewOnAttachStateChangeListenerC5435Mpq.A01 = 1F0.A02(r1.minusKey(5Jf.A00).plus(new 1Eg((5Jf) null)));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewA07.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC5435Mpq);
        if (viewA07.isAttachedToWindow()) {
            viewOnAttachStateChangeListenerC5435Mpq.onViewAttachedToWindow(viewA07);
        }
        return AbstractC1600L6t.A0a(C6568NMq.A01(viewOnAttachStateChangeListenerC5435Mpq, viewA07, 42));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
