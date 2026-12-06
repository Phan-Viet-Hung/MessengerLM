package X;

/* JADX INFO: renamed from: X.Mjr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5215Mjr {
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final 0MK A04 = AbstractC1601L6u.A0O();

    public static final void A00(C5215Mjr c5215Mjr, String str, String str2) {
        AbstractC1602L6v.A0n(c5215Mjr.A04).markerAnnotate(971379721, str, str2);
    }

    public static final void A01(C5215Mjr c5215Mjr, short s) {
        if (!c5215Mjr.A02) {
            A00(c5215Mjr, "full_cache_at_open", "unknown");
        }
        c5215Mjr.A00 = 0;
        AbstractC1602L6v.A0n(c5215Mjr.A04).markerEnd(971379721, s);
    }
}
