package X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kbi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0361Kbi implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerReactionUndoHelper$undoReactions$1";
    public final /* synthetic */ Nly A00;
    public final /* synthetic */ K0q A01;
    public final /* synthetic */ Function1 A02;

    public RunnableC0361Kbi(Nly nly, K0q k0q, Function1 function1) {
        this.A01 = k0q;
        this.A00 = nly;
        this.A02 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K0q k0q = this.A01;
        java.util.Map map = k0q.A03;
        Nly nly = this.A00;
        List list = (List) map.get(nly);
        Function1 function1 = this.A02;
        if (list != null) {
            list.add(function1);
        } else {
            map.put(nly, 3Bc.A0C(new Function1[]{function1}));
            K0q.A01(nly, k0q, HuN.A01(nly, C0606Klx.A01(nly, k0q, 85), k0q, 34));
        }
    }
}
