package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MT3 {
    public static final EnumC4084MBe A00(EnumC4189MFh enumC4189MFh) {
        if (enumC4189MFh == null) {
            return null;
        }
        int iOrdinal = enumC4189MFh.ordinal();
        if (iOrdinal == 1) {
            return EnumC4084MBe.FACEBOOK;
        }
        if (iOrdinal == 2) {
            return EnumC4084MBe.INSTAGRAM;
        }
        if (iOrdinal == 3) {
            return EnumC4084MBe.THREADS;
        }
        return null;
    }
}
