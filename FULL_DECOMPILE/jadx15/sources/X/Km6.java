package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km6 extends Vuw implements fum {
    public final /* synthetic */ 77L $callback;
    public final /* synthetic */ AtomicBoolean $callbackFired;
    public final /* synthetic */ boolean $isGlobal;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ 625 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km6(ThreadKey threadKey, 77L r3, 625 r4, AtomicBoolean atomicBoolean, boolean z) {
        super(2);
        this.this$0 = r4;
        this.$threadKey = threadKey;
        this.$isGlobal = z;
        this.$callback = r3;
        this.$callbackFired = atomicBoolean;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        37V r4;
        List list = (List) obj;
        String str = (String) obj2;
        csz.A0q(list, 0);
        try {
            String strA03 = 625.A02(this.this$0).A03(this.$threadKey);
            boolean z = this.$isGlobal;
            625 r0 = this.this$0;
            if (z) {
                95s r3 = 625.A01(r0);
                5He r1 = 18k.A0a(r3, 0);
                r4 = 390.A06(r1);
                int iA02 = 390.A02(r4, "unsendMessagesWithThreadIdentifier");
                18k.A1T(18m.A1L(r4, r1, new KUT(r3, r4, list, strA03, iA02, 6)), iA02);
            } else {
                r4 = 625.A01(r0).A0K(strA03, list);
            }
            r4.A9g(new KS1(this.$callback, this.$callbackFired, this.this$0, str, 6));
            return r4;
        } catch (Exception e) {
            625.A07(this.$callback, this.this$0, e, str, this.$callbackFired);
            return Unit.INSTANCE;
        }
    }
}
