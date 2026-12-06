package X;

/* JADX INFO: renamed from: X.MOp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4414MOp {
    public float A00;
    public int A01;
    public MQA A02;
    public MQA A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4414MOp) {
                C4414MOp c4414MOp = (C4414MOp) obj;
                if (!csz.areEqual(this.A03, c4414MOp.A03) || !csz.areEqual(this.A02, c4414MOp.A02) || Float.compare(this.A00, c4414MOp.A00) != 0 || this.A01 != c4414MOp.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18o.A01(002.A05(this.A02, 18k.A07(this.A03)), this.A00) + this.A01;
    }

    public String toString() {
        MQA mqa = this.A03;
        MQA mqa2 = this.A02;
        float f = this.A00;
        int i = this.A01;
        StringBuilder sbA0t = 001.A0t(mqa, "CaptionDeckAppearance(userBubbleAppearance=");
        sbA0t.append(", assistantBubbleAppearance=");
        sbA0t.append(mqa2);
        sbA0t.append(", inactiveCaptionAlpha=");
        sbA0t.append(f);
        return AbstractC1604L6x.A0j(", bubbleGapDp=", sbA0t, i);
    }
}
