package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import java.util.LinkedList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE0 extends 3DA {
    public Context A00;
    public LinkedList A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ void EQM(5p2 r2, int i) throws 0S4 {
        csz.A0n(r2);
        csz.A0a(this.A01.get(i));
        csz.A0n((Object) null);
        throw 0S4.createAndThrow();
    }

    public /* bridge */ /* synthetic */ 5p2 EX2(ViewGroup viewGroup, int i) {
        LithoView lithoView = new LithoView(new 1PS(this.A00, (1uG) null, (1Pk) null), (AttributeSet) null);
        lithoView.setLayoutParams(new 6CD(-1, -2));
        LES les = new LES(lithoView);
        les.A00 = lithoView;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return les;
    }

    public int getItemCount() {
        return this.A01.size();
    }
}
