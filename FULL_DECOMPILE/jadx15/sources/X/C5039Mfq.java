package X;

import com.meta.metaai.imagine.presets.ImaginePresetsIntentsArgs;

/* JADX INFO: renamed from: X.Mfq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5039Mfq {
    public int A00;
    public NTZ A01;
    public ImaginePresetsIntentsArgs A02;
    public Integer A03;
    public String A04;
    public 0V3 A05;

    public static final void A00(C5039Mfq c5039Mfq, String str, int i, short s) {
        if (s == 2) {
            AbstractC1600L6t.A0Y(c5039Mfq.A05).markerPoint(325715839, i, "rendered");
        }
        A01(c5039Mfq, "content_state", str, i);
        AbstractC1600L6t.A0Y(c5039Mfq.A05).markerEnd(325715839, i, s);
        Integer num = c5039Mfq.A03;
        if (num == null || num.intValue() != i) {
            return;
        }
        c5039Mfq.A03 = null;
    }

    public static final void A01(C5039Mfq c5039Mfq, String str, String str2, int i) {
        AbstractC1600L6t.A0Y(c5039Mfq.A05).markerAnnotate(325715839, i, str, str2);
    }
}
