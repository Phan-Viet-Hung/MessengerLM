package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE1 extends 3DA {
    public Context A00;
    public List A01;

    public /* bridge */ /* synthetic */ void EQM(5p2 r6, int i) {
        R6I r6i = (R6I) this.A01.get(i);
        LithoView lithoView = ((LEV) r6).A00;
        LGM lgmA0C = AbstractC5347Mmr.A0C(lithoView.A0B);
        lgmA0C.A07 = EnumC4090MBk.LEVEL_4;
        LI5 li5 = new LI5();
        li5.A02 = r6i.name;
        lgmA0C.A09 = new LI8(li5);
        AbstractC5347Mmr.A0P(CallerContext.A08, lgmA0C, lithoView);
        lithoView.setOnClickListener(new ViewOnClickListenerC5437Mps(this, r6i, 4));
    }

    public /* bridge */ /* synthetic */ 5p2 EX2(ViewGroup viewGroup, int i) {
        LithoView lithoView = new LithoView(new 1PS(this.A00), (AttributeSet) null);
        T6R t6r = new T6R(-1, -2);
        t6r.A00 = -1;
        lithoView.setLayoutParams(t6r);
        return new LEV(lithoView);
    }

    public int getItemCount() {
        return this.A01.size();
    }
}
