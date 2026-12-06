package X;

import android.view.View;

/* JADX INFO: renamed from: X.KVn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0213KVn implements 52v {
    public final /* synthetic */ IxX A00;

    public C0213KVn(IxX ixX) {
        this.A00 = ixX;
    }

    public /* synthetic */ 2bA ARi(1RF r5, Object obj, Object obj2) {
        Hqg hqgA00;
        View view;
        csz.A0o(r5);
        View view2 = (View) obj;
        csz.A0n(r5);
        csz.A0o(view2);
        Jrh jrh = this.A00.A05;
        if (jrh != null) {
            hqgA00 = null;
            if (jrh.A02) {
                if (4nZ.A00(view2.getContext())) {
                    Runnable runnable = jrh.A01;
                    if (runnable != null && (view = jrh.A00) != null) {
                        view.removeCallbacks(runnable);
                    }
                    jrh.A00 = null;
                    jrh.A01 = null;
                    RunnableC0378Kbz runnableC0378Kbz = new RunnableC0378Kbz(view2, jrh);
                    jrh.A00 = view2;
                    jrh.A01 = runnableC0378Kbz;
                    view2.postDelayed(runnableC0378Kbz, 500L);
                    hqgA00 = Hqg.A00(view2, jrh, runnableC0378Kbz, 32);
                } else {
                    jrh.A00();
                }
            }
        } else {
            hqgA00 = null;
        }
        return new 2bA(new HqV(hqgA00, 22));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return !1Ux.A02(obj, obj2);
    }
}
