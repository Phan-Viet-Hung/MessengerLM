package X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MHE implements 07b {
    public static final /* synthetic */ MHE[] A00;
    public static final MHE A01;
    public static final MHE A02;
    public final long mValue;

    static {
        MHE mhe = new MHE("AIRBNB", 0, 0L);
        MHE mhe2 = new MHE("AMAZON", 1, 1L);
        MHE mhe3 = new MHE("BIBLE", 2, 2L);
        MHE mhe4 = new MHE("BUZZFEED", 3, 3L);
        MHE mhe5 = new MHE("CNN", 4, 4L);
        MHE mhe6 = new MHE("DROPBOX", 5, 5L);
        MHE mhe7 = new MHE("EBAY", 6, 6L);
        MHE mhe8 = new MHE("FACEBOOK", 7, 7L);
        A01 = mhe8;
        MHE mhe9 = new MHE("FACEBOOKMARKETPLACE", 8, 26L);
        MHE mhe10 = new MHE("GMAIL", 9, 8L);
        MHE mhe11 = new MHE("GOOGLE", 10, 9L);
        MHE mhe12 = new MHE("GROUPON", 11, 10L);
        MHE mhe13 = new MHE("INDEED", 12, 11L);
        MHE mhe14 = new MHE("INSTAGRAM", 13, 12L);
        A02 = mhe14;
        MHE mhe15 = new MHE("LINKEDIN", 14, 13L);
        MHE mhe16 = new MHE("NYTIMES", 15, 14L);
        MHE mhe17 = new MHE("OCULUS", 16, 27L);
        MHE mhe18 = new MHE("OTHER", 17, 999L);
        MHE mhe19 = new MHE("PINTEREST", 18, 15L);
        MHE mhe20 = new MHE("REDDIT", 19, 16L);
        MHE mhe21 = new MHE("SPOTIFY", 20, 17L);
        MHE mhe22 = new MHE("THREADS", 21, 28L);
        MHE mhe23 = new MHE("TWITTER", 22, 18L);
        MHE mhe24 = new MHE("WALMART", 23, 19L);
        MHE mhe25 = new MHE("WHATSAPP", 24, 20L);
        MHE mhe26 = new MHE("WISH", 25, 21L);
        MHE mhe27 = new MHE("YELP", 26, 22L);
        MHE mhe28 = new MHE("YOUTUBE", 27, 23L);
        MHE mhe29 = new MHE("ZILLOW", 28, 24L);
        MHE mhe30 = new MHE("ZOOM", 29, 25L);
        MHE[] mheArr = new MHE[30];
        System.arraycopy(new MHE[]{mhe, mhe2, mhe3, mhe4, mhe5, mhe6, mhe7, mhe8, mhe9, mhe10, mhe11, mhe12, mhe13, mhe14, mhe15, mhe16, mhe17, mhe18, mhe19, mhe20, mhe21, mhe22, mhe23, mhe24, mhe25, mhe26, mhe27}, 0, mheArr, 0, 27);
        System.arraycopy(new MHE[]{mhe28, mhe29, mhe30}, 0, mheArr, 27, 3);
        A00 = mheArr;
    }

    public MHE(String str, int i, long j) {
        super(str, i);
        this.mValue = j;
    }

    public static MHE valueOf(String str) {
        return (MHE) Enum.valueOf(MHE.class, str);
    }

    public static MHE[] values() {
        return (MHE[]) A00.clone();
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
