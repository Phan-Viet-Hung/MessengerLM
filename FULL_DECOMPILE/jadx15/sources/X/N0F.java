package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N0F implements Vla {
    public static final N0F A00 = new N0F();
    public static final 0V3 A01 = C6567NMp.A07(0Rv.A0C, 37);

    private final void A00(C4748Mb0 c4748Mb0, int i) {
        0V3 r3 = A01;
        AbstractC1600L6t.A0Y(r3).markerAnnotate(i, MDC.ERROR_TAG.key, c4748Mb0.A00.getTag());
        String str = c4748Mb0.A01;
        if (str != null) {
            AbstractC1600L6t.A0Y(r3).markerAnnotate(i, MDC.ERROR_MESSAGE.key, str);
        }
    }

    public void A01(C4748Mb0 c4748Mb0, int i, boolean z) {
        short s = z ? (short) 2 : (short) 3;
        if (!z && c4748Mb0 != null) {
            A00(c4748Mb0, 1000541420);
        }
        Szr szr = Szr.A04;
        0V3 r2 = A01;
        AbstractC1600L6t.A0Y(r2).markerAnnotate(1000541420, szr.key, i);
        AbstractC1600L6t.A0Y(r2).markerEnd(1000541420, s);
    }

    public void A02(C4748Mb0 c4748Mb0, boolean z) {
        short s = z ? (short) 2 : (short) 3;
        if (!z && c4748Mb0 != null) {
            A00(c4748Mb0, 1000549915);
        }
        AbstractC1600L6t.A0Y(A01).markerEnd(1000549915, s);
    }
}
