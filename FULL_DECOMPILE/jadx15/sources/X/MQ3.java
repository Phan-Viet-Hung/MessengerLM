package X;

import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ3 {
    public Handler A00;
    public 2np A01;
    public 2np A02;
    public 2np A03;
    public 2np A04;
    public 2np A05;
    public 2np A06;
    public 2np A07;
    public 2np A08;
    public 2Vu A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ3) {
                MQ3 mq3 = (MQ3) obj;
                if (!csz.areEqual(this.A01, mq3.A01) || !csz.areEqual(this.A06, mq3.A06) || !csz.areEqual(this.A05, mq3.A05) || !csz.areEqual(this.A09, mq3.A09) || !csz.areEqual(this.A02, mq3.A02) || !csz.areEqual(this.A08, mq3.A08) || !csz.areEqual(this.A07, mq3.A07) || !csz.areEqual(this.A04, mq3.A04) || !csz.areEqual(this.A00, mq3.A00) || !csz.areEqual(this.A03, mq3.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A05(this.A00, 002.A05(this.A04, 002.A05(this.A07, 002.A05(this.A08, 002.A05(this.A02, 002.A05(this.A09, 002.A05(this.A05, 002.A05(this.A06, 18k.A07(this.A01))))))))));
    }

    public String toString() {
        2np r1 = this.A01;
        2np r10 = this.A06;
        2np r9 = this.A05;
        2Vu r8 = this.A09;
        2np r7 = this.A02;
        2np r6 = this.A08;
        2np r5 = this.A07;
        2np r4 = this.A04;
        Handler handler = this.A00;
        2np r2 = this.A03;
        StringBuilder sbA0t = 001.A0t(r1, "AnimationRefs(animator=");
        sbA0t.append(", targetLength=");
        sbA0t.append(r10);
        sbA0t.append(000.A00(56));
        sbA0t.append(r9);
        sbA0t.append(", alphaProgress=");
        sbA0t.append(r8);
        sbA0t.append(", nextSegment=");
        sbA0t.append(r7);
        sbA0t.append(", timestampsRef=");
        sbA0t.append(r6);
        sbA0t.append(", textRef=");
        sbA0t.append(r5);
        sbA0t.append(", pendingFallback=");
        sbA0t.append(r4);
        sbA0t.append(", handler=");
        sbA0t.append(handler);
        return 18n.A0U(r2, ", paused=", sbA0t);
    }
}
