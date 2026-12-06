package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY0 implements 655 {
    public final int $t;

    public KY0(int i) {
        this.$t = i;
    }

    public void Edf(Throwable th) {
        String str;
        String str2;
        String strA00;
        String str3;
        switch (this.$t) {
            case 4:
                csz.A0n(th);
                th.getMessage();
                break;
            case 6:
                csz.A0n(th);
                str = "DirectShareSendReporter";
                str2 = "Failed to report sent message";
                0sS.A0I(str, str2, th);
                break;
            case 7:
                csz.A0n(th);
                strA00 = "MessengerScreenTimeMutationHandler";
                str3 = "GraphQL error: Failed to send screen time mutation";
                0sS.A0H(strA00, str3, th);
                break;
            case 8:
                csz.A0n(th);
                strA00 = Fv2.A00(216);
                str3 = "SGF QP Failed to update recommended user";
                0sS.A0H(strA00, str3, th);
                break;
            case 10:
                csz.A0n(th);
                str = "ThreadSettingsLiveData";
                str2 = "Failed to recompute thread capabilities";
                0sS.A0I(str, str2, th);
                break;
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (12 - this.$t == 0) {
            63B r3 = (63B) obj;
            if (r3 == null || r3.Cue() == null) {
                new Throwable("Empty result received");
            }
        }
    }
}
