package X;

/* JADX INFO: renamed from: X.Kck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0389Kck implements Runnable {
    public static final String __redex_internal_original_name = "SecondaryLiveData$maybeUpdate$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ HtS A01;
    public final /* synthetic */ Object A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public RunnableC0389Kck(HtS htS, Object obj, String str, int i, boolean z) {
        this.A00 = i;
        this.A01 = htS;
        this.A04 = z;
        this.A02 = obj;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.A00;
        HtS htS = this.A01;
        if (i == htS.A06.get()) {
            boolean z = this.A04;
            if (z || htS.A05.get()) {
                1nH r5 = (1nH) htS.getValue();
                if (z) {
                    Object obj = this.A02;
                    String str = this.A03;
                    if ((str == null ? r5.A02(obj.getClass()) : r5.A03(str, (Class) null)) != null) {
                        return;
                    }
                }
                Object obj2 = this.A02;
                String str2 = this.A03;
                if (csz.areEqual(str2 == null ? r5.A02(obj2.getClass()) : r5.A03(str2, (Class) null), obj2)) {
                    return;
                }
                2PE r1 = new 2PE(r5.A00);
                r1.A02(obj2.getClass(), obj2, str2);
                htS.setValue(r1.A00());
            }
        }
    }
}
