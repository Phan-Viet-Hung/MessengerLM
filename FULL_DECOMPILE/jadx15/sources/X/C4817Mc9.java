package X;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mc9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4817Mc9 {
    public String A00;
    public String A01;
    public String A02;
    public ConcurrentLinkedQueue A03;
    public AtomicInteger A04;
    public boolean A05;

    public C4817Mc9() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.A00 = "";
        this.A02 = "";
        this.A05 = false;
        this.A03 = concurrentLinkedQueue;
        this.A01 = "";
        this.A04 = atomicInteger;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4817Mc9) {
                C4817Mc9 c4817Mc9 = (C4817Mc9) obj;
                if (!csz.areEqual(this.A00, c4817Mc9.A00) || !csz.areEqual(this.A02, c4817Mc9.A02) || this.A05 != c4817Mc9.A05 || !csz.areEqual(this.A03, c4817Mc9.A03) || !csz.areEqual(this.A01, c4817Mc9.A01) || !csz.areEqual(this.A04, c4817Mc9.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A04, 002.A06(this.A01, 002.A05(this.A03, 2n6.A03(this.A05, 002.A06(this.A02, 18k.A0A(this.A00))))));
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A02;
        boolean z = this.A05;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A03;
        String str3 = this.A01;
        AtomicInteger atomicInteger = this.A04;
        StringBuilder sbA0w = 001.A0w("StreamingTextState(firstSentence=", str);
        sbA0w.append(", remainingText=");
        sbA0w.append(str2);
        sbA0w.append(", hasReachedEndOfFirstSentence=");
        sbA0w.append(z);
        sbA0w.append(", queue=");
        sbA0w.append(concurrentLinkedQueue);
        sbA0w.append(", lastProcessedText=");
        sbA0w.append(str3);
        return 18n.A0U(atomicInteger, ", processedTextLength=", sbA0w);
    }
}
