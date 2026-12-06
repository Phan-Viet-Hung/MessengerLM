package X;

import android.os.Handler;
import android.view.ViewPropertyAnimator;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MZp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4686MZp {
    public Function0 A00;
    public final ConcurrentLinkedQueue A01 = new ConcurrentLinkedQueue();
    public final Handler A02 = 001.A07();

    public final void A00() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A01;
        if (concurrentLinkedQueue.isEmpty()) {
            Function0 function0 = this.A00;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            C4648MXw c4648MXw = (C4648MXw) concurrentLinkedQueue.poll();
            if (c4648MXw != null) {
                Handler handler = this.A02;
                final C1618L7l c1618L7lA04 = C1618L7l.A04(this, 89);
                Iterator it = c4648MXw.A01.iterator();
                while (it.hasNext()) {
                    ((ViewPropertyAnimator) it.next()).start();
                }
                handler.postDelayed(new Runnable() { // from class: X.N9T
                    public static final String __redex_internal_original_name = "PlayTogetherAnimatorSet$sam$java_lang_Runnable$0";

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        c1618L7lA04.invoke();
                    }
                }, c4648MXw.A00);
            }
        }
        Iterator it2 = concurrentLinkedQueue.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }
}
