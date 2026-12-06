package X;

/* JADX INFO: renamed from: X.KNn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0008KNn implements 4Zi {
    public final String A00;
    public final String A01;
    public final /* synthetic */ I0s A02;

    public C0008KNn(I0s i0s, String str) {
        this.A02 = i0s;
        this.A01 = str;
        this.A00 = ((Iqd) ((HvZ) i0s.A08.getValue()).A05.getValue()).A04;
    }

    public String Cfd() {
        return this.A00;
    }

    public String CyA() {
        return this.A01;
    }

    public void FB8(String str) {
        Object value;
        Iqd iqd;
        Integer num;
        csz.A0n(str);
        HvZ hvZ = ((JQx) this.A02.A06.getValue()).A02;
        Yoq yoq = hvZ.A04;
        if (str.equals(((Iqd) yoq.getValue()).A04)) {
            return;
        }
        do {
            value = yoq.getValue();
            iqd = (Iqd) value;
            num = iqd.A02;
        } while (!yoq.AYl(value, Iqd.A00(iqd.A01, num, str, iqd.A03, iqd.A00, iqd.A05, iqd.A06)));
        HvZ.A00(hvZ, str, true);
    }
}
